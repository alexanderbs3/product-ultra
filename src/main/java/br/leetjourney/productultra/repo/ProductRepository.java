package br.leetjourney.productultra.repo;

import br.leetjourney.productultra.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Long> {

}
