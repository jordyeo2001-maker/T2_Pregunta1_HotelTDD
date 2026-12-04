package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class ReservaHotelServiceTest {

    @Mock
    private ReservaRepository reservaRepository;

    @InjectMocks
    private ReservaHotelService service;

    @Test
    void test1_camposEnBlancoDebeRetornarError() {
        String resultado = service.registrarHabitacion("", "Carlos", LocalDate.now().plusDays(1));

        assertEquals("Debe ingresar los datos requeridos", resultado);
        verifyNoInteractions(reservaRepository);
    }
    @Test
    void test2_habitacionInvalidaDebeRetornarError() {
        String resultado = service.registrarHabitacion("405", "Carlos", LocalDate.now().plusDays(1));

        assertEquals("Ingrese una habitación valida", resultado);
        verifyNoInteractions(reservaRepository);
    }
    @Test
    void test3_nombreClienteInvalidoDebeRetornarError() {
        String resultado = service.registrarHabitacion("101", "Ana", LocalDate.now().plusDays(1));

        assertEquals("Recuerde que el nombre del cliente debe contener al menos cuatro caracteres", resultado);
        verifyNoInteractions(reservaRepository);
    }
    @Test
    void test4_fechaReservaInvalidaDebeRetornarError() {
        String resultado = service.registrarHabitacion("205", "Carlos", LocalDate.now());

        assertEquals("Debe ingresar una fecha valida", resultado);
        verifyNoInteractions(reservaRepository);
    }
    @Test
    void test5_datosValidosDebeRegistrarExitosamente() {
        LocalDate fechaValida = LocalDate.now().plusDays(2);
        String resultado = service.registrarHabitacion("301", "Carlos", fechaValida);

        assertEquals("El registro ha sido exitoso", resultado);
        verify(reservaRepository).guardar("301", "Carlos", fechaValida);
    }
}