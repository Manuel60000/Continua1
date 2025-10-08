package pe.edu.idar.EC1Rest_QuispeDonaires.service;

import org.springframework.stereotype.Service;
import java.time.Year;

@Service
public class FundamentosService {

    public String verificarDni(Integer anioNacimiento) {


        if (anioNacimiento == null || anioNacimiento <= 0) {
            return "Año de nacimiento inválido";
        }


        int anioActual = Year.now().getValue();


        int edad = anioActual - anioNacimiento;


        if (edad >= 18) {
            return "Debe sacar su DNI";
        } else if (edad >= 0 && edad < 18) {
            return "No debe sacar su DNI aún";
        } else {
            return "Año ingresado incorrecto";
        }
    }
}
