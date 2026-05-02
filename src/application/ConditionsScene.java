package application;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class ConditionsScene {

	private Scene scene;
	private HBox content;
	private TableView table;

	public ConditionsScene(Stage window) {

		table = new TableView();
		table.getColumns().add(new TableColumn("Condition"));
		table.getColumns().add(new TableColumn("Patients"));
		table.getColumns().add(new TableColumn("Treatments"));
		table.getColumns().add(new TableColumn("Medications"));
		table.setPrefWidth(420);

		content = new HBox(20, table);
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

	public void setScene(Scene scene) {
		this.scene = scene;
	}

	public HBox getContent() {
		return content;
	}

	public void setContent(HBox content) {
		this.content = content;
	}

}
