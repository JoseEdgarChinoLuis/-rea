import java.util.Scanner;
    public class Area{
        public static void main(Sting [] args){
            Scanner scanner = new scanner(System.in);
            final double PI = 3.1416;
            
            double radio, area;

            System.out.println("Ingresa el radio del circulo: ");
            radio = scanner.nextDouble();
            area = PI * (radio * radio); 
            System.out.println("El area de ciculo es: " + area);
        }
    }