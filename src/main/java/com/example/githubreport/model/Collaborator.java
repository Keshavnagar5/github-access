package com.example.githubreport.model;
import java.util.Map;

public class Collaborator {
    private String login;
    private Map<String, Boolean> permissions;

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public Map<String, Boolean> getPermissions() {
        return permissions;
    }

    public void setPermissions(Map<String, Boolean> permissions) {
        this.permissions = permissions;
    }
}