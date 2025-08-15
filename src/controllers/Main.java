package controllers;

import java.util.InputMismatchException;
import java.util.Scanner;

import models.User;

public class Main {

	public static boolean isLoggedIn = false;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Welcome to the Voting System!");
		systemLogin();

	}

	public static void systemLogin() {
		String username;
		String password;

		try (Scanner scanner = new Scanner(System.in)) {
			while (!isLoggedIn) {
				try {
					System.out.println("Please enter your username and password to login.");
					System.out.print("Username: ");
					username = scanner.nextLine();
					System.out.print("Password: ");
					password = scanner.nextLine();

					if (User.validateUserNamePassword(username, password)) {
						isLoggedIn = true;
						System.out.println("Login successful!");
					} else {
						System.out.println("Login failed. Please check your credentials.");
						username = null;
						password = null;

						String answer = scanner.nextLine();
						System.exit(0);

					}
				} catch (InputMismatchException e) {
					System.out.println("Invalid input. Please enter valid credentials.");
				} catch (Exception e) {
					System.out.println("An error occurred during login.");
				}
			}
		}
	}
}
