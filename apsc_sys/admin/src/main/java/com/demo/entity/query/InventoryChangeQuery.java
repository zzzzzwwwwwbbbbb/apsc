package com.demo.entity.query;

import java.util.Date;

/**
 * @Description:库存变动表查询
 * @author：zzzzzz
*/
public class InventoryChangeQuery extends BaseQuery{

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
	private Date updateTime;

	private String updateTimeStart;

	private String updateTimeEnd;

	/**
	 * 相关文件
	 */
	private String document;

	private String documentFuzzy;

	/**
	 * 备注
	 */
	private String remark;

	private String remarkFuzzy;


	private String pesticideName;

	private String pesticideNameFuzzy;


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

	public String getPesticideNameFuzzy() {
		return pesticideNameFuzzy;
	}

	public void setPesticideNameFuzzy(String pesticideNameFuzzy) {
		this.pesticideNameFuzzy = pesticideNameFuzzy;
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

	public void setUpdateTimeStart(String updateTimeStart) {
		this.updateTimeStart = updateTimeStart;
	}

	public String getUpdateTimeStart() {
		return this.updateTimeStart;
	}

	public void setUpdateTimeEnd(String updateTimeEnd) {
		this.updateTimeEnd = updateTimeEnd;
	}

	public String getUpdateTimeEnd() {
		return this.updateTimeEnd;
	}

	public void setDocumentFuzzy(String documentFuzzy) {
		this.documentFuzzy = documentFuzzy;
	}

	public String getDocumentFuzzy() {
		return this.documentFuzzy;
	}

	public void setRemarkFuzzy(String remarkFuzzy) {
		this.remarkFuzzy = remarkFuzzy;
	}

	public String getRemarkFuzzy() {
		return this.remarkFuzzy;
	}

}