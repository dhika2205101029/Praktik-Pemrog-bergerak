package com.example.praktik.modul8;

import java.util.List;

public class ApiResponse {
    private String message;
    private List<UserData> data;

    public String getMessage() { return message; }
    public List<UserData> getData() { return data; }

    // Inner class untuk tiap objek
    public static class UserData {
        private String name;
        private int age;

        public String getName() { return name; }
        public int getAge() { return age; }
    }
}
