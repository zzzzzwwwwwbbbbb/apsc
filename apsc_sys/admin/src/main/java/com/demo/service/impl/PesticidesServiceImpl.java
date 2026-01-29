package com.demo.service.impl;


import java.util.Date;
import java.util.List;

import com.demo.entity.enums.ChangeTypeEnum;
import com.demo.entity.enums.ResponseCodeEnum;
import com.demo.entity.pojo.Category;
import com.demo.entity.pojo.InventoryChange;
import com.demo.entity.pojo.Pesticides;

import com.demo.entity.query.CategoryQuery;
import com.demo.entity.query.InventoryChangeQuery;
import com.demo.entity.query.PesticidesQuery;

import com.demo.entity.vo.PaginationResultVO;

import com.demo.exception.BusinessException;
import com.demo.mappers.CategoryMapper;
import com.demo.mappers.InventoryChangeMapper;
import com.demo.service.PesticidesService;

import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import com.demo.entity.query.SimplePage;

import com.demo.mappers.PesticidesMapper;

import com.demo.entity.enums.PageSize;
import org.springframework.transaction.annotation.Transactional;

/**
 * @Description:农药信息表serviceImpl
 * @author：zzzzzzz
*/
@Service("pesticidesService")
public class PesticidesServiceImpl implements PesticidesService{

	@Resource
	private PesticidesMapper<Pesticides,PesticidesQuery> pesticidesMapper;

	@Resource
	private CategoryMapper<Category, CategoryQuery> categoryMapper;

	@Resource
	private InventoryChangeMapper<InventoryChange, InventoryChangeQuery> inventoryChangeMapper;

	/**
	 * 根据条件查询列表
	 */
	public List<Pesticides> findListByParam(PesticidesQuery query) { 
		return this.pesticidesMapper.selectList(query);
	}

	/**
	 * 根据条件查询数量
	 */
	public Integer findCountByParam(PesticidesQuery query){
		return this.pesticidesMapper.selectCount(query);
	}

	/**
	 * 分页查询
	 */
	public PaginationResultVO<Pesticides> findListByPage(PesticidesQuery  query) { 
		int count = this.findCountByParam(query);
		int pageSize = query.getPageSize()==null?PageSize.SIZE15.getSize():query.getPageSize();
		SimplePage page = new SimplePage(query.getPageNo(),count,pageSize);
		query.setSimplePage(page);
		List<Pesticides> list = this.findListByParam(query);
		return new PaginationResultVO(count,page.getPageSize(),page.getPageNo(),page.getPageTotal(),list);
	}

	/**
	 * 新增
	 */
	public Integer add(Pesticides bean) { 
		return this.pesticidesMapper.insert(bean);
	}

	/**
	 * 批量新增
	 */
	public Integer addBatch(List<Pesticides> listBean) { 
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.pesticidesMapper.insertBatch(listBean);
	}

	/**
	 * 批量新增或者修改
	 */
	public Integer addOrUpdateBatch(List<Pesticides> listBean) { 
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.pesticidesMapper.insertOrUpdateBatch(listBean);
	}

	/**
	 * 根据Id查询
	 */
	public Pesticides getPesticidesById(Integer id) { 
		return this.pesticidesMapper.selectById(id);
	}

	/**
	 * 根据Id更新
	 */
	public Integer updatePesticidesById(Pesticides bean, Integer id) { 
		return this.pesticidesMapper.updateById(bean,id);
	}

	/**
	 * 根据Id删除
	 */
	@Transactional
	public Integer deletePesticidesById(Integer id) {
		InventoryChangeQuery changeQuery = new InventoryChangeQuery();
		changeQuery.setPesticideId(id);
		this.inventoryChangeMapper.deleteByParam(changeQuery);
		return this.pesticidesMapper.deleteById(id);
	}

	/**
	 * 保存产品
	 * @param pesticides
	 */
	@Override
	@Transactional
	public void savePesticides(Pesticides pesticides) {

		Category category = this.categoryMapper.selectByCategoryId(pesticides.getCategory());

		if(category==null){
			throw new BusinessException(ResponseCodeEnum.CODE_600);
		}
		pesticides.setCategoryName(category.getCategoryName());
		//修改农产品库
		if (pesticides.getId()==null){ //新增
			this.pesticidesMapper.insert(pesticides);
		}else {
			this.pesticidesMapper.updateById(pesticides,pesticides.getId());
		}

		//修改库存信息
		InventoryChange inventoryChangeDB = new InventoryChange();
		inventoryChangeDB.setPesticideId(pesticides.getId());
		inventoryChangeDB.setChangeType(ChangeTypeEnum.IN.getType());
		inventoryChangeDB.setUpdateTime(new Date());
		inventoryChangeDB.setQuntity(pesticides.getQuntity());
		inventoryChangeDB.setPesticideName(pesticides.getName());
		inventoryChangeDB.setRemark("购进一批新的产品");
		inventoryChangeMapper.insert(inventoryChangeDB);
	}
}