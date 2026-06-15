package com.innovates;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.CommandLineRunner;

@SpringBootApplication(scanBasePackages = "com.innovates")
public class LoggerApp implements CommandLineRunner, ApplicationRunner {

	public static void main(String[] args) {
		SpringApplication.run(LoggerApp.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		// You can add any initialization code here if needed
		String arr[] = {"Hello", "World"};
		System.out.println("CommandLineRunner run method executed with arguments: " + String.join(", ", arr));
	}

	@Override
	public void run(ApplicationArguments args) throws Exception {
		System.out.print("ApplicationRunner run method executed");
		System.out.println("");
	}

}
