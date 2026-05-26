package com.sp.AiChatBot.controller;


import com.sp.AiChatBot.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping
public class ChatController {


    @Autowired
    private ChatService chatService;

    /*
     * you have to pass userId in header to chreate new session for new user.
     * */
    @GetMapping("/chat")
    public ResponseEntity<Flux<String>> chat(@RequestParam(value = "query", required = true) String query
            , @RequestHeader(value = "userId") String userId) {
        return ResponseEntity.ok(chatService.chat(query, userId));
    }

}
