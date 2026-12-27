package com.javaii.sms.service;
import com.javaii.sms.model.Student;
import java.util.ArrayList;
import java.util.List;

public class StudentService {
    private List<Student> students = new ArrayList<>();
    public StudentService(){
        students.add(new Student("BTI001", "Dara", "Male", "Java", 90.0));
        students.add(new Student("BTI002", "Kanha", "Female", "PHP", 80.0));
        students.add(new Student("BTI003", "Liza", "Female", "Javascript", 95.0));
        students.add(new Student("BTI004", "Seyha", "Male", "Typescript", 89.0));
        students.add(new Student("BTI005", "Kimsan", "Male", "Network", 82.0));
    }

    public List<Student> getAllStudent(){
        return new ArrayList<>(students);
    }

    public Student findStudent(String id){
        for(Student student:students){
            if(student.getId().equalsIgnoreCase(id)){
                return student;
            }
        }
        return null;
    }

    public boolean addStudent(Student student){
        if(findStudent(student.getId()) != null){
            return false;
        }
        students.add(student);
        return true;
    }

    public boolean updateStudent(Student updateStudent){
        Student student = findStudent(updateStudent.getId());
        if(student == null){
            return false;
        }
        student.setName(updateStudent.getName());
        student.setGender(updateStudent.getGender());
        student.setCourse(updateStudent.getCourse());
        student.setScore(updateStudent.getScore());
        return true;
    }

    public boolean deleteStudent(String id){
        Student student = findStudent(id);
        if(student==null){
            return false;
        }
        students.remove(student);
        return true;
    }

}
