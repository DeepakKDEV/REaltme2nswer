package com.example.Speak2Answer.configwebsockethandler;

import com.example.Speak2Answer.service.VoiceAssistantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

@Component
public class VoiceWebSocketHandler extends TextWebSocketHandler {

    @Autowired
    private VoiceAssistantService voiceAssistantService;

    @Override
    public void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        String query = message.getPayload();

        // Optional: send "Fetching..." typing effect
        String fetchingMsg = "Fetching answer for: " + query + "\n";
        for (char c : fetchingMsg.toCharArray()) {
            session.sendMessage(new TextMessage(String.valueOf(c)));
            Thread.sleep(20);
        }

        // Fetch real answer
        String finalAnswer = voiceAssistantService.fetchAnswerFromWeb(query);

        for (char c : finalAnswer.toCharArray()) {
            session.sendMessage(new TextMessage(String.valueOf(c)));
            Thread.sleep(20);
        }

        session.sendMessage(new TextMessage("\n"));
    }
}



