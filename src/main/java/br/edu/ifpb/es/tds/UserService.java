package br.edu.ifpb.es.tds;

import java.util.List;

public class UserService {

	private final UserDAO userDAO;
	
	public UserService(UserDAO userDAO) {
		this.userDAO = userDAO;
	}

	public void save(User user) {
		if (user == null) {
			throw new IllegalArgumentException("Parâmetro 'user' não pode ser nulo.");
		}
		if (user.getEmail() == null || user.getEmail().trim().isEmpty()) {
			throw new IllegalArgumentException("Parâmetro 'email' não pode ser nulo e nem vazio.");
		}
		userDAO.save(user);
	}

	public void update(User user) {
		userDAO.update(user);
	}

	public void delete(User user) {
		userDAO.delete(user);
	}

	public User getByID(int userId) {
		return userDAO.getByID(userId);
	}

	public List<User> getAll() {
		return userDAO.getAll(); 
	}
	
}
