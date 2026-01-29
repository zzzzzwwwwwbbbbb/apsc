package com.demo.service;


import java.util.List;

import com.demo.entity.pojo.InventoryChange;

import com.demo.entity.query.InventoryChangeQuery;

import com.demo.entity.vo.PaginationResultVO;

/**
 * @Description:库存变动表service
 * @author：zzzzzzz
*/
public interface InventoryChangeService{

	/**
	 * 根据条件查询列表
	 */
	List<InventoryChange> findListByParam(InventoryChangeQuery query);

	/**
	 * 根据条件查询数量
	 */
	Integer findCountByParam(InventoryChangeQuery query);

	/**
	 * 分页查询
	 */
	PaginationResultVO<InventoryChange> findListByPage(InventoryChangeQuery  query);

	/**
	 * 新增
	 */
	Integer  add(InventoryChange bean);

	/**
	 * 批量新增
	 */
	Integer  addBatch(List<InventoryChange> listBean);

	/**
	 * 批量新增或者修改
	 */
	Integer  addOrUpdateBatch(List<InventoryChange> listBean);


	/**
	 * 根据Id查询
	 */
	InventoryChange getInventoryChangeById(Integer id);

	/**
	 * 根据Id更新
	 */
	Integer updateInventoryChangeById(InventoryChange bean, Integer id);

	/**
	 * 根据Id删除
	 */
	Integer deleteInventoryChangeById(Integer id);


	/**
	 * 保存产品变动明细
	 * @param inventoryChange
	 */
    void saveInventorChange(InventoryChange inventoryChange);

}