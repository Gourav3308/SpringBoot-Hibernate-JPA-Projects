package in.gm.main.service;



import java.util.List;
import java.util.Optional;

import in.gm.main.entity.Student;


public interface StdService {

	public boolean insert(Student std);
	public List<Student> selectAll();
	public Optional<Student> selectOne(int id);
	public boolean updation(int id2, float marks2);
	public boolean deletionbyid(int id);
	public boolean deletionAll();
	
}
