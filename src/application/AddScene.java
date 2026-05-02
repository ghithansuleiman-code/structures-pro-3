package application;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class AddScene {

	private Scene scene;
	private HBox content;
	private TextField tfCName;
	private TextField taTreat;
	private TextField taMed;
	private Button cAddBtn;
	private TextField tfTID;
	private TextField tfType;
	private DatePicker dpStart;
	private DatePicker dpEnd;
	private Button tAddBtn;

	public AddScene(Stage window) {

		VBox formC = new VBox(10);
		formC.setPadding(new Insets(10));

		tfCName = new TextField();
		tfCName.setPromptText("Condition Name");
		tfCName.setMinWidth(300);

		taTreat = new TextField();
		taTreat.setPromptText("Treatment1,Treatment2,...");
		taTreat.setMinWidth(300);

		taMed = new TextField();
		taMed.setPromptText("Medications1,Medications2,...");
		taMed.setMinWidth(300);

		cAddBtn = new Button("Add Condition");
		cAddBtn.setPrefWidth(150);

		formC.getChildren().addAll(new Label("Condition Name:"), tfCName, new Label("Treatments:"), taTreat,
				new Label("Medications:"), taMed, cAddBtn);

		VBox formT = new VBox(10);
		formT.setPadding(new Insets(10));

		tfTID = new TextField();
		tfTID.setPromptText("Treatment ID");

		tfType = new TextField();
		tfType.setPromptText("Treatment Type");

		dpStart = new DatePicker();
		dpEnd = new DatePicker();

		tAddBtn = new Button("Add Treatment");
		tAddBtn.setPrefWidth(150);

		formT.getChildren().addAll(new Label("ID:"), tfTID, new Label("Type:"), tfType, new Label("Start Date:"),
				dpStart, new Label("End Date:"), dpEnd, tAddBtn);

		content = new HBox(20, formC, formT);
		content.setPadding(new Insets(15));

	}

	public Scene getScene() {
		return scene;
	}

	public Button getCAddBtn() {
		return cAddBtn;
	}

	public void setCAddBtn(Button addBtn) {
		this.cAddBtn = addBtn;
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

	public TextField getTfCName() {
		return tfCName;
	}

	public void setTfCName(TextField tfCName) {
		this.tfCName = tfCName;
	}

	public TextField getTaTreat() {
		return taTreat;
	}

	public void setTaTreat(TextField taTreat) {
		this.taTreat = taTreat;
	}

	public TextField getTaMed() {
		return taMed;
	}

	public void setTaMed(TextField taMed) {
		this.taMed = taMed;
	}

	public Button getcAddBtn() {
		return cAddBtn;
	}

	public void setcAddBtn(Button cAddBtn) {
		this.cAddBtn = cAddBtn;
	}

	public TextField getTfTID() {
		return tfTID;
	}

	public void setTfTID(TextField tfTID) {
		this.tfTID = tfTID;
	}

	public TextField getTfType() {
		return tfType;
	}

	public void setTfType(TextField tfType) {
		this.tfType = tfType;
	}

	public DatePicker getDpStart() {
		return dpStart;
	}

	public void setDpStart(DatePicker dpStart) {
		this.dpStart = dpStart;
	}

	public DatePicker getDpEnd() {
		return dpEnd;
	}

	public void setDpEnd(DatePicker dpEnd) {
		this.dpEnd = dpEnd;
	}

	public Button getTAddBtn() {
		return tAddBtn;
	}

	public void setTAddBtn(Button addTBtn) {
		this.tAddBtn = addTBtn;
	}

}
