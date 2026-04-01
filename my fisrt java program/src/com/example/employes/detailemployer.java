package com.example.employes;

public class detailemployer {
    public static void main(String[] args) {
        employer name = new employer("sahil","21","50000");
        name.setName("sahil");
        name.setName("rohit");
        System.out.println(name.getName());
        System.out.println(name.getAge());
        System.out.println(name.getSalary());

    }
}
