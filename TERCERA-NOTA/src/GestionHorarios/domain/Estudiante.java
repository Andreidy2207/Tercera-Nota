package GestionHorarios.domain;

import java.util.ArrayList;  
import java.util.List;       

public class Estudiante {  
    private String nombre;  
    private String ID;      
    private List<Materia> materiasInscritas;     
    private List<String> horariosInscritos;      

    public Estudiante(String nombre, String ID){  
        this.nombre= nombre;  
        this.ID = ID;         
        this.materiasInscritas = new ArrayList<>();   
        this.horariosInscritos = new ArrayList<>();   
    }
    
    public String getNombre() {  
        return nombre;  
    }

    public String getID() {  
        return ID;  
    }

    public List<Materia> getMateriasInscritas() {  
        return materiasInscritas;  
    }

    public List<String> getHorariosInscritos() {  
        return horariosInscritos; 
    }

    public void inscribirMateria(Materia materia, String horario){  

        if (materia.getHorariosDisponibles().contains(horario)) {  

            materiasInscritas.add(materia);  
            horariosInscritos.add(horario);  
            System.out.println("Materia '" + materia.getNombre() + "' inscrita en el horario: " + horario);  

        } else {  

            System.out.println("El horario '" + horario + "' no está disponible para la materia '" + materia.getNombre() + "'.");  

        }
    }

    public void mostrarHorarioCompleto() {  

        System.out.println("Horario completo para el estudiante " + nombre + " (ID: " + ID + "):");  
        if (materiasInscritas.isEmpty()) {  
            System.out.println("No hay materias inscritas.");  

        } else {  

            for (int i = 0; i < materiasInscritas.size(); i++) {  

                Materia materia = materiasInscritas.get(i);  
                String horario = horariosInscritos.get(i);   
                System.out.println("- Materia: " + materia.getNombre() + " (" + materia.getCodigo() + ") - Horario: " + horario);  

            }
        }
    }
}
