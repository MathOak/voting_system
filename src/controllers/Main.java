package controllers;

import java.util.InputMismatchException;
import java.util.Scanner;

import models.User;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Welcome to the Voting System!");
		systemLogin();

	}

	public static void systemLogin() {
		try (Scanner scanner = new Scanner(System.in)) {
			System.out.println("Please enter your username and password to login.");
			System.out.print("Username: ");
			String username = scanner.nextLine();
			System.out.print("Password: ");
			String password = scanner.nextLine();

			System.out.println("Password: " + password);

			if (User.validateUserNamePassword(username, password)) {
				System.out.println("Login successful!");
			} else {
				System.out.println("Login failed. Please check your credentials.");
			}

		} catch (InputMismatchException e) {
			System.out.println("Invalid input. Please enter valid credentials.");
		} catch (Exception e) {
			System.out.println("An error occurred during login.");
		}
	}
}
