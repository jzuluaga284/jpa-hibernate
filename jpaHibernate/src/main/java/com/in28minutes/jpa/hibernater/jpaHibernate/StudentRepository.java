package com.in28minutes.jpa.hibernater.jpaHibernate;


import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
@Transactional
public class StudentRepository {


    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    EntityManager em;

    public Student findById(Long id){
        return em.find(Student.class, id);
    }

    public Student save(Student student){
        if(student.getId() == null){
            em.persist(student);
        }else{
            em.merge(student);
        }

        return student;
    }

    public void deleteById(Long id){
        Student student = findById(id);
        em.remove(student);
    }

    public void someDummyOperation(){
        Student student = em.find(Student.class, 20001L);
        Passport passport = student.getPassport();
        passport.setNumber("E1234567");
        student.setName("Juan - Update");
    }
    public void saveStudentWithPassport(){

        Passport passport = new Passport("Z123456");
        em.persist(passport);

        Student student = (new Student("Mike"));
        student.setPassport(passport);
        em.persist(student);

    }

    public void insertStudentCourse(Student student, Course course){

        student.addCourses(course);
        course.addStudent(student);
        em.persist(student);
        em.persist(course);

    }
}
