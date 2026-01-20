import java.util.Scanner;
public class Par_Impar {
    public static void main (String[] args){
Scanner sc=new Scanner(System.in);
int numero;
System.out.println("Ingrese un numero");
numero=sc.nextInt();
numero=numero%2;
if (numero==0){
    System.out.println("El numero es par");
}else{
    System.out.println("El numero es impar");
}

    }
}