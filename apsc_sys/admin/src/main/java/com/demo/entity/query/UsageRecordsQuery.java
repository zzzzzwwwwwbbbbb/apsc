package com.demo.entity.query;

import java.util.Date;

/**
 * @Description:查询
 * @author：zzzzzz
*/
public class UsageRecordsQuery extends BaseQuery{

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

	private String cropNameFuzzy;

	/**
	 * 使用日期
	 */
	private Date applicationDate;

	private String applicationDateStart;

	private String applicationDateEnd;

	/**
	 * 数量
	 */
	private Integer quantityUsed;

	/**
	 * 操作人员
	 */
	private String operator;

	private String operatorFuzzy;

	/**
	 * 备注
	 */
	private String reamrk;

	private String reamrkFuzzy;

	/**
	 * 创建时间
	 */
	private Date createTime;

	private String createTimeStart;

	private String createTimeEnd;

	/**
	 * 更新时间
	 */
	private Date updateTime;

	private String updateTimeStart;

	private String updateTimeEnd;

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

	public void setCropNameFuzzy(String cropNameFuzzy) {
		this.cropNameFuzzy = cropNameFuzzy;
	}

	public String getCropNameFuzzy() {
		return this.cropNameFuzzy;
	}

	public void setApplicationDateStart(String applicationDateStart) {
		this.applicationDateStart = applicationDateStart;
	}

	public String getApplicationDateStart() {
		return this.applicationDateStart;
	}

	public void setApplicationDateEnd(String applicationDateEnd) {
		this.applicationDateEnd = applicationDateEnd;
	}

	public String getApplicationDateEnd() {
		return this.applicationDateEnd;
	}

	public void setOperatorFuzzy(String operatorFuzzy) {
		this.operatorFuzzy = operatorFuzzy;
	}

	public String getOperatorFuzzy() {
		return this.operatorFuzzy;
	}

	public void setReamrkFuzzy(String reamrkFuzzy) {
		this.reamrkFuzzy = reamrkFuzzy;
	}

	public String getReamrkFuzzy() {
		return this.reamrkFuzzy;
	}

	public void setCreateTimeStart(String createTimeStart) {
		this.createTimeStart = createTimeStart;
	}

	public String getCreateTimeStart() {
		return this.createTimeStart;
	}

	public void setCreateTimeEnd(String createTimeEnd) {
		this.createTimeEnd = createTimeEnd;
	}

	public String getCreateTimeEnd() {
		return this.createTimeEnd;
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

}