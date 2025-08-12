package models;

import java.util.Random;

import repositories.RepositoryCandidate;
import repositories.RepositoryUser;

public class User {
	protected String id;
	protected String name;
	private String password;
	protected boolean isCandidate;

	public User(String name, String password) {
		Random gerador = new Random();
		id = gerador.nextInt(1000) + "";
		this.name = name;
		this.password = password;
		isCandidate = false;
	}

	public User(String id, String name, boolean isCadidate) {
		this.id = id;
		this.name = name;
		this.isCandidate = isCadidate;
	}

	public void turnToCandidate(String candidateNumber) {
		isCandidate = true;
		Candidate candidate = new Candidate(id, candidateNumber);
		RepositoryCandidate repository = new RepositoryCandidate();
		repository.addCandidate(candidate);
	}

	public String getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getPassword() {
		return password;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public static boolean validateUserNamePassword(String username, String password) {
		RepositoryUser repository = new RepositoryUser();
		return repository.getAllUsers().stream()
				.anyMatch(user -> user.getName().equals(username) && user.getPassword().equals(password));
	}
}
