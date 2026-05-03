package com.tns.placementmanagement;

public class Student {
	private long id;
	private String name;
	private College college;
	private long roll;
	private String qualification;
	private String course;
	private int year;
	private Certificate certificate;
	private long hallTicketNo;

	public Student(long id, String name, College college, long roll, String qualification, String course, int year,
			Certificate certificate, long hallTicketNo) {
		super();
		this.id = id;
		this.name = name;
		this.college = college;
		setRoll(roll); // Trigger validation
		this.qualification = qualification;
		this.course = course;
		this.year = year;
		this.certificate = certificate;
		setHallTicketNo(hallTicketNo); // Trigger validation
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

	public College getCollege() {
		return college;
	}

	public void setCollege(College college) {
		this.college = college;
	}

	public long getRoll() {
		return roll;
	}

	public void setRoll(long roll) {
		try {
			if (roll <= 0) {
				throw new IllegalArgumentException("Roll number must be greater than zero.");
			}
			this.roll = roll;
		} catch (IllegalArgumentException e) {
			System.err.println("Student Validation Error: " + e.getMessage());
			this.roll = 1000; // Fallback
		}
	}

	public String getQualification() {
		return qualification;
	}

	public void setQualification(String qualification) {
		this.qualification = qualification;
	}

	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public Certificate getCertificate() {
		return certificate;
	}

	public void setCertificate(Certificate certificate) {
		this.certificate = certificate;
	}

	public long getHallTicketNo() {
		return hallTicketNo;
	}

	public void setHallTicketNo(long hallTicketNo) {
		try {
			if (hallTicketNo <= 0) {
				throw new IllegalArgumentException("Hall Ticket number must be valid.");
			}
			this.hallTicketNo = hallTicketNo;
		} catch (IllegalArgumentException e) {
			System.err.println("Student Validation Error: " + e.getMessage());
			this.hallTicketNo = 99999; // Fallback
		}
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", college=" + (college != null ? college.getCollegeName() : "null") + ", roll=" + roll
				+ ", qualification=" + qualification + ", course=" + course + ", year=" + year + ", certificate="
				+ (certificate != null ? certificate.getId() : "null") + ", hallTicketNo=" + hallTicketNo + "]";
	}

}
