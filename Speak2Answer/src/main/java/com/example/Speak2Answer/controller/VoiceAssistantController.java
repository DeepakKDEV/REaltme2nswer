package com.example.Speak2Answer.controller;

import com.example.Speak2Answer.model.AnswerResponse;
import com.example.Speak2Answer.service.VoiceAssistantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/voice-assistant")
public class VoiceAssistantController {

    @Autowired
    private VoiceAssistantService voiceAssistantService;

    @GetMapping("/ask")
    public AnswerResponse askQuestion(@RequestParam String query) {
        String answer = voiceAssistantService.fetchAnswerFromWeb(query);
        return new AnswerResponse(query, answer);
    }
}
