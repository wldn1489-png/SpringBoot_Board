package com.mysite.jw.model;


import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ModelInfoRepository extends JpaRepository<ModelInfo, Integer> {
    Optional<ModelInfo> findTopByOrderByIdDesc(); //db연결
}