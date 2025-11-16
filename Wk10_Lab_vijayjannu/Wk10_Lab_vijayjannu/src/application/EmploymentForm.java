package application;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.paint.Color;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class EmploymentForm extends VBox {

    private TextField tfFullName, tfCurrentAddress, tfContactNumber, tfEmail,
            tfHighestEducation, tfDesiredPosition, tfDesiredSalary, tfExplainIfYes;
    private DatePicker dpDateAvailable;
    private RadioButton rbGenderMale, rbGenderFemale, rbGenderOther;
    private RadioButton rbAuthYes, rbAuthNo;
    private RadioButton rbRelYes, rbRelNo;
    private TextArea taTerms;
    private Pane signatureBox;

    public EmploymentForm() {
        setPadding(new Insets(16));
        setSpacing(12);
        setStyle("-fx-background-color: white;");
        setFillWidth(true);
        setMaxWidth(Double.MAX_VALUE);

        VBox card = new VBox(14);
        card.setPadding(new Insets(18));
        card.setStyle("-fx-border-color: black; -fx-border-width: 1;");
        card.setFillWidth(true);
        card.prefWidthProperty().bind(widthProperty().subtract(32));

        getChildren().add(buildHeader());
        card.getChildren().addAll(
                buildSectionPersonalInfo(),
                buildSectionEmploymentEligibility(),
                buildSignatureAndTerms(),
                buildButtons()
        );

        getChildren().add(card);
        VBox.setVgrow(card, Priority.ALWAYS);
    }

    // ----------------------------------------------------------
    //  HEADER
    // ----------------------------------------------------------
    private HBox buildHeader() {
        HBox header = new HBox();
        header.setPadding(new Insets(0, 0, 8, 0));

        VBox left = new VBox(4);
        Region logo = new Region();
        logo.setPrefSize(30, 30);
        logo.setStyle("-fx-background-color: black;");
        Label company = new Label("John\nCompany");
        company.setFont(Font.font(11));
        left.getChildren().addAll(logo, company);

        StackPane titlePane = new StackPane();
        titlePane.setStyle("-fx-background-color: black;");
        titlePane.setPadding(new Insets(12));
        Label title = new Label("Employment Application");
        title.setTextFill(Color.WHITE);
        title.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        titlePane.getChildren().add(title);
        HBox.setHgrow(titlePane, Priority.ALWAYS);

        header.getChildren().addAll(left, titlePane);
        return header;
    }

    // ----------------------------------------------------------
    // PERSONAL INFO SECTION
    // ----------------------------------------------------------
    private VBox buildSectionPersonalInfo() {
        VBox section = new VBox(10);

        Label secLabel = new Label("Personal Information");
        secLabel.setStyle("-fx-background-color: black; -fx-text-fill: white; -fx-padding: 6;");
        section.getChildren().add(secLabel);

        GridPane gp = new GridPane();
        gp.setHgap(16);
        gp.setVgap(8);

        ColumnConstraints c1 = new ColumnConstraints();
        c1.setPercentWidth(50);
        c1.setHgrow(Priority.ALWAYS);
        ColumnConstraints c2 = new ColumnConstraints();
        c2.setPercentWidth(50);
        c2.setHgrow(Priority.ALWAYS);
        gp.getColumnConstraints().addAll(c1, c2);

        Label lblFullName = new Label("Full Name");
        tfFullName = new TextField();
        gp.add(new VBox(4, lblFullName, tfFullName), 0, 0);

        Label lblAddress = new Label("Current Address");
        tfCurrentAddress = new TextField();
        gp.add(new VBox(4, lblAddress, tfCurrentAddress), 0, 1, 2, 1);

        Label lblContact = new Label("Contact Number");
        tfContactNumber = new TextField();
        gp.add(new VBox(4, lblContact, tfContactNumber), 0, 2);

        Label lblEmail = new Label("Email Address");
        tfEmail = new TextField();
        gp.add(new VBox(4, lblEmail, tfEmail), 1, 2);

        Label lblEdu = new Label("Highest Educational Attainment");
        tfHighestEducation = new TextField();
        gp.add(new VBox(4, lblEdu, tfHighestEducation), 0, 3);

        Label lblGender = new Label("Gender");
        rbGenderMale = new RadioButton("Male");
        rbGenderFemale = new RadioButton("Female");
        rbGenderOther = new RadioButton("Other");

        ToggleGroup tg = new ToggleGroup();
        rbGenderMale.setToggleGroup(tg);
        rbGenderFemale.setToggleGroup(tg);
        rbGenderOther.setToggleGroup(tg);

        gp.add(new VBox(4, lblGender, new HBox(10, rbGenderMale, rbGenderFemale, rbGenderOther)), 1, 3);

        section.getChildren().add(gp);
        return section;
    }

    // ----------------------------------------------------------
    // EMPLOYMENT ELIGIBILITY SECTION
    // ----------------------------------------------------------
    private VBox buildSectionEmploymentEligibility() {
        VBox section = new VBox(10);

        Label sec = new Label("Employment Eligibility");
        sec.setStyle("-fx-background-color: black; -fx-text-fill: white; -fx-padding: 6;");
        section.getChildren().add(sec);

        GridPane gp = new GridPane();
        gp.setHgap(16);
        gp.setVgap(10);

        ColumnConstraints c1 = new ColumnConstraints();
        c1.setPercentWidth(40);
        c1.setHgrow(Priority.ALWAYS);
        ColumnConstraints c2 = new ColumnConstraints();
        c2.setPercentWidth(30);
        c2.setHgrow(Priority.ALWAYS);
        ColumnConstraints c3 = new ColumnConstraints();
        c3.setPercentWidth(30);
        c3.setHgrow(Priority.ALWAYS);
        gp.getColumnConstraints().addAll(c1, c2, c3);

        Label lblDate = new Label("Date Available");
        dpDateAvailable = new DatePicker();
        gp.add(new VBox(4, lblDate, dpDateAvailable), 0, 0);

        Label lblPos = new Label("Desired Position");
        tfDesiredPosition = new TextField();
        gp.add(new VBox(4, lblPos, tfDesiredPosition), 2, 0);

        Label lblSalary = new Label("Desired Salary");
        tfDesiredSalary = new TextField();
        gp.add(new VBox(4, lblSalary, tfDesiredSalary), 0, 1, 3, 1);

        Label lblAuth = new Label("Authorized to work in country?");
        rbAuthYes = new RadioButton("Yes");
        rbAuthNo = new RadioButton("No");
        ToggleGroup tgAuth = new ToggleGroup();
        rbAuthYes.setToggleGroup(tgAuth);
        rbAuthNo.setToggleGroup(tgAuth);
        gp.add(new VBox(4, lblAuth, new HBox(10, rbAuthYes, rbAuthNo)), 0, 2, 3, 1);

        Label lblRel = new Label("Relatives in company?");
        rbRelYes = new RadioButton("Yes");
        rbRelNo = new RadioButton("No");
        ToggleGroup tgRel = new ToggleGroup();
        rbRelYes.setToggleGroup(tgRel);
        rbRelNo.setToggleGroup(tgRel);
        gp.add(new VBox(4, lblRel, new HBox(10, rbRelYes, rbRelNo)), 0, 3, 3, 1);

        Label lblExplain = new Label("If yes, explain further");
        tfExplainIfYes = new TextField();
        gp.add(new VBox(4, lblExplain, tfExplainIfYes), 0, 4, 3, 1);

        section.getChildren().add(gp);
        return section;
    }

    // ----------------------------------------------------------
    // TERMS & SIGNATURE SECTION
    // ----------------------------------------------------------
    private VBox buildSignatureAndTerms() {
        VBox box = new VBox(10);

        HBox row = new HBox(12);

        taTerms = new TextArea("By submitting this application, you agree...");
        taTerms.setWrapText(true);
        taTerms.setPrefRowCount(3);

        VBox sign = new VBox(4);
        Label lbl = new Label("Applicant's Signature");
        signatureBox = new Pane();
        signatureBox.setPrefSize(150, 80);
        signatureBox.setStyle("-fx-border-color: black;");
        sign.getChildren().addAll(lbl, signatureBox);

        row.getChildren().addAll(taTerms, sign);
        box.getChildren().add(row);

        return box;
    }

    // ----------------------------------------------------------
    // BUTTONS
    // ----------------------------------------------------------
    private HBox buildButtons() {
        HBox hb = new HBox(10);

        Button btnSubmit = new Button("Submit");
        Button btnRead = new Button("Read");
        Button btnClear = new Button("Clear");

        btnSubmit.setOnAction(e -> insertRecord());
        btnRead.setOnAction(e -> readRecords());
        btnClear.setOnAction(e -> clearForm());

        hb.getChildren().addAll(btnSubmit, btnRead, btnClear);
        return hb;
    }

    // ----------------------------------------------------------
    // JDBC: INSERT
    // ----------------------------------------------------------
    private void insertRecord() {
        try (Connection con = DatabaseConnection.getConnection()) {

            String sql = "INSERT INTO applications(" +
                    "firstname,current_address,contact_number,email,highest_education,gender," +
                    "date_available,desired_position,desired_salary,authorized,relatives,relatives_explain,comments)" +
                    " VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, tfFullName.getText());
            ps.setString(2, tfCurrentAddress.getText());
            ps.setString(3, tfContactNumber.getText());
            ps.setString(4, tfEmail.getText());
            ps.setString(5, tfHighestEducation.getText());

            String gender = rbGenderMale.isSelected() ? "Male" :
                            rbGenderFemale.isSelected() ? "Female" : "Other";
            ps.setString(6, gender);

            if (dpDateAvailable.getValue() != null)
                ps.setDate(7, Date.valueOf(dpDateAvailable.getValue()));
            else
                ps.setDate(7, null);

            ps.setString(8, tfDesiredPosition.getText());
            ps.setString(9, tfDesiredSalary.getText());

            ps.setString(10, rbAuthYes.isSelected() ? "Yes" : "No");
            ps.setString(11, rbRelYes.isSelected() ? "Yes" : "No");
            ps.setString(12, tfExplainIfYes.getText());
            ps.setString(13, taTerms.getText());

            ps.executeUpdate();

            showAlert(Alert.AlertType.INFORMATION, "Success", "Record Inserted");

        } catch (Exception ex) {
            showAlert(Alert.AlertType.ERROR, "Insert Error", ex.getMessage());
        }
    }

    // ----------------------------------------------------------
    // JDBC: READ ALL
    // ----------------------------------------------------------
    private void readRecords() {
        try (Connection con = DatabaseConnection.getConnection()) {

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM applications");

            StringBuilder sb = new StringBuilder();

            while (rs.next()) {
                sb.append("Name: ").append(rs.getString("firstname")).append("\n")
                        .append("Contact: ").append(rs.getString("contact_number")).append("\n")
                        .append("Email: ").append(rs.getString("email")).append("\n")
                        .append("Position: ").append(rs.getString("desired_position")).append("\n")
                        .append("------------------------------------------------\n");
            }

            taTerms.setText(sb.toString());

        } catch (Exception ex) {
            showAlert(Alert.AlertType.ERROR, "Read Error", ex.getMessage());
        }
    }

    private void clearForm() {
        tfFullName.clear();
        tfCurrentAddress.clear();
        tfContactNumber.clear();
        tfEmail.clear();
        tfHighestEducation.clear();
        tfDesiredPosition.clear();
        tfDesiredSalary.clear();
        tfExplainIfYes.clear();
        dpDateAvailable.setValue(null);
        rbGenderMale.setSelected(true);
        rbAuthYes.setSelected(false);
        rbRelYes.setSelected(false);
    }

    private void showAlert(Alert.AlertType type, String h, String m) {
        Alert a = new Alert(type);
        a.setHeaderText(h);
        a.setContentText(m);
        a.show();
    }
}
