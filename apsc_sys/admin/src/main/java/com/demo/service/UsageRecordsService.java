package com.demo.service;


import java.util.List;

import com.demo.entity.pojo.UsageRecords;

import com.demo.entity.query.UsageRecordsQuery;

import com.demo.entity.vo.PaginationResultVO;

/**
 * @Description:service
 * @author：zzzzz
 */
public interface UsageRecordsService{

	/**
	 * 根据条件查询列表
	 */
	List<UsageRecords> findListByParam(UsageRecordsQuery query);

	/**
	 * 根据条件查询数量
	 */
	Integer findCountByParam(UsageRecordsQuery query);

	/**
	 * 分页查询
	 */
	PaginationResultVO<UsageRecords> findListByPage(UsageRecordsQuery  query);

	/**
	 * 新增
	 */
	Integer  add(UsageRecords bean);

	/**
	 * 批量新增
	 */
	Integer  addBatch(List<UsageRecords> listBean);

	/**
	 * 批量新增或者修改
	 */
	Integer  addOrUpdateBatch(List<UsageRecords> listBean);


	/**
	 * 根据Id查询
	 */
	UsageRecords getUsageRecordsById(Integer id);

	/**
	 * 根据Id更新
	 */
	Integer updateUsageRecordsById(UsageRecords bean, Integer id);

	/**
	 * 根据Id删除
	 */
	Integer deleteUsageRecordsById(Integer id);

}