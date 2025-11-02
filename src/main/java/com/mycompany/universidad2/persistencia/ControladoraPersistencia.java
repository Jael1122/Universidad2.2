/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.universidad2.persistencia;

import com.mycompany.universidad2.logica.Carga;
import com.mycompany.universidad2.logica.Estudiante;
import com.mycompany.universidad2.logica.Login;
import java.util.List;

/**
 *
 * @author Jaels
 */
public class ControladoraPersistencia {
    CargaJpaController cargaJpa = new CargaJpaController();
    EstudianteJpaController estudianteJpa = new EstudianteJpaController();
    LoginJpaController loginJpa = new LoginJpaController();
    
    public List<Login> traerUsuarios() {
        return loginJpa.findLoginEntities();
    }

    public Login traerEstudiante(int numControl) {
        return loginJpa.findLogin(numControl);
    }

    public void guardar(Carga carga) {
        cargaJpa.create(carga);
    }

    public Carga traerSuCargaDelEstudiante(int id) {
        return cargaJpa.findCargaByEstudianteId(id);
    }

 







    
}
