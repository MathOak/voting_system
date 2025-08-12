package Interfaces;

import java.util.ArrayList;

import models.Candidate;

public interface CandidateRepositoryInterface {

	public ArrayList<Candidate> getAllCandidates();

	public Candidate getCandidate(String id);

	public Candidate addCandidate(Candidate candidate);

	public ArrayList<Candidate> addCandidates(ArrayList<Candidate> candidates);

	public Candidate updateCandidate(Candidate candidate);

	public ArrayList<Candidate> updateCandidates(ArrayList<Candidate> candidates);

	public void deleteCandidate(String id);

}
