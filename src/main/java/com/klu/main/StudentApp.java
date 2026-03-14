package com.klu.main;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.klu.entity.Student;

public class StudentApp {
  public static void main(String[] args) {

    SessionFactory sf = new Configuration().configure().buildSessionFactory();
    Session s;

    // HQL: Fetch data using where clause by using named parameter
    String hql = "From Student where fees >= :fee";
    s = sf.openSession();
    Query<Student> query = s.createQuery(hql, Student.class);
    query.setParameter("fee", 10000);
    List<Student> resultList = query.getResultList();
    System.out.println("Student Details:");
    resultList.forEach(st -> System.out.println(st));
    s.close();

    // HQL: Fetch data using positional parameters
    String hql1 = "From Student where course = ?1 and fees >= ?2";
    s = sf.openSession();
    Query<Student> query1 = s.createQuery(hql1, Student.class);
    query1.setParameter(1, "FSD");
    query1.setParameter(2, 10000);
    List<Student> resultList1 = query1.getResultList();
    System.out.println("Student Details:");
    resultList1.forEach(st -> System.out.println(st));
    s.close();

    // HQL: Fetch all data in descending order
    String hql2 = "From Student order by fees DESC";
    s = sf.openSession();
    Query<Student> query2 = s.createQuery(hql2, Student.class);
    List<Student> list = query2.getResultList();
    System.out.println("Student details in descending order using getters:");
    list.forEach(stud -> {
        System.out.println(
            stud.getId() + "\t" +
            stud.getName() + "\t" +
            stud.getCourse() + "\t" +
            stud.getFees()
        );
    });
    s.close();

    // HQL: Aggregate functions
    s = sf.openSession();

    Query<Long> q1 = s.createQuery("Select Count(*) from Student", Long.class);
    System.out.println("NO of Student Records: " + q1.getSingleResult());

    Query<Double> q2 = s.createQuery("Select sum(fees) from Student", Double.class);
    System.out.println("Sum of Student Fees: " + q2.getSingleResult());

    Query<Double> q3 = s.createQuery("Select avg(fees) from Student", Double.class);
    System.out.println("Avg of Student Fees: " + q3.getSingleResult());

    Query<Double> q4 = s.createQuery("Select min(fees) from Student", Double.class);
    System.out.println("Minimum of Student Fees: " + q4.getSingleResult());

    Query<Double> q5 = s.createQuery("Select max(fees) from Student", Double.class);
    System.out.println("Maximum of Student Fees: " + q5.getSingleResult());

    s.close();

    // HQL: Pagination
    String pagination = "From Student";
    s = sf.openSession();
    Query<Student> q6 = s.createQuery(pagination, Student.class);
    q6.setFirstResult(0);
    q6.setMaxResults(5);
    List<Student> slist = q6.getResultList();
    slist.forEach(stud2 -> System.out.println(stud2));
    s.close();

    // CLOSE ONLY ONCE — AT THE END
    sf.close();
  }
}
