package com.spring.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import com.spring.bean.attackBean;
import com.spring.dao.attackDao;



@Controller
public class AttackRegisterController {
	
	@RequestMapping(value = "/attack_register")
	public String init(Model model) {
		//model.addAttribute("msg", "Please Enter Your Login Details");
		return "attack_register";
	}
	
	@RequestMapping(value = "/saveData")
	public String save(Model model, @ModelAttribute("attackBean") attackBean ab) {
		//System.out.println("yi");
		try{
			attackDao dao=new attackDao();
			if(dao.saveAttack(ab)){
				//model.addAttribute("msg", ab.getAname());
				return "home";
			}else{
				model.addAttribute("error", "Something went Wrong !!");
				return "attck_register";
			}}catch(Exception e){
				e.printStackTrace();
				model.addAttribute("error", "Internal Server Error");
				return "attack_register";
			}
	}
	

}
