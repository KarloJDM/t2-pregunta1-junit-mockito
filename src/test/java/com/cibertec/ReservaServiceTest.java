package com.cibertec;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.verify;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verifyNoInteractions;

@ExtendWith(MockitoExtension.class)
class ReservaServiceTest {

    @Mock
    private ReservaRepository reservaRepository;

    @InjectMocks
    private ReservaService reservaService;

    @Test
    void deberiaRetornarErrorCuandoHayCamposEnBlanco() {
        String resultado = reservaService.registrarHabitacion(
                "   ",
                "Carlos Perez",
                LocalDate.now().plusDays(2)
        );

        assertEquals("Debe ingresar los datos requeridos", resultado);
        verifyNoInteractions(reservaRepository);
    }

    @Test
    void deberiaRetornarErrorCuandoNumeroHabitacionEsInvalido() {
        String resultado = reservaService.registrarHabitacion(
                "401",
                "Carlos",
                LocalDate.now().plusDays(2)
        );

        assertEquals("Ingrese una habitación valida", resultado);
        verifyNoInteractions(reservaRepository);
    }

    @Test
    void deberiaRetornarErrorCuandoNombreClienteTieneMenosDeCuatroCaracteres() {
        String resultado = reservaService.registrarHabitacion(
                "101",
                "Ana",
                LocalDate.now().plusDays(2)
        );

        assertEquals("Recuerde que el nombre del cliente debe contener al menos cuatro caracteres", resultado);
        verifyNoInteractions(reservaRepository);
    }

    @Test
    void deberiaRetornarErrorCuandoFechaReservaNoEsMayorALaActual() {
        String resultado = reservaService.registrarHabitacion(
                "205",
                "Carlos",
                LocalDate.now()
        );

        assertEquals("Debe ingresar una fecha valida", resultado);
        verifyNoInteractions(reservaRepository);
    }

    @Test
    void deberiaRegistrarHabitacionExitosamenteCuandoDatosSonValidos() {
        LocalDate fechaFutura = LocalDate.now().plusDays(3);

        String resultado = reservaService.registrarHabitacion(
                "302",
                "Carlos",
                fechaFutura
        );

        assertEquals("El registro ha sido exitoso", resultado);
        verify(reservaRepository).guardar("302", "Carlos", fechaFutura);
    }
}
