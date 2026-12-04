package org.example;

import java.time.LocalDate;

public class ReservaHotelService {

    private final ReservaRepository reservaRepository;

    public ReservaHotelService(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

    public String registrarHabitacion(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {
        return "";
    }
}