package com.steverado.quizApp;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("Question")
public class QuestionController {
    public String getAllQuestions() {
        return "Hi, Theses are your questions";
    }
}
