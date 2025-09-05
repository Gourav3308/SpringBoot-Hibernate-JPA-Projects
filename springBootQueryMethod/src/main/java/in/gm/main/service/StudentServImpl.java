package in.gm.main.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.gm.main.entity.Student;
import in.gm.main.repo.StudentRepo;

@Service
public class StudentServImpl implements StudentServ{

	@Autowired
	private StudentRepo studentRepo;
	
	@Override
	public Student getByRollnumber(int rollno2) {
		
		return studentRepo.fbr(rollno2);
	}

//	@Override
//	public List<Student> getByMGT(float marks) {
//		
//		return studentRepo.findByMarksGreaterThan(marks);
//	}

	

}
