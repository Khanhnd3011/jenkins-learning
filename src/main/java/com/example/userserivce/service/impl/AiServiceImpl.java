package com.example.userserivce.service.impl;

import com.example.userserivce.dto.CodeReviewResult;
import com.example.userserivce.dto.TicketClassification;
import com.example.userserivce.service.AiService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
public class AiServiceImpl implements AiService {

     ChatClient chatClient;

    @Override
    public String explain(String topic, String level) {
        return chatClient
                .prompt()
                .user(user ->user
                        .text("""
                                Explain {topic} to a {level} Java developer.

                                Requirements:
                                - Explain the core idea.
                                - Give one practical example.
                                - Explain when it is useful.
                                """)
                        .param("topic",topic)
                        .param("level",level))
                .call()
                .content();
    }


    @Override
    public TicketClassification classify(String message) {
       return chatClient
               .prompt()
               .system("""
                        You classify customer support tickets.
                       
                                               Classification rules:
                       
                                               AUTHENTICATION:
                                               Login, password, authentication problems.
                       
                                               PAYMENT:
                                               Billing, payments, refunds.
                       
                                               TECHNICAL:
                                               Bugs, crashes or application problems.
                       
                                               ACCOUNT:
                                               Profile and account-management problems.
                       
                                               OTHER:
                                               Anything that does not match another category.
                       
                                               Determine the priority based on the
                                               seriousness of the problem.
                       """)
               .user(user ->user
                       .text("""
                                Classify this customer support message:
                               
                                                               {message}
                               """)
                       .param("message",message))
               .call()
               .entity(TicketClassification.class);


    }

    /**
     *  LOW,
     *     MEDIUM,
     *     HIGH,
     *     CRITICAL
     * @param code
     * @return
     */
    @Override
    public CodeReviewResult review(String code) {
        return chatClient
                .prompt()
                .system("""
                        you classify customer code review security
                         severity rules:
                         
                         CRITICAL : can crash the system and leak information of user
                         HIGH :  lack of memory management or time complexity
                         
                         MEDIUM : the system can be slow during peak time 
                         LOW : not important, the bug can't impact on system
                          OTHER:Anything that does not match another severity.
                        
                          Determine the priority based on the
                           seriousness of the problem.                         
                         
                        """)
                .user(user -> user
                        .text(""" 
                                classify this customer code review :
                                {code}
                                """)
                        .param("code",code))
                .call()
                .entity(CodeReviewResult.class,
                        spec ->spec
                                .useProviderStructuredOutput()
                                .validateSchema());
    }

    @Override
    public String chat(String conversationId, String message) {
       return chatClient
               .prompt()
               .user(message)
               .advisors(advisorSpec -> advisorSpec
                       .param(ChatMemory.CONVERSATION_ID,conversationId
                       )
               )
               .call()
               .content();
    }
}
