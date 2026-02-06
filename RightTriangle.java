import java.util.Scanner;

public class RightTriangle{
    private double sideA;
    private double sideB;

    public RightTriangle(double sideA, double sideB){
        this.sideA = sideA;
        this.sideB = sideB;
    }

    public double Area(){
        return (sideA * sideB)/ 2;
    }

    public double Perimetr(){
        double sideC = Math.sqrt( sideA*sideA + sideB*sideB );
        return sideA+sideB+sideC;
    }

    public void INFO(){
        System.out.println("Katek A: " + sideA);
        System.out.println("Katek B: " + sideB);
        System.out.println("Yuzasi: " + Area());
        System.out.println("Perimetr: " + Perimetr());
    }
public class Main{
    public static void main(String[] args){
        Scanner few = new Scanner(System.in);

        System.out.print("A katetni kiriting: ");
        double a=few.nextDouble();

        System.out.print("B katetni kiriting: ");
        double b=few.nextDouble();

        RightTriangle triangle = new RightTriangle(a, b);
        triangle.INFO();
    }
}
}