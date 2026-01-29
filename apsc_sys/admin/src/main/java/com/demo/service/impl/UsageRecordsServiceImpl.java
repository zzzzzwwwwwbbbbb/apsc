package com.demo.service.impl;


import java.util.List;

import com.demo.entity.pojo.UsageRecords;

import com.demo.entity.query.UsageRecordsQuery;

import com.demo.entity.vo.PaginationResultVO;

import com.demo.service.UsageRecordsService;

import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import com.demo.entity.query.SimplePage;

import com.demo.mappers.UsageRecordsMapper;

import com.demo.entity.enums.PageSize;

/**
 * @Description:serviceImpl
 * @author：zzzzzzz
*/
@Service("usageRecordsService")
public class UsageRecordsServiceImpl implements UsageRecordsService{

	@Resource
	private UsageRecordsMapper<UsageRecords,UsageRecordsQuery> usageRecordsMapper;

	/**
	 * 根据条件查询列表
	 */
	public List<UsageRecords> findListByParam(UsageRecordsQuery query) { 
		return this.usageRecordsMapper.selectList(query);
	}

	/**
	 * 根据条件查询数量
	 */
	public Integer findCountByParam(UsageRecordsQuery query){
		return this.usageRecordsMapper.selectCount(query);
	}

	/**
	 * 分页查询
	 */
	public PaginationResultVO<UsageRecords> findListByPage(UsageRecordsQuery  query) { 
		int count = this.findCountByParam(query);
		int pageSize = query.getPageSize()==null?PageSize.SIZE15.getSize():query.getPageSize();
		SimplePage page = new SimplePage(query.getPageNo(),count,pageSize);
		query.setSimplePage(page);
		List<UsageRecords> list = this.findListByParam(query);
		return new PaginationResultVO(count,page.getPageSize(),page.getPageNo(),page.getPageTotal(),list);
	}

	/**
	 * 新增
	 */
	public Integer add(UsageRecords bean) { 
		return this.usageRecordsMapper.insert(bean);
	}

	/**
	 * 批量新增
	 */
	public Integer addBatch(List<UsageRecords> listBean) { 
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.usageRecordsMapper.insertBatch(listBean);
	}

	/**
	 * 批量新增或者修改
	 */
	public Integer addOrUpdateBatch(List<UsageRecords> listBean) { 
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.usageRecordsMapper.insertOrUpdateBatch(listBean);
	}

	/**
	 * 根据Id查询
	 */
	public UsageRecords getUsageRecordsById(Integer id) { 
		return this.usageRecordsMapper.selectById(id);
	}

	/**
	 * 根据Id更新
	 */
	public Integer updateUsageRecordsById(UsageRecords bean, Integer id) { 
		return this.usageRecordsMapper.updateById(bean,id);
	}

	/**
	 * 根据Id删除
	 */
	public Integer deleteUsageRecordsById(Integer id) { 
		return this.usageRecordsMapper.deleteById(id);
	}
}