package Interfaces;

import java.util.ArrayList;

import models.User;

public interface UserRepositoryInterface {

	public ArrayList<User> getAllUsers();

	public User getUser(String id);

	public User addUser(User user);

	public ArrayList<User> addUsers(ArrayList<User> users);

	public User updateUser(User user);

	public ArrayList<User> updateUsers(ArrayList<User> users);

	public void deleteUser(String id);

}
