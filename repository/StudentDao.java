package ru.demo.pm02_02.repository;

import ru.demo.pm02_02.model.Student;

public class StudentDao extends BaseDao<Student> {
    public StudentDao(){
        super(Student.class);
    }
}
