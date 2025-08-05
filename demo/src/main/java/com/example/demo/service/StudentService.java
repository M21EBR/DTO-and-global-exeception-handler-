package com.example.demo.service;

import com.example.demo.model.Student;
import com.example.demo.repository.studentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final studentRepository repo;

    public StudentService(studentRepository repo) { this.repo = repo; }

    public List<Student> display(){ return repo.findAll(); }

    public Optional<Student> findId(int id){ return repo.findById(id); }

    public Student save(Student s) { return repo.save(s); }

    public Optional<Integer> delete(int id) {
        Optional<Student> s = repo.findById(id);
        if(s.isPresent()){
            repo.deleteById(id);
            return Optional.of(id);
        }
        else{
            return Optional.empty();
        }
    }

    public Optional<Student> update(int id, String name){
            Optional<Student> s1 = repo.findById(id);
            if(s1.isPresent()){
                Student s2 = s1.get();
                s2.setName(name);
                return Optional.of(repo.save(s2));
            }
            else{
                return Optional.empty();
            }
    }
}
