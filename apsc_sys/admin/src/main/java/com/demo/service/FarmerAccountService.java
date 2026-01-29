package com.demo.service;


import java.util.List;

import com.demo.entity.pojo.FarmerAccount;

import com.demo.entity.query.FarmerAccountQuery;

import com.demo.entity.vo.PaginationResultVO;

/**
 * @Description:service
 * @author：zzzzz
*/
public interface FarmerAccountService{

	/**
	 * 根据条件查询列表
	 */
	List<FarmerAccount> findListByParam(FarmerAccountQuery query);

	/**
	 * 根据条件查询数量
	 */
	Integer findCountByParam(FarmerAccountQuery query);

	/**
	 * 分页查询
	 */
	PaginationResultVO<FarmerAccount> findListByPage(FarmerAccountQuery  query);

	/**
	 * 新增
	 */
	Integer  add(FarmerAccount bean);

	/**
	 * 批量新增
	 */
	Integer  addBatch(List<FarmerAccount> listBean);

	/**
	 * 批量新增或者修改
	 */
	Integer  addOrUpdateBatch(List<FarmerAccount> listBean);


	/**
	 * 根据UserId查询
	 */
	FarmerAccount getFarmerAccountByUserId(Integer userId);

	/**
	 * 根据UserId更新
	 */
	Integer updateFarmerAccountByUserId(FarmerAccount bean, Integer userId);

	/**
	 * 根据UserId删除
	 */
	Integer deleteFarmerAccountByUserId(Integer userId);


	/**
	 * 保存顾客信息
	 * @param farmerAccount
	 */
    void saveCustomer(FarmerAccount farmerAccount);
}