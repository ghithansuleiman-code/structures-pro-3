package application;

public class Patient implements Comparable<Patient> {
	private Integer ID;
	private String name;
	private Integer age;
	private String condition;
	private MyDLinkedLest<Treatment> treatment;
	private MyDLinkedLest<Medication> medication;
	private MyDLinkedLest<Symptom> Sympotoms;

	public Patient() {

	}

	public Patient(Integer ID, String name, Integer age, String condition) {

		this.ID = ID;
		this.name = name;
		this.age = age;
		this.condition = condition;
	}

	public Integer getID() {
		return ID;
	}

	public void setID(Integer iD) {
		ID = iD;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	public String getCondition() {
		return condition;
	}

	public void setCondition(String condition) {
		this.condition = condition;
	}

	@Override
	public int compareTo(Patient o) {
		// TODO Auto-generated method stub
		return this.name.compareToIgnoreCase(o.name);
	}

	public void addMedication(Medication m) {
		this.medication.add(m);
	}

	public void addTreatment(Treatment t) {
		this.treatment.add(t);
	}

	public void addSymptom(Symptom s) {
		this.Sympotoms.add(s);
	}

	public MyDLinkedLest<Treatment> getTreatment() {
		return treatment;
	}

	public void setTreatment(MyDLinkedLest<Treatment> treatment) {
		this.treatment = treatment;
	}

	public MyDLinkedLest<Medication> getMedication() {
		return medication;
	}

	public void setMedication(MyDLinkedLest<Medication> medication) {
		this.medication = medication;
	}

	public MyDLinkedLest<Symptom> getSympotoms() {
		return Sympotoms;
	}

	public void setSympotoms(MyDLinkedLest<Symptom> sympotoms) {
		Sympotoms = sympotoms;
	}

}
