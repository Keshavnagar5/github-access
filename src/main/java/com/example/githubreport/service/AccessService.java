package com.example.githubreport.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.githubreport.client.GithubClient;
import com.example.githubreport.model.Collaborator;
import com.example.githubreport.model.Repo;

@Service
public class AccessService {

    @Autowired
    private GithubClient githubClient;

    public Map<String, List<Map<String, String>>> generateReport(String org) {

        List<Repo> repos = githubClient.getRepos(org);
        if (repos == null) return new HashMap<>();

        Map<String, List<Map<String, String>>> result = new HashMap<>();

        for (Repo repo : repos) {
            List<Collaborator> users =
                    githubClient.getCollaborators(org, repo.getName());

            if (users == null) continue;

            for (Collaborator user : users) {
                result.putIfAbsent(user.getLogin(), new ArrayList<>());

                String permission = "read";
                if (user.getPermissions() != null) {
                    if (Boolean.TRUE.equals(user.getPermissions().get("admin")))
                        permission = "admin";
                    else if (Boolean.TRUE.equals(user.getPermissions().get("push")))
                        permission = "write";
                }

                Map<String, String> repoInfo = new HashMap<>();
                repoInfo.put("repo", repo.getName());
                repoInfo.put("permission", permission);

                result.get(user.getLogin()).add(repoInfo);
            }
        }

        return result;
    }
}