package __BASE_PACKAGE__.service;

import org.springframework.stereotype.Service;

@Service
public class HelloService {

    public String getGreeting() {
        return "Hello from __PROJECT_NAME_PASCAL__ Service!";
    }
}
