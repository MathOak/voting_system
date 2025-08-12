package models;

import java.util.Random;

import repositories.RepositoryCandidate;

public class User {
	protected String id;
	protected String name;
	protected boolean isCandidate;
	
	public User (String name) {
		Random gerador = new Random();
		id = gerador.nextInt(1000)+ "";
		this.name = name;
		isCandidate = false;
	}
	
	public User (String id, String name, boolean isCadidate) {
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
}
