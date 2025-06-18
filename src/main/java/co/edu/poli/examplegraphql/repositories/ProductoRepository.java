package co.edu.poli.examplegraphql.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import co.edu.poli.examplegraphql.model.Producto;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, String>{
}