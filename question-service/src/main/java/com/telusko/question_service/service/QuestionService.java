package com.telusko.question_service.service;


import com.telusko.question_service.model.Question;
import com.telusko.question_service.model.QuestionWrapper;
import com.telusko.question_service.model.Response;
import com.telusko.question_service.repo.QuestionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService {
    @Autowired
    private QuestionRepo questionRepo;

    public ResponseEntity<List<Question>> getAllQuestions(){
        try{
            return new ResponseEntity<>(questionRepo.findAll(), HttpStatus.OK);
        }catch (Exception e){
            e.printStackTrace();
        }
        return  new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
    }

    public List<Question> getQuestionsByCategory(String category) {
        return questionRepo.findByCategory(category);
    }

    public ResponseEntity<String> addQuestion(Question question) {
        questionRepo.save(question);
        return  new ResponseEntity<>("created",HttpStatus.CREATED);
    }

    public ResponseEntity<String> updateQuestion(Question question) {
        questionRepo.save(question);
        return new ResponseEntity<>("Updated",HttpStatus.CREATED);
    }

    public ResponseEntity<String> deleteQuestion(Question question) {
        try{
            questionRepo.delete(question);
            return new ResponseEntity<>("Deleted",HttpStatus.OK);
        }catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>("Not found",HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Integer>> getQuestionsForQuiz(String category, int numQuestions) {
        List<Integer> questions=new ArrayList<>();
        questions=questionRepo.findRandomQuestionsByCategory(category,numQuestions);
        return new ResponseEntity<>(questions,HttpStatus.OK);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(List<Integer> ids) {
        List<QuestionWrapper> wrappers =new ArrayList<>();
        for(int id:ids){
            QuestionWrapper qw=new QuestionWrapper();
            Question t=questionRepo.findById(id).get();
            qw.setId(t.getId());
            qw.setQuestionTitle(t.getQuestionTitle());
            qw.setOption1(t.getOption1());
            qw.setOption2(t.getOption2());
            qw.setOption3(t.getOption3());
            qw.setOption4(t.getOption4());

            wrappers.add(qw);
        }
        return new ResponseEntity<>(wrappers,HttpStatus.OK);
    }

    public ResponseEntity<Integer> getScore(List<Response> responses) {
        int correct=0;
        for(Response r:responses){
            Question q=questionRepo.findById(r.getId()).get();
            if(q.getRightAnswer().equals(r.getResponse()))
                correct++;
        }
        return new ResponseEntity<>(correct,HttpStatus.OK);
    }
}
