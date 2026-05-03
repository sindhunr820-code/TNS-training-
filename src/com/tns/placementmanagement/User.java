package com.tns.placementmanagement;

public class User {
	private long id;
	private String name;
	private String type;
	private String password;

	public User(long id, String name, String type, String password) {
		super();
		this.id = id;
		this.name = name;
		this.type = type;
		setPassword(password); // use setter to trigger validation
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		try {
			if (password == null || password.trim().isEmpty()) {
				throw new IllegalArgumentException("Password cannot be empty or null.");
			}
			this.password = password;
		} catch (IllegalArgumentException e) {
			System.err.println("User Validation Error: " + e.getMessage());
			this.password = "default123"; // Fallback
		}
	}

	@Override
	public String toString() {
		return "User [id=" + id + ", name=" + name + ", type=" + type + ", password=" + password + "]";
	}
}
