package com.petclinic.practice;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import static org.assertj.core.api.Assertions.*;

@SpringBootTest
public class GreetingServiceTest {
    private static final Logger logger = LoggerFactory.getLogger(GreetingServiceTest.class);
    // @Autowired
    private final GreetingService greetingService;

   // @Autowired
    private final ApplicationContext context;

    @Autowired
    public GreetingServiceTest(GreetingService greetingService, ApplicationContext context) {
      this.context = context;
      this.greetingService = greetingService;
    }

    @Test
    public void shouldCountBeanDefinitions() {
        
        assertThat(this.context.getBeanDefinitionCount()).isGreaterThanOrEqualTo(1);
    }

    @Test
    public void shouldDisplayBeanDefinitions() {
        String[] definitionNames = this.context.getBeanDefinitionNames();
        
        for (String definitionName: definitionNames) {
            this.logger.debug("DefinitionName definitionName {}", definitionName);
            //System.out.println("DefinitionName: " + definitionName);
        }
    }

    @Test
    public void shouldGreetSuccessfully() {
        String message = this.greetingService.sayHi();
        assertThat(message).isEqualTo("Hello John");
    }

    
}
