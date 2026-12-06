package com.blackrussia.launcher.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class Servers {

	@SerializedName("action")
	@Expose
	private boolean action;

	@SerializedName("color")
	@Expose
	private String color;

	@SerializedName("dopname")
	@Expose
	private String dopname;

	@SerializedName("name")
	@Expose
	private String name;

	@SerializedName("online")
	@Expose
	private int online;

	@SerializedName("maxonline")
	@Expose
	private int maxonline;

	@SerializedName("сonnector")
	@Expose
	private int сonnector;
	public Servers(boolean action, String color, String dopname, String name, int online, int maxonline,int сonnector) {
		this.color = color;
		this.action = action;
		this.dopname = dopname;
		this.name = name;
		this.online = online;
		this.maxonline = maxonline;
		this.сonnector = сonnector;
	}
	 
	public String getname() {
		return name;
	}
	public boolean getaction() {
		return action;
	}

    public String getDopname() {
		 return dopname;
	}

    public String getColor() {
		return color;
	}
	
	public int getOnline(){
		return online;
	}

	public int getСonnector() { return сonnector; }

	public int getmaxOnline(){
		return maxonline;
	}
}