package com.in28minutes.jpa.hibernater.jpaHibernate;

import jakarta.persistence.*;

@Entity
public class Review {

    @Id
    @GeneratedValue
    private Long id;

    //@Enumerated(EnumType.STRING)
    private int rating;
    
    private String description;

    @ManyToOne
    private Course course;

    protected Review(){

    }

    public Review(int rating, String description){
        this.rating = rating;
        this.description = description;
    }


    public Long getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating){
        this.rating =rating;
    }

    public Course getCourse() {
        return course;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    @Override
    public String toString() {
        return "Review{" +
                "id=" + id +
                ", rating='" + rating + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}
