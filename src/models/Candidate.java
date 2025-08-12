package models;

import java.util.Random;

public class Candidate {
	private String id;
	private String userId;
	private String candidateNumber;
	private int votes;

	public Candidate(String userId, String candidateNumber) {
		Random gerador = new Random();
		id = gerador.nextInt(1000) + "";
		this.userId = userId;
		this.candidateNumber = candidateNumber;
		this.votes = 0;
	}
}
