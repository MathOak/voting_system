package models;

import java.util.ArrayList;

public class Database {
  private static ArrayList<User> users = new ArrayList<>();
  private static ArrayList<Candidate> candidates = new ArrayList<>();

  public static void setUsers(ArrayList<User> users) {
    Database.users = users;
  }

  public static void setCandidates(ArrayList<Candidate> candidates) {
    Database.candidates = candidates;
  }

  public static ArrayList<User> getUsers() {
    return users;
  }

  public static ArrayList<Candidate> getCandidates() {
    return candidates;
  }
}