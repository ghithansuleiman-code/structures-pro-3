package application;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class TreatmentsScene {

	private Scene scene;
	private HBox content;

	public TreatmentsScene(Stage window) {

		TableView table = new TableView();
		table.getColumns().add(new TableColumn("Patient Name"));
		table.getColumns().add(new TableColumn("Condition"));
		table.getColumns().add(new TableColumn("Treatments"));
		table.getColumns().add(new TableColumn("Medications"));

		VBox form = new VBox(10);
		form.setPadding(new Insets(10));

		TextField tfID = new TextField();
		tfID.setPromptText("Treatment ID");

		TextField tfType = new TextField();
		tfType.setPromptText("Treatment Type");

		DatePicker dpStart = new DatePicker();
		DatePicker dpEnd = new DatePicker();

		Button addBtn = new Button("Add Treatment");
		addBtn.setPrefWidth(150);

		form.getChildren().addAll(new Label("ID:"), tfID, new Label("Type:"), tfType, new Label("Start Date:"), dpStart,
				new Label("End Date:"), dpEnd, addBtn);

		content = new HBox(20, table);
		content.setPadding(new Insets(15));

	}

	public Scene getScene() {
		return scene;
	}

	public HBox getContent() {
		return content;
	}

	public void setContent(HBox content) {
		this.content = content;
	}
}
