package com.annie.quizapp.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.annie.quizapp.model.*;
import com.annie.quizapp.repository.*;
@Service
public class QuestionService {
	@Autowired 
	QuestionRepository repo;
	public List<Question> getAllQuestions(){
		return repo.findAll();	
		}
	public List<Question> getByCategory(String category) {
        return repo.findByCategory(category);
    }

    public Question addQuestion(Question question) {
        return repo.save(question);
    }
}
