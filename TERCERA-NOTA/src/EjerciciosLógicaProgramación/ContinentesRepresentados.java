package EjerciciosLógicaProgramación;

import java.util.*;

public class ContinentesRepresentados {

    // Clase Desarrollador 
    public static class Desarrollador {
        private String firstName;
        private String lastName;
        private String country;
        private String continent;
        private int age;
        private String language;
        private String greeting; 

        public Desarrollador(String firstName, String lastName, String country, String continent, int age, String language) {
            this.firstName = firstName;
            this.lastName = lastName;
            this.country = country;
            this.continent = continent;
            this.age = age;
            this.language = language;
        }

        public String getFirstName() { return firstName; }
        public String getLastName() { return lastName; }
        public String getCountry() { return country; }
        public String getContinent() { return continent; }
        public int getAge() { return age; }
        public String getLanguage() { return language; }
        public String getGreeting() { return greeting; }

        public void setGreeting(String greeting) { this.greeting = greeting; }

        @Override
        public String toString() {
            String base = "{ firstName: \"" + firstName + "\", lastName: \"" + lastName + "\", country: \"" + country + "\", continent: \"" + continent + "\", age: " + age + ", language: \"" + language + "\"";
            if (greeting != null) {
                base += ", greeting: \"" + greeting + "\"";
            }
            return base + " }";
        }
    }

    // Función principal 
    public static boolean continentesRepresentados(List<Desarrollador> lista) {
        if (lista == null || lista.isEmpty()) {
            return false;
        }

        Set<String> continentes = new HashSet<>();
        for (Desarrollador dev : lista) {
            continentes.add(dev.getContinent());
        }

        return continentes.size() == 5; 
    }

    // Bonus 1 
    public static int contarJsEuropeos(List<Desarrollador> lista) {
        if (lista == null) {
            return 0;
        }

        int count = 0;
        for (Desarrollador dev : lista) {
            if ("Europe".equals(dev.getContinent()) && "JavaScript".equals(dev.getLanguage())) {
                count++;
            }
        }
        return count;
    }

    // Bonus 2 
    public static List<Desarrollador> agregarGreeting(List<Desarrollador> lista) {
        List<Desarrollador> result = new ArrayList<>();
        if (lista == null) {
            return result;
        }

        for (Desarrollador dev : lista) {
            Desarrollador newDev = new Desarrollador(dev.getFirstName(), dev.getLastName(), dev.getCountry(), dev.getContinent(), dev.getAge(), dev.getLanguage());
            String greeting = "Hi " + dev.getFirstName() + ", what do you like the most about " + dev.getLanguage() + "?";
            newDev.setGreeting(greeting);
            result.add(newDev);
        }
        return result;
    }

    // Bonus 3 
    public static Set<String> lenguajesRepresentados(List<Desarrollador> lista) {
        Set<String> lenguajes = new HashSet<>();
        if (lista == null) {
            return lenguajes;
        }

        for (Desarrollador dev : lista) {
            lenguajes.add(dev.getLanguage());
        }
        return lenguajes;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Desarrollador> lista = new ArrayList<>();

        System.out.print("¿Cuántos desarrolladores quieres ingresar? ");
        int numDev;
        try {
            numDev = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Número inválido. Saliendo.");
            scanner.close();
            return;
        }

        if (numDev <= 0) {
            System.out.println("No hay desarrolladores. Saliendo.");
            scanner.close();
            return;
        }

        Set<String> continentesValidos = new HashSet<>(Arrays.asList("Africa", "Americas", "Asia", "Europe", "Oceania"));

        for (int i = 1; i <= numDev; i++) {
            System.out.println("\nDesarrollador " + i + ":");
            
            System.out.print("First Name: ");
            String firstName = scanner.nextLine();
            
            System.out.print("Last Name: ");
            String lastName = scanner.nextLine();
            
            System.out.print("Country: ");
            String country = scanner.nextLine();
            
            String continent;
            do {
                System.out.print("Continent (Africa, Americas, Asia, Europe, Oceania): ");
                continent = scanner.nextLine();
                if (!continentesValidos.contains(continent)) {
                    System.out.println("Continente inválido. Intenta de nuevo.");
                }
            } while (!continentesValidos.contains(continent));
            
            int age;
            while (true) {
                System.out.print("Age: ");
                try {
                    age = Integer.parseInt(scanner.nextLine());
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Edad inválida. Debe ser un número entero.");
                }
            }
            
            System.out.print("Language: ");
            String language = scanner.nextLine();
            
            lista.add(new Desarrollador(firstName, lastName, country, continent, age, language));
        }

        // Ejecutar funciones y mostrar resultados
        boolean representados = continentesRepresentados(lista);
        System.out.println("\nContinentes representados: " + representados);

        int jsEuropeos = contarJsEuropeos(lista);
        System.out.println("JavaScript developers de Europa: " + jsEuropeos);

        List<Desarrollador> conGreeting = agregarGreeting(lista);
        System.out.println("Lista con greeting:");
        for (Desarrollador dev : conGreeting) {
            System.out.println(dev);
        }

        Set<String> lenguajes = lenguajesRepresentados(lista);
        System.out.println("Lenguajes representados: " + lenguajes);

        scanner.close();
    }
}
