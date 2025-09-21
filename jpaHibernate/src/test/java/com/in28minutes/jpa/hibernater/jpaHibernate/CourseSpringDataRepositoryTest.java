package com.in28minutes.jpa.hibernater.jpaHibernate;

import jakarta.persistence.EntityManager;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@RunWith(SpringRunner.class)
@SpringBootTest(classes=JpaHibernateApplication.class)
public class CourseSpringDataRepositoryTest {

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    CourseSpringDataRepository repository;

    @Autowired
    EntityManager em;

    @Test
    public void findById_CoursePresent(){
        Optional<Course> courseOptional =  repository.findById(10001L);
        assertTrue(courseOptional.isPresent());
    }

    @Test
    public void findById_CourseNotPresent(){
        Optional<Course> courseOptional =  repository.findById(20001L);
        //logger.info("{}", courseOptional.isPresent());
        assertFalse(courseOptional.isPresent());
    }

    @Test
    public void playingAroundWithSpringDataRepository(){

        Course course = new Course("Microservices in 100 steps");
        repository.save(course);
        course.setName("Microservices in 100 Steps - Update");
        repository.save(course);
        logger.info("Course -> {}", repository.findAll());
        logger.info("Course -> {}", repository.count());
    }

    @Test
    public void pagination(){
        PageRequest pageRequest = PageRequest.of(0,3);
        Page<Course> firstPage = repository.findAll(pageRequest);
        logger.info("First Page -> {} ", firstPage.getContent());

        Pageable secondPageable = firstPage.nextPageable();
        Page<Course> secondPage = repository.findAll(secondPageable);
        logger.info("Second Page -> {} ", secondPage.getContent());
    }

    @Test
    public void findUsingName(){
        logger.info("Second Page -> {} ", repository.findByName("JPA in 50 steps"));
    }


}
