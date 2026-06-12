import java.util.Scanner;

public class iva{
    public static void main(String args[])throws Exception{
        try(Scanner s=new Scanner(System.in)){
            int i;
            double m[]=new double [3];

            do{
                System.out.println("Digite su subtotal");
                m[0]=s.nextDouble();
            }while(m[0]<1 || m[0]>10000);

            m[1]=m[0]*0.07;
            m[2]=m[0]+m[1];

            for(i=0;i<=2;i++){
                System.out.print("\t"+m[i]);
            }
            System.out.println(" ");
            System.out.println("Su subtotal es: "+m[0]);
            System.out.println("Su iva aplicada es de: "+m[1]);
            System.out.println("Su subtotal mas iva es de: "+m[2]);
        } catch(Exception ex){
            System.out.println("ERROR");
        }
    }
}