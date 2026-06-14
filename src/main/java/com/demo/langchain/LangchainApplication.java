package com.demo.langchain;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * LangchainApplication is the main entry point for the LangChain Spring Boot application.
 * 
 * This class serves as the bootstrap class for the Spring Boot application, enabling
 * component scanning, auto-configuration, and property source loading. It contains the
 * main method which starts the embedded application server and initializes the Spring
 * application context.
 * 
 * The application leverages LangChain4j to provide AI-powered conversational capabilities
 * integrated with Spring Framework.
 * 
 * @author Demo
 * @version 1.0
 * @since 1.0
 */
@SpringBootApplication
public class LangchainApplication {

	/**
	 * Main method to start the LangChain Spring Boot application.
	 * 
	 * This method initializes and launches the Spring Boot application, which sets up
	 * the embedded application server and initializes all beans defined in the application
	 * context through component scanning and auto-configuration.
	 * 
	 * @param args command-line arguments passed to the application
	 */
	public static void main(String[] args) {
		SpringApplication.run(LangchainApplication.class, args);
	}

}
