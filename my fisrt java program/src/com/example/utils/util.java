package com.example.utils;

import com.example.geometry.circle;
import com.example.geometry.rectangle;

public class util {
    public static void main(String[] args) {
        circle cr = new circle(5);
        rectangle rect = new rectangle(6,5);

        double areaOfCircle = Math.PI * Math.pow(cr.radius,2);
        int areaOfRectangle = rect.length * rect.breath;

        System.out.printf("the area of circle is: %s, the area of rectangle %s",areaOfCircle,areaOfRectangle);
    }
}
