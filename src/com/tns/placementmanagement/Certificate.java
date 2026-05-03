package com.tns.placementmanagement;

public class Certificate {
	private long id;
	private int year;
	private College college;

	public Certificate(long id, int year, College college) {
		super();
		this.id = id;
		setYear(year); // Trigger validation
		this.college = college;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		try {
			if (year < 2000 || year > 2100) {
				throw new IllegalArgumentException("Invalid year for certificate. Must be between 2000 and 2100.");
			}
			this.year = year;
		} catch (IllegalArgumentException e) {
			System.err.println("Certificate Validation Error: " + e.getMessage());
			this.year = 2024; // Fallback
		}
	}

	public College getCollege() {
		return college;
	}

	public void setCollege(College college) {
		this.college = college;
	}

	@Override
	public String toString() {
		return "Certificate [id=" + id + ", year=" + year + ", college=" + (college != null ? college.getCollegeName() : "null") + "]";
	}
}
