package com.demo.entity.pojo;

import java.io.Serializable;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

import org.springframework.format.annotation.DateTimeFormat;

public class UsageRecords implements Serializable {

	/**
	 * 主键
	 */
	private Integer id;

	/**
	 * 关联农药信息id
	 */
	private Integer pesticideId;

	/**
	 * 农作物名称
	 */
	private String cropName;

	/**
	 * 使用日期
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date applicationDate;

	/**
	 * 数量
	 */
	private Integer quantityUsed;

	/**
	 * 操作人员
	 */
	private String operator;

	/**
	 * 备注
	 */
	private String reamrk;

	/**
	 * 创建时间
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date createTime;

	/**
	 * 更新时间
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date updateTime;

	/**
	 * 农作物分类
	 */
	private Integer cropType;

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getId() {
		return this.id;
	}

	public void setPesticideId(Integer pesticideId) {
		this.pesticideId = pesticideId;
	}

	public Integer getPesticideId() {
		return this.pesticideId;
	}

	public void setCropName(String cropName) {
		this.cropName = cropName;
	}

	public String getCropName() {
		return this.cropName;
	}

	public void setApplicationDate(Date applicationDate) {
		this.applicationDate = applicationDate;
	}

	public Date getApplicationDate() {
		return this.applicationDate;
	}

	public void setQuantityUsed(Integer quantityUsed) {
		this.quantityUsed = quantityUsed;
	}

	public Integer getQuantityUsed() {
		return this.quantityUsed;
	}

	public void setOperator(String operator) {
		this.operator = operator;
	}

	public String getOperator() {
		return this.operator;
	}

	public void setReamrk(String reamrk) {
		this.reamrk = reamrk;
	}

	public String getReamrk() {
		return this.reamrk;
	}

	public void setCreateTime(Date createTime) {
		this.createTime = createTime;
	}

	public Date getCreateTime() {
		return this.createTime;
	}

	public void setUpdateTime(Date updateTime) {
		this.updateTime = updateTime;
	}

	public Date getUpdateTime() {
		return this.updateTime;
	}

	public void setCropType(Integer cropType) {
		this.cropType = cropType;
	}

	public Integer getCropType() {
		return this.cropType;
	}

	@Override
	public String toString() {
		return "主键:" + id + ",关联农药信息id:" + pesticideId + ",农作物名称:" + cropName + ",使用日期:" + applicationDate + ",数量:" + quantityUsed + ",操作人员:" + operator + ",备注:" + reamrk + ",创建时间:" + createTime + ",更新时间:" + updateTime + ",农作物分类:" + cropType + "";
	}

}