package com.demo.controller;


import java.util.List;

import com.demo.entity.dto.SessionUserAdminDto;
import com.demo.entity.enums.ResponseCodeEnum;
import com.demo.entity.pojo.Pesticides;

import com.demo.entity.query.PesticidesQuery;

import com.demo.entity.vo.ResponseVO;

import com.demo.exception.BusinessException;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import com.demo.service.PesticidesService;

/**
 * @Description:农药信息表Controller
 * @author：zzzzzz
*/
@RestController
@RequestMapping("/pesticides")
public class PesticidesController extends ABaseController {

	@Resource
	private PesticidesService pesticidesService;

	/**
	 * 分页查询
	 */
	@RequestMapping("/loadPesticidesList")
	public ResponseVO loadDataList(PesticidesQuery query, HttpSession session) {
		SessionUserAdminDto adminFromSession = getUserAdminFromSession(session);
		query.setCreateId(adminFromSession.getUserId());
		return getSuccessResponseVO(pesticidesService.findListByPage(query));
	}




	/**
	 * 根据Id删除
	 */
	@RequestMapping("/delPesticides")
	public ResponseVO deletePesticidesById(Integer id,HttpSession session) {
		SessionUserAdminDto adminFromSession = getUserAdminFromSession(session);
		Pesticides  pesticidesDB= this.pesticidesService.getPesticidesById(id);
		if(!pesticidesDB.getCreateId().equals(adminFromSession.getUserId())){
			throw new BusinessException(ResponseCodeEnum.CODE_600);
		}
		this.pesticidesService.deletePesticidesById(id);
		return getSuccessResponseVO(null);
	}



	/**
	 * 保存产品
	 */
	@RequestMapping("/savePesticides")
	public ResponseVO savePesticides(Pesticides pesticides, HttpSession session) {
		SessionUserAdminDto userAdminFromSession = getUserAdminFromSession(session);
		pesticides.setCreateId(userAdminFromSession.getUserId());
		this.pesticidesService.savePesticides(pesticides);
		return getSuccessResponseVO(null);
	}


	/**
	 * 新增
	 */
	@RequestMapping("/add")
	public ResponseVO add(Pesticides bean) { 
		this.pesticidesService.add(bean);
		return getSuccessResponseVO(null);	}

	/**
	 * 批量新增
	 */
	@RequestMapping("/addBatch")
	public ResponseVO addBatch(@RequestBody List<Pesticides> listBean) { 
		this.pesticidesService.addBatch(listBean);
		return getSuccessResponseVO(null);
	}

	@RequestMapping("/addOrUpdateBatch")
	/**
	 * 批量新增或者修改
	 */
	public ResponseVO addOrUpdateBatch(@RequestBody List<Pesticides> listBean) { 
		this.pesticidesService.addOrUpdateBatch(listBean);
		return getSuccessResponseVO(null);
	}

	/**
	 * 根据Id查询
	 */
	@RequestMapping("/getPesticidesById")
	public  ResponseVO getPesticidesById(Integer id) { 
		return getSuccessResponseVO(this.pesticidesService.getPesticidesById(id));
	}


	/**
	 * 根据Id更新
	 */
	@RequestMapping("/updatePesticidesById")
	public ResponseVO updatePesticidesById(Pesticides bean, Integer id) { 
		this.pesticidesService.updatePesticidesById(bean,id);
		return getSuccessResponseVO(null);
	}


}