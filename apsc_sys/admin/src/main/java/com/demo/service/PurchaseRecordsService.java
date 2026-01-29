package com.demo.service;


import java.util.List;

import com.demo.entity.pojo.PurchaseRecords;

import com.demo.entity.query.PurchaseRecordsQuery;

import com.demo.entity.vo.PaginationResultVO;

/**
 * @Description:service
 * @author：zzzzz
 */
public interface PurchaseRecordsService{

	/**
	 * 根据条件查询列表
	 */
	List<PurchaseRecords> findListByParam(PurchaseRecordsQuery query);

	/**
	 * 根据条件查询数量
	 */
	Integer findCountByParam(PurchaseRecordsQuery query);

	/**
	 * 分页查询
	 */
	PaginationResultVO<PurchaseRecords> findListByPage(PurchaseRecordsQuery  query);

	/**
	 * 新增
	 */
	Integer  add(PurchaseRecords bean);

	/**
	 * 批量新增
	 */
	Integer  addBatch(List<PurchaseRecords> listBean);

	/**
	 * 批量新增或者修改
	 */
	Integer  addOrUpdateBatch(List<PurchaseRecords> listBean);


	/**
	 * 根据Id查询
	 */
	PurchaseRecords getPurchaseRecordsById(Integer id);

	/**
	 * 根据Id更新
	 */
	Integer updatePurchaseRecordsById(PurchaseRecords bean, Integer id);

	/**
	 * 根据Id删除
	 */
	Integer deletePurchaseRecordsById(Integer id);

	/**
	 * 保存购物记录
	 * @param purchaseRecords
	 */
    void savePurchase(List<PurchaseRecords> purchaseRecords,Integer createId);

	/**
	 * 修改状态
	 * @param id
	 */
	void updatePurchaseStatus(Integer id);
}