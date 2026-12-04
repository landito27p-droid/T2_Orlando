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
}
