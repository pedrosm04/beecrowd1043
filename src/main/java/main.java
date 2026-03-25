



import java.util.Scanner;
public class main {

    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         double a = sc.nextDouble();
         double b = sc.nextDouble();
         double c = sc.nextDouble();
         double perimetro = a + b + c;
         if(a < b + c && b < a + c && c < a + b){
             System.out.println("perímetro: " + perimetro);       
         }else{
             double area = ((a + b) * c)/2;
             System.out.println("Area = " + area);
         }
         
         
    }
}
