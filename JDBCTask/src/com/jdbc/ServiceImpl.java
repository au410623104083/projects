package com.jdbc;

import java.sql.*;

public class ServiceImpl implements Service {
    public void createDatabase(String dbName) {
        String sql = "CREATE DATABASE IF NOT EXISTS " + dbName;
        try (Connection con = DBUtil.getconnectionToServer();
             Statement st = con.createStatement()) {
            st.executeUpdate(sql);
            System.out.println("Database Created Successfully.");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void createDataBase(String dbName) {
        createDatabase(dbName);
    }

    @Override
    public void createTable() {
        String sql = """
                CREATE TABLE IF NOT EXISTS student(
                id INT,
                regNo VARCHAR(45) PRIMARY KEY,
                name VARCHAR(45),
                dept VARCHAR(45)
                )""";
        try (Connection con = DBUtil.getConnection();
             Statement st = con.createStatement()) {
            st.executeUpdate(sql);
            System.out.println("Table Created Successfully.");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void insertData(Student student) {
        String sql = "INSERT INTO student(id,regNo,name,dept) VALUES(?,?,?,?)";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, student.getId());
            ps.setString(2, student.getRegNo());
            ps.setString(3, student.getName());
            ps.setString(4, student.getDept());
            ps.executeUpdate();
            System.out.println("Inserted Successfully.");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void update(String regNo, String name) {
        String sql = "UPDATE student SET name=? WHERE regNo=?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, regNo);
            int row = ps.executeUpdate();
            if (row > 0)
                System.out.println("Updated Successfully.");
            else
                System.out.println("Record Not Found.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void delete(String regNo) {
        String sql = "DELETE FROM student WHERE regNo=?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, regNo);
            int row = ps.executeUpdate();
            if (row > 0)
                System.out.println("Deleted Successfully.");
            else
                System.out.println("Record Not Found.");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void findAll() {
        String sql = "SELECT * FROM student";
        try (Connection con = DBUtil.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println("ID      : " + rs.getInt("id"));
                System.out.println("Reg No  : " + rs.getString("regNo"));
                System.out.println("Name    : " + rs.getString("name"));
                System.out.println("Dept    : " + rs.getString("dept"));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}