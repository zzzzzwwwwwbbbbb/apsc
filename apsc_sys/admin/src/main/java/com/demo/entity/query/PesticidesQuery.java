package com.demo.entity.query;

import java.util.Date;

import java.math.BigDecimal;

/**
 * @Description:农药信息表查询
 * @author：zzzzzz
*/
public class PesticidesQuery extends BaseQuery{

	/**
	 * 农药产品id
	 */
	private Integer id;

	/**
	 * 名称
	 */
	private String name;

	private String nameFuzzy;

	/**
	 * 主要成份
	 */
	private String ingredient;

	private String ingredientFuzzy;

	/**
	 * 生产批号
	 */
	private String batchNumber;

	private String batchNumberFuzzy;

	/**
	 * 有效期
	 */
	private Date expirationDate;

	private String expirationDateStart;

	private String expirationDateEnd;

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

	private String useInstructionFuzzy;

	/**
	 * 图片地址
	 */
	private String avatar;

	private String avatarFuzzy;


	private Integer createId;

	public Integer getCreateId() {
		return createId;
	}

	public void setCreateId(Integer createId) {
		this.createId = createId;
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

	public void setNameFuzzy(String nameFuzzy) {
		this.nameFuzzy = nameFuzzy;
	}

	public String getNameFuzzy() {
		return this.nameFuzzy;
	}

	public void setIngredientFuzzy(String ingredientFuzzy) {
		this.ingredientFuzzy = ingredientFuzzy;
	}

	public String getIngredientFuzzy() {
		return this.ingredientFuzzy;
	}

	public void setBatchNumberFuzzy(String batchNumberFuzzy) {
		this.batchNumberFuzzy = batchNumberFuzzy;
	}

	public String getBatchNumberFuzzy() {
		return this.batchNumberFuzzy;
	}

	public void setExpirationDateStart(String expirationDateStart) {
		this.expirationDateStart = expirationDateStart;
	}

	public String getExpirationDateStart() {
		return this.expirationDateStart;
	}

	public void setExpirationDateEnd(String expirationDateEnd) {
		this.expirationDateEnd = expirationDateEnd;
	}

	public String getExpirationDateEnd() {
		return this.expirationDateEnd;
	}

	public void setUseInstructionFuzzy(String useInstructionFuzzy) {
		this.useInstructionFuzzy = useInstructionFuzzy;
	}

	public String getUseInstructionFuzzy() {
		return this.useInstructionFuzzy;
	}

	public void setAvatarFuzzy(String avatarFuzzy) {
		this.avatarFuzzy = avatarFuzzy;
	}

	public String getAvatarFuzzy() {
		return this.avatarFuzzy;
	}

}