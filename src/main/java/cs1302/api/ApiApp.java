package cs1302.api;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.geometry.Insets;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import cs1302.api.api.ClinicalTrialsClient;
import cs1302.api.api.OpenFDAClient;
import cs1302.api.model.trials.TrialResponse;
import cs1302.api.model.fda.FDAResponse;

/**
 * Clinical Research for drugs and Medical conditons Explorer.
 */
public class ApiApp extends Application {
    Stage stage;
    Scene scene;
    VBox root;

    /**
     * Constructs an {@code ApiApp} object. This default (i.e., no argument)
     * constructor is executed in Step 2 of the JavaFX Application Life-Cycle.
     */
    public ApiApp() {
        root = new VBox();
    } // ApiApp

    /**
     * Helper method to translate FDAResponse.
     *
     * @param response the FDA response
     * @return "Yes" if serious, otherwise "No"
     */
    private String getSeriousText(FDAResponse response) {

        return response.results[0].serious.equals("1")
            ? "Yes"
            : "No";

    }

    /**
     * Helper method to show errors.
     *
     * @param trialTitle label used to display errors
     * @param e the excpetion that occured
     */
    private void showError(
        Label trialTitle,
        Exception e
    ) {

        e.printStackTrace();
        trialTitle.setText(
            "Unable to retrieve data."
        );

    }

    /**
     * Updates the clinical trial labels.
     *
     * @param response trial response
     * @param trialTitle title label
     * @param trialStatus status label
     * @param trialType type label
     */
    private void updateTrialLabels(
        TrialResponse response,
        Label trialTitle,
        Label trialStatus,
        Label trialType
    ) {

        trialTitle.setText(
            "Latest Clinical Trial: "
            + response.studies[0]
            .protocolSection
            .identificationModule
            .briefTitle
        );

        trialStatus.setText(
            "Clinical Trial Status: "
            + response.studies[0]
            .protocolSection
            .statusModule
            .overallStatus
        );

        trialType.setText(
            "Clinical Trial Study Type: "
            + response.studies[0]
            .protocolSection
            .designModule
            .studyType
        );

    }

    /**
     * Updates FDA labels.
     *
     * @param response FDA response
     * @param reaction reaction label
     * @param serious serious label
     */
    private void updateFdaLabels(
        FDAResponse response,
        Label reaction,
        Label serious
    ) {

        reaction.setText(
            "Reported Side Effect: "
            + response.results[0]
            .patient
            .reaction[0]
            .reactionmeddrapt
        );

        serious.setText(
            "Serious Adverse Event: "
            + getSeriousText(response)
        );

    }

    /**
     * Performs a search using both APIs and updates the GUI.
     *
     * @param query search term entered by the user
     * @param gson Gson parser
     * @param trialTitle label for trial title
     * @param trialStatus label for trial status
     * @param trialType label for study type
     * @param reaction label for adverse event
     * @param serious label for serious event status
     */
    private void performSearch(
        String query,
        Gson gson,
        Label trialTitle,
        Label trialStatus,
        Label trialType,
        Label reaction,
        Label serious
    ) {

        try {

            if (query.isEmpty()) {
                trialTitle.setText(
                    "Please enter a search term."
                );
                return;
            }

            String trialJson =
                ClinicalTrialsClient.search(query);

            TrialResponse trialResponse =
                gson.fromJson(
                    trialJson,
                    TrialResponse.class
                );
            updateTrialLabels(
                trialResponse,
                trialTitle,
                trialStatus,
                trialType
            );

            String fdaJson =
                OpenFDAClient.search(query);

            FDAResponse fdaResponse =
                gson.fromJson(
                    fdaJson,
                    FDAResponse.class
                );

            updateFdaLabels(
                fdaResponse,
                reaction,
                serious
            );

        } catch (Exception e) {

            showError(
                trialTitle,
                e
            );

        }

    }

    /**
     * Configures the root layout.
     *
     * @param heading heading label
     * @param searchField search field
     * @param searchButton search button
     * @param trialTitle trial title label
     * @param trialStatus trial status label
     * @param trialType trial type label
     * @param reaction reaction label
     * @param serious serious label
     */
    private void configureRoot(
        Label heading,
        TextField searchField,
        Button searchButton,
        Label trialTitle,
        Label trialStatus,
        Label trialType,
        Label reaction,
        Label serious
    ) {

        root.setSpacing(15);
        root.setPadding(new Insets(15));

        root.getChildren().addAll(
            heading,
            searchField,
            searchButton,
            trialTitle,
            trialStatus,
            trialType,
            reaction,
            serious
        );

    }

    /**
     * Configures and shows the stage.
     */
    private void setupStage() {

        scene = new Scene(root, 800, 500);

        stage.setTitle("Clinical Research Explorer");
        stage.setScene(scene);
        stage.setOnCloseRequest(event -> Platform.exit());
        stage.sizeToScene();
        stage.show();

    }

    /** {@inheritDoc} */
    @Override
    public void start(Stage stage) {

        this.stage = stage;

        // demonstrate how to load local asset using "file:resources/"
        // Image bannerImage = new Image("file:resources/readme-banner.png");
        // ImageView banner = new ImageView(bannerImage);
        // banner.setPreserveRatio(true);
        // banner.setFitWidth(640);

        // some labels to display information
        Label heading =
            new Label("Clinical Research Explorer");
        heading.setStyle(
            "-fx-font-size: 20px; -fx-font-weight: bold;"
        );

        TextField searchField = new TextField();

        searchField.setPromptText("Enter a condition or drug");

        Button searchButton = new Button("Search");

        searchField.setOnAction(e -> searchButton.fire());

        Label trialTitle = new Label("Title: ");
        Label trialStatus = new Label("Status: ");
        Label trialType = new Label("Study Type: ");

        Label reaction = new Label("Reaction: ");
        Label serious = new Label("Serious: ");

        Gson gson = new GsonBuilder().create();

        searchButton.setOnAction(event ->
                performSearch(
                    searchField.getText().trim(),
                    gson,
                    trialTitle,
                    trialStatus,
                    trialType,
                    reaction,
                    serious
                )
        );

        configureRoot(
            heading,
            searchField,
            searchButton,
            trialTitle,
            trialStatus,
            trialType,
            reaction,
            serious
        );

        setupStage();

    } // start

} // ApiApp
