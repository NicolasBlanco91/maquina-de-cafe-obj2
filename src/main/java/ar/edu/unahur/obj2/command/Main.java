package ar.edu.unahur.obj2.command;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Maquina maquina = new Maquina(1000.0);
        Invoker invoker = new Invoker(maquina);
        Character opcion;

        menu(maquina);
        opcion = sc.nextLine().toUpperCase().charAt(0); 

        while(opcion != 'Q'){
            invoker.ejecutarComando(opcion);
            menu(maquina);
            opcion = sc.nextLine().toUpperCase().charAt(0); 
        }

        System.out.println("El importe a pagar es: " + maquina.cobrar());
        sc.close();

    }

    private static void menu(Maquina maquina){
        System.out.println("\n === MENÚ MÁQUINA DE CAFÉ ===");
        System.out.println("Pedido Actual: " + maquina.display());
        System.out.println("A - Agregar Azúcar");
        System.out.println("X - Agrandar el Café");
        System.out.println("L - Agregar Leche");
        System.out.println("U - Deshacer última acción");
        System.out.println("Q - Terminar");
        System.out.println("Seleccione una opción: ");
    }
}