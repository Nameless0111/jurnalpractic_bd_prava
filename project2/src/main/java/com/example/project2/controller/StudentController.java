package com.example.project2.controller;

import com.example.project2.model.Marks;
import com.example.project2.model.StudentModel;
import com.example.project2.service.InMemoryStudentImpl;
import com.example.project2.service.MarksService;
import com.example.project2.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Controller
public class StudentController {

    @Qualifier("studentServiceImpl")
    @Autowired
    private StudentService studentService;

    @Autowired
    private MarksService marksService;

    @GetMapping("/students")
    public String getAllStudents(Model model) {
        List<StudentModel> students = studentService.findAllStudent();
        List<Marks> marks = marksService.findAllMarks(); // Получите все оценки

        model.addAttribute("students", students);
        model.addAttribute("marks", marks); // Передайте оценки в модель
        model.addAttribute("student", new StudentModel()); // Передайте новый объект студента

        return "students"; // Вернуть имя шаблона
    }


    @PostMapping("/students")
    public String addStudent(@Valid @ModelAttribute StudentModel student, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            List<StudentModel> students = studentService.findAllStudent();
            List<Marks> marks = marksService.findAllMarks(); // Получите все оценки

            model.addAttribute("students", students);
            model.addAttribute("marks", marks); // Передайте оценки в модель
            model.addAttribute("student", new StudentModel()); // Передайте новый объект студента

            return "students";
        }
        studentService.createStudent(student);
        return "redirect:/students";
    }

    @GetMapping("/students/edit/{id}")
    public String editStudent(@PathVariable Long id, Model model) {
        StudentModel student = studentService.findStudentById(id);
        model.addAttribute("student", student);
        return "editStudent";
    }

    @PostMapping("/students/update")
    public String updateStudent(@Valid @ModelAttribute StudentModel student, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            System.out.println("Validation errors: " + bindingResult.getAllErrors());
            List<StudentModel> students = studentService.findAllStudent();
            model.addAttribute("students", students);
            model.addAttribute("student", student);
            return "students";
        }
        studentService.updateStudent(student);
        return "redirect:/students";
    }

    @GetMapping("/students/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return "redirect:/students";
    }
}