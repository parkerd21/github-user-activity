# GitHub User Activity

A small Java command-line application that retrieves the most recent public activity for a GitHub username.

The application calls the GitHub public events API and prints the event type, repository name, and event timestamp. It has special messages for push, create, and public events, and displays a generic `EventType repository at timestamp` message for other event types.

[Project url](https://roadmap.sh/projects/github-user-activity)

## Features

- Prompts for a GitHub username
- Fetches the user's public events from GitHub
- Supports GitHub-style usernames containing spaces or other URL-sensitive characters
- Reports common HTTP and network errors
- Uses Jackson to parse the GitHub API response

## Requirements

- Java 21 or newer
- Apache Maven
- An internet connection

## Getting the source

```bash
git clone https://github.com/parkerd21/github-user-activity.git
cd github-user-activity
```

## Run the application

Compile the project and run the `App` class with Maven:

```bash
mvn compile
mvn exec:java "-Dexec.mainClass=com.github.parkerd21.githubuseractivity.App"
```

Then enter a GitHub username when prompted:

```text
Please enter a GitHub username to view their recent activity:
octocat
Pushed commit to octocat/Hello-World at 2026-03-10T12:34:56Z
```

The example output depends on the user's current public activity.

## Build and test

Compile the project:

```bash
mvn compile
```

Run the test suite:

```bash
mvn test
```

Create the Maven build artifacts:

```bash
mvn package
```

## How it works

`App.java`:

1. Reads a username from standard input.
2. URL-encodes the username.
3. Sends a `GET` request to:
   `https://api.github.com/users/{username}/events/public`
4. Checks the HTTP status code.
5. Parses the JSON response with Jackson.
6. Prints each event's type, repository, and creation timestamp.

## API notes

- This endpoint only includes public events. Private activity is not available through this application.
- GitHub limits unauthenticated API requests. If the limit is reached, the API may return a `403` or `429` response.
- GitHub may return a `404` response for an unknown username or a `200` response with an empty event list.
- The application does not currently require or support a GitHub personal access token.
- The API requests a current GitHub API version header, but API behavior is controlled by GitHub.

## Project structure

```text
github-user-activity/
├── pom.xml
├── src/
│   ├── main/java/com/github/parkerd21/githubuseractivity/
│   │   └── App.java
│   └── test/java/com/github/parkerd21/githubuseractivity/
│       └── AppTest.java
└── target/             # Generated Maven build output
```

## Technologies

- Java 21
- Maven
- Java HTTP Client
- Jackson (`tools.jackson.core:jackson-databind`)
- JUnit Jupiter

## Troubleshooting

**`mvn` is not recognized**

Install Apache Maven and make sure `mvn` is available on your `PATH`.

**A Java 21 version is required**

Install JDK 21 or newer, then confirm the active version:

```bash
java -version
mvn -version
```

**The application reports an HTTP error**

Check that the username is valid and that the computer has internet access. Also verify whether GitHub's unauthenticated API rate limit has been reached.
