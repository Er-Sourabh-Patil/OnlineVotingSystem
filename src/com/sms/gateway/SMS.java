package com.sms.gateway;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLEncoder;
import javax.net.ssl.HttpsURLConnection;

public class SMS {
    
    // Static method to send an SMS
    public static void sendSms(String mobileNumber, String otp) {
        try {
            // Load API key from a secure location (e.g., environment variable or config file)
            String apiKey = System.getenv("1o2yOsASgKtO6H6ZhVeJEWTxN5hMuA5QThRmjfePctzwg28e3J7UhI4fCNzg");
            if (apiKey == null || apiKey.isEmpty()) {
                throw new IllegalArgumentException("API Key is not configured!");
            }

            // Construct API parameters
            String encodedOtp = URLEncoder.encode(otp, "UTF-8");
            String route = "otp";
            String apiUrl = String.format(
                "https://www.fast2sms.com/dev/voice?authorization=%s&variables_values=%s&route=%s&numbers=%s",
                apiKey, encodedOtp, route, mobileNumber
            );

            // Create a URL object
            URL url = new URL(apiUrl);

            // Open HTTPS connection
            HttpsURLConnection connection = (HttpsURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setRequestProperty("User-Agent", "Mozilla/5.0");
            connection.setRequestProperty("cache-control", "no-cache");

            System.out.println("Sending request to Fast2SMS...");

            // Get the response code
            int responseCode = connection.getResponseCode();
            System.out.println("Response Code: " + responseCode);

            // Read the response
            if (responseCode == 200) { // HTTP OK
                try (BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
                    StringBuilder response = new StringBuilder();
                    String line;
                    while ((line = reader.readLine()) != null) {
                        response.append(line);
                    }
                    System.out.println("Response: " + response);
                }
            } else {
                System.err.println("Failed to send SMS. HTTP Response Code: " + responseCode);
            }

        } catch (IllegalArgumentException e) {
            System.err.println("Configuration Error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("An error occurred while sending the SMS.");
            e.printStackTrace();
        }
    }
}
