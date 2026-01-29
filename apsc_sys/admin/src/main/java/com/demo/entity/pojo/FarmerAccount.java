package com.demo.entity.pojo;

import java.io.Serializable;


public class FarmerAccount implements Serializable {

	/**
	 * 用户ID
	 */
	private Integer userId;

	/**
	 * 昵称
	 */
	private String name;

	/**
	 * 性别 0:女 1:男
	 */
	private Integer sex;

	/**
	 * 电话号码
	 */
	private String phone;

	/**
	 * 家庭地址
	 */
	private String location;

	/**
	 * 总金额
	 */
	private Integer totalAmount;


	private Integer createId;


	public Integer getCreateId() {
		return createId;
	}

	public void setCreateId(Integer createId) {
		this.createId = createId;
	}

	public void setUserId(Integer userId) {
		this.userId = userId;
	}

	public Integer getUserId() {
		return this.userId;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getName() {
		return this.name;
	}

	public void setSex(Integer sex) {
		this.sex = sex;
	}

	public Integer getSex() {
		return this.sex;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getPhone() {
		return this.phone;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getLocation() {
		return this.location;
	}

	public void setTotalAmount(Integer totalAmount) {
		this.totalAmount = totalAmount;
	}

	public Integer getTotalAmount() {
		return this.totalAmount;
	}

	@Override
	public String toString() {
		return "用户ID:" + userId + ",昵称:" + name + ",性别 0:女 1:男:" + sex + ",电话号码:" + phone + ",家庭地址:" + location + ",总金额:" + totalAmount + "";
	}

}