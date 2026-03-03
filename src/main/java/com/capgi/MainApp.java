package com.capgi;

import com.capgi.dao.StudentDAO;
import com.capgi.dao.StudentDAOImpl;
import com.capgi.entity.Student;

public class MainApp {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAOImpl();

        // 🔹 INSERT
        dao.save(new Student(" Kumar", "CS", 22, 85));
        dao.save(new Student(" Raj", "CS", 23, 90));
        dao.save(new Student("Suraj Kumar", "IT", 23, 82));

        // 🔹 FETCH ALL
        System.out.println("---- FETCH ALL ----");
        dao.fetchAll().forEach(System.out::println);

        // 🔹 FETCH BY ID
        System.out.println("---- FETCH BY ID ----");
        System.out.println(dao.fetchById(1));

        // 🔹 UPDATE (HQL / Dirty Checking)
        System.out.println("---- UPDATE MARKS ----");
        dao.updateMarks(1, 95);

        // 🔹 SORT
        System.out.println("---- SORT BY MARKS ----");
        dao.sortByMarks().forEach(System.out::println);

        // 🔹 FILTER
        System.out.println("---- FILTER BY DEPT ----");
        dao.filterByDept("IT").forEach(System.out::println);

        // 🔹 NATIVE QUERY
        System.out.println("---- NATIVE FETCH ----");
        dao.nativeFetch().forEach(System.out::println);
    }
}