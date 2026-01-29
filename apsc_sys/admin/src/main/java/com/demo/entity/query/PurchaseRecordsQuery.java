package com.demo.entity.query;

import java.util.Date;

/**
 * @Description:查询
 * @author：zzzzzz
*/
public class PurchaseRecordsQuery extends BaseQuery{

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
	private String farmerId;

	private String farmerIdFuzzy;

	/**
	 * 购买数量
	 */
	private Integer quantity;

	/**
	 * 购买日期
	 */
	private Date purchaseDate;

	private String purchaseDateStart;

	private String purchaseDateEnd;

	/**
	 * 发票编号
	 */
	private String invoiceNumber;

	private String invoiceNumberFuzzy;

	/**
	 * 金额
	 */
	private Integer totalAmount;

	/**
	 * 备注
	 */
	private String remark;

	private String remarkFuzzy;

	/**
	 * 创建时间
	 */
	private Date createTime;

	private String createTimeStart;

	private String createTimeEnd;

	/**
	 * 0：未支付 1：已完成
	 */
	private Integer status;



	private String farmerName;

	private String farmerNameFuzzy;



	private String farmerPhone;

	private String farmerPhoneFuzzy;


	private String pesticideName;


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

	public void setFarmerName(String farmerName) {
		this.farmerName = farmerName;
	}

	public String getFarmerNameFuzzy() {
		return farmerNameFuzzy;
	}

	public void setFarmerNameFuzzy(String farmerNameFuzzy) {
		this.farmerNameFuzzy = farmerNameFuzzy;
	}

	public String getFarmerPhone() {
		return farmerPhone;
	}

	public void setFarmerPhone(String farmerPhone) {
		this.farmerPhone = farmerPhone;
	}

	public String getFarmerPhoneFuzzy() {
		return farmerPhoneFuzzy;
	}

	public void setFarmerPhoneFuzzy(String farmerPhoneFuzzy) {
		this.farmerPhoneFuzzy = farmerPhoneFuzzy;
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

	public void setFarmerId(String farmerId) {
		this.farmerId = farmerId;
	}

	public String getFarmerId() {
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

	public void setFarmerIdFuzzy(String farmerIdFuzzy) {
		this.farmerIdFuzzy = farmerIdFuzzy;
	}

	public String getFarmerIdFuzzy() {
		return this.farmerIdFuzzy;
	}

	public void setPurchaseDateStart(String purchaseDateStart) {
		this.purchaseDateStart = purchaseDateStart;
	}

	public String getPurchaseDateStart() {
		return this.purchaseDateStart;
	}

	public void setPurchaseDateEnd(String purchaseDateEnd) {
		this.purchaseDateEnd = purchaseDateEnd;
	}

	public String getPurchaseDateEnd() {
		return this.purchaseDateEnd;
	}

	public void setInvoiceNumberFuzzy(String invoiceNumberFuzzy) {
		this.invoiceNumberFuzzy = invoiceNumberFuzzy;
	}

	public String getInvoiceNumberFuzzy() {
		return this.invoiceNumberFuzzy;
	}

	public void setRemarkFuzzy(String remarkFuzzy) {
		this.remarkFuzzy = remarkFuzzy;
	}

	public String getRemarkFuzzy() {
		return this.remarkFuzzy;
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

}