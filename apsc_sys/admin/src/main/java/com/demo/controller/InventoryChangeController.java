package com.demo.controller;


import java.util.List;

import com.demo.entity.dto.SessionUserAdminDto;
import com.demo.entity.pojo.InventoryChange;

import com.demo.entity.query.InventoryChangeQuery;

import com.demo.entity.vo.ResponseVO;

 import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import com.demo.service.InventoryChangeService;


@RestController
@RequestMapping("/inventoryChange")
public class InventoryChangeController extends ABaseController {

	@Resource
	private InventoryChangeService inventoryChangeService;

	/**
	 * 分页查询
	 */
	@RequestMapping("/loadDataList")
	public ResponseVO loadDataList(InventoryChangeQuery query, HttpSession session) {
		SessionUserAdminDto userAdminFromSession = getUserAdminFromSession(session);
		query.setCreateId(userAdminFromSession.getUserId());
		query.setOrderBy("update_time desc");
		return getSuccessResponseVO(inventoryChangeService.findListByPage(query));
	}

	/**
	 * 保存产品变动
	 * @param inventoryChange
	 * @return
	 */
	@RequestMapping("/saveInventorChange")
	public ResponseVO saveInventorChange(InventoryChange inventoryChange,HttpSession session) {
		SessionUserAdminDto userAdminFromSession = getUserAdminFromSession(session);
		inventoryChange.setCreateId(userAdminFromSession.getUserId());
		this.inventoryChangeService.saveInventorChange(inventoryChange);
		return getSuccessResponseVO( null);
	}

	/**
	 * 新增
	 */
	@RequestMapping("/add")
	public ResponseVO add(InventoryChange bean) { 
		this.inventoryChangeService.add(bean);
		return getSuccessResponseVO(null);	}

	/**
	 * 批量新增
	 */
	@RequestMapping("/addBatch")
	public ResponseVO addBatch(@RequestBody List<InventoryChange> listBean) { 
		this.inventoryChangeService.addBatch(listBean);
		return getSuccessResponseVO(null);
	}

	@RequestMapping("/addOrUpdateBatch")
	/**
	 * 批量新增或者修改
	 */
	public ResponseVO addOrUpdateBatch(@RequestBody List<InventoryChange> listBean) { 
		this.inventoryChangeService.addOrUpdateBatch(listBean);
		return getSuccessResponseVO(null);
	}

	/**
	 * 根据Id查询
	 */
	@RequestMapping("/getInventoryChangeById")
	public  ResponseVO getInventoryChangeById(Integer id) { 
		return getSuccessResponseVO(this.inventoryChangeService.getInventoryChangeById(id));
	}

	/**
	 * 根据Id更新
	 */
	@RequestMapping("/updateInventoryChangeById")
	public ResponseVO updateInventoryChangeById(InventoryChange bean, Integer id) { 
		this.inventoryChangeService.updateInventoryChangeById(bean,id);
		return getSuccessResponseVO(null);
	}


	/**
	 * 根据Id删除
	 */
	@RequestMapping("/deleteInventory")
	public ResponseVO deleteInventoryChangeById(Integer id) { 
		this.inventoryChangeService.deleteInventoryChangeById(id);
		return getSuccessResponseVO(null);
	}
}