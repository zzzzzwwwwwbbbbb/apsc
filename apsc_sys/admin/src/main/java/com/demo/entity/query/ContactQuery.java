package com.demo.entity.query;

import java.util.Date;

import java.math.BigDecimal;

/**
 * @Description:查询
 * @author：zzzzzz
*/
public class ContactQuery extends BaseQuery{

	/**
	 * 合同id
	 */
	private Integer contactId;

	/**
	 * 合同名称
	 */
	private String contactName;

	private String contactNameFuzzy;

	/**
	 * 甲方名称
	 */
	private String contactAName;

	private String contactANameFuzzy;

	/**
	 * 已方名称
	 */
	private String contactBName;

	private String contactBNameFuzzy;

	/**
	 * 开始时间
	 */
	private Date startTime;

	private String startTimeStart;

	private String startTimeEnd;

	/**
	 * 结束时间
	 */
	private Date endTime;

	private String endTimeStart;

	private String endTimeEnd;

	/**
	 * 合同金额
	 */
	private BigDecimal contactAmount;

	/**
	 * 备注
	 */
	private String mark;

	private String markFuzzy;

	/**
	 * 附件
	 */
	private String attachment;

	private String attachmentFuzzy;

	public void setContactId(Integer contactId) {
		this.contactId = contactId;
	}

	public Integer getContactId() {
		return this.contactId;
	}

	public void setContactName(String contactName) {
		this.contactName = contactName;
	}

	public String getContactName() {
		return this.contactName;
	}

	public void setContactAName(String contactAName) {
		this.contactAName = contactAName;
	}

	public String getContactAName() {
		return this.contactAName;
	}

	public void setContactBName(String contactBName) {
		this.contactBName = contactBName;
	}

	public String getContactBName() {
		return this.contactBName;
	}

	public void setStartTime(Date startTime) {
		this.startTime = startTime;
	}

	public Date getStartTime() {
		return this.startTime;
	}

	public void setEndTime(Date endTime) {
		this.endTime = endTime;
	}

	public Date getEndTime() {
		return this.endTime;
	}

	public void setContactAmount(BigDecimal contactAmount) {
		this.contactAmount = contactAmount;
	}

	public BigDecimal getContactAmount() {
		return this.contactAmount;
	}

	public void setMark(String mark) {
		this.mark = mark;
	}

	public String getMark() {
		return this.mark;
	}

	public void setAttachment(String attachment) {
		this.attachment = attachment;
	}

	public String getAttachment() {
		return this.attachment;
	}

	public void setContactNameFuzzy(String contactNameFuzzy) {
		this.contactNameFuzzy = contactNameFuzzy;
	}

	public String getContactNameFuzzy() {
		return this.contactNameFuzzy;
	}

	public void setContactANameFuzzy(String contactANameFuzzy) {
		this.contactANameFuzzy = contactANameFuzzy;
	}

	public String getContactANameFuzzy() {
		return this.contactANameFuzzy;
	}

	public void setContactBNameFuzzy(String contactBNameFuzzy) {
		this.contactBNameFuzzy = contactBNameFuzzy;
	}

	public String getContactBNameFuzzy() {
		return this.contactBNameFuzzy;
	}

	public void setStartTimeStart(String startTimeStart) {
		this.startTimeStart = startTimeStart;
	}

	public String getStartTimeStart() {
		return this.startTimeStart;
	}

	public void setStartTimeEnd(String startTimeEnd) {
		this.startTimeEnd = startTimeEnd;
	}

	public String getStartTimeEnd() {
		return this.startTimeEnd;
	}

	public void setEndTimeStart(String endTimeStart) {
		this.endTimeStart = endTimeStart;
	}

	public String getEndTimeStart() {
		return this.endTimeStart;
	}

	public void setEndTimeEnd(String endTimeEnd) {
		this.endTimeEnd = endTimeEnd;
	}

	public String getEndTimeEnd() {
		return this.endTimeEnd;
	}

	public void setMarkFuzzy(String markFuzzy) {
		this.markFuzzy = markFuzzy;
	}

	public String getMarkFuzzy() {
		return this.markFuzzy;
	}

	public void setAttachmentFuzzy(String attachmentFuzzy) {
		this.attachmentFuzzy = attachmentFuzzy;
	}

	public String getAttachmentFuzzy() {
		return this.attachmentFuzzy;
	}

}