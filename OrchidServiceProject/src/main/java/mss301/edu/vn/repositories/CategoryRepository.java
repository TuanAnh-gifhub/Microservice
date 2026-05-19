package mss301.edu.vn.repositories;

import mss301.edu.vn.pojos.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Integer> {
}
