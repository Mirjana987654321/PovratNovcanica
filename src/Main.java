
import java.util.Scanner;
import java.util.Arrays;
public class Main {
    public static void main (String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print ("Upiši iznos koji treba vratiti:");
        double iznos= sc.nextDouble();
        double[] novcanica={500,200,100,50,20,10,5,2,1,0.50,0.20,0.10,0.05,0.02,0.01};

        int[] apoeni= new int[15];
      for (int i=0;i<15;i++){
            if (iznos/novcanica[i] !=0)
                apoeni[i]=(int)(iznos/novcanica[i]);
                iznos=iznos%novcanica[i];

        }
        System.out.println(Arrays.toString(apoeni));
      System.out.println("Inos se vraća u apoenima: ");
      for (int i=0;i<15;i++ ) {
          if (apoeni[i] != 0)
              System.out.println("Novčanica " + novcanica[i] + " se broji " + apoeni[i] + " puta.");
      }

      }
}