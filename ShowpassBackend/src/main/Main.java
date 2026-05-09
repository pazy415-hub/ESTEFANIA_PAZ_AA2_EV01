package main;

import dao.EventoDAO;
import model.Evento;

public class Main {

    public static void main(String[] args) {

        EventoDAO dao = new EventoDAO();

        // 🔹 1. INSERTAR EVENTO
        /*
        Evento evento = new Evento(
                "Cauca",
                "Popayán",
                "VIP",
                15000,
                "2026-06-01",
                "2026-06-10"
        );

        dao.insertar(evento);
        */
        // 🔹 2. LISTAR EVENTOS
        
        dao.listar();
        

        // 🔹 3. ACTUALIZAR EVENTO
        /*
        Evento evento = new Evento(
                "Nariño",
                "Pasto",
                "General",
                10000,
                "2026-07-01",
                "2026-07-05"
        );

        evento.setId(1);
        dao.actualizar(evento);
        */

        // 🔹 4. CAMBIAR ESTADO
        /*
        dao.cambiarEstado(1, "INACTIVO");
        // dao.cambiarEstado(1, "ACTIVO");
        */

    }
}