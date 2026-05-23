package main;

import java.io.*;
import java.util.ArrayList;

public class GestorPadelTexto {

    public static void guardarTexto(String ruta, ArrayList<PartidoPadel> lista) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ruta))) {
            for (PartidoPadel p : lista) {
                pw.println(p.getPareja1() + ";" + p.getPareja2() + ";" + p.getMarcadorFinal());
            }
            System.out.println("Archivo de texto guardado correctamente.");
        } catch (IOException e) {
            System.out.println("Error al guardar .txt: " + e.getMessage());
        }
    }

    public static ArrayList<PartidoPadel> cargarTexto(String ruta) {
        ArrayList<PartidoPadel> lista = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(";");
                if (partes.length == 3) {
                    lista.add(new PartidoPadel(partes[0], partes[1], partes[2]));
                }
            }
        } catch (IOException e) {
            System.out.println("Error al leer .txt: " + e.getMessage());
        }
        return lista;
    }
}
