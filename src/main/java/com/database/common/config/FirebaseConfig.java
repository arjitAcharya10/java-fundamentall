package com.database.common.config;


import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.io.IOException;
import java.io.FileInputStream;


@Configuration
public class FirebaseConfig {

    @Bean
    public FirebaseApp firebaseApp() throws IOException {
        String credentialsPath = "C:\\Users\\Lenovo\\Downloads\\database-426a3-firebase-adminsdk-fbsvc-2eb6c7e4a4.json";
        try (FileInputStream serviceAccount = new FileInputStream(credentialsPath)) {
            FirebaseOptions options = FirebaseOptions.builder() //	Starts Firebase configuration
                    .setCredentials(GoogleCredentials.fromStream(serviceAccount)) //Loads service account credentials
                    .setProjectId("database-426a3")
                    .build();
            return FirebaseApp.initializeApp(options);
        }
    }
}

