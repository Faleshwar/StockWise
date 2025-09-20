package com.stockwise.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final CustomUserDetailsService customUserDetailsService;

    SecurityConfig(CustomUserDetailsService customUserDetailsService) {
        this.customUserDetailsService = customUserDetailsService;
    }

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		
		return http
				.csrf(c->c.disable())
				.authorizeHttpRequests(auth->
				auth.requestMatchers("/register", "/login", "/registerProcess", "/", "/img/**").permitAll()
				.requestMatchers("/admin/**").hasRole("ADMIN")
				.anyRequest().hasAnyRole("USER", "ADMIN"))
				.userDetailsService(customUserDetailsService)
				.formLogin(f->f
						.loginPage("/login")
						.usernameParameter("email")
						.loginProcessingUrl("/loginProcess")
						.defaultSuccessUrl("/profile")
						.permitAll())
				.logout(logout->logout
						.logoutUrl("/logout")
						.logoutSuccessUrl("/login"))
				.build();
				
	}
		
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
}
