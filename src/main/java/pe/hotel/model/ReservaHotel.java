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

    public String validarFecha(LocalDate fecha) {
        if (fecha == null ||
                !fecha.isAfter(LocalDate.now())) {
            return "Debe ingresar una fecha valida";
        }
        return "OK";
    }
    public String registrarHabitacion(
            String habitacion,
            String nombre,
            LocalDate fecha
    ) {
        if (habitacion == null || habitacion.isBlank() ||
                nombre == null || nombre.isBlank() ||
                fecha == null) {
            return "Debe ingresar los datos requeridos";
        }

        String resultado = validarHabitacion(habitacion);
        if (!resultado.equals("OK")) return resultado;

        resultado = validarNombre(nombre);
        if (!resultado.equals("OK")) return resultado;

        resultado = validarFecha(fecha);
        if (!resultado.equals("OK")) return resultado;

        return "El registro ha sido exitoso";
    }
}
