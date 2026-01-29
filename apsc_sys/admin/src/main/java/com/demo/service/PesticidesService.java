package com.demo.service;


import java.util.List;

import com.demo.entity.pojo.Pesticides;

import com.demo.entity.query.PesticidesQuery;

import com.demo.entity.vo.PaginationResultVO;

/**
 * @Description:农药信息表service
 * @author：zzzzzz
*/
public interface PesticidesService{

	/**
	 * 根据条件查询列表
	 */
	List<Pesticides> findListByParam(PesticidesQuery query);

	/**
	 * 根据条件查询数量
	 */
	Integer findCountByParam(PesticidesQuery query);

	/**
	 * 分页查询
	 */
	PaginationResultVO<Pesticides> findListByPage(PesticidesQuery  query);

	/**
	 * 新增
	 */
	Integer  add(Pesticides bean);

	/**
	 * 批量新增
	 */
	Integer  addBatch(List<Pesticides> listBean);

	/**
	 * 批量新增或者修改
	 */
	Integer  addOrUpdateBatch(List<Pesticides> listBean);


	/**
	 * 根据Id查询
	 */
	Pesticides getPesticidesById(Integer id);

	/**
	 * 根据Id更新
	 */
	Integer updatePesticidesById(Pesticides bean, Integer id);

	/**
	 * 根据Id删除
	 */
	Integer deletePesticidesById(Integer id);

	/**
	 * 保存产品
	 * @param pesticides
	 */
    void savePesticides(Pesticides pesticides);

}