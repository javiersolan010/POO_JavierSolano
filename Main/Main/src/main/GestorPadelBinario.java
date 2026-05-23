package main;

import java.io.*;
import java.util.ArrayList;

public class GestorPadelBinario {

    public static void guardarBinario(String ruta, ArrayList<PartidoPadel> lista) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ruta))) {
            oos.writeObject(lista);
            System.out.println("Archivo binario guardado correctamente.");
        } catch (IOException e) {
            System.out.println("Error al guardar binario: " + e.getMessage());
        }
    }

    public static ArrayList<PartidoPadel> cargarBinario(String ruta) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ruta))) {
            return (ArrayList<PartidoPadel>) ois.readObject();
        } catch (Exception e) {
            System.out.println("Error al cargar binario: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
