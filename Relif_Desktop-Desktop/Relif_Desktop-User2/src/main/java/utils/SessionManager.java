package utils;

import java.util.HashMap;
import java.util.Map;

public class SessionManager {
    private static SessionManager instance;
    private Map<String, Object> sessionData;

    private SessionManager() {
        sessionData = new HashMap<>();
        System.out.println("Nouvelle instance de SessionManager créée.");
    }

    public static SessionManager getInstance() {
        if (instance == null) {
            instance = new SessionManager();
        }
        return instance;
    }

    public void setAttribute(String key, Object value) {
        sessionData.put(key, value);
        System.out.println("Attribut ajouté à la session : " + key + " = " + value);
    }

    public Object getAttribute(String key) {
        Object value = sessionData.get(key);
        System.out.println("Attribut récupéré de la session : " + key + " = " + value);
        return value;
    }

    public void removeAttribute(String key) {
        sessionData.remove(key);
        System.out.println("Attribut supprimé de la session : " + key);
    }

    public void clearSession() {
        sessionData.clear();
        System.out.println("Session vidée.");
    }

    public boolean containsAttribute(String key) {
        return sessionData.containsKey(key);
    }

    public Integer getUserId() {
        return (Integer) sessionData.get("userId");
    }

    public void setUserId(Integer userId) {
        sessionData.put("userId", userId);
        System.out.println("ID utilisateur défini dans la session : " + userId);
    }

    public String getUserEmail() {
        return (String) sessionData.get("userEmail");
    }

    public void setUserEmail(String userEmail) {
        sessionData.put("userEmail", userEmail);
        System.out.println("E-mail utilisateur défini dans la session : " + userEmail);
    }

    public void printSession() {
        System.out.println("Contenu de la session :");
        for (Map.Entry<String, Object> entry : sessionData.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
    }
}