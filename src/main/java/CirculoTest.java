public class CirculoTest {
    public static void main(String[] args) {
        
        // a y b. Utilizando el constructor por defecto
        Circulo c1 = new Circulo();
        System.out.println("--- Círculo 1 (Por defecto) ---");
        System.out.println("Radio: " + c1.getRadio());
        System.out.println("Área: " + c1.getArea());
        
        System.out.println(); // Salto de línea visual

        // a y b. Utilizando el constructor sobrecargado (radio = 6.55)
        Circulo c2 = new Circulo(6.55);
        System.out.println("--- Círculo 2 (Sobrecargado) ---");
        System.out.println("Radio: " + c2.getRadio());
        System.out.println("Área: " + c2.getArea());
    }
}