import java.util.*;
import java.lang.*;
import java.io.*;

// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args) {
       double nota1b = 6;
       double nota2b = 6;

        double nota1b2 = 7;
       double nota2b2 = 7;

        double nota1b3 = 8;
       double nota2b3 = 8;
        
        double nota1b4 = 9;
       double nota2b4 = 9;


        
   double media = (nota1b + nota2b)/2;
  double media2 = (nota1b2 + nota2b2)/2;
 double semestre1 = (media + media2)/2;
        
  double media3 = (nota1b3 + nota2b3)/2;
  double media4 = (nota1b4 + nota2b4)/2;
double semestre2 = (media3 + media4)/2;
        
  double total = (media + media2 + media3 + media4)/4;
        
 System.out.println("1 bimestre:" + media);
 System.out.println("2 bimestre:" + media2);
        System.out.println(" semestre:" + semestre1);
 System.out.println("3 bimestre:" + media3);
 System.out.println("4 bimestre:" + media4);
System.out.println("semestre:" + semestre2);
        
 System.out.println("total ano " + total);

           
    }
}