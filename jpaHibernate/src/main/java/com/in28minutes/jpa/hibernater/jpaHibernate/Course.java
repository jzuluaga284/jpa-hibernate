package com.in28minutes.jpa.hibernater.jpaHibernate;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.annotations.Where;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="Course")
@NamedQueries(
        value={
                @NamedQuery(name="query_get_all_courses", query="Select c From Course c"),
                @NamedQuery(name="query_get_all_courses_join_fetch", query="Select c From Course c JOIN FETCH c.student s"),
                @NamedQuery(name="query_get_100_step_courses", query="Select c From Course c where name like'%100 Steps'")
        }
)
//@NamedQuery(name="query_get_all_courses", query="Select c From Course c")
@SQLDelete(sql="update course set is_deleted=true where id=?")
@Where(clause="is_deleted = false")
public class Course {

    private static Logger logger = LoggerFactory.getLogger(Course.class);

    @Id
    @GeneratedValue
    private Long id;

    //@Column(name="fullName", nullable = true)
    //@Column(nullable = true)
    private String name;

    @OneToMany(mappedBy = "course")
    private List<Review> reviewList = new ArrayList<>();

    @ManyToMany(mappedBy = "courses")
    @JsonIgnore
    private List<Student> student = new ArrayList<>();

    @UpdateTimestamp
    private LocalDateTime lastUpdated;

    @CreationTimestamp
    private LocalDateTime createdDate;

    private boolean isDeleted;

    @PreRemove
    private void preRemove(){
        logger.info("Setting isDeleted to true");
        this.isDeleted =true;
    }

    protected Course(){}

    public Course(String name){
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Review> getReviewList() {
        return reviewList;
    }

    public List<Student> getStudent() {
        return student;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void addReviewList(Review reviewList) {
        this.reviewList.add(reviewList);
    }

    public void removeReviewList(Review reviewList) {
        this.reviewList.remove(reviewList);
    }

    public void addStudent(Student student) {
        this.student.add(student);
    }

    @Override
    public String toString() {
        return "Course{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
