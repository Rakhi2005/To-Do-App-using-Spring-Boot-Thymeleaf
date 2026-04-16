package com.example.todoapp.controller;

import com.example.todoapp.entity.Todoentity;
import com.example.todoapp.repository.TodoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class Todocontroller {
    private final TodoRepository todoRepository;


    @GetMapping({"","/","/home"})

    public String showHomepage(Model model)
    {
        model.addAttribute("todos",todoRepository.findAll());
        return "index";
    }
    @PostMapping("/add")
    public String add(@RequestParam String title)
    {
        Todoentity newTodo=Todoentity.builder().title(title).completed(false).build();
        todoRepository.save(newTodo);
        return "redirect:/";
    }
    @GetMapping("/update/{id}")
    public String update(@PathVariable Long id){
        Todoentity existingtodo = todoRepository.findById(id).orElseThrow(()->new RuntimeException("Todo Not Found: "+id));
        existingtodo.setCompleted(true);
        todoRepository.save(existingtodo);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        Todoentity existingtodo = todoRepository.findById(id).orElseThrow(()->new RuntimeException("Todo Not Found: "+id));
        todoRepository.delete(existingtodo);
        return "redirect:/";

    }
}
