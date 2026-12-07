import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.print("Стоимость погонного метра шелка = ");
        double x = input.nextDouble();

        System.out.print("Общая площадь парусов = ");
        double s = input.nextDouble();

        System.out.print("Ширина ткани в рулоне = ");
        double l = input.nextDouble();

        double v = l / 100.0;
        double d = s / v;
        double a = d * x;

        System.out.println("Грей заплатил " + a + " за ткань для своей бригантины");
    }

}