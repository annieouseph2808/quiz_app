package com.annie.quizapp.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.annie.quizapp.model.*;
import com.annie.quizapp.service.*;

@RestController
@RequestMapping("/question")
public class QuestionController {
	@Autowired
	QuestionService service;
	
	@GetMapping("/all")
	public List<Question> getAll(){
		return service.getAllQuestions();
	}
	
	@GetMapping("/category/{category}")
    public List<Question> getByCategory(@PathVariable String category) {
        return service.getByCategory(category);
    }

    @PostMapping("/add")
    public Question add(@RequestBody Question question) {
        return service.addQuestion(question);
    }

}

