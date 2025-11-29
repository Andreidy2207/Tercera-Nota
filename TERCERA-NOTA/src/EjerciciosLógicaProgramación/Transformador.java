package EjerciciosLógicaProgramación;

import java.util.*;

public class Transformador {

    public static class Persona {
        private String id;
        private String nombre;
        private int edad;

        public Persona(String id, String nombre, int edad) {
            this.id = id;
            this.nombre = nombre;
            this.edad = edad;
        }

        public String getId() { return id; }
        public String getNombre() { return nombre; }
        public int getEdad() { return edad; }

        @Override
        public String toString() {
            return "{ id: \"" + id + "\", nombre: \"" + nombre + "\", edad: " + edad + " }";
        }
    }

    public static class Data {
        private List<String> nombres;
        private List<Integer> edades;

        public Data(List<String> nombres, List<Integer> edades) {
            this.nombres = nombres;
            this.edades = edades;
        }

        public List<String> getNombres() { return nombres; }
        public List<Integer> getEdades() { return edades; }
    }

    public static List<Persona> transformar(Data data) {
        List<Persona> result = new ArrayList<>();
        if (data == null || data.getNombres() == null || data.getEdades() == null) {
            return result;  
        }

        List<String> nombres = data.getNombres();
        List<Integer> edades = data.getEdades();

        if (nombres.size() != edades.size()) {
            System.out.println("Error: Las listas de nombres y edades deben tener el mismo tamaño.");
            return result;  
        }

        for (int i = 0; i < nombres.size(); i++) {
            String id = String.valueOf(i + 1);  
            String nombre = nombres.get(i);
            int edad = edades.get(i);
            result.add(new Persona(id, nombre, edad));
        }

        return result;
    }


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingresa los nombres separados por comas (e.g., Bruno,Andrea): ");
        String nombresInput = scanner.nextLine();
        
        System.out.print("Ingresa las edades separadas por comas (e.g., 20,19): ");
        String edadesInput = scanner.nextLine();
        
        List<String> nombres = new ArrayList<>();
        if (!nombresInput.trim().isEmpty()) {
            String[] nombreArray = nombresInput.split(",");
            for (String nombre : nombreArray) {
                nombres.add(nombre.trim());
            }
        }
        
        List<Integer> edades = new ArrayList<>();
        if (!edadesInput.trim().isEmpty()) {
            String[] edadArray = edadesInput.split(",");
            for (String edadStr : edadArray) {
                try {
                    edades.add(Integer.parseInt(edadStr.trim()));
                } catch (NumberFormatException e) {
                    System.out.println("Error: '" + edadStr.trim() + "' no es un número válido. Ignorando.");
                }
            }
        }

        Data data = new Data(nombres, edades);
        List<Persona> result = transformar(data);
        
        if (result.isEmpty()) {
            System.out.println("Output: [] (lista vacía o error en los datos)");
        } else {
            System.out.println("Output:");
            for (Persona p : result) {
                System.out.println(p);
            }
        }
        
        scanner.close();
    }
}