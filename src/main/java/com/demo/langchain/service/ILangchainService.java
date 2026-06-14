package com.demo.langchain.service;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import org.springframework.stereotype.Service;

/**
 * ILangchainService is the service interface for interacting with the LangChain AI model.
 * 
 * This interface defines the contract for chat operations powered by LangChain4j,
 * enabling AI-driven conversational capabilities. The interface uses LangChain4j
 * annotations to configure system-level and user-level messages for the AI model.
 * 
 * Implementations of this interface leverage LangChain4j's service abstraction layer
 * to communicate with language models and provide intelligent responses to user queries.
 * 
 * @author Pramod Rajane
 * @version 1.0
 * @since 1.0
 */
@Service
public interface ILangchainService {

    /**
     * Sends a chat message to the LangChain AI service and receives a response.
     * 
     * This method processes user input through the LangChain service using the
     * configured system message (which defines the AI's role and behavior) and
     * the user message (which contains the actual query being processed).
     * 
     * The system message is set to prompt the AI to act as a helpful and polite
     * professional IT assistant, ensuring responses are appropriate for technical support.
     * 
     * @param text the user's query or message to be processed by the AI service;
     *             can reference the text parameter as {{text}} in message templates
     * @return a String containing the AI-generated response to the user's query
     */
    @SystemMessage("You are a helpful and polite professional IT assistant.")
    @UserMessage("Please answer the following request: {{text}}")
    String chat(String text);
}
