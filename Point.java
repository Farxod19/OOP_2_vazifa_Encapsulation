import java.util.Scanner;

public class Point {
    private double x;
    private double y;
    private double z;

    public Point(double x, double y, double z){
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public void InfoPoint(){
        System.out.println("Nuqta kotdinatalari: ( "+ x + ", " + y + ", " + z + " ) ");    
    }
}

class Main{
    public static void main(String[] args){
        Scanner few = new Scanner(System.in);
        System.out.print("X koordinatasini kiriting: ");
        double x = few.nextDouble();

        System.out.print("Y koordinatasini kiriting: ");
        double y = few.nextDouble();

        System.out.print("Z koordinatasini kiriting: ");
        double z = few.nextDouble();

        Point vector = new Point(x, y, z);
        vector.InfoPoint();
    }
}
