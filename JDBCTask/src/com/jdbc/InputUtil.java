package com.jdbc;

import java.util.Scanner;

public class InputUtil {
    private static String dbName;

    public static String createDB(Scanner sc) {
        dbName = sc.nextLine();
        return dbName;
    }

    public static String getDbName() {
        return dbName;
    }

    public static Student getStudent(Scanner sc) {
        Student student = new Student();
        System.out.print("Enter ID : ");
        student.setId(sc.nextInt());
        sc.nextLine();
        System.out.print("Enter Reg No : ");
        student.setRegNo(sc.nextLine());
        System.out.print("Enter Name : ");
        student.setName(sc.nextLine());
        System.out.print("Enter Department : ");
        student.setDept(sc.nextLine());
        return student;
    }
}