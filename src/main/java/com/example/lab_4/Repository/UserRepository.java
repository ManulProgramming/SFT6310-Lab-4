package com.example.lab_4.Repository;

import com.example.lab_4.Model.User;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserRepository {
    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;
    public UserRepository(NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
    }
    public void createTable(){
        namedParameterJdbcTemplate.getJdbcOperations().execute("""
        CREATE TABLE IF NOT EXISTS users (
            id SERIAL PRIMARY KEY,
            name VARCHAR(50) NOT NULL,
            email VARCHAR(89) UNIQUE NOT NULL,
            passHash VARCHAR(161) NOT NULL
        )
        """);
    }
    public List<User> findAll() {
        String query = "SELECT * FROM users";
        return namedParameterJdbcTemplate.query(query, new BeanPropertyRowMapper<>(User.class));
    }
    public User findById(int id) {
        String query = "SELECT * FROM users WHERE id = :id";
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("id", id);
        return namedParameterJdbcTemplate.queryForObject(query, params, new BeanPropertyRowMapper<>(User.class));
    }
    public User findByName(String name) {
        String query = "SELECT * FROM users WHERE name = :login";
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("login", name);
        return namedParameterJdbcTemplate.queryForObject(query, params, new BeanPropertyRowMapper<>(User.class));
    }
    public User create(User user) {
        String query = "INSERT INTO users (name, email, passHash) VALUES (:name, :email, :passHash)";
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("name", user.getName())
                .addValue("email", user.getEmail())
                .addValue("passHash", user.getPassword());
        KeyHolder keyHolder = new GeneratedKeyHolder();
        int rowsAffected = namedParameterJdbcTemplate.update(query, params, keyHolder, new String[]{"id"});
        if (rowsAffected == 1) {
            user.setId(keyHolder.getKey().intValue());
            return user;
        }
        return null;
    }
    public void update(int id, String name) {
        String query = "UPDATE users SET name = :name WHERE id = :id";
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("name", name)
                .addValue("id", id);
        namedParameterJdbcTemplate.update(query, params);
    }
    public void delete(int id) {
        String query = "DELETE FROM users WHERE id = :id";
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("id", id);
        namedParameterJdbcTemplate.update(query, params);
    }
}
