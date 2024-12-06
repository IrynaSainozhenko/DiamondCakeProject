package org.comit.diamond_cake.repositories;

import org.comit.diamond_cake.entities.Cake;
import org.springframework.data.jpa.repository.JpaRepository;




public interface CakesRepository extends JpaRepository<Cake, Long> {

}
