package com.example.githubreport.client;

import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import com.example.githubreport.model.Collaborator;
import com.example.githubreport.model.Repo;

@Service
public class GithubClient {

    private final WebClient webClient;

    @Autowired
    public GithubClient(WebClient webClient) {
        this.webClient = webClient;
    }

    public List<Repo> getRepos(String org) {
        try {
            return webClient.get()
                    .uri("/orgs/{org}/repos", org)
                    .retrieve()
                    .bodyToFlux(Repo.class)
                    .collectList()
                    .block();
        } catch (WebClientResponseException e) {
            System.out.println("Error fetching repos: " + e.getMessage());
            return Collections.emptyList();
        }
    }

    public List<Collaborator> getCollaborators(String org, String repo) {
        try {
            return webClient.get()
                    .uri("/repos/{org}/{repo}/contributors", org, repo)
                    .retrieve()
                    .bodyToFlux(Collaborator.class)
                    .collectList()
                    .block();
        } catch (WebClientResponseException e) {
            System.out.println("Error fetching collaborators: " + e.getMessage());
            return Collections.emptyList();
        }
    }
}