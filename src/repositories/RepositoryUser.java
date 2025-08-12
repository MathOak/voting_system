package repositories;

import java.util.ArrayList;

import Interfaces.UserRepositoryInterface;
import models.User;
import models.Database;

public class RepositoryUser implements UserRepositoryInterface {

	@Override
	public ArrayList<User> getAllUsers() {
		return Database.getUsers();
	}

	@Override
	public User getUser(String id) {
		for (User user : Database.getUsers()) {
			if (user.getId().equals(id)) {
				return user;
			}
		}
		return null;
	}

	@Override
	public User addUser(User user) {
		Database.getUsers().add(user);
		return user;
	}

	@Override
	public ArrayList<User> addUsers(ArrayList<User> users) {
		Database.getUsers().addAll(users);
		return users;
	}

	@Override
	public User updateUser(User user) {
		for (int i = 0; i < Database.getUsers().size(); i++) {
			if (Database.getUsers().get(i).getId().equals(user.getId())) {
				Database.getUsers().set(i, user);
				return user;
			}
		}
		return null;
	}

	@Override
	public ArrayList<User> updateUsers(ArrayList<User> users) {
		for (User user : users) {
			for (int i = 0; i < Database.getUsers().size(); i++) {
				if (Database.getUsers().get(i).getId().equals(user.getId())) {
					Database.getUsers().set(i, user);
					break;
				}
			}
		}
		return users;
	}

	@Override
	public void deleteUser(String id) {
		// TODO Auto-generated method stub

	}
}
