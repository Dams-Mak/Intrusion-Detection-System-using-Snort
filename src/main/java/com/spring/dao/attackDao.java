package com.spring.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.spring.bean.LogBean;
import com.spring.bean.LoginBean;
import com.spring.bean.UserBean;
import com.spring.bean.attackBean;
import com.spring.util.DataBaseUtil;

public class attackDao {
	
	public boolean saveAttack(attackBean ab) throws Exception {
		// TODO Auto-generated method stub
		Connection connection = DataBaseUtil.getConnection();
		String idSql="select max(attack_id) as id from attack";
		PreparedStatement ppt=connection.prepareStatement(idSql);
		ResultSet rs=ppt.executeQuery();
		int id=100;
		if(rs!=null && rs.next())
		{
			String dbId=rs.getString("id");
			if(dbId!=null)
			{
				id=Integer.parseInt(dbId);
			}
		}id++;
		String sql = "insert into attack values(?,?,?)";
		PreparedStatement preparedStatement = connection.prepareStatement(sql);
		preparedStatement.setString(1,id+"");
		System.out.println(id +"\t" +ab.getAname());
		preparedStatement.setString(2,ab.getAname());
		System.out.println("attack:" +"\t" +ab.getAname());
		
		int row = preparedStatement.executeUpdate();
		if(row > 0 ){
			DataBaseUtil.closeStatement(ppt);
			DataBaseUtil.closeConnection(connection);
			return true;
		}
		DataBaseUtil.closeStatement(ppt);
		DataBaseUtil.closeConnection(connection);
		return false;
	}
	public boolean ViewAttackMsg(LogBean bean)throws Exception
	{
		Connection connection = DataBaseUtil.getConnection();
		String qry="select distinct(msg) from logtab";
		PreparedStatement preparedStatement=connection.prepareStatement(qry);
		ResultSet rs=preparedStatement.executeQuery();
		int count=0;
		while(rs.next())
		{
			String msg=rs.getString(4);
			
			
		}
		DataBaseUtil.closeStatement(preparedStatement);
		DataBaseUtil.closeConnection(connection);
		return true;
	
	}
	


}
