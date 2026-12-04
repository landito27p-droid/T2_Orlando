package pe.hotel.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;

public class ReservaHotelTest {

    ReservaHotel reserva = new ReservaHotel();

    // TEST 1: Habitación inválida
    @Test
    void testHabitacionInvalida() {
        assertEquals(
                "Ingrese una habitación valida",
                reserva.validarHabitacion("456")
        );
    }

    // TEST 2: Nombre con menos de 4 caracteres
    @Test
    void testNombreInvalido() {
        assertEquals(
                "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres",
                reserva.validarNombre("Ana")
        );
    }

    // TEST 3: Fecha anterior a la fecha actual
    @Test
    void testFechaInvalida() {
        assertEquals(
                "Debe ingresar una fecha valida",
                reserva.validarFecha(LocalDate.now().minusDays(1))
        );
    }

    // TEST 4: Campos vacíos
    @Test
    void testCamposVacios() {
        assertEquals(
                "Debe ingresar los datos requeridos",
                reserva.registrarHabitacion(
                        "", "Carlos", LocalDate.now().plusDays(2)
                )
        );
    }

    // TEST 5: Registro exitoso
    @Test
    void testRegistroExitoso() {
        assertEquals(
                "El registro ha sido exitoso",
                reserva.registrarHabitacion(
                        "201",
                        "Carlos",
                        LocalDate.now().plusDays(5)
                )
        );
    }
}
