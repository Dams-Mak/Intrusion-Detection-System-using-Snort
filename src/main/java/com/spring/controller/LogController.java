package com.spring.controller;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import com.spring.bean.LogBean;
import com.spring.dao.LogDao;

@EnableAsync
@Controller
public class LogController {
	
		@RequestMapping(value = "/threat")
		public String init(Model model) {
			//model.addAttribute("msg", "Please Enter Your Login Details");
			
			return "threat";
		}
				
		
		
		@RequestMapping(value="/viewData")
		public String View(Model model, @ModelAttribute("loginBean") LogBean logbean) throws Exception
		{
			LogDao dao=new LogDao();
			if(dao.ViewData(logbean))
			{
				ArrayList<LogBean> al=new ArrayList<LogBean>();
				al.contains(dao);
				
				
				
			}
		
			return "threat";
		}
		
		public void loggingData(){
			System.out.println("hi");
		}

}
