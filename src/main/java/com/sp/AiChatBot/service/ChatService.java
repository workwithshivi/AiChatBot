package com.sp.AiChatBot.service;


import reactor.core.publisher.Flux;

public interface ChatService {
     Flux<String> chat(String query, String userId);
}
