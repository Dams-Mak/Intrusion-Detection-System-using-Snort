package com.spring.dao;

import java.math.BigInteger;
import java.security.SecureRandom;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.spring.bean.LoginBean;
import com.spring.bean.UserBean;
import com.spring.util.DataBaseUtil;

public class UserDao {

	public List<UserBean> getAllUserDetails() throws ClassNotFoundException, SQLException{
		List<UserBean> userBeanList = new ArrayList<UserBean>();
		Connection connection = DataBaseUtil.getConnection();
		String sql = "select * from registration";
		PreparedStatement preparedStatement = connection.prepareStatement(sql);
		ResultSet rs = preparedStatement.executeQuery();
		while(rs.next()){
			UserBean user = new UserBean();
			user.setEmail(rs.getString("email"));
			user.setfName(rs.getString("fname"));
			user.setlName(rs.getString("lname"));
			user.setId(rs.getInt("userid"));
			userBeanList.add(user);
		}
		DataBaseUtil.closeConnection(connection);
		return userBeanList;
	}
	public UserBean validateUser(LoginBean bean) throws Exception{
		Connection connection = DataBaseUtil.getConnection();
		String sql = "select * from registration where email = ? and password = ?";
		PreparedStatement preparedStatement = connection.prepareStatement(sql);
		preparedStatement.setString(1, bean.getUserName());
		System.out.println(bean.getPassword());
		System.out.println( DataBaseUtil.getMd5String(bean.getPassword()));
		preparedStatement.setString(2, DataBaseUtil.getMd5String(bean.getPassword()));
		ResultSet rs = preparedStatement.executeQuery();
		System.out.println("statement executed");
		if(rs.next()){
			UserBean user = new UserBean();
			user.setfName(rs.getString("fname"));
			user.setEmail(rs.getString("email"));
			System.out.println("User found");
			DataBaseUtil.closeConnection(connection);
			return user;
		}
		DataBaseUtil.closeConnection(connection);
		return null;
	}
	public String validateUserName(UserBean bean) throws Exception{
		Connection connection = DataBaseUtil.getConnection();
		String sql = "select fname from registration where email = ? and password = ?";
		PreparedStatement preparedStatement = connection.prepareStatement(sql);
		preparedStatement.setString(1, bean.getfName());
		ResultSet rs = preparedStatement.executeQuery();
		String name = null;
		while(rs.next())
		{
			name=rs.getString(2);
			System.out.println(name);
		}
		DataBaseUtil.closeStatement(preparedStatement);
		DataBaseUtil.closeConnection(connection);
		return name;
	}

	public boolean saveUser(UserBean userBean) throws Exception {
		Connection connection = DataBaseUtil.getConnection();
		String idSql="select max(userid) as id from registration";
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
		String sql = "insert into registration values(?,?,?,?,?)";
		PreparedStatement preparedStatement = connection.prepareStatement(sql);
		preparedStatement.setString(1,id+"");
		System.out.println(id +"\t" +userBean.getfName() + "\t" + userBean.getlName()+"\t" +userBean.getPassword() +"\t" +userBean.getEmail());
		preparedStatement.setString(2,userBean.getfName());
		preparedStatement.setString(3,userBean.getlName());
		preparedStatement.setString(4,userBean.getEmail());
		preparedStatement.setString(5,DataBaseUtil.getMd5String(userBean.getPassword()));
	//	File imgfile = new File("pic.jpg");
		//FileInputStream fin = new FileInputStream(imgfile);
		//preparedStatement.setBytes(6,null);
		int row = preparedStatement.executeUpdate();
		if(row > 0 ){
			DataBaseUtil.closeStatement(preparedStatement);
			DataBaseUtil.closeConnection(connection);
			return true;
		}
		DataBaseUtil.closeStatement(preparedStatement);
		DataBaseUtil.closeConnection(connection);
		return false;
	}
	
	public UserBean changePassword(LoginBean loginBean) throws ClassNotFoundException, SQLException {
		Connection connection = DataBaseUtil.getConnection();
		String email = loginBean.getUserName();
		String idSql="select * from registration where email = ? and password = ?";
		PreparedStatement ppt=connection.prepareStatement(idSql);
		ppt.setString(1, email);
		ppt.setString(2, DataBaseUtil.getMd5String(loginBean.getPassword()));
		System.out.println("email : " + email + " password:  "+ loginBean.getPassword() );
		ResultSet rs=ppt.executeQuery();
		if(rs!=null && rs.next())
		{
			String dbId=rs.getString("userid");
			if(dbId!=null)
			{
				UserBean user = new UserBean();
				user.setEmail(email);
				user.setfName(rs.getString("fName"));
				user.setEmail(rs.getString("email"));
				String newPwd = loginBean.getNewPassword();
				user.setPassword(newPwd);
				idSql="update registration set password = ? where email = ?";
				ppt=connection.prepareStatement(idSql);
				ppt.setString(1, DataBaseUtil.getMd5String(newPwd));
				ppt.setString(2, email);
				ppt.execute();
				DataBaseUtil.closeStatement(ppt);
				DataBaseUtil.closeConnection(connection);
				return user;
			}
		}
		DataBaseUtil.closeStatement(ppt);
		DataBaseUtil.closeConnection(connection);
		return null;
	}
	
	public UserBean changeRecovery(String email) throws ClassNotFoundException, SQLException {
		Connection connection = DataBaseUtil.getConnection();
		String idSql="select * from registration where email = ?";
		PreparedStatement ppt=connection.prepareStatement(idSql);
		ppt.setString(1, email);
		ResultSet rs=ppt.executeQuery();
		if(rs!=null && rs.next())
		{
			String dbId=rs.getString("userid");
			if(dbId!=null)
			{
				UserBean user = new UserBean();
				user.setEmail(email);
				user.setfName(rs.getString("fName"));
				SecureRandom random = new SecureRandom();
				String newPwd = new BigInteger(130, random).toString(32);
				user.setEmail(rs.getString("email"));
				user.setPassword(newPwd);
				idSql="update registration set password = ? where email = ?";
				ppt=connection.prepareStatement(idSql);
				ppt.setString(1, DataBaseUtil.getMd5String(newPwd));
				ppt.setString(2, email);
				ppt.execute();
				DataBaseUtil.closeStatement(ppt);
				DataBaseUtil.closeConnection(connection);
				return user;
			}
		}
		DataBaseUtil.closeStatement(ppt);
		DataBaseUtil.closeConnection(connection);	
		return null;
	}
	public UserBean getUserDetails(String email) throws ClassNotFoundException, SQLException {
		Connection connection = DataBaseUtil.getConnection();
		String idSql="select * from registration where email = ?";
		PreparedStatement ppt=connection.prepareStatement(idSql);
		ppt.setString(1, email);
		ResultSet rs=ppt.executeQuery();
		if(rs!=null && rs.next())
		{
			String dbId=rs.getString("userid");
			if(dbId!=null)
			{
				UserBean user = new UserBean();
				user.setfName(rs.getString("fName"));
				user.setEmail(rs.getString("email"));
				user.setId(rs.getInt("userid"));
				user.setlName(rs.getString("lName"));
				DataBaseUtil.closeStatement(ppt);
				DataBaseUtil.closeConnection(connection);
				return user;//table open kr
			}
		}
		DataBaseUtil.closeStatement(ppt);
		DataBaseUtil.closeConnection(connection);
		return null;
	}
	public void deleteUser(long userid) throws SQLException, ClassNotFoundException {
		Connection connection = DataBaseUtil.getConnection();
		String idSql="delete from registration where userid = ? ";
		PreparedStatement ppt=connection.prepareStatement(idSql);
		ppt.setLong(1, userid);
		ppt.execute();
		DataBaseUtil.closeStatement(ppt);
		DataBaseUtil.closeConnection(connection);
	}
	public void addAttackMsg(String msg, String attackName) throws ClassNotFoundException, SQLException {
		Connection connection = DataBaseUtil.getConnection();
		String idSql="update attack set msg = ? where attack_name = ?";
		PreparedStatement ppt=connection.prepareStatement(idSql);
		ppt.setString(1, msg);
		ppt.setString(2, attackName);
		ppt.execute();
		DataBaseUtil.closeStatement(ppt);
		DataBaseUtil.closeConnection(connection);
		
	}
	public void updatInfo(UserBean user) throws ClassNotFoundException, SQLException {
		
		try {
			Connection connection = DataBaseUtil.getConnection();
			String idSql="update registration set  fname = ? ,lname = ?, email = ? where userid = ?";
			PreparedStatement ppt=connection.prepareStatement(idSql);
			//ppt.setBlob(4, user.getImage());
			ppt.setString(1, user.getfName());
			ppt.setString(2, user.getlName());
			ppt.setString(3, user.getEmail());
			ppt.setString(4, user.getId()+"");
			ppt.executeUpdate();
			DataBaseUtil.closeStatement(ppt);
			DataBaseUtil.closeConnection(connection);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		System.out.println("done");
	}
	
	
}
