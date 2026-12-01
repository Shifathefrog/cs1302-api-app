package cs1302.api;

import cs1302.api.api.OpenFDAClient;

public class OpenFDATest {

    public static void main(String[] args) {

        try {
            String json =
                OpenFDAClient.search("aspirin");

            System.out.println(json);

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}
