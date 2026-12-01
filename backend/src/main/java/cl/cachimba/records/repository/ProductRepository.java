package cl.cachimba.records.repository;
import cl.cachimba.records.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ProductRepository extends JpaRepository<Product, String> { }
