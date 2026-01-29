package com.demo.entity.pojo;

import java.io.Serializable;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;


public class Pesticides implements Serializable {

	/**
	 * 农药产品id
	 */
	private Integer id;

	/**
	 * 名称
	 */
	private String name;

	/**
	 * 主要成份
	 */
	private String ingredient;

	/**
	 * 生产批号
	 */
	private String batchNumber;

	/**
	 * 有效期
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date expirationDate;

	/**
	 * 单价
	 */
	private BigDecimal unitPrice;

	/**
	 * 最低库存警戒
	 */
	private Integer minStockLeve;

	/**
	 * 分类Id
	 */
	private Integer category;

	/**
	 * 使用说明
	 */
	private String useInstruction;

	/**
	 * 图片地址
	 */
	private String avatar;

	private String categoryName;

	private Integer quntity;



	private Integer createId;

	public Integer getCreateId() {
		return createId;
	}

	public void setCreateId(Integer createId) {
		this.createId = createId;
	}

	public Integer getQuntity() {
		return quntity;
	}

	public void setQuntity(Integer quntity) {
		this.quntity = quntity;
	}

	public String getCategoryName() {
		return categoryName;
	}

	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getId() {
		return this.id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getName() {
		return this.name;
	}

	public void setIngredient(String ingredient) {
		this.ingredient = ingredient;
	}

	public String getIngredient() {
		return this.ingredient;
	}

	public void setBatchNumber(String batchNumber) {
		this.batchNumber = batchNumber;
	}

	public String getBatchNumber() {
		return this.batchNumber;
	}

	public void setExpirationDate(Date expirationDate) {
		this.expirationDate = expirationDate;
	}

	public Date getExpirationDate() {
		return this.expirationDate;
	}

	public void setUnitPrice(BigDecimal unitPrice) {
		this.unitPrice = unitPrice;
	}

	public BigDecimal getUnitPrice() {
		return this.unitPrice;
	}

	public void setMinStockLeve(Integer minStockLeve) {
		this.minStockLeve = minStockLeve;
	}

	public Integer getMinStockLeve() {
		return this.minStockLeve;
	}

	public void setCategory(Integer category) {
		this.category = category;
	}

	public Integer getCategory() {
		return this.category;
	}

	public void setUseInstruction(String useInstruction) {
		this.useInstruction = useInstruction;
	}

	public String getUseInstruction() {
		return this.useInstruction;
	}

	public void setAvatar(String avatar) {
		this.avatar = avatar;
	}

	public String getAvatar() {
		return this.avatar;
	}

	@Override
	public String toString() {
		return "农药产品id:" + id + ",名称:" + name + ",主要成份:" + ingredient + ",生产批号:" + batchNumber + ",有效期:" + expirationDate + ",单价:" + unitPrice + ",最低库存警戒:" + minStockLeve + ",分类Id:" + category + ",使用说明:" + useInstruction + ",图片地址:" + avatar + "";
	}

}