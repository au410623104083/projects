package com.jdbc;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            Service service = new ServiceImpl();
            while (true) {
                System.out.println("\n Welcome to CRUD Oper");
                System.out.println("1. Create Database");
                System.out.println("2. Create Table");
                System.out.println("3. Insert Data");
                System.out.println("4. Update Data");
                System.out.println("5. Delete Data");
                System.out.println("6. Retrieve Data");
                System.out.println("7. Exit");
                System.out.print("Enter Choice : ");
                int choice = sc.nextInt();
                sc.nextLine();
                switch (choice) {
                    case 1:
                        System.out.print("Enter Database Name : ");
                        String dbName = InputUtil.createDB(sc);
                        service.createDataBase(dbName);
                        break;
                    case 2:
                        service.createTable();
                        break;
                    case 3:
                        Student student = InputUtil.getStudent(sc);
                        service.insertData(student);
                        break;
                    case 4:
                        System.out.print("Enter Reg No : ");
                        String regNo = sc.nextLine();
                        System.out.print("Enter New Name : ");
                        String name = sc.nextLine();
                        service.update(regNo, name);
                        break;
                    case 5:
                        System.out.print("Enter Reg No : ");
                        String deleteReg = sc.nextLine();
                        service.delete(deleteReg);
                        break;
                    case 6:
                        service.findAll();
                        break;
                    case 7:
                        System.out.println("Thank You!");
                        return;
                    default:
                        System.out.println("Invalid Choice.");
                }
            }
        }
    }
}