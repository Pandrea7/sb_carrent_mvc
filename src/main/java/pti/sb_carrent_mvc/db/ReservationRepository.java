package pti.sb_carrent_mvc.db;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import pti.sb_carrent_mvc.model.Reservation;


@Repository
public interface ReservationRepository extends CrudRepository<Reservation, Integer>{

	@Query("SELECT * FROM reservations WHERE end_date >= :startDate AND start_date <= :endDate")
    List<Reservation> findReservationsByDateRange(
								@Param("startDate") LocalDate startDate,
								@Param("endDate") LocalDate endDate);
	
	
	@Query("SELECT * FROM reservations WHERE car_id = :carId AND start_date <= :endDate AND end_date >= :startDate")
	List<Reservation> findOverlappingReservations(
								@Param("carId") int carId,
								@Param("startDate") LocalDate startDate,
								@Param("endDate") LocalDate endDate);
	
	
	@Query("SELECT EXISTS (SELECT 1 FROM reservations WHERE car_id = :carId "
			+ "AND ((start_date <= CURRENT_DATE AND end_date >= CURRENT_DATE) OR (start_date > CURRENT_DATE)))")
    boolean findFutureReservationsByCarId(@Param("carId") int carId);
	
}
