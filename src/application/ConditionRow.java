package application;

public class ConditionRow implements Comparable<ConditionRow> {
	private String condition;
	private Integer patientsCount;
	private String treatments;
	private String medications;

	public ConditionRow(String condition, int patientsCount, String treatments, String medications) {
		this.condition = condition;
		this.patientsCount = patientsCount;
		this.treatments = treatments;
		this.medications = medications;
	}

	public String getCondition() {
		return condition;
	}

	public int getPatientsCount() {
		return patientsCount;
	}

	public String getTreatments() {
		return treatments;
	}

	public String getMedications() {
		return medications;
	}

	@Override
	public int compareTo(ConditionRow o) {
		// TODO Auto-generated method stub
		return this.condition.compareTo(o.getCondition());
	}
}
