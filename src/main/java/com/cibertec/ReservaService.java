package com.cibertec;

import java.time.LocalDate;

public class ReservaService {

    private final ReservaRepository reservaRepository;

    public ReservaService(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

    public String registrarHabitacion(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {
        if (esNuloOBlanco(numeroHabitacion) || esNuloOBlanco(nombreCliente) || fechaReserva == null) {
            return "Debe ingresar los datos requeridos";
        }
        return "";
    }

    private boolean esNuloOBlanco(String valor) {
        return valor == null || valor.trim().isEmpty();
    }
}