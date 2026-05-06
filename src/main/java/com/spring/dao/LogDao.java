package com.spring.dao;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.servlet.http.HttpSession;

import com.spring.bean.LogBean;
import com.spring.bean.attackBean;
import com.spring.util.DataBaseUtil;

public class LogDao {
	
	
		public boolean ViewData(LogBean bean)throws Exception
		{
			
			Connection connection = DataBaseUtil.getConnection();
			String qry="select * from logtab";
			PreparedStatement preparedStatement=connection.prepareStatement(qry);
			ResultSet rs=preparedStatement.executeQuery();
			int count=0;
			while(rs.next())
			{
				String gid=rs.getString(1);
				String msg=rs.getString(2);
				int pri=rs.getInt(3);
				String dt=rs.getString(4);
				String scip=rs.getString(5);
				int scPrt=rs.getInt(6);
				String dsip=rs.getString(7);
				int dsPrt=rs.getInt(8);
				String prtl=rs.getString(9);
				int ttl=rs.getInt(10);
				String tos=rs.getString(11);
				int idno=rs.getInt(12);
				int ipl=rs.getInt(13);
				int dgm=rs.getInt(14);
				int lgh=rs.getInt(15);
				
			}
			DataBaseUtil.closeStatement(preparedStatement);
			DataBaseUtil.closeConnection(connection);
			return true;
		
		}
	    
		public boolean saveLog(List<LogBean> logBeanList) throws ClassNotFoundException, SQLException{
			Connection connection = DataBaseUtil.getConnection();
			String idSql="select max(logId) as id from LogTab";
			PreparedStatement preparedStatement=connection.prepareStatement(idSql);
			ResultSet rs=preparedStatement.executeQuery();
			int id=0;
			if(rs!=null && rs.next())
			{
				String dbId=rs.getString("id");
				if(dbId!=null)
				{
					id=Integer.parseInt(dbId);
				}
			}id++;
			
			String qry="insert into LogTab values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
			preparedStatement=connection.prepareStatement(qry);
			String attackQry="select attack_id from attack where msg = ?";
			PreparedStatement ps=connection.prepareStatement(attackQry);			 
			for(LogBean logBean : logBeanList){
				if(logBean.getDateTime() == null){
					break;
				}
				preparedStatement.setInt(1,id);
				preparedStatement.setString(2,null);
				preparedStatement.setString(3,null);
				ps.setString(1, logBean.getMsg());
				rs = ps.executeQuery();
				if(rs!= null && rs.next()){
					String attackId = rs.getString("attack_id");
					preparedStatement.setString(3,attackId);
				}				
				//preparedStatement.setString(3,logBean.getAttackId);
				preparedStatement.setString(4,logBean.getGid());
				preparedStatement.setString(5,logBean.getMsg());
				preparedStatement.setInt(6,logBean.getPriority());
				preparedStatement.setString(7,logBean.getDateTime());
				preparedStatement.setString(8,logBean.getSc_ip());
				preparedStatement.setInt(9,logBean.getSc_port());
				preparedStatement.setString(10,logBean.getDs_ip());	
				preparedStatement.setInt(11, logBean.getDs_port());
				preparedStatement.setString(12,logBean.getProtocol());
				preparedStatement.setInt(13,logBean.getTtl());
				preparedStatement.setString(14,logBean.getTos());
				preparedStatement.setInt(15,logBean.getIdno());
				preparedStatement.setInt(16,logBean.getIpLen());
				preparedStatement.setInt(17,logBean.getDgmLen());
				preparedStatement.setInt(18,logBean.getLen());
				
				preparedStatement.execute();
				id++;
			}
			
			DataBaseUtil.closeStatement(preparedStatement);
			DataBaseUtil.closeConnection(connection);
			return true;
		}

		public String getLastUpdatedTime() throws ClassNotFoundException, SQLException {
			// TODO Auto-generated method stub
			Connection connection = DataBaseUtil.getConnection();
			String idSql="select datetime  from LogTab where logId = (select max(logId) from logTab)";
			PreparedStatement ppt=connection.prepareStatement(idSql);
			ResultSet rs=ppt.executeQuery();
			if(rs!=null && rs.next())
			{
				
				String dbDateTime=rs.getString("datetime");
				DataBaseUtil.closeStatement(ppt);
				DataBaseUtil.closeConnection(connection);
				return dbDateTime;
			}
			DataBaseUtil.closeStatement(ppt);
			DataBaseUtil.closeConnection(connection);
			return null;
		}
		
		public List<LogBean> getAllDetails() throws SQLException, ClassNotFoundException{
			Connection connection = DataBaseUtil.getConnection();
			String idSql="select max(logId) as id from LogTab";
			PreparedStatement ppt=connection.prepareStatement(idSql);
			ResultSet rs=ppt.executeQuery();
			int id=0;
			if(rs!=null && rs.next())
			{
				String dbId=rs.getString("id");
				if(dbId!=null)
				{
					id=Integer.parseInt(dbId);
				}
				id-=100;
			}
			
			idSql="select * from LogTab where logId > " + id +  "";
			PreparedStatement preparedStatement=connection.prepareStatement(idSql);
			rs=preparedStatement.executeQuery();
			List<LogBean> logBeanList = new ArrayList<LogBean>();
			while(rs.next())
			{
				LogBean logBean = new LogBean();
				
				//rs.getInt("logId");
				//rs.getString("userid");
				//rs.getString("attack_id");
				logBean.setGid(rs.getString("gid"));
				logBean.setMsg(rs.getString("msg"));
				logBean.setPriority(rs.getInt("priority"));
				logBean.setDateTime(rs.getString("datetime"));
				logBean.setSc_ip(rs.getString("scip"));
				logBean.setSc_port(rs.getInt("scPort"));
				logBean.setDs_ip(rs.getString("dsip"));
				logBean.setDs_port(rs.getInt("dsPort"));
				logBean.setProtocol(rs.getString("protocol"));
				logBean.setTtl(rs.getInt("ttl"));
				logBean.setTos(rs.getString("tos"));
				logBean.setIdno(rs.getInt("idno"));
				logBean.setIpLen(rs.getInt("ipLen"));
				logBean.setDgmLen(rs.getInt("DgmLen"));
				logBean.setLen(rs.getInt("len"));
				logBeanList.add(logBean);
			}
			DataBaseUtil.closeStatement(ppt);
			DataBaseUtil.closeConnection(connection);
			return logBeanList;
		}
		public List<String> getDistinctAttackMsg(){
			try{
			//Connection connection;
			Connection connection = DataBaseUtil.getConnection();
			String idSql="select distinct(msg) from logtab";
			PreparedStatement ppt;
			ppt = connection.prepareStatement(idSql);
			ResultSet rs=ppt.executeQuery();
			List<String> msgs = new ArrayList<String>();
			while(rs.next())
			{
				msgs.add(rs.getString("msg"));
			}
			DataBaseUtil.closeStatement(ppt);
			DataBaseUtil.closeConnection(connection);
			return msgs;
			}catch(Exception e){
				e.printStackTrace();
			}
			
			return null;
			
		}

		public List<attackBean> getAllAttackDetails(String userid) throws ClassNotFoundException, SQLException {
			Connection connection;
			connection = DataBaseUtil.getConnection();
			String idSql="select count(msg) as count,msg from logtab group by msg";
			PreparedStatement ppt;
			ppt = connection.prepareStatement(idSql);
			ResultSet rs=ppt.executeQuery();
			List<attackBean> attacks = new ArrayList<attackBean>();
			while(rs.next()){
				attackBean attack = new attackBean();
				attack.setAname(rs.getString("msg"));
				attack.setCount(Integer.parseInt(rs.getString("count")));
				attacks.add(attack);
			}
			DataBaseUtil.closeStatement(ppt);
			DataBaseUtil.closeConnection(connection);
			return attacks;
		}
}
