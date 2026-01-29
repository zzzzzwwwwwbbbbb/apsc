package com.demo.service;


import java.util.List;

import com.demo.entity.pojo.Category;

import com.demo.entity.query.CategoryQuery;

import com.demo.entity.vo.PaginationResultVO;

/**
 * @Description:service
 * @author：zzzzz
*/
public interface CategoryService{

	/**
	 * 根据条件查询列表
	 */
	List<Category> findListByParam(CategoryQuery query);

	/**
	 * 根据条件查询数量
	 */
	Integer findCountByParam(CategoryQuery query);

	/**
	 * 分页查询
	 */
	PaginationResultVO<Category> findListByPage(CategoryQuery  query);

	/**
	 * 新增
	 */
	Integer  add(Category bean);

	/**
	 * 批量新增
	 */
	Integer  addBatch(List<Category> listBean);

	/**
	 * 批量新增或者修改
	 */
	Integer  addOrUpdateBatch(List<Category> listBean);


	/**
	 * 根据CategoryId查询
	 */
	Category getCategoryByCategoryId(Integer categoryId);

	/**
	 * 根据CategoryId更新
	 */
	Integer updateCategoryByCategoryId(Category bean, Integer categoryId);

	/**
	 * 根据CategoryId删除
	 */
	Integer deleteCategoryByCategoryId(Integer categoryId);


	/**
	 * 保存分类
	 * @param category
	 */
    void saveCategory(Category category);

	List<Category>  loadAllCategory4Select(Integer categoryId,Integer userId);
}