package app;

import model.Direccion;
import model.Persona;
import model.GuiaTuristico;

public class Main {

    public static void main(String[] args) {

        Direccion direccion1 = new Direccion(
                "Av. Los Volcanes 123",
                "Llanquihue",
                "Los Lagos"
        );

        Direccion direccion2 = new Direccion(
                "Ruta 5 Sur Km 1000",
                "Puerto Varas",
                "Los Lagos"
        );

        Persona cliente = new Persona(
                "María González",
                "12.345.678-9",
                direccion1
        );

        GuiaTuristico guia1 = new GuiaTuristico(
                "Pedro Soto",
                "15.987.654-3",
                direccion2,
                "Turismo Cultural"
        );

        GuiaTuristico guia2 = new GuiaTuristico(
                "Carolina Pérez",
                "18.456.789-1",
                direccion1,
                "Rutas Gastronómicas"
        );

        System.out.println("===== CLIENTE =====");
        System.out.println(cliente);

        System.out.println("\n===== GUÍA 1 =====");
        System.out.println(guia1);

        System.out.println("\n===== GUÍA 2 =====");
        System.out.println(guia2);
    }
}
