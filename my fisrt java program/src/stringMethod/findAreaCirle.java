package stringMethod;

import java.lang.module.FindException;
import java.util.Scanner;

public class findAreaCirle {
    double radiusInMm;


    findAreaCirle(double radiusInMm){
        this.radiusInMm = radiusInMm;
    }

    double getCircumference(){
        return 2* Math.PI * radiusInMm;

    }

    double getArea(){
        return Math.PI * radiusInMm;
    }

    @Override
    public String toString() {
        return "findAreaCirle{radius is"+radiusInMm+", circumference is"+getCircumference()+" , area is"+getArea()+" , }";
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("plz enter your the radius number");
        double radius = input.nextDouble();
        findAreaCirle circle = new findAreaCirle(radius);
        System.out.println(circle);

    }
}
