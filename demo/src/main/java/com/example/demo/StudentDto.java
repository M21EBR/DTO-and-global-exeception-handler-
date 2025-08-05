package com.example.demo;

import com.example.demo.model.Student;
import lombok.Data;

@Data
public class StudentDto {

    private final Student student;

    public StudentDto(Student student){
        this.student = student;
    }

    public Long getId(){
        return this.student.getId();
    }

    public String getRollNumber(){
        return this.student.getRollNumber();
    }

    public String getBranch(){
        return this.student.getBranch();
    }

    public String collegeInfo(){
        return this.student.getBranch()+" "+getRollNumber();
    }
//this is a web pojo , so this can have different things to display for web according to its needs
}

// Returning the Entity and "Just Exclude the Password"
//💣 Problem:
//Even if you don’t use the password explicitly in your logic, when Spring Boot returns the object as JSON, it serializes everything, including the password — unless you:
// Annotate the field with @JsonIgnore, but now you're mixing JSON logic into your entity.
//    Hope that developers never accidentally expose it later (which always happens).