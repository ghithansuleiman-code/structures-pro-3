package application;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class Main extends Application {

	private MyDLinkedLest<Patient> patients;
	private MyDLinkedLest<Condition> conditions;

	private Scanner scan;

	private Stage stage;
	private HomeScene home;
	private ConditionsScene condition;
	private MedicationsScene mediction;
	private PatientsScene patient;
	private SideButtons side;
	private AddScene add;
	private TreatmentsScene treatment;

	@Override
	public void start(Stage primaryStage) {
		primaryStage.setScene(new Scene(new Pane(), 722, 300));
		stage = primaryStage;
		stage.show();
		home();
	}

	public void home() {
		side = new SideButtons();
		home = new HomeScene(stage);

		BorderPane root = new BorderPane();
		root.setLeft(side.getMainLeft());
		root.setCenter(home.getContent());

		side.getBtOpenFile().setOnAction(e -> fileForm(fileChooser()));

		side.getBtSaveFile().setOnAction(e -> {
			FileChooser chooser = new FileChooser();
			chooser.setTitle("Save File");

			File file = chooser.showSaveDialog(stage);
			if (file != null)
				System.out.println("Saving: " + file.getAbsolutePath());
		});

		side.getBtHome().setOnAction(e -> home());
		side.getBtPatients().setOnAction(e -> patient());
		side.getBtConditions().setOnAction(e -> condition());
		side.getBtTreatments().setOnAction(e -> treatment());
		side.getBtMedications().setOnAction(e -> mediction());
		side.getBtAdd().setOnAction(e -> add());
		stage.setScene(new Scene(root, 950, 550));

	}

	public void condition() {
		side = new SideButtons();
		condition = new ConditionsScene(stage);

		BorderPane root = new BorderPane();
		root.setLeft(side.getMainLeft());
		root.setCenter(condition.getContent());

		side.getBtOpenFile().setOnAction(e -> fileForm(fileChooser()));

		side.getBtSaveFile().setOnAction(e -> {
			FileChooser chooser = new FileChooser();
			chooser.setTitle("Save File");

			File file = chooser.showSaveDialog(stage);
			if (file != null)
				System.out.println("Saving: " + file.getAbsolutePath());
		});

		side.getBtHome().setOnAction(e -> home());
		side.getBtPatients().setOnAction(e -> patient());
		side.getBtConditions().setOnAction(e -> condition());
		side.getBtTreatments().setOnAction(e -> treatment());
		side.getBtMedications().setOnAction(e -> mediction());
		side.getBtAdd().setOnAction(e -> add());
		stage.setScene(new Scene(root, 950, 550));
	}

	public void mediction() {

		side = new SideButtons();
		mediction = new MedicationsScene(stage);

		BorderPane root = new BorderPane();
		root.setLeft(side.getMainLeft());
		root.setCenter(mediction.getContent());

		side.getBtOpenFile().setOnAction(e -> fileForm(fileChooser()));

		side.getBtSaveFile().setOnAction(e -> {
			FileChooser chooser = new FileChooser();
			chooser.setTitle("Save File");

			File file = chooser.showSaveDialog(stage);
			if (file != null)
				System.out.println("Saving: " + file.getAbsolutePath());
		});

		side.getBtHome().setOnAction(e -> home());
		side.getBtPatients().setOnAction(e -> patient());
		side.getBtConditions().setOnAction(e -> condition());
		side.getBtTreatments().setOnAction(e -> treatment());
		side.getBtMedications().setOnAction(e -> mediction());
		side.getBtAdd().setOnAction(e -> add());
		stage.setScene(new Scene(root, 950, 550));

	}

	public void patient() {

		side = new SideButtons();
		patient = new PatientsScene(stage);

		BorderPane root = new BorderPane();
		root.setLeft(side.getMainLeft());
		root.setCenter(patient.getContent());

		side.getBtOpenFile().setOnAction(e -> fileForm(fileChooser()));

		side.getBtSaveFile().setOnAction(e -> {
			FileChooser chooser = new FileChooser();
			chooser.setTitle("Save File");

			File file = chooser.showSaveDialog(stage);
			if (file != null)
				System.out.println("Saving: " + file.getAbsolutePath());
		});

		side.getBtHome().setOnAction(e -> home());
		side.getBtPatients().setOnAction(e -> patient());
		side.getBtConditions().setOnAction(e -> condition());
		side.getBtTreatments().setOnAction(e -> treatment());
		side.getBtMedications().setOnAction(e -> mediction());
		side.getBtAdd().setOnAction(e -> add());
		stage.setScene(new Scene(root, 950, 550));

	}

	public void add() {

		side = new SideButtons();
		add = new AddScene(stage);

		BorderPane root = new BorderPane();
		root.setLeft(side.getMainLeft());
		root.setCenter(add.getContent());

		side.getBtOpenFile().setOnAction(e -> fileForm(fileChooser()));

		side.getBtSaveFile().setOnAction(e -> {
			FileChooser chooser = new FileChooser();
			chooser.setTitle("Save File");

			File file = chooser.showSaveDialog(stage);
			if (file != null)
				System.out.println("Saving: " + file.getAbsolutePath());
		});

		side.getBtHome().setOnAction(e -> home());
		side.getBtPatients().setOnAction(e -> patient());
		side.getBtConditions().setOnAction(e -> condition());
		side.getBtTreatments().setOnAction(e -> treatment());
		side.getBtMedications().setOnAction(e -> mediction());
		side.getBtAdd().setOnAction(e -> add());
		stage.setScene(new Scene(root, 950, 550));

	}

	public void treatment() {

		side = new SideButtons();
		treatment = new TreatmentsScene(stage);

		BorderPane root = new BorderPane();
		root.setLeft(side.getMainLeft());
		root.setCenter(treatment.getContent());

		side.getBtOpenFile().setOnAction(e -> fileForm(fileChooser()));

		side.getBtSaveFile().setOnAction(e -> {
			FileChooser chooser = new FileChooser();
			chooser.setTitle("Save File");

			File file = chooser.showSaveDialog(stage);
			if (file != null)
				System.out.println("Saving: " + file.getAbsolutePath());
		});

		side.getBtHome().setOnAction(e -> home());
		side.getBtPatients().setOnAction(e -> patient());
		side.getBtConditions().setOnAction(e -> condition());
		side.getBtTreatments().setOnAction(e -> treatment());
		side.getBtMedications().setOnAction(e -> mediction());
		side.getBtAdd().setOnAction(e -> add());
		stage.setScene(new Scene(root, 950, 550));

	}

	public String fileChooser() {
		try {
			return new FileChooser().showOpenDialog(stage).getPath();
		} catch (NullPointerException ne) {
			return null;
		}
	}

	public void fileForm(String filrBath) {

		try {
			File f = new File(filrBath);
			int n = 0;
			try {
				scan = new Scanner(f);

				if (!scan.hasNextLine()) {

					System.out.println("empty file");
					return;
				}
				String line = scan.nextLine().trim();

				if (line.contains("|")) {
					readCondition(filrBath);
					return;
				}

				String[] parts = line.split(",");

				if (parts.length == 4) {

					readPatients(filrBath);

				} else if (parts.length == 5 && (parts[0].startsWith("T") || parts[0].startsWith("t"))) {

					readTreatments(filrBath);

				} else if (parts.length == 5 && (parts[0].startsWith("M") || parts[0].startsWith("m"))) {

					readMedications(filrBath);

				} else {
					System.out.println("تتخوثش");
				}

			} catch (FileNotFoundException fe) {
				try (PrintWriter output = new PrintWriter(f)) {
					output.println();
				} catch (FileNotFoundException fee) {
					fee.printStackTrace();
				}
			}

		} catch (NullPointerException e) {
			System.out.println("اذا بتعيدها بط*خك");
		}

	}

	public void readCondition(String fileBath) {
		try {

			File f = new File(fileBath);

			try {
				scan = new Scanner(f);

				if (!scan.hasNextLine())
					return;
				scan.nextLine();

				while (scan.hasNextLine()) {
					int tid = 1;
					int mid = 1;
					String line = scan.nextLine().trim();

					String[] parts = line.split("\\|");
					Condition c = new Condition(parts[0].trim());
					conditions.add(c);

					String[] treatmentsArr = parts[1].split(",");
					String[] medsArr = parts[2].split(",");

					for (String t : treatmentsArr)
						c.getRecommendedTreatment().add(new Treatment(tid++, t.trim()));
					for (String m : medsArr)
						c.getRecommendedMedication().add(new Medication(mid++, m.trim()));

				}

			} catch (FileNotFoundException e) {
				System.out.println("شو اسويلك يعني");
			}
		} catch (NullPointerException e) {
			System.out.println("اذا بتعيدها بط*خك");
		}

	}

	public void readPatients(String fileBath) {
		try {

			File f = new File(fileBath);

			try {
				scan = new Scanner(f);

				if (!scan.hasNextLine())
					return;
				scan.nextLine();

				while (scan.hasNextLine()) {

					String line = scan.nextLine().trim();

					String[] parts = line.split(",");
					patients.add(new Patient(Integer.parseInt(parts[0].trim()), parts[1].trim(),
							Integer.parseInt(parts[2].trim()), parts[3].trim()));

				}

			} catch (FileNotFoundException e) {
				System.out.println("شو اسويلك يعني");
			}
		} catch (NullPointerException e) {
			System.out.println("اذا بتعيدها بط*خك");
		}
	}

	public void readTreatments(String fileBath) {
		try {

			File f = new File(fileBath);

			try {
				scan = new Scanner(f);

				if (!scan.hasNextLine())
					return;
				scan.nextLine();
				DNode<Patient> findP = patients.dummyHead.next;

				while (scan.hasNextLine()) {

					String line = scan.nextLine().trim();

					String[] parts = line.split(",");

					if (Integer.parseInt(parts[1].trim()) != findP.data.getID())
						findP = findP.next;

					findP.data.addTreatment(new Treatment(Integer.parseInt((parts[0].trim()).substring(1)),
							parts[2].trim(), parts[3].trim(), parts[4].trim()));

				}

			} catch (FileNotFoundException e) {
				System.out.println("شو اسويلك يعني");
			}
		} catch (NullPointerException e) {
			System.out.println("اذا بتعيدها بط*خك");
		}
	}

	public void readMedications(String fileBath) {
		try {

			File f = new File(fileBath);

			try {
				scan = new Scanner(f);

				if (!scan.hasNextLine())
					return;
				scan.nextLine();
				DNode<Patient> findP = patients.dummyHead.next;

				while (scan.hasNextLine()) {

					String line = scan.nextLine().trim();

					String[] parts = line.split(",");

					if (Integer.parseInt(parts[1].trim()) != findP.data.getID())
						findP = findP.next;
					findP.data.addMedication(new Medication(Integer.parseInt((parts[0].trim()).substring(1)),
							parts[2].trim(), parts[3].trim(), parts[4].trim()));
				}

			} catch (FileNotFoundException e) {
				System.out.println("شو اسويلك يعني");
			}
		} catch (NullPointerException e) {
			System.out.println("اذا بتعيدها بط*خك");
		}
	}
	
	
	
	
	public static void main(String[] args) {
		launch(args);
	}
}
