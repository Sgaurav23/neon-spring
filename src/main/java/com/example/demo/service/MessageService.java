package com.example.demo.service;

import org.springframework.stereotype.Service;
import java.util.List;
import com.example.demo.model.Message;
import com.example.demo.repository.MessageRepository;

@Service
public class MessageService {
    private final MessageRepository messageRepository;

    // Constructor-based dependency injection
    public MessageService(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }
    // Fetch all Messages
    public List<Message> getInbox(String sender, String receiver) {
    List<Message> direct = messageRepository.findBySenderAndReceiver(sender, receiver);
    List<Message> reverse = messageRepository.findBySenderAndReceiver(receiver, sender);

    // Ensure lists are not null
    if (direct == null) direct = new java.util.ArrayList<>();
    if (reverse == null) reverse = new java.util.ArrayList<>();

    direct.addAll(reverse);
    return direct;
}

    // Add a new Message
    public Message addMessage(Message Message) {
        return messageRepository.save(Message);
    }

    // Find Message by ID
    public Message getMessageById(Long id) {
        return messageRepository.findById(id).orElse(null);
    }

    // Delete a Message
    public void removeChat(String sender, String receiver) {
        List<Message> messages = getInbox(sender, receiver);
        messageRepository.deleteAll(messages);
    }
    public void removeUserMessages(String userId) {
        messageRepository.deleteBySenderOrReceiver(userId, userId);
    }
}