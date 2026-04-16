package ru.demo.pm02_02.model;

import jakarta.persistence.*;

import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table(name="students")
public class Student implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private int numberpp;

    @Column(name="student_code", nullable = false, length = 6)
    private String student_code;

    @Column(name="f", nullable = false, length = 100)
    private String familia;

    @Column(name="i", nullable = false, length = 100)
    private String ima;

    @Column(name="o", length = 100)
    private String otchestvo;

    @Column(name="birthday", nullable = false)
    private LocalDate birthday;

    public Student(){}

    public Student(String student_code, String familia, String ima, String otchestvo, LocalDate birthday){
        this.student_code = student_code;
        this.familia = familia;
        this.ima = ima;
        this.otchestvo = otchestvo;
        this.birthday = birthday;
    }

    public String getId(){return "" + numberpp;}
    public void setId(int id){this.numberpp = id;}

    public String getStudentCode(){return student_code;}
    public void setStudentCode(String student_code){this.student_code = student_code;}

    public String getFamilia(){return familia;}
    public void setFamilia(String familia){this.familia = familia;}

    public String getIma(){return ima;}
    public void setIma(String ima){this.ima = ima;}

    public String getOtchestvo(){return otchestvo;}
    public void setOtchestvo(String otchestvo){this.otchestvo = otchestvo;}

    public LocalDate getBirthday(){return birthday;}
    public void setBirthday(LocalDate birthday){this.birthday = birthday;}

    public String getFullFio() {
        StringBuilder fullName = new StringBuilder();
        fullName.append(familia).append(" ").append(ima);

        if (otchestvo != null && !otchestvo.trim().isEmpty()) {
            fullName.append(" ").append(otchestvo);
        }

        return fullName.toString();
    }
}
