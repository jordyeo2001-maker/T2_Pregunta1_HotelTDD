package org.example;

import java.time.LocalDate;

public class ReservaHotelService {

    private final ReservaRepository reservaRepository;

    public ReservaHotelService(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

    public String registrarHabitacion(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {
        if (hayCamposEnBlanco(numeroHabitacion, nombreCliente, fechaReserva)) {
            return "Debe ingresar los datos requeridos";
        }
        if (!esHabitacionValida(numeroHabitacion)) {
            return "Ingrese una habitación valida";
        }
        if (!esNombreValido(nombreCliente)) {
            return "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
        }
        if (!esFechaValida(fechaReserva)) {
            return "Debe ingresar una fecha valida";
        }

        reservaRepository.guardar(numeroHabitacion, nombreCliente, fechaReserva);
        return "El registro ha sido exitoso";
    }

    private boolean hayCamposEnBlanco(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {
        return numeroHabitacion == null || numeroHabitacion.trim().isEmpty()
                || nombreCliente == null || nombreCliente.trim().isEmpty()
                || fechaReserva == null;
    }

    private boolean esHabitacionValida(String numeroHabitacion) {
        return numeroHabitacion.matches("[1-3][0-9]{2}");
    }

    private boolean esNombreValido(String nombreCliente) {
        return nombreCliente.replaceAll("[^a-zA-ZáéíóúÁÉÍÓÚñÑ]", "").length() >= 4;
    }

    private boolean esFechaValida(LocalDate fechaReserva) {
        return fechaReserva.isAfter(LocalDate.now());
    }
}