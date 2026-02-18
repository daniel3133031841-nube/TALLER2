/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package taller2;

import java.util.Scanner;
import javax.swing.JOptionPane;

/**
 *
 * @author UIS
 */
public class TALLER2 {

    public static void main(String[] args) {
        ejercicio4();
    }

    public static void ejercicio01() {

        int n1 = Integer.parseInt(JOptionPane.showInputDialog("ingrese un numero entero RANGO 100-200"));

        if (n1 > 200 && n1 < 100) {

            JOptionPane.showMessageDialog(null, "el numero ingresado no esta dentro del rango permitido");

        } else {

            if (n1 % 3 == 0) {

                JOptionPane.showInternalMessageDialog(null, "el numero ingresado " + n1 + " es multiplo de 3");
            } else {

                JOptionPane.showMessageDialog(null, "el numero ingresado " + n1 + "  NO es multiplo de 3");
            }

        }

    }

    public static void ejercicio02() {

        int m1 = Integer.parseInt(JOptionPane.showInputDialog("ingrese su mes de nacimiento"));

        switch (m1) {
            case 1:
                int d1=Integer.parseInt(JOptionPane.showInputDialog("ingrese el dia de nacimiento"));
                
                if (d1<20){
                    
                    JOptionPane.showMessageDialog(null, "su signo zodiacal es: CAPRICORNIO");
                }
                else {
                    JOptionPane.showMessageDialog(null, "su signo zodiacal es: Acuario");}

                break;
            case 2:
                int d2=Integer.parseInt(JOptionPane.showInputDialog("ingrese el dia de nacimiento"));
                if (d2<19){
                    
                    JOptionPane.showMessageDialog(null, "su signo zodiacal es: ACUARIO");
                }
                else {
                    JOptionPane.showMessageDialog(null, "su signo zodiacal es: PISCIS");}
                
                break;
            case 3:
                int d3=Integer.parseInt(JOptionPane.showInputDialog("ingrese el dia de nacimiento"));
                if (d3<21){
                    
                    JOptionPane.showMessageDialog(null, "su signo zodiacal es: PISCIS");
                }
                else {
                    JOptionPane.showMessageDialog(null, "su signo zodiacal es: ARIES");}
                

                break;
            case 4:
                int d4=Integer.parseInt(JOptionPane.showInputDialog("ingrese el dia de nacimiento"));
                if (d4<20){
                    
                    JOptionPane.showMessageDialog(null, "su signo zodiacal es: ARIES");
                }
                else {
                    JOptionPane.showMessageDialog(null, "su signo zodiacal es: TAURO");}

                break;
            case 5:
                int d5=Integer.parseInt(JOptionPane.showInputDialog("ingrese el dia de nacimiento"));
                if (d5<21){
                    
                    JOptionPane.showMessageDialog(null, "su signo zodiacal es: TAURO");
                }
                else {
                    JOptionPane.showMessageDialog(null, "su signo zodiacal es: GEMINIS");}

                break;
            case 6:
                int d6=Integer.parseInt(JOptionPane.showInputDialog("ingrese el dia de nacimiento"));
                if (d6<21){
                    
                    JOptionPane.showMessageDialog(null, "su signo zodiacal es: GEMINIS");
                }
                else {
                    JOptionPane.showMessageDialog(null, "su signo zodiacal es: CANCER");}

                break;
            case 7:
                int d7=Integer.parseInt(JOptionPane.showInputDialog("ingrese el dia de nacimiento"));
                if (d7<23){
                    
                    JOptionPane.showMessageDialog(null, "su signo zodiacal es: CANCER");
                }
                else {
                    JOptionPane.showMessageDialog(null, "su signo zodiacal es: LEO");}

                break;
            case 8:
                int d8=Integer.parseInt(JOptionPane.showInputDialog("ingrese el dia de nacimiento"));
                if (d8<23){
                    
                    JOptionPane.showMessageDialog(null, "su signo zodiacal es: LEO");
                }
                else {
                    JOptionPane.showMessageDialog(null, "su signo zodiacal es: VIRGO");}

                break;
            case 9:
                int d9=Integer.parseInt(JOptionPane.showInputDialog("ingrese el dia de nacimiento"));
                if (d9<23){
                    
                    JOptionPane.showMessageDialog(null, "su signo zodiacal es: VIRGO");
                }
                else {
                    JOptionPane.showMessageDialog(null, "su signo zodiacal es: LIBRA");}

                break;
            case 10:
                int d10=Integer.parseInt(JOptionPane.showInputDialog("ingrese el dia de nacimiento"));
                if (d10<23){
                    
                    JOptionPane.showMessageDialog(null, "su signo zodiacal es: LIBRA");
                }
                else {
                    JOptionPane.showMessageDialog(null, "su signo zodiacal es: ESCORPIO");}

                break;
            case 11:
                int d11=Integer.parseInt(JOptionPane.showInputDialog("ingrese el dia de nacimiento"));
                if (d11<22){
                    
                    JOptionPane.showMessageDialog(null, "su signo zodiacal es: ESCORPIO");
                }
                else {
                    JOptionPane.showMessageDialog(null, "su signo zodiacal es: SAGITARIO");}

                break;
                case 12:
                int d12=Integer.parseInt(JOptionPane.showInputDialog("ingrese el dia de nacimiento"));
                if (d12<22){
                    
                    JOptionPane.showMessageDialog(null, "su signo zodiacal es: SAGITARIO");
                }
                else {
                    JOptionPane.showMessageDialog(null, "su signo zodiacal es: CAPRICORNIO");}

                break;
            default:
                throw new AssertionError();
        }

    }
    
    public static void ejercicio3() {
        
        String n1=JOptionPane.showInputDialog("INGRESE EL NOMBRE DEL PRODUCTO");
        double n2=Double.parseDouble(JOptionPane.showInputDialog("INGRESE EL PRECIO DEL PRODUCTO"));
        double n3=Double.parseDouble(JOptionPane.showInputDialog("INGRESE EL DESCUENTO QUE LE DESEA APLICAR"));
        
        double n4=n2-n3;
        
        JOptionPane.showMessageDialog(null, "el valor total a pagar es de: "+n4);
        
        
    }
    public static void ejercicio4() {
        
                Scanner sc = new Scanner(System.in);

        int dia, mes, anio;

        System.out.print("Ingrese el día: ");
        dia = sc.nextInt();

        System.out.print("Ingrese el mes: ");
        mes = sc.nextInt();

        System.out.print("Ingrese el año: ");
        anio = sc.nextInt();

        // Verificar si el año es bisiesto
        boolean bisiesto = false;

        if ((anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0)) {
            bisiesto = true;
        }

        int diasMes = 31;

        if (mes == 4 || mes == 6 || mes == 9 || mes == 11) {
            diasMes = 30;
        } else if (mes == 2) {
            if (bisiesto) {
                diasMes = 29;
            } else {
                diasMes = 28;
            }
        }

        dia++;

        if (dia > diasMes) {
            dia = 1;
            mes++;

            if (mes > 12) {
                mes = 1;
                anio++;
            }
        }

        System.out.println("El día siguiente es: " + dia + "/" + mes + "/" + anio);

        sc.close();
    }
}
        
    
    



