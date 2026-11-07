package Project;

import java.util.*;

public class Doctor implements Comparable<Doctor> {

	private String doctorId;
	private String name;
	private String specialty;
	private String degree;
	private double baseSalary;
	private double overtimeHours;
	private double overtimeRate;
	private Department department;

	public Doctor() {
		super();
	}
	

	public Doctor(String doctorId, String name, String specialty, String degree, double baseSalary,
			double overtimeHours, double overtimeRate, Department department) {
		this.doctorId = doctorId;
		this.name = name;
		this.specialty = specialty;
		this.degree = degree;
		this.baseSalary = baseSalary;
		this.overtimeHours = overtimeHours;
		this.overtimeRate = overtimeRate;
		this.department = department;
	}

	public String getDoctorId() {
		return doctorId;
	}

	public void setDoctorId(String doctorId) {
		this.doctorId = doctorId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getSpecialty() {
		return specialty;
	}

	public void setSpecialty(String specialty) {
		this.specialty = specialty;
	}

	public String getDegree() {
		return degree;
	}

	public void setDegree(String degree) {
		this.degree = degree;
	}

	public double getBaseSalary() {
		return baseSalary;
	}

	public void setBaseSalary(double baseSalary) {
		this.baseSalary = baseSalary;
	}

	public double getOvertimeHours() {
		return overtimeHours;
	}

	public void setOvertimeHours(double overtimeHours) {
		this.overtimeHours = overtimeHours;
	}

	public double getOvertimeRate() {
		return overtimeRate;
	}

	public void setOvertimeRate(double overtimeRate) {
		this.overtimeRate = overtimeRate;
	}

	public Department getDepartment() {
		return department;
	}

	public void setDepartment(Department department) {
		this.department = department;
	}

	public double calculateOvertimePay() {
		return overtimeHours * overtimeRate;
	}

	public double calculateSalary() {
		double newSalary = 0;
		switch (degree) {
		case "Bachelor":
			newSalary = baseSalary * 1.1;
			break;
		case "Master":
			newSalary = baseSalary * 1.2;
			break;
		case "PhD":
			newSalary = baseSalary * 1.3;
			break;
		}
		return newSalary + calculateOvertimePay();
	}

	@Override
	public int compareTo(Doctor o) {
		if (this.calculateSalary() > o.calculateSalary())
			return 1;
		else if (this.calculateSalary() < o.calculateSalary())
			return -1;
		return 0;
	}

	@Override
	public String toString() {
		return "Doctor [doctorId=" + doctorId + ", name=" + name + ", specialty=" + specialty + ", degree=" + degree
				+ ", baseSalary=" + baseSalary + ", overtimeHours=" + overtimeHours + ", overtimeRate=" + overtimeRate
				+ "]";
	}

}
