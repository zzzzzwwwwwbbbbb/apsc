package com.demo.entity.query;

/**
 * @Description:查询
 * @author：zzzzzz
*/
public class FarmerAccountQuery extends BaseQuery{

	/**
	 * 用户ID
	 */
	private String userId;

	private String userIdFuzzy;

	/**
	 * 昵称
	 */
	private String name;

	private String nameFuzzy;

	/**
	 * 性别 0:女 1:男
	 */
	private Integer sex;

	/**
	 * 电话号码
	 */
	private String phone;

	private String phoneFuzzy;

	/**
	 * 家庭地址
	 */
	private String location;

	private String locationFuzzy;

	/**
	 * 总金额
	 */
	private Integer totalAmount;


	private  Integer createId;


	public Integer getCreateId() {
		return createId;
	}

	public void setCreateId(Integer createId) {
		this.createId = createId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getUserId() {
		return this.userId;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getName() {
		return this.name;
	}

	public void setSex(Integer sex) {
		this.sex = sex;
	}

	public Integer getSex() {
		return this.sex;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getPhone() {
		return this.phone;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getLocation() {
		return this.location;
	}

	public void setTotalAmount(Integer totalAmount) {
		this.totalAmount = totalAmount;
	}

	public Integer getTotalAmount() {
		return this.totalAmount;
	}

	public void setUserIdFuzzy(String userIdFuzzy) {
		this.userIdFuzzy = userIdFuzzy;
	}

	public String getUserIdFuzzy() {
		return this.userIdFuzzy;
	}

	public void setNameFuzzy(String nameFuzzy) {
		this.nameFuzzy = nameFuzzy;
	}

	public String getNameFuzzy() {
		return this.nameFuzzy;
	}

	public void setPhoneFuzzy(String phoneFuzzy) {
		this.phoneFuzzy = phoneFuzzy;
	}

	public String getPhoneFuzzy() {
		return this.phoneFuzzy;
	}

	public void setLocationFuzzy(String locationFuzzy) {
		this.locationFuzzy = locationFuzzy;
	}

	public String getLocationFuzzy() {
		return this.locationFuzzy;
	}

}