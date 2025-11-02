/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.universidad2.logica;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;

@Entity
/**
 *
 * @author Jaels
 */
public class Login implements Serializable {
    @Id
    /*@GeneratedValue(strategy=GenerationType.AUTO)
    private int id;*/
    private int numControl;
    private String contrasenia;
    @OneToOne
    private Estudiante unEstudiante;


    public Login() {
    }

    public Login(int numControl, String contrasenia, Estudiante unEstudiante) {
        this.numControl = numControl;
        this.contrasenia = contrasenia;
        this.unEstudiante = unEstudiante;
    }

   


    public int getNumControl() {
        return numControl;
    }

    public void setNumControl(int numControl) {
        this.numControl = numControl;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }

    public Estudiante getUnEstudiante() {
        return unEstudiante;
    }

    public void setUnEstudiante(Estudiante unEstudiante) {
        this.unEstudiante = unEstudiante;
    }


    
    
    
}
