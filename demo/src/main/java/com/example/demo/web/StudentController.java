package com.example.demo.web;

import com.example.demo.ProductNotFoundException;
import com.example.demo.model.Student;
import com.example.demo.StudentDto;
import com.example.demo.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@CrossOrigin(origins = "*")
@RestController
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) { this.service = service; }

    @GetMapping("/display")
    public List<StudentDto> display(){
        return service.display().stream()
                .map(StudentDto::new)//(student-> new StudentDto(student))
                .collect(Collectors.toList());
    }

    @GetMapping("/student/{id}")
    public ResponseEntity<Student> findId(@PathVariable int id){
        Student student = service.findId(id)
                .orElseThrow(()-> new ProductNotFoundException("product not found "+ id));
        return new ResponseEntity<>(student, HttpStatus.OK);
    }

    @PostMapping("/save")
    public ResponseEntity<?> save(@RequestBody Student s){
        Student student = service.save(s);
        return new ResponseEntity<>(student ,HttpStatus.CREATED);
    }

    @DeleteMapping("/remove/{id}")
    public ResponseEntity<?> delete(@PathVariable int id){
       int i  = service.delete(id)
               .orElseThrow(()-> new ProductNotFoundException("product not found "+ id));
       return new ResponseEntity<>(i,HttpStatus.OK);
    }

    @PostMapping("/update/{id}/{name}")
    public ResponseEntity<Student> updateName(@PathVariable int id,@PathVariable String name){
       Student s =  service.update(id,name)
               .orElseThrow(()-> new ProductNotFoundException("this id not found " + id));
       return new ResponseEntity<>(s,HttpStatus.OK);
    }


}
