package com.github.parkerd21.githubuseractivity;

import java.util.Scanner;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.net.URI;
import java.net.URLEncoder;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.JsonNode;

public class App 
{
    private static final String PUSH_EVENT = "PushEvent";
    private static final String CREATE_EVENT = "CreateEvent";
    private static final String PUBLIC_EVENT = "PublicEvent";

    public static void main( String[] args )
    {
      System.out.println( "Please enter a GitHub username to view their recent activity:");

      Scanner scanner = new Scanner(System.in);
      String username = scanner.nextLine();

      HttpClient client = HttpClient.newHttpClient();

      String encodedUsername = URLEncoder.encode(username, StandardCharsets.UTF_8).replace("+", "%20");
      String url = String.format("https://api.github.com/users/%s/events/public", encodedUsername);

      HttpRequest request = HttpRequest.newBuilder()
        .uri(URI.create(url))
        .header("Accept", "application/vnd.github+json")
        .header("X-GitHub-Api-Version","2026-03-10")
        .GET()
        .build();

      try 
      {
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() != 200)
        {
          System.out.println("Error: Status " + response.statusCode() + " Unable to fetch activity for user " + username);
        }
        else 
          parseAndPrintJson(response.body());
      } 
      catch (Exception e)
      {
        System.err.println(e.getMessage());
      }

      scanner.close();
    }

    public static void parseAndPrintJson(String json)
    {
      ObjectMapper mapper = new ObjectMapper();
      if (json.isBlank())
      {
        System.out.println("Response body is blank. No activity to report");
        return;
      }
      JsonNode events = mapper.readTree(json);

      if (!events.isArray() || events.isEmpty())
      {
        System.out.println("No activity");
        return;
      }
      for (JsonNode event : events)
      {
        String type = event.get("type").asString();
        JsonNode repo = event.get("repo");
        String repoName = repo.get("name").asString();
        String createdAt = event.get("created_at").asString();

        switch (type) {
          case PUSH_EVENT:
            System.out.println("Pushed commit to " + repoName + " at " + createdAt);
            break;
          case CREATE_EVENT:
            System.out.println("Created event " + repoName + " at " + createdAt);
            break;
          case PUBLIC_EVENT:
            System.out.println("Public event " + repoName + " at " + createdAt);
            break;
          default:
            System.out.println(type + " " + repoName + " at " + createdAt);
        }
        System.out.println();
      }
    }
}
