package com.demo.entity.pojo;

import java.io.Serializable;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

import org.springframework.format.annotation.DateTimeFormat;

public class InventoryChange implements Serializable {

	/**
	 * 库存变动表
	 */
	private Integer id;

	/**
	 * 关联农药信息id
	 */
	private Integer pesticideId;


	/**
	 * 0:购买 1：消耗
	 */
	private Integer changeType;

	/**
	 * 数量
	 */
	private Integer quntity;

	/**
	 * 变动日期
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date updateTime;

	/**
	 * 相关文件
	 */
	private String document;

	/**
	 * 备注
	 */
	private String remark;



	private String	pesticideName;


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

	public void setChangeType(Integer changeType) {
		this.changeType = changeType;
	}

	public Integer getChangeType() {
		return this.changeType;
	}

	public void setQuntity(Integer quntity) {
		this.quntity = quntity;
	}

	public Integer getQuntity() {
		return this.quntity;
	}

	public void setUpdateTime(Date updateTime) {
		this.updateTime = updateTime;
	}

	public Date getUpdateTime() {
		return this.updateTime;
	}

	public void setDocument(String document) {
		this.document = document;
	}

	public String getDocument() {
		return this.document;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public String getRemark() {
		return this.remark;
	}

	@Override
	public String toString() {
		return "库存变动表:" + id + ",关联农药信息id:" + pesticideId + ",0:购买 1：消耗:" + changeType + ",数量:" + quntity + ",变动日期:" + updateTime + ",相关文件:" + document + ",备注:" + remark + "";
	}

}