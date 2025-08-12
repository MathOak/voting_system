package Interfaces;

import java.util.ArrayList;

import models.Candidate;

public interface CandidateRepositoryInterface {

	public ArrayList<Candidate> getAllCandidates (); 
	public Candidate getCandidate(String id);
	
	public Candidate addCandidate(Candidate candidate);
	public Candidate putCandidate(Candidate candidate);

	
	public ArrayList<Candidate> postCandidates(ArrayList<Candidate> candidates);
	public ArrayList<Candidate> putCandidates(ArrayList<Candidate> candidates);
	
	public void deleteCandidate(String id);
	
}
