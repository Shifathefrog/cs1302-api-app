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
 * Clinical Research Explorer.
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
        searchField.setOnAction(e -> searchButton.fire());

        Button searchButton = new Button("Search");

        Label trialTitle = new Label("Title: ");
        Label trialStatus = new Label("Status: ");
        Label trialType = new Label("Study Type: ");

        Label reaction = new Label("Reaction: ");
        Label serious = new Label("Serious: ");

        Gson gson = new GsonBuilder().create();

        searchButton.setOnAction(event -> {

                try {

                    String query = searchField.getText().trim();

                    if (query.isEmpty()) {
                        trialTitle.setText("Please enter a search term.");
                        return;
                    }

                    String trialJson =
                        ClinicalTrialsClient.search(query);

                    TrialResponse trialResponse =
                        gson.fromJson(
                            trialJson,
                            TrialResponse.class
                        );

                    trialTitle.setText(
                        "Latest Clinical Trial: "
                        + trialResponse.studies[0]
                        .protocolSection
                        .identificationModule
                        .briefTitle
                    );

                    trialStatus.setText(
                        "Clinical Trial Status: "
                        + trialResponse.studies[0]
                        .protocolSection
                        .statusModule
                        .overallStatus
                    );

                    trialType.setText(
                        "Clinical Trial Study Type: "
                        + trialResponse.studies[0]
                        .protocolSection
                        .designModule
                        .studyType
                    );
                    String fdaJson =
                        OpenFDAClient.search(query);

                    FDAResponse fdaResponse =
                        gson.fromJson(
                            fdaJson,
                            FDAResponse.class
                        );

                    reaction.setText(
                        "Reported Side Effect: "
                        + fdaResponse.results[0]
                        .patient
                        .reaction[0]
                        .reactionmeddrapt
                    );

                    String seriousText = fdaResponse.results[0].serious.equals("1") ?"Yes" : "No";
                    serious.setText(
                        "Serious Adverse Event: "
                        + seriousText
                    );

                } catch (Exception e) {
                    e.printStackTrace();
                    trialTitle.setText("Unable to retrieve data.");
                }

            });

        root.setSpacing(15);
        root.setPadding(new Insets(15));

        //setup scene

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


        scene = new Scene(root,800,500);

        // setup stage
        stage.setTitle("Clinical Research Explorer");
        stage.setScene(scene);
        stage.setOnCloseRequest(event -> Platform.exit());
        stage.sizeToScene();
        stage.show();

    } // start

} // ApiApp
