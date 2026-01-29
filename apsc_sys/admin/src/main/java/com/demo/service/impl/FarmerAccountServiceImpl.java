package com.demo.service.impl;


import java.util.Date;
import java.util.List;

import com.demo.entity.enums.SysAccountStatusEnum;
import com.demo.entity.enums.UserStatusEnum;
import com.demo.entity.pojo.FarmerAccount;

import com.demo.entity.pojo.SysAccount;
import com.demo.entity.query.FarmerAccountQuery;

import com.demo.entity.vo.PaginationResultVO;

import com.demo.exception.BusinessException;
import com.demo.service.FarmerAccountService;

import com.demo.utils.StringTools;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import com.demo.entity.query.SimplePage;

import com.demo.mappers.FarmerAccountMapper;

import com.demo.entity.enums.PageSize;

/**
 * @Description:serviceImpl
 * @author：zzzzzzz
*/
@Service("farmerAccountService")
public class FarmerAccountServiceImpl implements FarmerAccountService{

	@Resource
	private FarmerAccountMapper<FarmerAccount,FarmerAccountQuery> farmerAccountMapper;

	/**
	 * 根据条件查询列表
	 */
	public List<FarmerAccount> findListByParam(FarmerAccountQuery query) { 
		return this.farmerAccountMapper.selectList(query);
	}

	/**
	 * 根据条件查询数量
	 */
	public Integer findCountByParam(FarmerAccountQuery query){
		return this.farmerAccountMapper.selectCount(query);
	}

	/**
	 * 分页查询
	 */
	public PaginationResultVO<FarmerAccount> findListByPage(FarmerAccountQuery  query) { 
		int count = this.findCountByParam(query);
		int pageSize = query.getPageSize()==null?PageSize.SIZE15.getSize():query.getPageSize();
		SimplePage page = new SimplePage(query.getPageNo(),count,pageSize);
		query.setSimplePage(page);
		List<FarmerAccount> list = this.findListByParam(query);
		return new PaginationResultVO(count,page.getPageSize(),page.getPageNo(),page.getPageTotal(),list);
	}

	/**
	 * 新增
	 */
	public Integer add(FarmerAccount bean) { 
		return this.farmerAccountMapper.insert(bean);
	}

	/**
	 * 批量新增
	 */
	public Integer addBatch(List<FarmerAccount> listBean) { 
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.farmerAccountMapper.insertBatch(listBean);
	}

	/**
	 * 批量新增或者修改
	 */
	public Integer addOrUpdateBatch(List<FarmerAccount> listBean) { 
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.farmerAccountMapper.insertOrUpdateBatch(listBean);
	}

	/**
	 * 根据UserId查询
	 */
	public FarmerAccount getFarmerAccountByUserId(Integer userId) {
		return this.farmerAccountMapper.selectByUserId(userId);
	}

	/**
	 * 根据UserId更新
	 */
	public Integer updateFarmerAccountByUserId(FarmerAccount bean, Integer userId) {
		return this.farmerAccountMapper.updateByUserId(bean,userId);
	}

	/**
	 * 根据UserId删除
	 */
	public Integer deleteFarmerAccountByUserId(Integer userId) {
		return this.farmerAccountMapper.deleteByUserId(userId);
	}

	/**
	 * 保存顾客信息
	 * @param farmerAccount
	 */
	@Override
	public void saveCustomer(FarmerAccount farmerAccount) {
		FarmerAccount phoneDb = farmerAccountMapper.selectByPhone(farmerAccount.getPhone());

		if (phoneDb != null && (farmerAccount.getUserId() == null || !phoneDb.getUserId().equals(farmerAccount.getUserId()))) {
			throw new BusinessException("手机号已存在");
		}
		if (farmerAccount.getUserId() == null) {
			this.farmerAccountMapper.insert(farmerAccount);
		} else {
			this.farmerAccountMapper.updateByUserId(farmerAccount, farmerAccount.getUserId());
		}
	}
}