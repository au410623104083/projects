package com.jdbc;

public interface Service {
    void createDataBase(String dbName);
    void createTable();
    void insertData(Student student);
    void update(String regno, String name);
    void delete(String regNo);
    void findAll();
}