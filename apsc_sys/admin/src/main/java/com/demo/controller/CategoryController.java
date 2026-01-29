package com.demo.controller;


import java.util.List;

import com.demo.entity.dto.SessionUserAdminDto;
import com.demo.entity.pojo.Category;

import com.demo.entity.query.CategoryQuery;

import com.demo.entity.vo.ResponseVO;

 import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import com.demo.service.CategoryService;



@RestController
@RequestMapping("/category")
public class CategoryController extends ABaseController {

	@Resource
	private CategoryService categoryService;

	/**
	 * 分页查询
	 */
	@RequestMapping("/loadAllCategory")
	public ResponseVO loadDataList(CategoryQuery query, HttpSession session) {
		SessionUserAdminDto userAdminDto = getUserAdminFromSession(session);
		query.setCreateId(userAdminDto.getUserId());
		return getSuccessResponseVO(categoryService.findListByPage(query));
	}


	/**
	 * 保存分类
	 */
	@RequestMapping("/saveCategory")
	public ResponseVO saveCategory(Category category,HttpSession session) {
		SessionUserAdminDto userAdminDto = getUserAdminFromSession(session);
		category.setCreateId(userAdminDto.getUserId());
		this.categoryService.saveCategory(category);
		return getSuccessResponseVO(null);
	}

	/**
	 * 根据CategoryId删除
	 */
	@RequestMapping("/delCategory")
	public ResponseVO delCategory(Integer categoryId) {
		this.categoryService.deleteCategoryByCategoryId(categoryId);
		return getSuccessResponseVO(null);
	}


	@RequestMapping("/loadAllCategory4Select")
	public ResponseVO loadAllCategory4Select(Integer categoryId,HttpSession session){
		SessionUserAdminDto loginUserDto = getUserAdminFromSession(session);
		return getSuccessResponseVO(this.categoryService.loadAllCategory4Select(categoryId,loginUserDto.getUserId()));
	}

	/**
	 * 新增
	 */
	@RequestMapping("/add")
	public ResponseVO add(Category bean) { 
		this.categoryService.add(bean);
		return getSuccessResponseVO(null);	}

	/**
	 * 批量新增
	 */
	@RequestMapping("/addBatch")
	public ResponseVO addBatch(@RequestBody List<Category> listBean) { 
		this.categoryService.addBatch(listBean);
		return getSuccessResponseVO(null);
	}

	@RequestMapping("/addOrUpdateBatch")
	/**
	 * 批量新增或者修改
	 */
	public ResponseVO addOrUpdateBatch(@RequestBody List<Category> listBean) { 
		this.categoryService.addOrUpdateBatch(listBean);
		return getSuccessResponseVO(null);
	}

	/**
	 * 根据CategoryId查询
	 */
	@RequestMapping("/getCategoryByCategoryId")
	public  ResponseVO getCategoryByCategoryId(Integer categoryId) { 
		return getSuccessResponseVO(this.categoryService.getCategoryByCategoryId(categoryId));
	}

	/**
	 * 根据CategoryId更新
	 */
	@RequestMapping("/updateCategoryByCategoryId")
	public ResponseVO updateCategoryByCategoryId(Category bean, Integer categoryId) { 
		this.categoryService.updateCategoryByCategoryId(bean,categoryId);
		return getSuccessResponseVO(null);
	}


}