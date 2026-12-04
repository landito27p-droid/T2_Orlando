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
}