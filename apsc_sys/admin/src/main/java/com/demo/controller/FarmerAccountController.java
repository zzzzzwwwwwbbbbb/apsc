package com.demo.controller;


import java.util.List;

import com.demo.annotation.GlobalInterceptor;
import com.demo.annotation.VerifyParam;
import com.demo.entity.dto.SessionUserAdminDto;
import com.demo.entity.enums.PermissionCodeEnum;
import com.demo.entity.pojo.FarmerAccount;

import com.demo.entity.pojo.SysAccount;
import com.demo.entity.query.FarmerAccountQuery;

import com.demo.entity.vo.ResponseVO;

 import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import com.demo.service.FarmerAccountService;


@RestController
@RequestMapping("/customer")
public class FarmerAccountController extends ABaseController {

	@Resource
	private FarmerAccountService farmerAccountService;

	/**
	 * 分页查询
	 */
	@RequestMapping("/loadCustomerList")
	public ResponseVO loadDataList(FarmerAccountQuery query, HttpSession session) {
		SessionUserAdminDto userAdminFromSession = getUserAdminFromSession(session);
		query.setCreateId(userAdminFromSession.getUserId());
		return getSuccessResponseVO(farmerAccountService.findListByPage(query));
	}
	/**
	 * 分页查询
	 */
	@RequestMapping("/loadAllCustomer")
	public ResponseVO loadAllCustomer(HttpSession session) {
		SessionUserAdminDto userAdminFromSession = getUserAdminFromSession(session);
		FarmerAccountQuery query = new FarmerAccountQuery();
		query.setOrderBy("user_id desc");
		query.setCreateId(userAdminFromSession.getUserId());
		return getSuccessResponseVO(farmerAccountService.findListByParam(query));
	}
	/**
	 * 保存顾客信息
	 * @param farmerAccount
	 * @return
	 */
	@RequestMapping("/saveCustomer")
	public ResponseVO saveCustomer(@VerifyParam FarmerAccount farmerAccount,HttpSession session) {
		SessionUserAdminDto dto = getUserAdminFromSession(session);
		farmerAccount.setCreateId(dto.getUserId());
		farmerAccountService.saveCustomer(farmerAccount);
		return getSuccessResponseVO(null);
	}

	/**
	 * 新增
	 */
	@RequestMapping("/add")
	public ResponseVO add(FarmerAccount bean) { 
		this.farmerAccountService.add(bean);
		return getSuccessResponseVO(null);	}

	/**
	 * 批量新增
	 */
	@RequestMapping("/addBatch")
	public ResponseVO addBatch(@RequestBody List<FarmerAccount> listBean) { 
		this.farmerAccountService.addBatch(listBean);
		return getSuccessResponseVO(null);
	}

	@RequestMapping("/addOrUpdateBatch")
	/**
	 * 批量新增或者修改
	 */
	public ResponseVO addOrUpdateBatch(@RequestBody List<FarmerAccount> listBean) { 
		this.farmerAccountService.addOrUpdateBatch(listBean);
		return getSuccessResponseVO(null);
	}

	/**
	 * 根据UserId查询
	 */
	@RequestMapping("/getFarmerAccountByUserId")
	public  ResponseVO getFarmerAccountByUserId(Integer userId) {
		return getSuccessResponseVO(this.farmerAccountService.getFarmerAccountByUserId(userId));
	}

	/**
	 * 根据UserId更新
	 */
	@RequestMapping("/updateFarmerAccountByUserId")
	public ResponseVO updateFarmerAccountByUserId(FarmerAccount bean, Integer userId) {
		this.farmerAccountService.updateFarmerAccountByUserId(bean,userId);
		return getSuccessResponseVO(null);
	}


	/**
	 * 根据UserId删除
	 */
	@RequestMapping("/deleteFarmerAccountByUserId")
	public ResponseVO deleteFarmerAccountByUserId(Integer userId) {
		this.farmerAccountService.deleteFarmerAccountByUserId(userId);
		return getSuccessResponseVO(null);
	}
}