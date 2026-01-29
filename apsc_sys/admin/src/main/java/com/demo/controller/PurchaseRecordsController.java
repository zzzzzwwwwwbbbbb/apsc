package com.demo.controller;


import java.util.List;

import com.demo.annotation.VerifyParam;
import com.demo.entity.dto.SessionUserAdminDto;
import com.demo.entity.pojo.PurchaseRecords;

import com.demo.entity.query.PurchaseRecordsQuery;

import com.demo.entity.vo.ResponseVO;

 import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import com.demo.service.PurchaseRecordsService;

/**
 * @Description:Controller
 * @author：zzzzzz
*/
@RestController
@RequestMapping("/purchaseRecords")
public class PurchaseRecordsController extends ABaseController {

	@Resource
	private PurchaseRecordsService purchaseRecordsService;

	/**
	 * 分页查询
	 */
	@RequestMapping("/loadDataList")
	public ResponseVO loadDataList(PurchaseRecordsQuery query, HttpSession session) {
		SessionUserAdminDto adminFromSession = getUserAdminFromSession(session);
		query.setOrderBy("purchase_date desc");
		query.setCreateId(adminFromSession.getUserId());
		return getSuccessResponseVO(purchaseRecordsService.findListByPage(query));
	}


	/**
	 * 根据Id删除
	 */
	@RequestMapping("/delPurchase")
	public ResponseVO deletePurchaseRecordsById(Integer id) {
		this.purchaseRecordsService.deletePurchaseRecordsById(id);
		return getSuccessResponseVO(null);
	}

	/**
	 * 保存购物记录信息
	 * @param purchaseRecords
	 * @return
	 */
	@RequestMapping("/savePurchase")
	public ResponseVO savePurchase(@RequestBody List<PurchaseRecords> purchaseRecords,HttpSession session){
		SessionUserAdminDto userAdminFromSession = getUserAdminFromSession(session);
		this.purchaseRecordsService.savePurchase(purchaseRecords,userAdminFromSession.getUserId());
		return getSuccessResponseVO(null);
	}


	/**
	 * 修改状态
	 * @param id
	 * @return
	 */
	@RequestMapping("/updatePurchaseStatus")
	public ResponseVO updatePurchaseStatus(@VerifyParam(required = true) Integer id){
		this.purchaseRecordsService.updatePurchaseStatus(id);
		return getSuccessResponseVO(null);
	}

	/**
	 * 新增
	 */
	@RequestMapping("/add")
	public ResponseVO add(PurchaseRecords bean) { 
		this.purchaseRecordsService.add(bean);
		return getSuccessResponseVO(null);	}

	/**
	 * 批量新增
	 */
	@RequestMapping("/addBatch")
	public ResponseVO addBatch(@RequestBody List<PurchaseRecords> listBean) { 
		this.purchaseRecordsService.addBatch(listBean);
		return getSuccessResponseVO(null);
	}

	@RequestMapping("/addOrUpdateBatch")
	/**
	 * 批量新增或者修改
	 */
	public ResponseVO addOrUpdateBatch(@RequestBody List<PurchaseRecords> listBean) { 
		this.purchaseRecordsService.addOrUpdateBatch(listBean);
		return getSuccessResponseVO(null);
	}

	/**
	 * 根据Id查询
	 */
	@RequestMapping("/getPurchaseRecordsById")
	public  ResponseVO getPurchaseRecordsById(Integer id) { 
		return getSuccessResponseVO(this.purchaseRecordsService.getPurchaseRecordsById(id));
	}

	/**
	 * 根据Id更新
	 */
	@RequestMapping("/updatePurchaseRecordsById")
	public ResponseVO updatePurchaseRecordsById(PurchaseRecords bean, Integer id) { 
		this.purchaseRecordsService.updatePurchaseRecordsById(bean,id);
		return getSuccessResponseVO(null);
	}


}