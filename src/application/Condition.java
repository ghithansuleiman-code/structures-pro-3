package application;

public class Condition implements Comparable<Condition> {
	private String condName;
	private MyDLinkedLest<Treatment> recommendedTreatment;
	private MyDLinkedLest<Medication> recommendedMedication;

	public Condition() {

	}

	public Condition(String condName) {
		this.condName = condName;
		this.recommendedTreatment = new MyDLinkedLest<>();
		this.recommendedMedication = new MyDLinkedLest<>();
	}

	public String getCondName() {
		return condName;
	}

	public void setCondName(String condName) {
		this.condName = condName;
	}

	public MyDLinkedLest<Treatment> getRecommendedTreatment() {
		return recommendedTreatment;
	}

	public void setRecommendedTreatment(MyDLinkedLest<Treatment> recommendedTreatment) {
		this.recommendedTreatment = recommendedTreatment;
	}

	public MyDLinkedLest<Medication> getRecommendedMedication() {
		return recommendedMedication;
	}

	public void setRecommendedMedication(MyDLinkedLest<Medication> recommendedMedication) {
		this.recommendedMedication = recommendedMedication;
	}

	@Override
	public int compareTo(Condition o) {
		// TODO Auto-generated method stub
		return this.condName.compareToIgnoreCase(o.condName);
	}

}
