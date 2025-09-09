package com.poligran.project;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class GenerateInfoFiles {

    private static final String[] NOMBRES = {"Carlos", "Ana", "Luis", "Sofia", "Pedro", "Maria", "Jorge", "Laura"};
    private static final String[] APELLIDOS = {"Gomez", "Perez", "Rodriguez", "Martinez", "Lopez", "Hernandez"};
    private static final String[] PRODUCTOS = {"Camiseta", "Zapatos", "Pantalón", "Celular", "Computador", "Audífonos"};

    private static final Random random = new Random();

    public static void main(String[] args) {
        try {
            // ✅ Archivos de prueba
            createSalesManInfoFile(5, "vendedores.txt");
            createProductsFile(5, "productos.txt");
            createSalesFiles(5, "ventas", "vendedores.txt", "productos.txt");

            System.out.println("✅ Archivos de prueba generados correctamente.");
        } catch (Exception e) {
            System.err.println("❌ Error al generar archivos: " + e.getMessage());
        }
    }

    // Crear archivo con vendedores
    public static void createSalesManInfoFile(int salesmanCount, String fileName) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (int i = 0; i < salesmanCount; i++) {
                String tipoDoc = "CC";
                long numeroDoc = 1000 + i;
                String nombre = NOMBRES[random.nextInt(NOMBRES.length)];
                String apellido = APELLIDOS[random.nextInt(APELLIDOS.length)];
                writer.write(tipoDoc + ";" + numeroDoc + ";" + nombre + ";" + apellido);
                writer.newLine();
            }
        }
        System.out.println("Archivo generado: " + fileName);
    }

    // Crear archivo con productos
    public static void createProductsFile(int productsCount, String fileName) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (int i = 0; i < productsCount; i++) {
                String idProducto = "P" + (i + 1);
                String nombreProducto = PRODUCTOS[random.nextInt(PRODUCTOS.length)];
                int precio = 1000 + random.nextInt(9000);
                writer.write(idProducto + ";" + nombreProducto + ";" + precio);
                writer.newLine();
            }
        }
        System.out.println("Archivo generado: " + fileName);
    }

    // Crear archivos de ventas por vendedor
    public static void createSalesFiles(int salesCount, String folderName, String salesmenFile, String productsFile) throws IOException {
        // ✅ Crear carpeta si no existe
        File folder = new File(folderName);
        if (!folder.exists()) {
            if (folder.mkdir()) {
                System.out.println("Carpeta creada: " + folderName);
            } else {
                throw new IOException("No se pudo crear la carpeta: " + folderName);
            }
        }

        for (int i = 0; i < salesCount; i++) {
            String tipoDoc = "CC";
            long numeroDoc = 1000 + i;

            String fileName = folderName + "/" + tipoDoc + "_" + numeroDoc + ".txt";
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
                // Simular 3 productos vendidos por archivo
                for (int j = 0; j < 3; j++) {
                    String idProducto = "P" + (1 + random.nextInt(5)); // id de 1 a 5
                    int cantidad = 1 + random.nextInt(5);
                    writer.write(tipoDoc + ";" + numeroDoc + ";" + idProducto + ";" + cantidad);
                    writer.newLine();
                }
            }
            System.out.println("Archivo generado: " + fileName);
        }
    }
}
