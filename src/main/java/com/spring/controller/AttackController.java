package com.spring.controller;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableAsync;

import com.spring.bean.LogBean;
import com.spring.dao.LogDao;

@Configuration
@EnableAsync
public class AttackController {
	@Async
	public void logAttack() 
	{
		try{
			LogBean logBean = new LogBean();
	/*String gid=null,msg=null,priority=null,date=null,sc_ip=null,sc_port=null,ds_ip=null,ds_port=null,protocol=null,ttl=null;
    String tos=null,id=null,ipLen=null,dgmLen=null,len=null;
    int pri=0,scPort=0,dsPort=0,tt=0,idNo=0,iplen=0,dgmlen=0,lngh=0;*/
    FileInputStream in = new FileInputStream("c:\\snort\\log\\alert.ids");
    BufferedReader br = new BufferedReader(new InputStreamReader(in));
    String line;
    int cnt=0;
    int lineNo=0;
    LogDao logDao = new LogDao();
    String checkdate = logDao.getLastUpdatedTime();
    List<LogBean> logBeanList = new ArrayList<LogBean>();
    
    if(checkdate != null){
	    while(!(line=br.readLine()).contains(checkdate)){
	    	lineNo++;
	    }
    }
    while(!(line=br.readLine()).equals(""));
    System.out.println(lineNo);
    while((line=br.readLine())!=null)
    {
    	if(line.equals("")){
    		line=br.readLine();        		
    		cnt = 0;
    		logBeanList.add(logBean);
    		 System.out.println("********************************");
             System.out.println("GENERATOR ID:: "+logBean.getGid() + "\nMESSAGE::  "+logBean.getMsg() +  "\nPriority ::"+logBean.getPriority()+"\nDate is :: "+logBean.getDateTime()+ "\nSOURCE IP::  " +logBean.getSc_ip() + "\nSOURCE PORT::  " +logBean.getSc_port() + "\nDESTINATION IP::  " +logBean.getDs_ip() + "\nDESTINATION PORT::  " +logBean.getDs_port() + "\nPROTOCOL:: " +logBean.getProtocol()+ "\nTIME TO LIVE::  " +logBean.getTtl()+ "\nTYPE OF SERVICE::  " +logBean.getTos()+ "\nIDENTIFICATION NO::  " +logBean.getIdno() + "\nLENGTH OF PACKET::  " + logBean.getIpLen() + "\nLENGTH OF DATAGRAM::  " +logBean.getDgmLen()+"\nLENGTH :: " +logBean.getLen());
             System.out.println("********************************");
             logBean = new LogBean();
    	}
    	if(line == null){
			break;
		}
        cnt++;
        //System.out.println(line);
        if(cnt==1)
        {
            String ln1=line;
           // System.out.println(line);
            String[] str1=ln1.split(" ");
                  //  System.out.println(str1.length);
                    for(int i=0;i<str1.length-1;i++)
                    {
                            if(str1[i].equals("[**]"))
                            {
                                str1[i].equalsIgnoreCase("[**]");
                            }
                            else if(i==1)
                            {
                              // System.out.println(str1[i]);
                                
                                    logBean.setGid(str1[1]);//gid=str1[1];
                                   //example logBean.setGid(str1[1]);
                                   // System.out.println("Generater id:"+gid);
                            }
                            else if(i==2)
                            {
                                   logBean.setMsg(str1[2]); /////////////////////////////////msg=str1[2].concat(str1[3]);
                                    logBean.setMsg(str1[2].concat(str1[3]));
                                    //System.out.println("Message is :--"+msg);
                            }
                            
                            
                    }
        }
        if(cnt==2)
        {
             // System.out.println(temp.get(1));
          String ln2=line;
         // System.out.println(ln2);
          //priority=ln2;
         // System.out.println(priority);
          Pattern pattern = Pattern.compile("[^0-9]");
          Matcher matcher = pattern.matcher(ln2);
          String number = matcher.replaceAll("");
          System.out.println(number);
          logBean.setPriority(Integer.parseInt(number));
        }
        if(cnt==3)
        {
             String ln3=line;
          String str2[]=ln3.split(" ");
                        // System.out.println(str2.length);
                        for(int i=0;i<str2.length;i++)
                        {
                                if(str2[i].equals("->"))
                                {
                                        str2[i].equalsIgnoreCase("->");
                                }
                                else
                                {
                                        if(i==0)
                                        {
                                                //date=str2[0];
                                                logBean.setDateTime(str2[0]);
                                         //       System.out.println(date);
                                        }
                                        if(i==1)
                                        {
                                                String st2=str2[1];
                                                System.out.println(st2);
                                                //sc_ip=st2;
                                                logBean.setSc_ip(st2);
                                                
                                        }
                                
                                        if(i==3)
                                        {
                                                 String st3=str2[3];
                                                 System.out.println(st3);
                                               logBean.setDs_ip(str2[2]);  //////////////////////////////////ds_ip=st3;
                                                
                                        }
                                }
                        }
        }
        if(cnt==4)
        {
             String ln4=line;
               // System.out.println(ln4);
                String[] str3=ln4.split(" ");
               // System.out.println(str3.length);
                /*for(String a:str3)
                {
                    System.out.println(a);
                }*/
                for(int i=0;i<str3.length;i++)
                {
                    if(i==0)
                    {
                       logBean.setProtocol(str3[0]);//////protocol=str3[0];
                       //System.out.println("PROTOCOL IS:: "+protocol);
                    }
                    else if(i==1)
                    {
                        String t=str3[1];
                        Pattern pattern = Pattern.compile("[^0-9]");
                        Matcher matcher = pattern.matcher(t);
                        String number = matcher.replaceAll("");
                        logBean.setTtl(Integer.parseInt(number));/////tt=Integer.parseInt(number);
                        //System.out.println("Time to Live:: "+tt);
                    }
                    else if(i==2)
                    {
                        String to=str3[2];
                        String[] ts=to.split(":");
                        for(int l=0;l<ts.length;l++)
                        {
                            if(l==1)
                            {
                                logBean.setTos(str3[2]);/////tos=ts[l];
                            }
                        }
                        //System.out.println("Time of Service:: "+tos);
                    }
                    else if(i==3)
                    {
                        String idn=str3[3];
                        Pattern pattern = Pattern.compile("[^0-9]");
                        Matcher matcher = pattern.matcher(idn);
                        String number = matcher.replaceAll("");
                       logBean.setIdno(Integer.parseInt(number));/////////////// idNo=Integer.parseInt(number);
                        
                        //System.out.println("ID:: "+idNo);
                    }
                    else if(i==4)
                    {
                        String il=str3[4];
                        //String[] il=str3[4].split(":");
                        Pattern pattern = Pattern.compile("[^0-9]");
                        Matcher matcher = pattern.matcher(il);
                        String number = matcher.replaceAll("");
                       logBean.setIpLen(Integer.parseInt(number)); ////////////////iplen=Integer.parseInt(number);
                        
                        //System.out.println("IP LENGTH:: "+iplen);
                    }
                    else if(i==5)
                    {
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
    logDao.saveLog(logBeanList);
		}catch(Exception e){
	    	e.printStackTrace();
	    }    
    }
}
