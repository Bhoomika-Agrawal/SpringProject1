package com.example.librarymanagement.dao;

import com.example.librarymanagement.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

/**
 * DAO layer that performs CRUD using raw SQL + JdbcTemplate.
 */
@Repository
public class StudentDAO {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public StudentDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // SQL table (run this once in MySQL):
    // CREATE TABLE students (
    //   id INT PRIMARY KEY AUTO_INCREMENT,
    //   name VARCHAR(100),
    //   email VARCHAR(100),
    //   course VARCHAR(100)
    // );

    private final RowMapper<Student> studentRowMapper = new RowMapper<Student>() {
        @Override
        public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("course")
            );
        }
    };

    // insert student
    public Student createStudent(Student student) throws DataAccessException {
        String sql = "INSERT INTO students (name, email, course) VALUES (?, ?, ?)";

        GeneratedKeyHolder keyHolder = new GeneratedKeyHolder();
        PreparedStatementCreator psc = (Connection con) -> {
            PreparedStatement ps = con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getCourse());
            return ps;
        };

        jdbcTemplate.update(psc, keyHolder);

        Integer generatedId = Optional.ofNullable(keyHolder.getKey()).map(Number::intValue).orElse(null);
        student.setId(generatedId);
        return student;
    }

    // get all students
    public List<Student> getAllStudents() throws DataAccessException {
        String sql = "SELECT id, name, email, course FROM students";
        return jdbcTemplate.query(sql, studentRowMapper);
    }

    // get student by id
    public Optional<Student> getStudentById(int id) throws DataAccessException {
        String sql = "SELECT id, name, email, course FROM students WHERE id = ?";
        try {
            Student student = jdbcTemplate.queryForObject(sql, studentRowMapper, id);
            return Optional.ofNullable(student);
        } catch (org.springframework.dao.EmptyResultDataAccessException ex) {
            return Optional.empty();
        }
    }

    // update student
    public boolean updateStudent(int id, Student updatedStudent) throws DataAccessException {
        String sql = "UPDATE students SET name = ?, email = ?, course = ? WHERE id = ?";
        int rowsAffected = jdbcTemplate.update(
                sql,
                updatedStudent.getName(),
                updatedStudent.getEmail(),
                updatedStudent.getCourse(),
                id
        );
        return rowsAffected > 0;
    }

    // delete student
    public boolean deleteStudent(int id) throws DataAccessException {
        String sql = "DELETE FROM students WHERE id = ?";
        int rowsAffected = jdbcTemplate.update(sql, id);
        return rowsAffected > 0;
    }
}

