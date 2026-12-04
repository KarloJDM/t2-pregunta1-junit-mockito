package com.cibertec;

import java.time.LocalDate;

public interface ReservaRepository {
    void guardar(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva);
}
