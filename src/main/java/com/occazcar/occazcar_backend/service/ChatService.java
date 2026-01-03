package com.occazcar.occazcar_backend.service;

import com.occazcar.occazcar_backend.model.*;
import com.occazcar.occazcar_backend.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ChatService {

    private final ConversationRepository conversationRepository;
    private final MessageRepository messageRepository;
    private final OffreRepository offreRepository;
    private final UserRepository userRepository;

    public ChatService(ConversationRepository conversationRepository,
                       MessageRepository messageRepository,
                       OffreRepository offreRepository,
                       UserRepository userRepository) {
        this.conversationRepository = conversationRepository;
        this.messageRepository = messageRepository;
        this.offreRepository = offreRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public Conversation getOrCreateConversationByOffre(Long offreId) {
        return conversationRepository.findByOffreId(offreId).orElseGet(() -> {
            Offre offre = offreRepository.findById(offreId)
                    .orElseThrow(() -> new RuntimeException("Offre non trouvée"));

            Conversation conv = new Conversation();
            conv.setOffre(offre);
            return conversationRepository.save(conv);
        });
    }

    public List<Message> getMessages(Long conversationId, Long userId) {
        Conversation conv = conversationRepository.findById(conversationId)
                .orElseThrow(() -> new RuntimeException("Conversation non trouvée"));
        checkParticipant(conv, userId);

        return messageRepository.findByConversationIdOrderByCreatedAtAsc(conversationId);
    }

    @Transactional
    public Message sendMessage(Long conversationId, Long userId, String content) {
        Conversation conv = conversationRepository.findById(conversationId)
                .orElseThrow(() -> new RuntimeException("Conversation non trouvée"));
        checkParticipant(conv, userId);

        User sender = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        Message msg = new Message();
        msg.setConversation(conv);
        msg.setSender(sender);
        msg.setContent(content);

        return messageRepository.save(msg);
    }

    private void checkParticipant(Conversation conv, Long userId) {
        Long acheteurId = conv.getOffre().getAcheteur().getId();
        Long vendeurId = conv.getOffre().getAnnonce().getVendeur().getId();

        if (!userId.equals(acheteurId) && !userId.equals(vendeurId)) {
            throw new RuntimeException("Vous n'êtes pas autorisé à accéder à cette conversation");
        }
    }
}