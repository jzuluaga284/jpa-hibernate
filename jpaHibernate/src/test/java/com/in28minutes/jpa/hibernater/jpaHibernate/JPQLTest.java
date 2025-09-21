package com.in28minutes.jpa.hibernater.jpaHibernate;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@RunWith(SpringRunner.class)
@SpringBootTest(classes=JpaHibernateApplication.class)
public class JPQLTest {

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    EntityManager em;

    @Test
    public void jpql_basic(){
       List resultList =  em.createQuery("Select c From Course c").getResultList();
       logger.info("Select c From Course c -> {}", resultList);
    }

    @Test
    public void jpql_type(){
        TypedQuery<Course> query = em.createNamedQuery("query_get_all_courses",Course.class);
        List<Course> resultList = query.getResultList();
        logger.info("Select c From Course c -> {}", resultList);
    }


    @Test
    public void jpql_where(){
        //TypedQuery<Course> query = em.createQuery("Select c From Course c where name like'%100 Steps'",Course.class);
        TypedQuery<Course> query = em.createNamedQuery("query_get_100_step_courses",Course.class);
        List<Course> resultList = query.getResultList();
        logger.info("Select c From Course c where name like'%100 Steps' -> {}", resultList);
    }

    @Test
    public void jpql_courses_without_students(){
        TypedQuery<Course> query = em.createQuery("Select c from Course c where c.student is empty",Course.class);
        List<Course> resultList = query.getResultList();
        logger.info("Results' -> {}", resultList);
    }

    @Test
    public void jpql_courses_with_at_least_2_students(){
        TypedQuery<Course> query = em.createQuery("Select c from Course c where size(c.student) >= 2",Course.class);
        List<Course> resultList = query.getResultList();
        logger.info("Results' -> {}", resultList);
    }

    @Test
    public void jpql_courses_order_by_students(){
        TypedQuery<Course> query = em.createQuery("Select c from Course c order by size(c.student) desc",Course.class);
        List<Course> resultList = query.getResultList();
        logger.info("Results' -> {}", resultList);
    }

    @Test
    public void jpql_student_with_passports_in_a_certain_pattern(){
        TypedQuery<Student> query = em.createQuery("Select s from Student s  where s.passport.number like '%1234%'",Student.class);
        List<Student> resultList = query.getResultList();
        logger.info("Results' -> {}", resultList);
    }

    @Test
    public void left_join(){
        Query query = em.createQuery("Select c, s from Course c LEFT JOIN c.student s");
        List<Object[]> resultList = query.getResultList();
        logger.info("Results' -> {}", resultList);
        for(Object[] result: resultList){
            logger.info("Course{} Student{}", result[0], result[1]);
        }
    }

    @Test
    public void cross_join(){
        Query query = em.createQuery("Select c, s from Course c, Student s");
        List<Object[]> resultList = query.getResultList();
        logger.info("Results' -> {}", resultList);
        for(Object[] result: resultList){
            logger.info("Course{} Student{}", result[0], result[1]);
        }
    }
}
