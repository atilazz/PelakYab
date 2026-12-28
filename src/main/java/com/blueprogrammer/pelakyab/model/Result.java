package com.blueprogrammer.pelakyab.model;

public class Result{
	private String captchaCode;
	private String captcha;
	private String ip;
	private int count;
	private String key;

	public String getCaptchaCode(){
		return captchaCode;
	}

	public String getCaptcha(){
		return captcha;
	}

	public String getIp(){
		return ip;
	}

	public int getCount(){
		return count;
	}

	public String getKey(){
		return key;
	}
}
