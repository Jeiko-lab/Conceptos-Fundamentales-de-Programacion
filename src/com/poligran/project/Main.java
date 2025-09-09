package com.poligran.project;

import java.io.*;
import java.nio.file.Paths;
import java.util.*;

public class Main {

    public static void main(String[] args) {
        try {
            // Cargar vendedores y productos
            Map<String, String> vendedores = cargarVendedores("vendedores.txt");
            Map<String, Integer> productos = cargarProductos("productos.txt");

            // Procesar ventas
            Map<String, Integer> ventasPorVendedor = new HashMap<>();
            Map<String, Integer> ventasPorProducto = new HashMap<>();

            File carpetaVentas = new File("ventas");
            if (!carpetaVentas.exists() || !carpetaVentas.isDirectory()) {
                throw new IOException("No se encuentra la carpeta 'ventas' con archivos de vendedores.");
            }

            for (File archivo : Objects.requireNonNull(carpetaVentas.listFiles())) {
                if (archivo.isFile() && archivo.getName().endsWith(".txt")) {
                    procesarArchivoVentas(archivo, ventasPorVendedor, ventasPorProducto, productos);
                }
            }

            // Crear reportes
            String reporteVendedores = "reporte_vendedores.csv";
            String reporteProductos = "reporte_productos.csv";

            generarReporteVendedores(vendedores, ventasPorVendedor, reporteVendedores);
            generarReporteProductos(productos, ventasPorProducto, reporteProductos);

            // ✅ Mostrar confirmación con rutas absolutas
            System.out.println("✅ Reporte generado: " + Paths.get(reporteVendedores).toAbsolutePath());
            System.out.println("✅ Reporte generado: " + Paths.get(reporteProductos).toAbsolutePath());

        } catch (Exception e) {
            System.err.println("❌ Error ejecutando main: " + e.getMessage());
        }
    }

    // ================== MÉTODOS AUXILIARES ==================

    private static Map<String, String> cargarVendedores(String fileName) throws IOException {
        Map<String, String> vendedores = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(";");
                String clave = datos[0] + ";" + datos[1];
                String nombre = datos[2] + " " + datos[3];
                vendedores.put(clave, nombre);
            }
        }
        return vendedores;
    }

    private static Map<String, Integer> cargarProductos(String fileName) throws IOException {
        Map<String, Integer> productos = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(";");
                productos.put(datos[0], Integer.parseInt(datos[2])); // IDProducto -> Precio
            }
        }
        return productos;
    }

    private static void procesarArchivoVentas(File archivo, Map<String, Integer> ventasPorVendedor,
                                              Map<String, Integer> ventasPorProducto,
                                              Map<String, Integer> productos) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(";");
                String claveVendedor = datos[0] + ";" + datos[1];
                String idProducto = datos[2];
                int cantidad = Integer.parseInt(datos[3]);
                int precio = productos.getOrDefault(idProducto, 0);

                // Sumar ventas por vendedor
                int total = cantidad * precio;
                ventasPorVendedor.put(claveVendedor, ventasPorVendedor.getOrDefault(claveVendedor, 0) + total);

                // Sumar ventas por producto
                ventasPorProducto.put(idProducto, ventasPorProducto.getOrDefault(idProducto, 0) + cantidad);
            }
        }
    }

    private static void generarReporteVendedores(Map<String, String> vendedores,
                                                 Map<String, Integer> ventasPorVendedor,
                                                 String fileName) throws IOException {
        List<Map.Entry<String, Integer>> lista = new ArrayList<>(ventasPorVendedor.entrySet());
        lista.sort((a, b) -> b.getValue().compareTo(a.getValue())); // Orden descendente

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {
            for (Map.Entry<String, Integer> entry : lista) {
                String nombre = vendedores.getOrDefault(entry.getKey(), "DESCONOCIDO");
                bw.write(nombre + ";" + entry.getValue());
                bw.newLine();
            }
        }
    }

    private static void generarReporteProductos(Map<String, Integer> productos,
                                                Map<String, Integer> ventasPorProducto,
                                                String fileName) throws IOException {
        List<Map.Entry<String, Integer>> lista = new ArrayList<>(ventasPorProducto.entrySet());
        lista.sort((a, b) -> b.getValue().compareTo(a.getValue())); // Orden descendente

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {
            for (Map.Entry<String, Integer> entry : lista) {
                String idProducto = entry.getKey();
                int cantidad = entry.getValue();
                int precio = productos.getOrDefault(idProducto, 0);
                bw.write(idProducto + ";" + cantidad + ";" + precio);
                bw.newLine();
            }
        }
    }
}
