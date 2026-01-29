package com.demo.entity.query;

import java.util.Date;

import java.math.BigDecimal;

/**
 * @Description:查询
 * @author：zzzzzz
*/
public class Contact2InfoQuery extends BaseQuery{

	/**
	 * 合同收款信息id
	 */
	private Integer id;

	/**
	 * 合同id
	 */
	private Integer contactId;

	/**
	 * 收款时间
	 */
	private Date collectionTime;

	private String collectionTimeStart;

	private String collectionTimeEnd;

	/**
	 * 收款金额
	 */
	private BigDecimal collectionAmount;

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getId() {
		return this.id;
	}

	public void setContactId(Integer contactId) {
		this.contactId = contactId;
	}

	public Integer getContactId() {
		return this.contactId;
	}

	public void setCollectionTime(Date collectionTime) {
		this.collectionTime = collectionTime;
	}

	public Date getCollectionTime() {
		return this.collectionTime;
	}

	public void setCollectionAmount(BigDecimal collectionAmount) {
		this.collectionAmount = collectionAmount;
	}

	public BigDecimal getCollectionAmount() {
		return this.collectionAmount;
	}

	public void setCollectionTimeStart(String collectionTimeStart) {
		this.collectionTimeStart = collectionTimeStart;
	}

	public String getCollectionTimeStart() {
		return this.collectionTimeStart;
	}

	public void setCollectionTimeEnd(String collectionTimeEnd) {
		this.collectionTimeEnd = collectionTimeEnd;
	}

	public String getCollectionTimeEnd() {
		return this.collectionTimeEnd;
	}

}