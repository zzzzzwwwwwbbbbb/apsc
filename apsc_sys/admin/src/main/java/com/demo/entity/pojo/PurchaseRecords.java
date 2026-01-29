package com.demo.entity.pojo;

import java.io.Serializable;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class PurchaseRecords implements Serializable {

	/**
	 * 主键id
	 */
	private Integer id;

	/**
	 * 农药信息表的外键
	 */
	private Integer pesticideId;

	/**
	 * 农户账户
	 */
	private Integer farmerId;

	/**
	 * 购买数量
	 */
	private Integer quantity;

	/**
	 * 购买日期
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date purchaseDate;

	/**
	 * 发票编号
	 */
	private String invoiceNumber;

	/**
	 * 金额
	 */
	private Integer totalAmount;

	/**
	 * 备注
	 */
	private String remark;

	/**
	 * 创建时间
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date createTime;

	/**
	 * 0：未支付 1：已完成
	 */
	private Integer status;

	/**
	 * 产品id
	 */
	private String pesticideIds;

	public String getPesticideIds() {
		return pesticideIds;
	}

	public void setPesticideIds(String pesticideIds) {
		this.pesticideIds = pesticideIds;
	}

	private String farmerName;

	private String farmerPhone;


	private  String pesticideName;


	private Integer createId;

	public Integer getCreateId() {
		return createId;
	}

	public void setCreateId(Integer createId) {
		this.createId = createId;
	}

	public String getPesticideName() {
		return pesticideName;
	}

	public void setPesticideName(String pesticideName) {
		this.pesticideName = pesticideName;
	}

	public String getFarmerName() {
		return farmerName;
	}

	public String getFarmerPhone() {
		return farmerPhone;
	}

	public void setFarmerPhone(String farmerPhone) {
		this.farmerPhone = farmerPhone;
	}

	public void setFarmerName(String farmerName) {
		this.farmerName = farmerName;
	}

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

	public void setFarmerId(Integer farmerId) {
		this.farmerId = farmerId;
	}

	public Integer getFarmerId() {
		return this.farmerId;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public Integer getQuantity() {
		return this.quantity;
	}

	public void setPurchaseDate(Date purchaseDate) {
		this.purchaseDate = purchaseDate;
	}

	public Date getPurchaseDate() {
		return this.purchaseDate;
	}

	public void setInvoiceNumber(String invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
	}

	public String getInvoiceNumber() {
		return this.invoiceNumber;
	}

	public void setTotalAmount(Integer totalAmount) {
		this.totalAmount = totalAmount;
	}

	public Integer getTotalAmount() {
		return this.totalAmount;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public String getRemark() {
		return this.remark;
	}

	public void setCreateTime(Date createTime) {
		this.createTime = createTime;
	}

	public Date getCreateTime() {
		return this.createTime;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}

	public Integer getStatus() {
		return this.status;
	}

	@Override
	public String toString() {
		return "主键id:" + id + ",农药信息表的外键:" + pesticideId + ",农户账户:" + farmerId + ",购买数量:" + quantity + ",购买日期:" + purchaseDate + ",发票编号:" + invoiceNumber + ",金额:" + totalAmount + ",备注:" + remark + ",创建时间:" + createTime + ",0：未支付 1：已完成:" + status + "";
	}

}