package com.telusko.question_service.repo;

import com.telusko.question_service.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface QuestionRepo extends JpaRepository<Question,Integer> {
    List<Question> findByCategory(String category);

//    @Query(value = "SELECT * FROM question q WHERE q.category=:category ORDER BY RANDOM() LIMIT :numQ",nativeQuery = true)
//    List<Question> findRandomQuestionsByCategory(String category, int numQ);

    @Query(value = "select q.id from question q where q.category=:category ORDER BY RANDOM() LIMIT :numQuestions",nativeQuery = true)
    List<Integer> findRandomQuestionsByCategory(String category,int numQuestions);
}
