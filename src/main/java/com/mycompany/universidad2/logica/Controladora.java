/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.universidad2.logica;

import static com.mycompany.universidad2.logica.Login_.numControl;
import com.mycompany.universidad2.persistencia.ControladoraPersistencia;
import java.util.List;

/**
 *
 * @author Jaels
 */
public class Controladora {
    String mensaje = "Número de control incorrecto";
    ControladoraPersistencia controlPersis = new ControladoraPersistencia();
    
    public String validarUsuario(int numControl, String contrasenia) {
        List<Login> listaUsuarios = controlPersis.traerUsuarios();
        
        for(Login login : listaUsuarios){
            if(login.getNumControl()==numControl){
                if(login.getContrasenia().equals(contrasenia)){
                    mensaje = "BIENVENIDO!!!";
                    return mensaje;

                }
                else{
                    mensaje = "Contraseña incorrecta";
                    return mensaje;
                }
            }
            else{
                mensaje = "Número de control incorrecto";
            }
        }
        return mensaje;
    }
    


    public Login traerEstudiante(int numControl) {
        return controlPersis.traerEstudiante(numControl);
    }
    
    
    public void guardar(String telecomunicaciones, String tallerBD, String programacionII, String soII, String arqCompu, String redesEmergentes, int numControl) {
       // Obtener el registro estudiante por su numControl del login
        Login loginEstudiante = controlPersis.traerEstudiante(numControl);
        
        Carga carga = new Carga();

        carga.setTelecomunicaciones(telecomunicaciones);
        carga.setTallerBD(tallerBD);
        carga.setProgramacionII(programacionII);
        carga.setSoII(soII);
        carga.setArqCompu(arqCompu);
        carga.setRedesEmergentes(redesEmergentes);
        carga.setUnEstudiante(loginEstudiante.getUnEstudiante());

        controlPersis.guardar(carga);
        
        
        
    }

    public Carga traerSuCargaDelEstudiante(int id) {
        return controlPersis.traerSuCargaDelEstudiante(id);
    }    
    
}
