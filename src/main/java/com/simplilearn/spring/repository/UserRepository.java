package com.simplilearn.spring.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.support.DataAccessUtils;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.simplilearn.spring.model.User;
import com.simplilearn.spring.repository.mapper.UserRowMapper;

@Repository // this tells Spring that this belongs to the data layer
public class UserRepository {

	@Autowired // tells Spring to inject the Jdbc Template. but it's not recommended - constructor injection is recommended. See UserService
	JdbcTemplate template;
	
	public List<User> findAll() {
		
		String sql = "SELECT * FROM USERS";
		List<User> users = template.query(sql, new UserRowMapper());
		return users;
	}

	public void save(User user) {
		
		String sql="INSERT INTO USERS (FIRST_NAME, LAST_NAME, USERNAME, PASSWORD, BIRTH, STATUS) VALUES (?, ?, ?, ?, ?, ?)";
		template.update(sql, user.getFirstName(), user.getLastName(), user.getUsername(), user.getPassword(), user.getDob(), "A"); 
																					// note that the status is hard-coded as "A" for active
	}

	public Optional<User> findByUsername(User user) {
		
		String sql = "SELECT * FROM USERS WHERE ID_USER != ? AND UPPER(USERNAME) = UPPER(?)";
		return DataAccessUtils.optionalResult(template.query(sql, new UserRowMapper(), user.getIdUser(), user.getUsername()));
	}
	
	public Optional<User> findById(int id) {
		String sql = "SELECT * FROM USERS WHERE ID_USER = ?";
		return DataAccessUtils.optionalResult(template.queryForStream(sql,  new UserRowMapper(), id));
		
	}

	public void update(User user) {
		
		String sql = "UPDATE USERS SET FIRST_NAME = ?, LAST_NAME = ?, USERNAME = ?, BIRTH = ? WHERE ID_USER = ?";
		template.update(sql, user.getFirstName(), user.getLastName(), user.getUsername(), user.getDob(), user.getIdUser());

	}

	public void delete(int id) {
		
		String sql = "DELETE FROM USERS WHERE ID_USER = ?";
		template.update(sql, id);

	}
}
