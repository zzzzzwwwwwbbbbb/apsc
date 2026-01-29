package com.demo.service.impl;


import java.util.Date;
import java.util.List;

import com.demo.entity.enums.ResponseCodeEnum;
import com.demo.entity.pojo.InventoryChange;

import com.demo.entity.pojo.Pesticides;
import com.demo.entity.query.InventoryChangeQuery;

import com.demo.entity.query.PesticidesQuery;
import com.demo.entity.vo.PaginationResultVO;

import com.demo.exception.BusinessException;
import com.demo.mappers.PesticidesMapper;
import com.demo.service.InventoryChangeService;

import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import com.demo.entity.query.SimplePage;

import com.demo.mappers.InventoryChangeMapper;

import com.demo.entity.enums.PageSize;
import org.springframework.transaction.annotation.Transactional;

/**
 * @Description:库存变动表serviceImpl
 * @author：zzzzzz
*/
@Service("inventoryChangeService")
public class InventoryChangeServiceImpl implements InventoryChangeService{

	@Resource
	private InventoryChangeMapper<InventoryChange,InventoryChangeQuery> inventoryChangeMapper;

	@Resource
	private PesticidesMapper<Pesticides, PesticidesQuery> pesticidesMapper;

	/**
	 * 根据条件查询列表
	 */
	public List<InventoryChange> findListByParam(InventoryChangeQuery query) { 
		return this.inventoryChangeMapper.selectList(query);
	}

	/**
	 * 根据条件查询数量
	 */
	public Integer findCountByParam(InventoryChangeQuery query){
		return this.inventoryChangeMapper.selectCount(query);
	}

	/**
	 * 分页查询
	 */
	public PaginationResultVO<InventoryChange> findListByPage(InventoryChangeQuery  query) { 
		int count = this.findCountByParam(query);
		int pageSize = query.getPageSize()==null?PageSize.SIZE15.getSize():query.getPageSize();

		SimplePage page = new SimplePage(query.getPageNo(),count,pageSize);

		query.setSimplePage(page);

		List<InventoryChange> list = this.findListByParam(query);
		return new PaginationResultVO(count,page.getPageSize(),page.getPageNo(),page.getPageTotal(),list);
	}

	/**
	 * 新增
	 */
	public Integer add(InventoryChange bean) { 
		return this.inventoryChangeMapper.insert(bean);
	}

	/**
	 * 批量新增
	 */
	public Integer addBatch(List<InventoryChange> listBean) { 
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.inventoryChangeMapper.insertBatch(listBean);
	}

	/**
	 * 批量新增或者修改
	 */
	public Integer addOrUpdateBatch(List<InventoryChange> listBean) { 
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.inventoryChangeMapper.insertOrUpdateBatch(listBean);
	}

	/**
	 * 根据Id查询
	 */
	public InventoryChange getInventoryChangeById(Integer id) { 
		return this.inventoryChangeMapper.selectById(id);
	}

	/**
	 * 根据Id更新
	 */
	public Integer updateInventoryChangeById(InventoryChange bean, Integer id) { 
		return this.inventoryChangeMapper.updateById(bean,id);
	}

	/**
	 * 根据Id删除
	 */
	public Integer deleteInventoryChangeById(Integer id) { 
		return this.inventoryChangeMapper.deleteById(id);
	}

	/**
	 * 保存产品变动明细
	 * @param inventoryChange
	 */
	@Override
	@Transactional(rollbackFor = Exception.class)
	public void saveInventorChange(InventoryChange inventoryChange) {

		Pesticides pesticidesDB = this.pesticidesMapper.selectById(inventoryChange.getPesticideId());

		if(null==pesticidesDB){
			throw new BusinessException(ResponseCodeEnum.CODE_600);
		}

		Date curDate=new Date();
		if(inventoryChange.getId()==null){
			inventoryChange.setUpdateTime(curDate);
			this.inventoryChangeMapper.insert(inventoryChange);
		}else{//保存
			InventoryChange inventoryChangeDB = this.inventoryChangeMapper.selectById(inventoryChange.getId());
			inventoryChangeDB.setQuntity(inventoryChangeDB.getQuntity()+inventoryChange.getQuntity());
			inventoryChangeDB.setUpdateTime(curDate);
			this.inventoryChangeMapper.updateById(inventoryChangeDB,inventoryChangeDB.getId());
		}
		//修改产品表
		pesticidesDB.setQuntity(pesticidesDB.getQuntity()+inventoryChange.getQuntity());
		this.pesticidesMapper.updateById(pesticidesDB,inventoryChange.getPesticideId());
	}
}