package tp4.ejercicio7.conAbastraccion;

import java.util.ArrayList;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        // 1. Definimos estados patológicos
        ArrayList<String> sintomasCochinilla = new ArrayList<>(Arrays.asList("deshidratacion", "hojas amarillas"));
        ArrayList<String> sintomasGirasol = new ArrayList<>(Arrays.asList("hojas mordidas"));

        // 2. Creamos Enfermedades
        Enfermedad cochinilla = new Enfermedad("Cochinilla", sintomasCochinilla);
        Enfermedad pesteGirasol = new Enfermedad("Peste de Girasol", sintomasGirasol);

        // 3. Creamos Cultivos
        Cultivo maiz = new Cultivo("Maiz", new ArrayList<>());
        Cultivo girasol = new Cultivo("Girasol", new ArrayList<>(Arrays.asList(pesteGirasol)));

        // 4. Creamos Productos Químicos
        // Producto A: Trata Cochinilla y es apto para todo (lista de desaconsejados vacía)
        ProductoQuimico proA = new ProductoQuimico("Quimico A", 
                new ArrayList<>(), 
                new ArrayList<>(Arrays.asList("deshidratacion", "hojas amarillas", "caida de frutos")));

        // Producto B: Trata Cochinilla pero NO se puede usar en Girasol
        ProductoQuimico proB = new ProductoQuimico("Quimico B", 
                new ArrayList<>(Arrays.asList(girasol)), 
                new ArrayList<>(Arrays.asList("deshidratacion", "hojas amarillas")));

        // 5. Inicializamos el Sistema
        ArrayList<ProductoQuimico> productos = new ArrayList<>(Arrays.asList(proA, proB));
        Sistema sistemaAgricola = new Sistema(productos, new ArrayList<>(), new ArrayList<>());

        // --- PRUEBAS ---

        System.out.println("--- Prueba 1: Agroquímicos para Cochinilla (sin importar el cultivo) ---");
        Condicion cond1 = new CondicionEnfermedad(cochinilla);
        ArrayList<ProductoQuimico> res1 = sistemaAgricola.buscarAgroQuimicoPorCondicion(cond1);
        for (ProductoQuimico p : res1) {
            System.out.println("Puede usar: " + p.getNombre());
        }
        // Debería mostrar Quimico A y Quimico B

        System.out.println("\n--- Prueba 2: Agroquímicos para Cochinilla que sirvan para GIRASOL ---");
        Condicion cond2 = new CondicionEnfermedadYCultivo(cochinilla, girasol);
        ArrayList<ProductoQuimico> res2 = sistemaAgricola.buscarAgroQuimicoPorCondicion(cond2);
        for (ProductoQuimico p : res2) {
            System.out.println("Puede usar: " + p.getNombre());
        }
        // Debería mostrar solo Quimico A (porque el B está desaconsejado para Girasol)

        System.out.println("\n--- Prueba 3: Verificar si Quimico B es útil para el cultivo Maíz ---");
        // Maíz no tiene enfermedades frecuentes en este ejemplo, pero probamos la lógica
        System.out.println("¿Es útil B en Maíz?: " + maiz.esUtil(proB));
    }
}