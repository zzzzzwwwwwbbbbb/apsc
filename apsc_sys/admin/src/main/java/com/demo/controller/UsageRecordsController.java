package com.demo.controller;


import java.util.List;

import com.demo.entity.pojo.UsageRecords;

import com.demo.entity.query.UsageRecordsQuery;

import com.demo.entity.vo.ResponseVO;

 import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

import com.demo.service.UsageRecordsService;

/**
 * @Description:Controller
 * @author：zzzzzz
*/
@RestController
@RequestMapping("/usageRecords")
public class UsageRecordsController extends ABaseController {

	@Resource
	private UsageRecordsService usageRecordsService;

	/**
	 * 分页查询
	 */
	@RequestMapping("/loadDataList")
	public ResponseVO loadDataList(UsageRecordsQuery query) {
		return getSuccessResponseVO(usageRecordsService.findListByPage(query));
	}
	/**
	 * 新增
	 */
	@RequestMapping("/add")
	public ResponseVO add(UsageRecords bean) { 
		this.usageRecordsService.add(bean);
		return getSuccessResponseVO(null);	}

	/**
	 * 批量新增
	 */
	@RequestMapping("/addBatch")
	public ResponseVO addBatch(@RequestBody List<UsageRecords> listBean) { 
		this.usageRecordsService.addBatch(listBean);
		return getSuccessResponseVO(null);
	}

	@RequestMapping("/addOrUpdateBatch")
	/**
	 * 批量新增或者修改
	 */
	public ResponseVO addOrUpdateBatch(@RequestBody List<UsageRecords> listBean) { 
		this.usageRecordsService.addOrUpdateBatch(listBean);
		return getSuccessResponseVO(null);
	}

	/**
	 * 根据Id查询
	 */
	@RequestMapping("/getUsageRecordsById")
	public  ResponseVO getUsageRecordsById(Integer id) { 
		return getSuccessResponseVO(this.usageRecordsService.getUsageRecordsById(id));
	}

	/**
	 * 根据Id更新
	 */
	@RequestMapping("/updateUsageRecordsById")
	public ResponseVO updateUsageRecordsById(UsageRecords bean, Integer id) { 
		this.usageRecordsService.updateUsageRecordsById(bean,id);
		return getSuccessResponseVO(null);
	}

	/**
	 * 根据Id删除
	 */
	@RequestMapping("/deleteUsageRecordsById")
	public ResponseVO deleteUsageRecordsById(Integer id) { 
		this.usageRecordsService.deleteUsageRecordsById(id);
		return getSuccessResponseVO(null);
	}
}