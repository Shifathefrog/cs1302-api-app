# Deadline

Modify this file to satisfy a submission requirement related to the project
deadline. Please keep this file organized using Markdown. If you click on
this file in your GitHub repository website, then you will see that the
Markdown is transformed into nice-looking HTML.

## Part 1.1: App Description

> Please provide a friendly description of your app, including the
> primary functions available to users of the app. Be sure to describe
> exactly which two APIs you are using and how they relate to your
> custom components.

> **Also, include the GitHub `https` URL to your repository.**

    Clinical Research Explorer is a JavaFX application that allows users to search for a drug or medical condition and retrieve related information from two different public APIs.

The application uses the ClinicalTrials.gov API to retrieve information about clinical studies, including the study title, status, and study type. The application also uses the OpenFDA API to retrieve adverse drug event reports, including reported side effects and whether the event was classified as serious.

Users enter a search term into the text field and click the Search button. The application then sends requests to both APIs and displays the returned information in the graphical user interface.

GitHub Repository: https://github.com/Shifathefrog/cs1302-api-app

## Part 1.2: APIs

> For each RESTful JSON API that your app uses (at least two are
> required), include an example URL for a typical request made by your
> app as well as an example of a typical response in JSON. If you need
> to include additional notes (e.g., regarding API keys or rate
> limits), then you can do that below the URL/URI. Placeholders for
> this information are provided below. If your app uses more than two
> RESTful JSON APIs, then include them with similar formatting.

### API 1

```
https://clinicaltrials.gov/api/v2/studies?query.term=diabetes
```

```json
{
  "studies": [
    {
      "protocolSection": {
        "identificationModule": {
          "briefTitle": "Example Clinical Trial"
        },
        "statusModule": {
          "overallStatus": "COMPLETED"
        },
        "designModule": {
          "studyType": "OBSERVATIONAL"
        }
      }
    }
  ]
}
```
> Replace this line with notes (if needed) or remove it (if not needed).

### API 2

```
https://api.fda.gov/drug/event.json?search=patient.drug.medicinalproduct:aspirin&limit=1
```

```json
{
  "results": [
    {
      "serious": "1",
      "patient": {
        "reaction": [
          {
            "reactionmeddrapt": "Drug hypersensitivity"
          }
        ]
      }
    }
  ]
}
```

> Replace this line with notes (if needed) or remove it (if not needed).

## Part 2: New

> What is something new and/or exciting that you learned from working
> on this project?

Something new would be converting JSON into readable form for users, and the importance of clean user interface. I feel like majority of this project I spent trying to translate the information from the API into information the user can understand and work with, and then presenting it in a clean UI.

## Part 3: Retrospect

> If you could start the project over from scratch, what do
> you think you might do differently and why?

I think I would want to add another API into play, I kinda of thought that my project would be bigger but its pretty simple upon use, I think with more code or more working APIs I could develop an app with more for the user to explore.
