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
          System.out.println(response.body());

          // TODO Parse response body and print out in readable format
        } 
        catch (Exception e)
        {
          System.err.println(e.getMessage());
        }

        scanner.close();
    }

}
