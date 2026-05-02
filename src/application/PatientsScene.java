package application;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class PatientsScene {

	private Scene scene;
	private VBox content;
	private TableView table;
	private Label title;
	private Button addPatient;
	private Button delete;
	private Button update;
	private Button search;

	public PatientsScene(Stage window) {

		title = new Label("Patients");
		title.setStyle("-fx-font-size: 22; -fx-font-weight: bold;");

		table = new TableView();
		table.setPrefWidth(600);
		table.getColumns().add(new TableColumn("ID"));
		table.getColumns().add(new TableColumn("Name"));
		table.getColumns().add(new TableColumn("Age"));
		table.getColumns().add(new TableColumn("Condition"));
		addPatient = new Button("Add Patient");
		delete = new Button("Delete");
		update = new Button("Update");
		search = new Button("Search");
		HBox buttons = new HBox(10, addPatient, delete, update, search);
		buttons.setAlignment(Pos.CENTER);

		content = new VBox(15, title, table, buttons);
		content.setPadding(new Insets(15));

	}

	public Scene getScene() {
		return scene;
	}

	public TableView getTable() {
		return table;
	}

	public void setTable(TableView table) {
		this.table = table;
	}

	public Label getTitle() {
		return title;
	}

	public void setTitle(Label title) {
		this.title = title;
	}

	public Button getAddPatient() {
		return addPatient;
	}

	public void setAddPatient(Button addPatient) {
		this.addPatient = addPatient;
	}

	public Button getDelete() {
		return delete;
	}

	public void setDelete(Button delete) {
		this.delete = delete;
	}

	public Button getUpdate() {
		return update;
	}

	public void setUpdate(Button update) {
		this.update = update;
	}

	public Button getSearch() {
		return search;
	}

	public void setSearch(Button search) {
		this.search = search;
	}

	public void setScene(Scene scene) {
		this.scene = scene;
	}

	public VBox getContent() {
		return content;
	}

	public void setContent(VBox content) {
		this.content = content;
	}

}
