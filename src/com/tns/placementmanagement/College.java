package com.tns.placementmanagement;

public class College {
	private long id;
	private User collegeAdmin;
	private String collegeName;
	private String location;

	public College(long id, User collegeAdmin, String collegeName, String location) {
		super();
		setId(id); // Trigger validation
		setCollegeAdmin(collegeAdmin); // Trigger validation
		this.collegeName = collegeName;
		this.location = location;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		try {
			if (id <= 0) {
				throw new IllegalArgumentException("College ID must be a positive number.");
			}
			this.id = id;
		} catch (IllegalArgumentException e) {
			System.err.println("College Validation Error: " + e.getMessage());
			this.id = 1; // Fallback
		}
	}

	public User getCollegeAdmin() {
		return collegeAdmin;
	}

	public void setCollegeAdmin(User collegeAdmin) {
		try {
			if (collegeAdmin == null) {
				throw new IllegalArgumentException("College Admin cannot be null.");
			}
			this.collegeAdmin = collegeAdmin;
		} catch (IllegalArgumentException e) {
			System.err.println("College Validation Error: " + e.getMessage());
			// Cannot set fallback for User here easily without creating a dummy user
		}
	}

	public String getCollegeName() {
		return collegeName;
	}

	public void setCollegeName(String collegeName) {
		this.collegeName = collegeName;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	@Override
	public String toString() {
		return "College [id=" + id + ", collegeAdmin=" + (collegeAdmin != null ? collegeAdmin.getName() : "null") + ", collegeName=" + collegeName
				+ ", location=" + location + "]";
	}
}
