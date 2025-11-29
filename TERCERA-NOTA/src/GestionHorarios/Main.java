package GestionHorarios;

import java.util.Scanner;  
import GestionHorarios.domain.Estudiante;  
import GestionHorarios.domain.Materia;     
import GestionHorarios.service.GestionHorarios;  

public class Main {  
    public static void main(String[] args) {  
        Scanner schedule = new Scanner(System.in);  
        GestionHorarios gestion = new GestionHorarios();  

        System.out.print("¿Cuántos estudiantes quieres registrar? "); 
        int numEstudiantes = schedule.nextInt();  
        schedule.nextLine(); 
        for (int i = 0; i < numEstudiantes; i++) {  

            System.out.print("Ingresa el nombre del estudiante " + (i + 1) + ": ");  
            String nombre = schedule.nextLine(); 
            System.out.print("Ingresa el ID del estudiante " + (i + 1) + ": "); 
            String id = schedule.nextLine();  
            Estudiante estudiante = new Estudiante(nombre, id);  
            gestion.registrarEstudiante(estudiante);  
        }

        System.out.print("¿Cuántas materias quieres registrar? ");  
        int numMaterias = schedule.nextInt();  
        schedule.nextLine();  

        for (int i = 0; i < numMaterias; i++) {  
            System.out.print("Ingresa el nombre de la materia " + (i + 1) + ": ");  
            String nombreMateria = schedule.nextLine(); 
            System.out.print("Ingresa el código de la materia " + (i + 1) + ": "); 
            String codigo = schedule.nextLine();  
            System.out.print("Ingresa los créditos de la materia " + (i + 1) + ": ");  
            int creditos = schedule.nextInt();  
            schedule.nextLine(); 
            Materia materia = new Materia(nombreMateria, codigo, creditos); 

            System.out.print("¿Cuántos horarios quieres agregar para " + nombreMateria + "? ");  
            int numHorarios = schedule.nextInt();  
            schedule.nextLine();  
            for (int j = 0; j < numHorarios; j++) {  
                System.out.print("Ingresa el horario " + (j + 1) + " (ej: Lunes 10:00-12:00): ");  
                String horario = schedule.nextLine();  
                materia.agregarHorario(horario);  
            }
            gestion.registrarMateria(materia);  
        }

        gestion.mostrarMateriasRegistradas();  
        gestion.mostrarEstudiantesRegistrados();  

        System.out.print("¿Cuántas inscripciones quieres hacer? ");  
        int numInscripciones = schedule.nextInt();  
        schedule.nextLine();  

        for (int i = 0; i < numInscripciones; i++) {  
            System.out.print("Ingresa el ID del estudiante para inscribir: ");  
            String idEstudiante = schedule.nextLine(); 
            Estudiante estudiante = buscarEstudiantePorID(gestion, idEstudiante); 

            if (estudiante == null) {  
                System.out.println("Estudiante no encontrado. Intenta de nuevo.");  
                i--; 
                continue;  
            }

            System.out.print("Ingresa el código de la materia a inscribir: ");  
            String codigoMateria = schedule.nextLine();  
            Materia materia = buscarMateriaPorCodigo(gestion, codigoMateria); 

            if (materia == null) {  
                System.out.println("Materia no encontrada. Intenta de nuevo.");  
                i--; 
                continue;  
            }

            System.out.print("Ingresa el horario deseado (debe estar disponible): ");  
            String horario = schedule.nextLine(); 
            gestion.inscribirEstudianteEnMateria(estudiante, materia, horario);  
        }

        for (Estudiante est : gestion.getEstudiantesRegistrados()) { 
            est.mostrarHorarioCompleto(); 
        }

        schedule.close();  
    }

    private static Estudiante buscarEstudiantePorID(GestionHorarios gestion, String id) {
        for (Estudiante est : gestion.getEstudiantesRegistrados()) {  
            if (est.getID().equals(id)) { 
                return est;  
            }
        }
        return null;  
    }

    private static Materia buscarMateriaPorCodigo(GestionHorarios gestion, String codigo) {
        for (Materia mat : gestion.getMateriasRegistradas()) {  
            if (mat.getCodigo().equals(codigo)) { 
                return mat;
            }
        }
        return null;
    }
}

