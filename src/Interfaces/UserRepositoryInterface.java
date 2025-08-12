package Interfaces;

import java.util.ArrayList;

import models.User;

public interface UserRepositoryInterface {

	public ArrayList<User> getAllUsers (); 
	public User getUser(String id);
	
	public User addUser(User user);
	public User putUser(User user);

	
	public ArrayList<User> postUsers(ArrayList<User> users);
	public ArrayList<User> putUsers(ArrayList<User> users);
	
	public void deleteUser(String id);
	
}
