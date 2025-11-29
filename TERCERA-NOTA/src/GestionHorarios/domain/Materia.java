package GestionHorarios.domain;

import java.util.ArrayList;  
import java.util.List;      

public class Materia {  
    
    private String nombre;  
    private String codigo;  
    private int creditos;   
    private List<String> horariosDisponibles;  

    public Materia (String nombre, String codigo, int creditos){  
        this.nombre = nombre;  
        this.codigo = codigo;  
        this.creditos = creditos;  
        this.horariosDisponibles = new ArrayList<>();  
    }

    public String getNombre() {  
        return nombre;  
    }

    public String getCodigo() {  
        return codigo;  
    }

    public int getCreditos() {  
        return creditos; 
    }

    public List<String> getHorariosDisponibles() {  
        return horariosDisponibles;  
    }

    public void agregarHorario(String horario) {  
        horariosDisponibles.add(horario);  
    }

    public void mostrarHorarios() { 
        System.out.println("Horarios disponibles para la materia " + nombre + " (" + codigo + "):");  
        
        if (horariosDisponibles.isEmpty()) {  
            System.out.println("No hay horarios disponibles.");  

        } else {  

            for (String horario : horariosDisponibles) {  
                System.out.println(" ---> " + horario);  
            }
        }
    }
}