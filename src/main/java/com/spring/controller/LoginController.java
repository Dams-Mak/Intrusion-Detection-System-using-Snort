package com.spring.controller;

import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.URL;
import java.nio.file.StandardOpenOption;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.servlet.http.HttpServletRequest;


import org.apache.commons.codec.binary.Base64;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.spring.bean.FeedbackForm;
import com.spring.bean.LogBean;
import com.spring.bean.LoginBean;
import com.spring.bean.UserBean;
import com.spring.dao.LogDao;
import com.spring.dao.UserDao;
import com.spring.mail.MailMail;

import oracle.sql.BLOB;

@Controller
public class LoginController {
	@RequestMapping(value = "/login")
	public String init(Model model) {
		model.addAttribute("msg", "Please Enter Your Login Details");
		return "login";
	}

	@RequestMapping(value = "/")
	public String home(Model model) throws Exception {
		return "login";
	}

	@RequestMapping(value = "/addRuleMessage")
	public String home(@RequestParam("rule") String rule) throws Exception {
		PrintWriter bos = new PrintWriter(new FileWriter("C:\\Snort\\rules\\local.rules",true));
		bos.println(rule);
		bos.close();
		return "addRule";
	}

	
	@SuppressWarnings("deprecation")
	@RequestMapping(value = "/uploadFile", method = RequestMethod.POST)
	public String uploadFileHandler(@RequestParam("id") String id,@RequestParam("fName") String name,
	@RequestParam("email") String email,@RequestParam("lName") String lName,
			@RequestParam("file") MultipartFile file) throws ClassNotFoundException, SQLException {
		System.out.println(name+" " + lName + " " + email + " " + id);
		if (!file.isEmpty()) {
			try {
				byte[] bytes = file.getBytes();
				System.out.println("file " + bytes);
				// Creating the directory to store file
				String rootPath = System.getProperty("catalina.home");
				File dir = new File("images/");
				if (!dir.exists())
					dir.mkdirs();
				// Create the file on server
				
				String path [] =  LoginController.class.getProtectionDomain().getCodeSource().getLocation().getPath().split("/");
	            int i=0;
	            String filePath = "/";
	            while(i<path.length-1){
	            	filePath += path[i++] + "/"; 
	            }
	            filePath +="resources/img";
	            System.out.println(filePath);
	         //   File serverFile = new File(filePath
				//		+ File.separator + email+".png");	            
				BufferedOutputStream stream = new BufferedOutputStream(
						new FileOutputStream(new File(filePath
								+ File.separator + email+".png")));
				stream.write(bytes);
	            UserDao user = new UserDao();
	            UserBean userDetails = new UserBean();
	            userDetails.setId(Integer.parseInt(id));
	            userDetails.setEmail(email);
	            userDetails.setfName(name);
	            userDetails.setlName(lName);
	            user.updatInfo(userDetails);
				stream.close();
				return "profile";
			} catch (Exception e) {
				e.printStackTrace();
				return "profile";
			}
		} else {
			UserDao user = new UserDao();
            UserBean userDetails = new UserBean();
            userDetails.setId(Integer.parseInt(id));
            userDetails.setEmail(email);
            userDetails.setfName(name);
            userDetails.setlName(lName);
            
          //  userDetails.setImage(null);
            user.updatInfo(userDetails);
			System.out.println("No image");
			return "profile";
		}
	}
	
	@RequestMapping(value = "/viewUserDetails")
	public String viewUser(Model model, HttpServletRequest request) throws Exception {
		String userid = request.getParameter("userid");
		model.addAttribute("userIdentification", userid);
		return "userDetails";
	}

	@RequestMapping(value = "/deleteUser")
	public String deleteUser(Model model, HttpServletRequest request) throws Exception {
		UserDao dao = new UserDao();
		String userid = request.getParameter("userid");
		dao.deleteUser(Integer.parseInt(userid));
		model.addAttribute("path", "users");
		return "users";
	}

	@RequestMapping(value = "/addAttackMsg")
	public String addAttackMsg(Model model, HttpServletRequest request) throws Exception {
		UserDao dao = new UserDao();
		String msg = request.getParameter("msg");
		String attackName[] = request.getParameterValues("attackName");
		for (String attack : attackName) {
			dao.addAttackMsg(msg, attack);
		}
		model.addAttribute("path", "users");
		return "attack_register";
	}

	@RequestMapping(value = "/passwordRecovery")
	public String navigate(Model model, @ModelAttribute("loginBean") LoginBean loginBean) throws Exception {
		UserDao userDao = new UserDao();
		UserBean user = (UserBean) userDao.changeRecovery(loginBean.getUserName());
		if (user != null) {
			MailMail mail = new MailMail();
			mail.sendNotification(user.getEmail(), user.getfName(), user.getPassword());
			model.addAttribute("msg", "Password Recovey mail has been sent to your registered mail id");
			return "login";
		} else {
			model.addAttribute("msg", "User not found with provided Details");
			return "login";
		}

	}

	@RequestMapping(value = "/changePasswordController")
	public String changePassword(Model model, @ModelAttribute("loginBean") LoginBean loginBean) throws Exception {
		UserDao userDao = new UserDao();
		UserBean user = (UserBean) userDao.changePassword(loginBean);
		if (user != null) {
			MailMail mail = new MailMail();
			mail.sendNotification(user.getEmail(), user.getfName(), user.getPassword());
			model.addAttribute("msg", "Password Changed Successfuly");
			return "login";
		} else {
			model.addAttribute("msg", "Incorrect password");
			return "login";
		}

	}


	@RequestMapping(value = "/sendFeedback")
	public String sendFeedback(Model model, @ModelAttribute("feedbackForm") FeedbackForm feedbackForm)
			throws Exception {
		MailMail mail = new MailMail();
		mail.sendFeedback(feedbackForm);
		model.addAttribute("notification", "FeedBack Send");
		return "contact";
	}

	@RequestMapping(value = "/{path}")
	public String navigate(@PathVariable("path") String path) {
		return path;
	}

	@RequestMapping(value = "/submitForm")
	public String submit(Model model, @ModelAttribute("loginBean") LoginBean loginBean) {
		try {
			UserDao dao = new UserDao();
			UserBean user = dao.validateUser(loginBean);
			if (user != null) {
				logAttack();
				model.addAttribute("msg", user.getEmail());
				return "home";
			} else {
				model.addAttribute("error", "Invalid Details");
				return "login";
			}
		} catch (Exception e) {
			e.printStackTrace();
			model.addAttribute("error", "Internal Server Error");
			return "login";
		}
	}

	@Async
	public void logAttack() {
		try {
			LogBean logBean = new LogBean();
			FileInputStream in = new FileInputStream("c:\\Snort\\log\\alert.ids");
			@SuppressWarnings("resource")
			BufferedReader br = new BufferedReader(new InputStreamReader(in));
			String line = null;
			int cnt = 0;
			int lineNo=0;
		    LogDao logDao = new LogDao();
		    String checkdate = logDao.getLastUpdatedTime();
		    List<LogBean> logBeanList = new ArrayList<LogBean>();
		    System.out.println("last updated time  "+checkdate);
		    System.out.println("br " + br);
		    if(checkdate != null && br != null){
		    	line = br.readLine();
		    	//System.out.println(line + " :: line");
			    while(line!= null && !(line).contains(checkdate)){
			    	lineNo++;
			    	line = br.readLine();
			    }
			    while (line!= null && !(line = br.readLine()).equals(""));
		    }   
			
				
			if(line == null){
				br.close();
				in.close();
				in = new FileInputStream("c:\\Snort\\log\\alert.ids");
				br = new BufferedReader(new InputStreamReader(in)); 
			}
			while ((line = br.readLine()) != null) {
				if (line.equals("")) {
					line = br.readLine();
					cnt = 0;
					logBeanList.add(logBean);
					logBean = new LogBean();
				}
				if (line == null) {
					break;
				}
				cnt++;
				if (cnt == 1) {
					String ln1 = line;
					String[] str1 = ln1.split(" ");
					for (int i = 0; i < str1.length - 1; i++) {
						if (str1[i].equals("[**]")) {
							str1[i].equalsIgnoreCase("[**]");
						} else if (i == 1) {
							// System.out.println(str1[i]);

							logBean.setGid(str1[1]);// gid=str1[1];
							// example logBean.setGid(str1[1]);
							// System.out.println("Generater id:"+gid);
						} else if (i == 2) {
							logBean.setMsg(str1[2]); ///////////////////////////////// msg=str1[2].concat(str1[3]);
							logBean.setMsg(str1[2].concat(str1[3]));
							// System.out.println("Message is :--"+msg);
						}

					}
				}
				if (cnt == 2) {
					// System.out.println(temp.get(1));
					String ln2 = line;
					System.out.println(line);
					// System.out.println(ln2);
					// priority=ln2;
					// System.out.println(priority);
					Pattern pattern = Pattern.compile("[^0-9]");
					Matcher matcher = pattern.matcher(ln2);
					String number = matcher.replaceAll("");
					logBean.setPriority(Integer.parseInt(number));
				}
				if (cnt == 3) {
					String ln3 = line;
					String str2[] = ln3.split(" ");
					// System.out.println(str2.length);
					for (int i = 0; i < str2.length; i++) {
						if (str2[i].equals("->")) {
							str2[i].equalsIgnoreCase("->");
						} else {
							if (i == 0) {
								// date=str2[0];
								logBean.setDateTime(str2[0]);
								// System.out.println(date);
							}
							if (i == 1) {
								String st2 = str2[1];
								// sc_ip=st2;
								if (st2.contains(".") && st2.contains(":")) {
									String tempAdd[] = st2.split(":");
									logBean.setSc_ip(tempAdd[0]);
									logBean.setSc_port(Integer.parseInt(tempAdd[1]));
								} else{
										
									logBean.setSc_ip(st2);
								}

							}

							if (i == 3) {
								String st3 = str2[3];
								if (st3.contains(".") && st3.contains(":")) {
									String tempAdd[] = st3.split(":");
									logBean.setDs_ip(tempAdd[0]);
									logBean.setDs_port(Integer.parseInt(tempAdd[1]));
									//logBean.setDs_ip(str2[3]); ////////////////////////////////// ds_ip=st3;
								} else {
									logBean.setDs_ip(st3);
								}

							}
						}
					}
				}
				if (cnt == 4) {
					String ln4 = line;
					// System.out.println(ln4);
					String[] str3 = ln4.split(" ");
					// System.out.println(str3.length);
					/*
					 * for(String a:str3) { System.out.println(a); }
					 */
					for (int i = 0; i < str3.length; i++) {
						if (i == 0) {
							logBean.setProtocol(str3[0]);////// protocol=str3[0];
							// System.out.println("PROTOCOL IS:: "+protocol);
						} else if (i == 1) {
							String t = str3[1];
							Pattern pattern = Pattern.compile("[^0-9]");
							Matcher matcher = pattern.matcher(t);
							String number = matcher.replaceAll("");
							logBean.setTtl(Integer.parseInt(number));///// tt=Integer.parseInt(number);
							// System.out.println("Time to Live:: "+tt);
						} else if (i == 2) {
							String to = str3[2];
							String[] ts = to.split(":");
							for (int l = 0; l < ts.length; l++) {
								if (l == 1) {
									logBean.setTos(str3[2]);///// tos=ts[l];
								}
							}
							// System.out.println("Time of Service:: "+tos);
						} else if (i == 3) {
							String idn = str3[3];
							Pattern pattern = Pattern.compile("[^0-9]");
							Matcher matcher = pattern.matcher(idn);
							String number = matcher.replaceAll("");
							logBean.setIdno(Integer.parseInt(number));/////////////// idNo=Integer.parseInt(number);

							// System.out.println("ID:: "+idNo);
						} else if (i == 4) {
							String il = str3[4];
							// String[] il=str3[4].split(":");
							Pattern pattern = Pattern.compile("[^0-9]");
							Matcher matcher = pattern.matcher(il);
							String number = matcher.replaceAll("");
							logBean.setIpLen(Integer.parseInt(number)); //////////////// iplen=Integer.parseInt(number);

							// System.out.println("IP LENGTH:: "+iplen);
						} else if (i == 5) {
							// dgmLen=str3[5];
							Pattern pattern = Pattern.compile("[^0-9]");
							Matcher matcher = pattern.matcher(str3[5]);
							String number = matcher.replaceAll("");
							logBean.setDgmLen(Integer.parseInt(number));////////////////// dgmlen=Integer.parseInt(number);
							// System.out.println("LENGTH OF PACKET:: "+dgmlen);
						}
					}
				}

			}
			System.out.println("saving log file");
			logDao.saveLog(logBeanList);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
