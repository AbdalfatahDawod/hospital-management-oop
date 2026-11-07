package Project;

public class HospitalService {

	private String serviceName;
	private double serviceCost;
	private PatientBase patien;

	public HospitalService() {

	}

	public HospitalService(String serviceName, double serviceCost, PatientBase patien) {
		this.serviceName = serviceName;
		this.serviceCost = serviceCost;
		this.patien = patien;
	}

	public String getServiceName() {
		return serviceName;
	}

	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

	public double getServiceCost() {
		return serviceCost;
	}

	public void setServiceCost(double serviceCost) {
		this.serviceCost = serviceCost;
	}

	public PatientBase getPatien() {
		return patien;
	}

	public void setPatien(PatientBase patien) {
		this.patien = patien;
	}

	@Override
	public String toString() {
		return "HospitalService [serviceName=" + serviceName + ", serviceCost=" + serviceCost + ", patien=" + patien
				+ "]";
	}
	

}
