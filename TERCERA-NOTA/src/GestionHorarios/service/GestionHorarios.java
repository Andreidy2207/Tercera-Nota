package GestionHorarios.service;

import java.util.ArrayList;  
import java.util.List;       

import GestionHorarios.domain.Estudiante;    
import GestionHorarios.domain.Materia;      

public class GestionHorarios { 
    private List<Materia> materiasRegistradas;     
    private List<Estudiante> estudiantesRegistrados; 

    public GestionHorarios() {  
        this.materiasRegistradas = new ArrayList<>();   
        this.estudiantesRegistrados = new ArrayList<>(); 
    }

    public List<Materia> getMateriasRegistradas() {  
        return materiasRegistradas;  
    }

    public List<Estudiante> getEstudiantesRegistrados() {  
        return estudiantesRegistrados;  
    }

    public void registrarMateria(Materia materia) {  
        if (!materiasRegistradas.contains(materia)) {  
            materiasRegistradas.add(materia); 
            System.out.println("Materia '" + materia.getNombre() + "' registrada exitosamente.");  
        } else {  
            System.out.println("Error: La materia '" + materia.getNombre() + "' ya está registrada.");  
        }
    }

    public void registrarEstudiante(Estudiante estudiante) {  
        if (!estudiantesRegistrados.contains(estudiante)) {  
            estudiantesRegistrados.add(estudiante);  
            System.out.println("Estudiante '" + estudiante.getNombre() + "' registrado exitosamente."); 
            } else { 
            System.out.println("Error: El estudiante '" + estudiante.getNombre() + "' ya está registrado.");  
        }
    }

    public void inscribirEstudianteEnMateria(Estudiante estudiante, Materia materia, String horario) {  
        
        if (!estudiantesRegistrados.contains(estudiante)) {  
            System.out.println("Error: El estudiante '" + estudiante.getNombre() + "' no está registrado.");  
            return;  
        }
        if (!materiasRegistradas.contains(materia)) {  
            System.out.println("Error: La materia '" + materia.getNombre() + "' no está registrada.");  
            return;  
        }

        if (hayCruceDeHorarios(estudiante, horario)) {  
            System.out.println("Error: El horario '" + horario + "' se cruza con un horario ya inscrito para el estudiante '" + estudiante.getNombre() + "'."); 
            return;  
        }

        estudiante.inscribirMateria(materia, horario);  
    }

    private boolean hayCruceDeHorarios(Estudiante estudiante, String nuevoHorario) {  
        List<String> horariosInscritos = estudiante.getHorariosInscritos();  
        for (String horarioExistente : horariosInscritos) {  
            if (horariosSeCruzan(horarioExistente, nuevoHorario)) {                 
                 return true;  
            }
        }
        return false;  
    }

    private boolean horariosSeCruzan(String h1, String h2) {  
        try {  
            String[] partes1 = h1.split(" ");  // Divide h1 en día y horas (ej: ["Lunes", "10:00-12:00"])
            String dia1 = partes1[0];  // Extrae el día
            String[] horas1 = partes1[1].split("-");  // Divide horas en inicio y fin (ej: ["10:00", "12:00"])
            int inicio1 = convertirAHoras(horas1[0]);  // Convierte inicio a minutos
            int fin1 = convertirAHoras(horas1[1]);     // Convierte fin a minutos

            String[] partes2 = h2.split(" ");
            String dia2 = partes2[0];
            String[] horas2 = partes2[1].split("-");
            int inicio2 = convertirAHoras(horas2[0]);
            int fin2 = convertirAHoras(horas2[1]);

            // Verificar si son el mismo día y las horas se superponen
            if (dia1.equals(dia2) && !(fin1 <= inicio2 || fin2 <= inicio1)) {  // Condición: mismo día y superposición de horas
                return true;  // Hay cruce
            }
        } catch (Exception e) {  
            return false;  
        }
        return false;  
    }

    // Método auxiliar para convertir "HH:MM" a minutos totales del día
    private int convertirAHoras(String tiempo) {  // Método privado para conversión de tiempo
        String[] partes = tiempo.split(":");  // Divide "HH:MM" en horas y minutos
        int horas = Integer.parseInt(partes[0]);    // Convierte horas a int
        int minutos = Integer.parseInt(partes[1]);  // Convierte minutos a int
        return horas * 60 + minutos;  // Calcula minutos totales (ej: 10:00 = 600)
    }

    public void mostrarMateriasRegistradas() {  
           System.out.println("Materias registradas:"); 
        if (materiasRegistradas.isEmpty()) {  
            System.out.println("No hay materias registradas.");  
        } else { 
            for (Materia materia : materiasRegistradas) {  
                System.out.println("- " + materia.getNombre() + " (" + materia.getCodigo() + ")");  
            }
        }
    }

    public void mostrarEstudiantesRegistrados() { 
        System.out.println("Estudiantes registrados:");  
        if (estudiantesRegistrados.isEmpty()) {  
            System.out.println("No hay estudiantes registrados.");  
        } else {  
            for (Estudiante estudiante : estudiantesRegistrados) {  
                System.out.println("- " + estudiante.getNombre() + " (ID: " + estudiante.getID() + ")");  
            }
        }
    }
}
