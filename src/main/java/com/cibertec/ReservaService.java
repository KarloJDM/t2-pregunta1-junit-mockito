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

        String habitacionLimpia = numeroHabitacion.trim();
        if (!habitacionLimpia.matches("[1-3][0-9]{2}")) {
            return "Ingrese una habitación valida";
        }

        String clienteLimpio = nombreCliente.trim();
        if (!clienteLimpio.matches("[A-Za-zÁÉÍÓÚáéíóúÑñ]{4,}")) {
            return "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
        }

        if (!fechaReserva.isAfter(LocalDate.now())) {
            return "Debe ingresar una fecha valida";
        }

        reservaRepository.guardar(habitacionLimpia, clienteLimpio, fechaReserva);
        return "El registro ha sido exitoso";
    }

    private boolean esNuloOBlanco(String valor) {
        return valor == null || valor.trim().isEmpty();
    }
}