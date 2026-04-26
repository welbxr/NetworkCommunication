package com.example.client;

import java.io.*;
import java.net.*;

public class Client {
    public static void main(String[] args) {
        String host = System.getenv().getOrDefault("SERVER_HOST", "server");
        int port = Integer.parseInt(System.getenv().getOrDefault("SERVER_PORT", "5000"));

        try (
            Socket socket = new Socket(host, port);
            BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true)
        ) {
            System.out.println("Connected to server");

            String userInput;
            while ((userInput = input.readLine()) != null) {
                out.println(userInput);
                System.out.println(in.readLine());
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
