package in.gm.main.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import in.gm.main.entity.Student;

@Repository
public interface StudentRepo extends JpaRepository<Student, Integer> {

//	@Query(value = "select * from student where rollno=:roll" ,nativeQuery=true)
//	public Student fbr(@Param("roll") int rollno);
	
	@Query("select s from Student s where s.rollno=:roll")
	public Student fbr(@Param("roll") int rollno);
	
	//public List<Student> findByMarksGreaterThan(float marks);
}
