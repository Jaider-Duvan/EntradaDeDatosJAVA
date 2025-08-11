package claseLunes;

import java.util.Scanner;

public class EntradayPromedio {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese la nota 1: ");
        String nota1 = scanner.nextLine();
        System.out.println("Ingrese la nota 2: ");
        String nota2 = scanner.nextLine();
        System.out.println("Ingrese la nota 3: ");
        String nota3 = scanner.nextLine();
        // convertir datos a double
        double n1 = Double.parseDouble(nota1);
        double n2 = Double.parseDouble(nota2);
        double n3 = Double.parseDouble(nota3);

        // Calcular el promedio
        double promedio = (n1 + n2 + n3) / 3;
        System.out.println("El promedio es:" + promedio);

        //Actividad 2
        System.out.println("Ingrese Su nombre: ");
        String Nombre = scanner.nextLine();
        System.out.println("Ingrese sue edad: ");
        String Edad = scanner.nextLine();
        System.out.println("Ingrese su nacionalidad: ");
        String Nacionalidad = scanner.nextLine();
        System.out.println("Ingrese su ocupacion: ");
        String Ocupacion = scanner.nextLine();
        System.out.println("Ingrese su salario mensual: ");
        String Salario = scanner.nextLine();

        int EdadConvertida = Integer.parseInt(Edad);
        int fechaNacimiento = 2025 - EdadConvertida;
        System.out.println("Su año de nacimiento es : "+ fechaNacimiento);

        System.out.println("nombre : "+ Nombre);
        System.out.println("Edad : "+ Edad);
        System.out.println("Nacionalidad : "+ Nacionalidad);
        System.out.println("Ocupacion : "+ Ocupacion);
        System.out.println("Salario : "+ Salario);

    }

}
