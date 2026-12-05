package com.nit.controller;
//github desktop


import java.security.KeyStore.Entry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.fasterxml.jackson.annotation.JsonCreator.Mode;
import com.nit.binding.Student;
import com.nit.entity.StudentEntity;
import com.nit.repo.StudentRepositary;

import org.springframework.ui.Model;

@Controller
public class StudentControler {
	//mtd to load student form
	@Autowired
	private StudentRepositary repositary;
	
	@GetMapping("/")
	public String loadForm(Model model) {
		loadFormData(model);
		return "index";
	}
	
	private void loadFormData(Model model) {
		List<String> courseStrings = new ArrayList<>();
		courseStrings.add("java");
		courseStrings.add("devops");
		courseStrings.add("python");
		courseStrings.add("Aws");
		
		List<String> timinList = new ArrayList<>();
		timinList.add("Morning");
		timinList.add("Afternoon");
		timinList.add("Evenin");
		
		Student student = new Student();
		
		//model send data control to ui ,store data in key & value 
		model.addAttribute("courses",courseStrings);
		model.addAttribute("timings",timinList);
		model.addAttribute("student",student);
		
		
		
//	return "index";
		
	}
	//mtd to save student data
	@PostMapping("/save")
	public String handleSubmit(Student s,Model model) {
		System.out.println(s);
		//logic to save
		StudentEntity entity = new StudentEntity();
		//copy data from binding obj to entity obj
		BeanUtils.copyProperties(s, entity);
		
		entity.setTimings(Arrays.toString(s.getTimings()));
		repositary.save(entity);
		
		model.addAttribute("msg","Student saved");
		loadFormData(model);
		return "index";
	}
	//mtd to display saved students data
	@GetMapping("/viewStudents")
	public String getStudentData(Model model) {
		
	List<StudentEntity> studentsList =	repositary.findAll();
	model.addAttribute("students",studentsList);
		
		return "data";
	}

}
