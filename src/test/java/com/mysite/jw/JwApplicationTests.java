package com.mysite.jw;

import org.springframework.boot.test.context.SpringBootTest; //@SpringBootTest추가

import com.mysite.jw.question.Question;
import com.mysite.jw.question.QuestionRepository;

import org.junit.jupiter.api.Test;//@Test 추가
import java.time.LocalDateTime;//LocalDateTime 추가
import org.springframework.beans.factory.annotation.Autowired;//@Autowired추가


@SpringBootTest
class JwApplicationTests {
	
	@Autowired
	private QuestionRepository questionRepository;

	@Test
	void contextLoads() {
		Question q1 = new Question();
		q1.setSubject("jw가 무엇인가");
		q1.setContent("jw에 대해 알고싶다");
		q1.setCreateDate(LocalDateTime.now());
		this.questionRepository.save(q1); //첫번쨰 질문 저장
		
		
		Question q2 = new Question();
		q2.setSubject("스프링 부트 모델 질문입니다");
		q2.setContent("ID는 자동 생성되나요?");
		q2.setCreateDate(LocalDateTime.now());
		this.questionRepository.save(q2); //두번쨰 질문 저장
	}
	

}
