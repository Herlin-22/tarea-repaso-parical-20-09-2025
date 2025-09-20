
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Herlin
 */
public class ejercicio1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int [][]A= new int [3][4];
        int [][]B= new int [3][4];
        int [][]C= new int [3][4];
        Scanner lector=new Scanner(System.in);
        int i,j;
        System.out.println("Ingrese valores a la matriz A");
        //ciclo para las filas//
        for (i=0;i<3;i++) {
            //ciclo para las columnas//
            for (j=0;j<4;j++) {
                A [i][j]=lector.nextInt();
            }
        }
        System.out.println("Ingrese valores a la matriz B");
        //ciclo para las filas//
        for (i=0;i<3;i++) {
            //ciclo para las columnas//
            for (j=0;j<4;j++) {
                B [i][j]=lector.nextInt();
            }
        }
       for (i=0;i<3;i++) {
            //ciclo para las columnas//
            for (j=0;j<4;j++) {
                C[i][j]=A[i][j]+B [i][j];
                System.out.print("!"+C[i][j]+"!");
    }
            System.out.println("");
       }
    }  
}
