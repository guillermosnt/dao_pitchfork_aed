package org.example;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws SQLException {

        Connection conn = Conexion.getConnection();
        Conexion.crearTablas();
        ArtistasDAO artistasDAO = new ArtistasDAO();
        ReviewsDAO reviewDAO = new ReviewsDAO();
        Scanner es = new Scanner(System.in);

        int opcion;

        do {
            System.out.println("\nM   E   N   U");
            System.out.println("[1️⃣] Insertar artista");
            System.out.println("[2️⃣] Mostrar discos de Rock o Metal");
            System.out.println("[3️⃣] Mostrar artistas Best New Music");
            System.out.println("[4️⃣] Mostrar discos con nota menor a la media");
            System.out.println("[5️⃣] Mostrar resumen por artista");
            System.out.println("[6️⃣] Mostrar discos por año y mes");
            System.out.println("[0️⃣] Salir");
            System.out.print("➡️ Escribe aquí: ");
            opcion = es.nextInt();

            switch (opcion) {
                case 1:
                    artistasDAO.insertar(conn, new Artistas(1, "pepe"));
                    System.out.println("Artista insertado correctamente.");
                    break;

                case 2:
                    ArrayList<Reviews> rockMetal = reviewDAO.getRockOMetal(conn);
                    for (Reviews review : rockMetal) {
                        System.out.println(review);
                    }
                    break;

                case 3:
                    ArrayList<Reviews> bestMusic = ObtenerBestMusic.getBestNewMusic(conn);
                    for (Reviews review : bestMusic) {
                        System.out.println(review);
                    }
                    break;

                case 4:
                    ArrayList<Reviews> belowAverage = DiscosMenorMedia.getBelowAverage(conn);
                    for (Reviews review : belowAverage) {
                        System.out.println(review);
                    }
                    break;

                case 5:
                    DiscosPorArtista.getDiscosPorArtista(conn);
                    break;

                case 6:
                    //Pendiente..
                    break;

                case 0:
                    System.out.println("👋 NOS FUIMO!");
                    break;
            }

        } while (opcion != 0);
    }
}