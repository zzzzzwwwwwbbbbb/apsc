package com.demo.entity.pojo;

import java.io.Serializable;


public class Category implements Serializable {

	/**
	 * 分类id
	 */
	private Integer categoryId;

	/**
	 * 分类名称
	 */
	private String categoryName;

	/**
	 * 0：农产品分类 1 作物分类
	 */
	private Integer type;


	private Integer createId;

	public Integer getCreateId() {
		return createId;
	}

	public void setCreateId(Integer createId) {
		this.createId = createId;
	}

	public void setCategoryId(Integer categoryId) {
		this.categoryId = categoryId;
	}

	public Integer getCategoryId() {
		return this.categoryId;
	}

	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}

	public String getCategoryName() {
		return this.categoryName;
	}

	public void setType(Integer type) {
		this.type = type;
	}

	public Integer getType() {
		return this.type;
	}

	@Override
	public String toString() {
		return "分类id:" + categoryId + ",分类名称:" + categoryName + ",0：农产品分类 1 作物分类:" + type + "";
	}

}