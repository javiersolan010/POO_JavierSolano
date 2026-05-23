package main;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<PartidoPadel> partidos = new ArrayList<>();

        System.out.println("=== Registro de Partido de Padel ===");
        System.out.print("Nombre pareja 1: ");
        String p1 = sc.nextLine();

        System.out.print("Nombre pareja 2: ");
        String p2 = sc.nextLine();

        System.out.print("Marcador final (ej: 6-4 3-6 7-5): ");
        String marcador = sc.nextLine();

        partidos.add(new PartidoPadel(p1, p2, marcador));

        GestorPadelBinario.guardarBinario("partidos.dat", partidos);
        GestorPadelTexto.guardarTexto("partidos.txt", partidos);

        System.out.println("\n=== CARGA DESDE BINARIO ===");
        ArrayList<PartidoPadel> bin = GestorPadelBinario.cargarBinario("partidos.dat");
        bin.forEach(System.out::println);

        System.out.println("\n=== CARGA DESDE TEXTO ===");
        ArrayList<PartidoPadel> txt = GestorPadelTexto.cargarTexto("partidos.txt");
        txt.forEach(System.out::println);
    }
}
