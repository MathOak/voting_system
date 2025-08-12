package repositories;

import java.util.ArrayList;

import Interfaces.UserRepositoryInterface;
import models.User;
import models.Database;

public class RepositoryUser implements UserRepositoryInterface {
	

	@Override
	public ArrayList<User> getAllUsers() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public User getUser(String id) {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public User addUser(User user) {
		Database.getUsers().add(user);
		return user;
	}
	@Override
	public ArrayList<User> postUsers(ArrayList<User> users) {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public User putUser(User user) {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public ArrayList<User> putUsers(ArrayList<User> users) {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public void deleteUser(String id) {
		// TODO Auto-generated method stub
		
	}
}
