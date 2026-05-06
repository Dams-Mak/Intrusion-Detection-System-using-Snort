package com.spring.controller;



import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import com.spring.bean.UserBean;
import com.spring.dao.UserDao;

@Controller
public class RegisterController {
	@RequestMapping(value = "/register")
	public String init(Model model) {
		model.addAttribute("msg", "Please Enter Your Login Details");
		return "register";
	}
	
	@RequestMapping(value = "/saveForm")
	public String save(Model model, @ModelAttribute("userBean") UserBean userBean) {
		
		try{
			UserDao dao = new UserDao();
			if(dao.saveUser(userBean)){
				model.addAttribute("msg", userBean.getfName());
				return "login";
			}else{
				model.addAttribute("error", "Something went Wrong !!");
				return "register";
			}}catch(Exception e){
				e.printStackTrace();
				model.addAttribute("error", "Internal Server Error");
				return "register";
			}
	}
}
