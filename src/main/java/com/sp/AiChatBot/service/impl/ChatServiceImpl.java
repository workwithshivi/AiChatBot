package com.sp.AiChatBot.service.impl;


import com.sp.AiChatBot.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
@RequiredArgsConstructor
public class ChatServiceImpl implements ChatService {


    private final ChatClient ollamaChatClient;

    @Value("classpath:/prompts/user-message.st")
    private Resource userResource;

    @Value("classpath:/prompts/system-message.st")
    private Resource systemResource;


    @Override
    public Flux<String> chat(String query, String userId) {
        return ollamaChatClient.prompt()
                // passing user id as conversation id to maintain session for different user
                .advisors(advisorSpec -> advisorSpec.param(ChatMemory.CONVERSATION_ID, userId))
                .system(system -> system.text(systemResource))
                .user(user -> user.text(userResource).param("topic", query)).stream().content();
    }


}
