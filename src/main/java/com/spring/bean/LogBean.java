package com.spring.bean;

public class LogBean {
	//private Long uid;
	private String gid;
	private String msg;
	private int priority;
	private String sc_ip;
	private int sc_port;
	private String ds_ip;
	private int ds_port;
	private String protocol;
	private int ttl;
	private String tos;
	private int idno; 
	private int ipLen;
	private int dgmLen;
	private int len;
	private String dateTime;
	public String getGid() {
		return gid;
	}
	public void setGid(String gid) {
		this.gid = gid;
	}
	public String getMsg() {
		return msg;
	}
	public void setMsg(String msg) {
		this.msg = msg;
	}
	public int getPriority() {
		return priority;
	}
	public void setPriority(int priority) {
		this.priority = priority;
	}
	public String getSc_ip() {
		return sc_ip;
	}
	public void setSc_ip(String sc_ip) {
		this.sc_ip = sc_ip;
	}
	public int getSc_port() {
		return sc_port;
	}
	public void setSc_port(int sc_port) {
		this.sc_port = sc_port;
	}
	public String getDs_ip() {
		return ds_ip;
	}
	public void setDs_ip(String ds_ip) {
		this.ds_ip = ds_ip;
	}
	public int getDs_port() {
		return ds_port;
	}
	public void setDs_port(int ds_port) {
		this.ds_port = ds_port;
	}
	public String getProtocol() {
		return protocol;
	}
	public void setProtocol(String protocol) {
		this.protocol = protocol;
	}
	public int getTtl() {
		return ttl;
	}
	public void setTtl(int ttl) {
		this.ttl = ttl;
	}
	public String getTos() {
		return tos;
	}
	public void setTos(String tos) {
		this.tos = tos;
	}
	public int getIdno() {
		return idno;
	}
	public void setIdno(int idno) {
		this.idno = idno;
	}
	public int getIpLen() {
		return ipLen;
	}
	public void setIpLen(int ipLen) {
		this.ipLen = ipLen;
	}
	public int getDgmLen() {
		return dgmLen;
	}
	public void setDgmLen(int dgmLen) {
		this.dgmLen = dgmLen;
	}
	public int getLen() {
		return len;
	}
	public void setLen(int len) {
		this.len = len;
	}
	public String getDateTime() {
		return dateTime;
	}
	public void setDateTime(String dateTime) {
		this.dateTime = dateTime;
	}
	
}
