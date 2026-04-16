package com.example.todoapp.repository;

import com.example.todoapp.entity.Todoentity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepository extends JpaRepository<Todoentity,Long>{

}
