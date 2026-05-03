package com.tns.placementmanagement;

public class Admin {
	private long id;
	private String name;
	private String password;

	public Admin(long id, String name, String password) {
		super();
		this.id = id;
		this.name = name;
		setPassword(password); // Trigger validation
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

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		try {
			if (password == null || password.length() < 5) {
				throw new IllegalArgumentException("Admin password must be at least 5 characters long.");
			}
			this.password = password;
		} catch (IllegalArgumentException e) {
			System.err.println("Admin Validation Error: " + e.getMessage());
			this.password = "admin123"; // Fallback
		}
	}

	@Override
	public String toString() {
		return "Admin [id=" + id + ", name=" + name + ", password=" + password + "]";
	}
}
