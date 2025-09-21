package com.in28minutues.database.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;

@Repository
public class PersonJdbDAO {

    @Autowired
    JdbcTemplate jdbcTemplate;

    class PersonRowMapper implements org.springframework.jdbc.core.RowMapper<Person>{

        @Override
        public Person mapRow(ResultSet rs, int rowNum) throws SQLException {

            Person person = new Person();
            person.setId(rs.getInt("id"));
            person.setName(rs.getString("name"));
            person.setLocation(rs.getString("location"));
            person.setBrithDate(rs.getTimestamp("brith_date"));

            return person;
        }

    }
    public List<Person> finAll(){
        //return jdbcTemplate.query("select * from person", new BeanPropertyRowMapper(Person.class));
        return jdbcTemplate.query("select * from person", new PersonRowMapper());
    }

    public Person finById(int id){
        return jdbcTemplate.queryForObject
                ("select * from person where id=?", new Object[]{id},
                new BeanPropertyRowMapper<Person>(Person.class));
    }

    public int deleteById(int id){
        return jdbcTemplate.update ("delete  from person where id=?", new Object[]{id});
    }

    public int insert(Person person){
        return jdbcTemplate.update ("insert into person(id,name,location,brith_date)" +
                        "values(?,?,?,?)",
                new Object[]{person.getId(),person.getName(),person.getLocation(),new Timestamp(person.getBrithDate().getTime())});


    }

    public int update(Person person){
        return jdbcTemplate.update (
                    "update person " +
                        "set name = ?, location= ?, brith_date = ?" +
                        "where id = ?",
                new Object[]{person.getName(),person.getLocation(),new Timestamp(person.getBrithDate().getTime()),person.getId()});


    }
}
