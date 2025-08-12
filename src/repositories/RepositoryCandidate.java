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
	public ArrayList<Candidate> addCandidates(ArrayList<Candidate> candidates) {
		Database.getCandidates().addAll(candidates);
		return candidates;
	}
	@Override
	public Candidate updateCandidate(Candidate candidate) {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public ArrayList<Candidate> updateCandidates(ArrayList<Candidate> candidates) {
		for (Candidate candidate : candidates) {
			int index = Database.getCandidates().indexOf(candidate);
			if (index != -1) {
				Database.getCandidates().set(index, candidate);
			}
		}
		return candidates;
	}
	@Override
	public void deleteCandidate(String id) {
		// TODO Auto-generated method stub
		
	}
}
