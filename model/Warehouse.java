package ru.demo.pm02_3.model;

import jakarta.persistence.*;

import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table(name="warehouse")
public class Warehouse implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int numberpp;

    @Column(name="tab_number",length = 10)
    private String tab_number;

    @Column(name="f", length = 20)
    private String familia;

    @Column(name="i", length = 20)
    private String ima;

    @Column(name="o", length = 20)
    private String otchestvo;

    @Column(name="storage_size")
    private double storage_size;

    public Warehouse(){};

    public Warehouse(String tab_number,String familia,String ima,String otchestvo,double storege_size){
        this.tab_number = tab_number;
        this.familia = familia;
        this.ima = ima;
        this.otchestvo = otchestvo;
        this.storage_size = storege_size;
    }

    public String getId(){return "" + numberpp;}
    public void setId(int id){this.numberpp = id;}

    public String getTabNumber(){return tab_number;}
    public void setTabNumber(String student_code){this.tab_number = student_code;}

    public String getFamilia(){return familia;}
    public void setFamilia(String familia){this.familia = familia;}

    public String getIma(){return ima;}
    public void setIma(String ima){this.ima = ima;}

    public String getOtchestvo(){return otchestvo;}
    public void setOtchestvo(String otchestvo){this.otchestvo = otchestvo;}

    public double getStorageSize(){return storage_size;}
    public void setStorageSize(double storage_size){this.storage_size = storage_size;}

    public String getFullFio() {
        StringBuilder fullName = new StringBuilder();
        fullName.append(familia).append(" ").append(ima);

        if (otchestvo != null && !otchestvo.trim().isEmpty()) {
            fullName.append(" ").append(otchestvo);
        }

        return fullName.toString();
    }

}
