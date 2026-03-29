import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int seconds = sc.nextInt();
        int mins = sc.nextInt();
        double time = seconds/60.0;//What If result decimal will be more than 6 digits,so we used double
        System.out.printf("%.0f",mins*time);
    }
}