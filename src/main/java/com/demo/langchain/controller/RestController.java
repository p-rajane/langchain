package com.demo.langchain.controller;

import com.demo.langchain.service.ILangchainService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * RestController handles HTTP requests for the LangChain application.
 * 
 * This REST controller provides endpoints for interacting with the LangChain service,
 * enabling clients to send queries and receive AI-powered responses. The controller
 * acts as an intermediary between the HTTP client layer and the service layer.
 * 
 * @author Demo
 * @version 1.0
 * @since 1.0
 */
@org.springframework.web.bind.annotation.RestController
public class RestController {

    private final ILangchainService iLangchainService;

    /**
     * Constructs a RestController with the required LangChain service dependency.
     * 
     * This constructor uses constructor injection to provide the ILangchainService
     * instance, following Spring's best practice for dependency injection.
     * 
     * @param iLangchainService the LangChain service implementation to be used for
     *                          processing chat requests
     */
    public RestController(ILangchainService iLangchainService) {
        this.iLangchainService = iLangchainService;
    }

    /**
     * Handles GET requests to the /get/{text} endpoint.
     * 
     * This endpoint accepts a text parameter provided as a path variable and passes
     * it to the LangChain service for processing. The service then returns an
     * AI-generated response based on the input text.
     * 
     * @param text the input text query to be processed by the LangChain service,
     *             extracted as a path variable from the URL
     * @return a String containing the response from the LangChain AI service
     */
    @GetMapping("/get/{text}")
    public String get(@PathVariable("text")  String text) {
        return iLangchainService.chat(text);
    }
}
