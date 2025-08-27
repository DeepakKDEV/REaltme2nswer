package com.example.Speak2Answer.service;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Service;
import java.io.IOException;


@Service
public class VoiceAssistantService {

    public String fetchAnswerFromWeb(String query) {
        try {
            String baseUrl = "https://www.geeksforgeeks.org/java/java/";
            Document doc = Jsoup.connect(baseUrl)
                    .userAgent("Mozilla/5.0")
                    .timeout(5000)
                    .get();

            Elements paragraphs = doc.select("div.text p");
            String keyword = query.split(" ")[query.split(" ").length - 1];

            for (Element p : paragraphs) {
                if(p.text().toLowerCase().contains(keyword.toLowerCase()))
                    return p.text();
            }

            return "No relevant answer found for: " + query;

        } catch (IOException e) {
            return "Error fetching answer: " + e.getMessage();
        }
    }
}



