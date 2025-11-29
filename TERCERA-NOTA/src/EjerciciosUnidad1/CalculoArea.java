package  EjerciciosUnidad1;

public class CalculoArea {
    public static void main(String[] args) {
        final double PI = Math.PI;  // Constante para π
        double radio = 5;
        double area = PI * radio * radio;
        
        System.out.println("El área del círculo con radio " + radio + " es: " + area);
    }
}
