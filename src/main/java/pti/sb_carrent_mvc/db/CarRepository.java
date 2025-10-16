package pti.sb_carrent_mvc.db;

import java.util.List;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import pti.sb_carrent_mvc.model.Car;


@Repository
public interface CarRepository extends CrudRepository<Car, Integer> {

	 @Query("SELECT * FROM cars WHERE active = true")
	 List<Car> findActiveCars();
}
