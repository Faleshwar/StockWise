package com.stockwise.config;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import com.stockwise.model.User;
import com.stockwise.repository.UserRepository;

@Component
public class CustomUserDetailsService implements UserDetailsService{
	
	private final UserRepository userRepository;
	private final JdbcTemplate jdbcTemplate;
	

	public CustomUserDetailsService(UserRepository userRepository, JdbcTemplate jdbcTemplate) {
		
		this.userRepository = userRepository;
		this.jdbcTemplate = jdbcTemplate;
		
	}


	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		User user = userRepository.findByEmail(email).orElseThrow(()->new UsernameNotFoundException("User not found with email "+email));
		List<GrantedAuthority> authorities = jdbcTemplate.query("""
				SELECT role FROM users WHERE email=?
				""", (rs, rowNu)->new SimpleGrantedAuthority(rs.getString("role")), new Object[] {email});
		return new SystemUser(email, user.getPassword(), user.getName(), authorities);
	}

}
