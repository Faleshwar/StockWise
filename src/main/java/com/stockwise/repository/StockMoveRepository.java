package com.stockwise.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.stockwise.model.StockMove;
import com.stockwise.model.User;
import com.stockwise.constant.MovementType;
import com.stockwise.constant.StockInReason;
import com.stockwise.constant.StockOutReason;
import java.time.LocalDateTime;





public interface StockMoveRepository extends JpaRepository<StockMove, Long>{
  List<StockMove> findByType(MovementType type);
  List<StockMove> findByStockInReason(StockInReason stockInReason);
  List<StockMove> findByStockOutReason(StockOutReason stockOutReason);
  
  @Query("SELECT s FROM StockMove s WHERE s.product.productName LIKE CONCAT(:name, '%')")
  List<StockMove> findByStartingWith(@Param("name") String productName);
  List<StockMove> findByQuantity(int quantity);
  List<StockMove> findByUser(User user);
  
  @Query("SELECT s FROM StockMove s WHERE s.dateTime BETWEEN :sdate AND :edate")
  List<StockMove> findByDateBetween(@Param("sdate") LocalDateTime startDate, @Param("edate") LocalDateTime endDate);
}
