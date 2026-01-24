import java.util.Scanner;
public class Dias {
    public static void main(String []args){

        Scanner scanner = new Scanner(System.in);
    
    System.out.println("Ingresa un numero");

    int numero = scanner.nextInt();

    if(numero == 1){
        System.out.println("Monday");
    }else if(numero == 2){
        System.out.println("Tuesday ");
    