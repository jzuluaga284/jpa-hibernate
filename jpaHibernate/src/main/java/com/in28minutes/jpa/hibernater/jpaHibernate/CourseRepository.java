package com.in28minutes.jpa.hibernater.jpaHibernate;

import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.awt.image.renderable.RenderableImage;
import java.util.List;

@Repository
@Transactional
public class CourseRepository {

    private Logger logger = LoggerFactory.getLogger(this.getClass());
    @Autowired
    EntityManager em;

    public Course findById(Long id){
      return em.find(Course.class, id);
    }
    public Course save(Course course){
        if(course.getId() == null){
            em.persist(course);
        }else{
            em.merge(course);
        }

        return course;
    }
    public void deleteById(Long id){
        Course course = findById(id);
        em.remove(course);
    }

    public void playWithEntityManager(){

        Course course = (new Course("Web Services in 100 Steps"));
        em.persist(course);

        Course course2 = findById(10001L);
        course2.setName("JPA in 50 Steps - Updated");

        /**em.flush();

        course.setName("Web Service in 100 Steps - Update");
        em.flush();

        Course course2 = (new Course("Angular Js in 100 steps"));
        em.persist(course2);
        em.flush();

        em.detach(course2);

        course2.setName("Angular Js in 100 steps - Update");
        em.flush();

        //em.clear();
        //em.refresh(course);
         **/

    }


    public void addReviewsForCourse() {
        Course course = findById(10003L);
        logger.info("course.getReviews() -> {}", course.getReviewList());

        Review review1 = new Review(5,"Great Hands-on Stuff.");
        Review review2 = new Review(5,"cool, really nice");

        course.addReviewList(review1);
        review1.setCourse(course);

        course.addReviewList(review2);
        review2.setCourse(course);

        em.persist(review1);
        em.persist(review2);


    }

    public void addReviewsForCourse(Long courseId, List<Review> reviewList) {
        Course course = findById(courseId);
        logger.info("course.getReviews() -> {}", course.getReviewList());

        for(Review review:reviewList){
            course.addReviewList(review);
            review.setCourse(course);
            em.persist(review);
        }
    }

    public void addHardcodeReviewsForCourse(){
        Course course = findById(10003L);
        logger.info("course.getReviews() -> {}", course.getReviewList());

        Review review1 = new Review(5,"Great hands-on Stuff");
        Review review2 = new Review(5, "Hatsoff. ");

        course.addReviewList(review1);
        review1.setCourse(course);

        course.addReviewList(review2);
        review2.setCourse(course);

        em.persist(review1);
        em.persist(review2);

    }

}
