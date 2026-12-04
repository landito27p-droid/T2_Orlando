package pe.hotel.model;

import java.time.LocalDate;

public class ReservaHotel {

    public String validarHabitacion(String habitacion) {
        if (habitacion == null ||
                !habitacion.matches("^[123][0-9]{2}$")) {
            return "Ingrese una habitación valida";
        }
        return "OK";
    }
    public String validarNombre(String nombre) {
        if (nombre == null ||
                !nombre.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]{4,}$")) {
            return "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
        }
        return "OK";
    }

}