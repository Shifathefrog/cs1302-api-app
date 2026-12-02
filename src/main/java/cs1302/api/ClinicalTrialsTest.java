package cs1302.api;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import cs1302.api.api.ClinicalTrialsClient;
import cs1302.api.model.trials.TrialResponse;

/**
 * Tests ClinicalTrials ApI.
 */
public class ClinicalTrialsTest {

    private static final Gson GSON =
        new GsonBuilder()
            .setPrettyPrinting()
            .create();

    public static void main(String[] args) {

        try {

            String json =
                ClinicalTrialsClient.search("diabetes");

            TrialResponse response =
                GSON.fromJson(
                    json,
                    TrialResponse.class
                );

            System.out.println(
                response.studies[0]
                    .protocolSection
                    .identificationModule
                    .briefTitle
            );

            System.out.println(
                response.studies[0]
                    .protocolSection
                    .statusModule
                    .overallStatus
            );

            System.out.println(
                response.studies[0]
                    .protocolSection
                    .designModule
                    .studyType
            );

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

}
