package in.gm.main.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.gm.main.entity.Student;
import in.gm.main.repo.StdRepo;

@Service
public class StdServiceimpl implements StdService {

    @Autowired
    private StdRepo stdRepo;

    @Override
    public boolean insert(Student std) {
        try {
            stdRepo.save(std);
            return true;
        } catch (Exception e) {
            System.out.println("Error while inserting: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Student> selectAll() {
        try {
            return stdRepo.findAll();
        } catch (Exception e) {
            System.out.println("Error while fetching all students: " + e.getMessage());
            return null;
        }
    }

    @Override
    public Optional<Student> selectOne(int id) {
        try {
            return stdRepo.findById(id);
        } catch (Exception e) {
            System.out.println("Error while fetching student by ID: " + e.getMessage());
            return Optional.empty();
        }
    }

    @Override
    public boolean updation(int id2, float marks2) {
        try {
            Optional<Student> s = stdRepo.findById(id2);

            if (s.isPresent()) {
                Student st = s.get();
                st.setMarks(marks2);
                stdRepo.save(st);
                return true;
            } else {
                System.out.println("Student not found with ID: " + id2);
                return false;
            }

        } catch (Exception e) {
            System.out.println("Error while updating student: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean deletionbyid(int id) {
        try {
            Optional<Student> s = stdRepo.findById(id);
            if (s.isPresent()) {
                stdRepo.deleteById(id);
                return true;
            } else {
                System.out.println("Student not found with ID: " + id);
                return false;
            }
        } catch (Exception e) {
            System.out.println("Error while deleting student by ID: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean deletionAll() {
        try {
            stdRepo.deleteAll();
            return true;
        } catch (Exception e) {
            System.out.println("Error while deleting all students: " + e.getMessage());
            return false;
        }
    }
}
