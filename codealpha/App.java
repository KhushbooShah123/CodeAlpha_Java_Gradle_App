package com.codealpha;

import com.google.code.gson.Gson;

public class App {
    public static void main(String[] args) {
        System.out.println("=============================================");
        System.out.println("   CodeAlpha - DevOps Internship Task 3      ");
        System.out.println("=============================================");
        
        Gson gson = new Gson();
        DevOpsTask task = new DevOpsTask("Java CI/CD Pipeline", "Automated", "Gradle");
        String json = gson.toJson(task);
        
        System.out.println("Dependency Test (Gson JSON Output):");
        System.out.println(json);
        System.out.println("=============================================");
    }

    static class DevOpsTask {
        String taskName;
        String status;
        String buildTool;
        
        public DevOpsTask(String taskName, String status, String buildTool) {
            this.taskName = taskName;
            this.status = status;
            this.buildTool = buildTool;
        }
    }
}