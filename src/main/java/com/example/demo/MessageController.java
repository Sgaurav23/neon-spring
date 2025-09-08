package com.example.demo;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import java.util.*;
import com.example.demo.model.Message;
import com.example.demo.service.MessageService;

@CrossOrigin(origins = {"https://blackberry-ovel.onrender.com", "https://chat-famaly.netlify.app"}) // Allow express, React 
@RestController
@RequestMapping("/api/messages")
public class MessageController {

    @Autowired
    private MessageService messageService;

    @GetMapping("/inbox")
public ResponseEntity<List<Message>> getInbox(@RequestParam String user1, @RequestParam String user2) {
    return ResponseEntity.ok(messageService.getInbox(user1, user2));
}

    @GetMapping("/all")
    public ResponseEntity<List<Message>> getAllMessages() {
        List<Message> messages = messageService.getInbox("Admin", "Message");
        if(messages.isEmpty()){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(messages);
    }
    @PostMapping
    public ResponseEntity<Message> addMessage(@RequestBody Message message){
        Message newMessage = messageService.addMessage(message);
        return ResponseEntity.ok(newMessage);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Message> updateMessage(@PathVariable Long id, @RequestBody Message message){
        Message existingMessage = messageService.getMessageById(id);
        if(existingMessage == null){
            return ResponseEntity.notFound().build();
        }
        else{
            existingMessage.setSender(message.getSender());
            existingMessage.setContent(message.getContent());
            existingMessage.setTimeStamp(message.getTimeStamp());
            existingMessage.setId(message.getId());
            existingMessage = messageService.addMessage(existingMessage);
            return ResponseEntity.ok(existingMessage);
        }
    }
    @DeleteMapping("/remove")
    public ResponseEntity<Void> deleteChat(@RequestParam String sender, @RequestParam String receiver) {
        messageService.removeChat(sender, receiver);
        return ResponseEntity.noContent().build();
    }
    @DeleteMapping("/removeUserMessages/{userId}")
    public ResponseEntity<String> deleteUserMessages(@PathVariable String userId) {
        messageService.removeUserMessages(userId);
        return ResponseEntity.ok("Messages deleted for user: " + userId);

    }

    @ExceptionHandler(Exception.class)
        public ResponseEntity<String> handleError(Exception ex) {
        ex.printStackTrace(); // Log full error
        return ResponseEntity.status(500).body("Server error: " + ex.getMessage());
    }
}
