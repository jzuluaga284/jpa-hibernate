package com.in28minutes.jpa.hibernater.jpaHibernate;

import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit4.SpringRunner;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

@RunWith(SpringRunner.class)
@SpringBootTest(classes=JpaHibernateApplication.class)
public class CourseRepositoryTest {

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    CourseRepository repository;

    @Autowired
    EntityManager em;

    @Test
    public void findById_basic(){
        Course course =repository.findById(10001L);
        assertEquals("JPA in 50 steps",course.getName());

    }

    @Test
    @DirtiesContext
    public void deleteById_basic(){
        repository.deleteById(10002L);
        assertNull(repository.findById(10002L));
    }

    @Test
    @DirtiesContext
    public void save_basic(){

        Course course =repository.findById(10001L);
        assertEquals("JPA in 50 steps",course.getName());

        course.setName("JPA in 50 Steps - Update");

        repository.save(course);

        Course course1 = repository.findById(10001L);
        assertEquals("JPA in 50 Steps - Update", course1.getName());

    }

    @Test
    @DirtiesContext
    public void playWithEntityManager(){
        repository.playWithEntityManager();
    }

    @Test
    @Transactional
    public void retriveReviewsForCourse(){
        Course course = repository.findById(10001L);
        logger.info("{}", course.getReviewList());
    }

    @Test
    @Transactional
    public void retriveCourseForReview(){
        Review review = em.find(Review.class,50001L);
        logger.info("{}", review.getCourse());
    }

    @Test
    @Transactional
    public void findById_firstLevelCacheDemo(){

        Course course = repository.findById(10001L);
        logger.info("First Course Retrieved {}",course);

        Course course1 = repository.findById(10001L);
        logger.info("First Course Retrieved again {}", course1);

        assertEquals("JPA in 50 steps", course.getName());
        assertEquals("JPA in 50 steps", course1.getName());
    }

}
