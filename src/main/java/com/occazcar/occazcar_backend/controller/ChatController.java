package com.occazcar.occazcar_backend.controller;

import com.occazcar.occazcar_backend.dto.SendMessageRequest;
import com.occazcar.occazcar_backend.model.Conversation;
import com.occazcar.occazcar_backend.model.Message;
import com.occazcar.occazcar_backend.service.ChatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin(origins = "*")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping("/conversation/offre/{offreId}")
    public ResponseEntity<Conversation> getConversationByOffre(@PathVariable Long offreId) {
        try {
            return ResponseEntity.ok(chatService.getOrCreateConversationByOffre(offreId));
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/messages/{conversationId}")
    public ResponseEntity<List<Message>> getMessages(
            @PathVariable Long conversationId,
            @RequestHeader("User-Id") Long userId) {
        try {
            return ResponseEntity.ok(chatService.getMessages(conversationId, userId));
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("/messages")
    public ResponseEntity<Message> sendMessage(
            @RequestBody SendMessageRequest request,
            @RequestHeader("User-Id") Long userId) {
        try {
            return ResponseEntity.ok(
                    chatService.sendMessage(request.getConversationId(), userId, request.getContent())
            );
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}