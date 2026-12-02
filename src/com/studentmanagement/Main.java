package com.studentmanagement;

public class Main
{
    public static void main(String[] args)
    {
        Student s1 = new Student(101,"Rahul",21,"Java");
        Student s2 = new Student(102,"Ashu",23,"Python");

        System.out.println(s1);
        System.out.println(s2);

        s1.setName("karan");


        System.out.println(s1.getName());
        System.out.println(s1);



    }

}
