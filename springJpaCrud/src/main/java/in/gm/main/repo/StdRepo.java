package in.gm.main.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.gm.main.entity.Student;

@Repository
public interface StdRepo extends JpaRepository<Student, Integer>{

}
