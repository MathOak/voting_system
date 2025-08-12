package repositories;

import java.util.ArrayList;

import Interfaces.CandidateRepositoryInterface;
import models.Candidate;
import models.Database;

public class RepositoryCandidate implements CandidateRepositoryInterface {
	 
	
	@Override
	public ArrayList<Candidate> getAllCandidates() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public Candidate getCandidate(String id) {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public Candidate addCandidate(Candidate candidate) {
		Database.getCandidates().add(candidate);
		return candidate;
	}
	@Override
	public ArrayList<Candidate> postCandidates(ArrayList<Candidate> candidates) {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public Candidate putCandidate(Candidate candidate) {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public ArrayList<Candidate> putCandidates(ArrayList<Candidate> candidates) {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public void deleteCandidate(String id) {
		// TODO Auto-generated method stub
		
	}
}
