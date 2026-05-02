package application;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class MedicationsScene {

	private Scene scene;
	private HBox content;
	private TableView table;

	public MedicationsScene(Stage window) {

		table = new TableView();
		table.getColumns().add(new TableColumn("Name"));
		table.getColumns().add(new TableColumn("Medication"));
		table.getColumns().add(new TableColumn("Frequency"));
		table.getColumns().add(new TableColumn("Last Refill"));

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
