package com.in28minutes.jpa.hibernater.jpaHibernate;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class JpaHibernateApplication implements CommandLineRunner{

	private Logger logger = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private CourseRepository repository;

	@Autowired
	private StudentRepository studentRepository;

	@Autowired
	private EmployeeRepository employeeRepository;

	public static void main(String[] args) {
		SpringApplication.run(JpaHibernateApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		//Course course = repository.findById(10001L);
		//logger.info("Course 1001 -{}", course);
		//repository.save(new Course("Microservices in 100 Steps"));
		//repository.playWithEntityManager();

		//studentRepository.saveStudentWithPassport();
		//repository.addReviewsForCourse();

		/**
		List<Review> reviewList = new ArrayList<>();
		reviewList.add(new Review("5","Great Hands-on Stuff"));
		reviewList.add(new Review("5","Cool. Really nice"));
		repository.addReviewsForCourse(10003L,reviewList);
		 **/

		//studentRepository.insertStudentCourse(new Student("Jack"),new Course("Microservice in 100 Steps"));
		/**
		employeeRepository.insert(new FullTimeEmployee("Jack", new BigDecimal("10000")));
		employeeRepository.insert(new PartTimeEmployee("Jill", new BigDecimal("50")));

		//logger.info("Employees -> {}",employeeRepository.retrieveAllEmployees());
		logger.info("Full Time Employees -> {}",employeeRepository.retrieveAllFullTimeEmployees());
		logger.info("Part Time Employees -> {}",employeeRepository.retrieveAllPartTimeEmployees());
		 **/

	}
}
