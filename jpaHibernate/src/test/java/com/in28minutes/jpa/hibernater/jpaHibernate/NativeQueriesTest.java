package com.in28minutes.jpa.hibernater.jpaHibernate;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.transaction.Transactional;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;

@RunWith(SpringRunner.class)
@SpringBootTest(classes=JpaHibernateApplication.class)
public class NativeQueriesTest {

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    EntityManager em;

    @Test
    public void native_queries_basic(){
        Query query =  em.createNativeQuery("SELECT * FROM COURSE");
        List resultList = query.getResultList();
        logger.info("SELECT * FORM COURSE -> {}", resultList);
    }

    @Test
    public void native_queries_with_parameter(){
        Query query =  em.createNativeQuery("SELECT * FROM COURSE WHERE id = ?",Course.class);
        query.setParameter(1,10001L);
        List resultList = query.getResultList();
        logger.info("SELECT * FORM COURSE WHERE ID = ? -> {}", resultList);
    }

    @Test
    public void native_queries_with_name_parameter(){
        Query query =  em.createNativeQuery("SELECT * FROM COURSE WHERE id = ?",Course.class);
        query.setParameter(1,10001L);
        List resultList = query.getResultList();
        logger.info("SELECT * FORM COURSE WHERE ID =  :id' -> {}", resultList);
    }

    @Test
    @Transactional
    public void native_queries_to_update(){
        Query query =  em.createNativeQuery("Update COURSE set last_updated = CURRENT_DATE()",Course.class);
        int noOfRowsUpdate = query.executeUpdate();
        logger.info("noOfRowsUpdate -> {}", noOfRowsUpdate);
    }
}
