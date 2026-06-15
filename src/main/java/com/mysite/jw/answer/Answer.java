package com.mysite.jw.answer;

import java.time.LocalDateTime;

import com.mysite.jw.question.Question;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

import lombok.Getter;
import lombok.Setter;


@Getter //"데이터를 가져오는 메서드(getId 등)를 네가 알아서 만들어줘
@Setter
@Entity

public class Answer {
	@Id//이 변수는 데이터를 구분하는 주인공 번호(기본키)야
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@Column(columnDefinition = "TEXT")
	private String content;
	
	private LocalDateTime createDate;
	
	@ManyToOne
	private Question question;
	//"이 데이터는 다른 테이블의 데이터 여러 개와 연결될 것
	
}
