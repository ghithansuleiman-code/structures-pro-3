package application;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Treatment implements Comparable<Treatment> {

	protected Integer treatmentID;
	protected String type;
	private LocalDate startDate;
	private LocalDate endDate;

	public Treatment() {

	}
	public Treatment(Integer treatmentID, String type) {
		this.treatmentID = treatmentID;
		this.type = type;
	}

	public Treatment(Integer treatmentID, String type, String startDate, String endDate) {

		this.treatmentID = treatmentID;
		this.type = type;

		DateTimeFormatter format = DateTimeFormatter.ofPattern("dd.mm.yyyy");

		this.startDate = LocalDate.parse(startDate, format);
		this.endDate = LocalDate.parse(endDate, format);

	}

	public Integer getTreatmentID() {
		return treatmentID;
	}

	public void setTreatmentID(Integer treatmentID) {
		this.treatmentID = treatmentID;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public LocalDate getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public LocalDate getEndDate() {
		return endDate;
	}

	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}

	@Override
	public int compareTo(Treatment o) {
		// TODO Auto-generated method stub
		return 0;
	}

}
