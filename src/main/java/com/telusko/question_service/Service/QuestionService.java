package com.telusko.question_service.Service;


import com.telusko.question_service.Model.Question;
import com.telusko.question_service.Model.QuestionWrapper;
import com.telusko.question_service.dto.QuestionDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import static java.util.stream.Collectors.toList;

@Service
public class QuestionService {

    @Autowired
    QuestionDao questionDao;
    public ResponseEntity<List<Question>> getAllQuestions() {
        try {
            return new ResponseEntity<>(questionDao.findAll(), HttpStatus.OK);
        }catch(Exception e)
        {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Question>> getQuestionByCategory(String category) {
        try {
            return new ResponseEntity<>(questionDao.findByCategory(category),HttpStatus.OK);
        }catch(Exception e)
        {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<String> addQuestion(Question question) {
        questionDao.save(question);
        return new ResponseEntity("Success", HttpStatus.CREATED);
    }

    public ResponseEntity<List<Integer>> getQuestionForQuiz(String categoryName, Integer numQuestions) {
        List<Integer> questions=questionDao.findRandomQuestionByCategory(categoryName,numQuestions);
        return new ResponseEntity<>(questions,HttpStatus.OK);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuestionFromId(List<Integer> questionIds) {

        List<Question>questions=questionIds.stream()
                .map(q->questionDao.findById(q).orElseThrow())
                .toList();

        List<QuestionWrapper>wrappers=questions.stream()
                .map(q->{
                    QuestionWrapper w= new QuestionWrapper();
                    w.setId(q.getId());
                    w.setQuestionTitle(q.getQuestionTitle());
                    w.setOption1(q.getOption1());
                    w.setOption2(q.getOption2());
                    w.setOption3(q.getOption3());
                    w.setOption4(q.getOption4());
                    return w;
                }).toList();

        return new ResponseEntity<>(wrappers,HttpStatus.OK);
    }
}
