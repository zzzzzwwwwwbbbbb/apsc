package com.demo.service.impl;


import java.util.Date;
import java.util.List;

import com.demo.entity.enums.ChangeTypeEnum;
import com.demo.entity.enums.PayTypeEnum;
import com.demo.entity.enums.ResponseCodeEnum;
import com.demo.entity.pojo.FarmerAccount;
import com.demo.entity.pojo.InventoryChange;
import com.demo.entity.pojo.Pesticides;
import com.demo.entity.pojo.PurchaseRecords;

import com.demo.entity.query.*;

import com.demo.entity.vo.PaginationResultVO;

import com.demo.exception.BusinessException;
import com.demo.mappers.FarmerAccountMapper;
import com.demo.mappers.InventoryChangeMapper;
import com.demo.mappers.PesticidesMapper;
import com.demo.service.PurchaseRecordsService;

import com.demo.utils.StringTools;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import com.demo.mappers.PurchaseRecordsMapper;

import com.demo.entity.enums.PageSize;
import org.springframework.transaction.annotation.Transactional;

/**
 * @Description:serviceImpl
 * @author：zzzzzzzz
 */
@Service("purchaseRecordsService")
public class PurchaseRecordsServiceImpl implements PurchaseRecordsService {

    @Resource
    private PurchaseRecordsMapper<PurchaseRecords, PurchaseRecordsQuery> purchaseRecordsMapper;

    @Resource
    private FarmerAccountMapper<FarmerAccount, FarmerAccountQuery> farmerAccountMapper;

    @Resource
    private InventoryChangeMapper<InventoryChange, InventoryChangeQuery> inventoryChangeMapper;

    @Resource
    private PesticidesMapper<Pesticides, PesticidesQuery> pesticidesMapper;

    /**
     * 根据条件查询列表
     */
    public List<PurchaseRecords> findListByParam(PurchaseRecordsQuery query) {
        return this.purchaseRecordsMapper.selectList(query);
    }

    /**
     * 根据条件查询数量
     */
    public Integer findCountByParam(PurchaseRecordsQuery query) {
        return this.purchaseRecordsMapper.selectCount(query);
    }

    /**
     * 分页查询
     */
    public PaginationResultVO<PurchaseRecords> findListByPage(PurchaseRecordsQuery query) {
        int count = this.findCountByParam(query);
        int pageSize = query.getPageSize() == null ? PageSize.SIZE15.getSize() : query.getPageSize();
        SimplePage page = new SimplePage(query.getPageNo(), count, pageSize);
        query.setSimplePage(page);
        List<PurchaseRecords> list = this.findListByParam(query);
        return new PaginationResultVO(count, page.getPageSize(), page.getPageNo(), page.getPageTotal(), list);
    }

    /**
     * 新增
     */
    public Integer add(PurchaseRecords bean) {
        return this.purchaseRecordsMapper.insert(bean);
    }

    /**
     * 批量新增
     */
    public Integer addBatch(List<PurchaseRecords> listBean) {
        if (listBean == null || listBean.isEmpty()) {
            return 0;
        }
        return this.purchaseRecordsMapper.insertBatch(listBean);
    }

    /**
     * 批量新增或者修改
     */
    public Integer addOrUpdateBatch(List<PurchaseRecords> listBean) {
        if (listBean == null || listBean.isEmpty()) {
            return 0;
        }
        return this.purchaseRecordsMapper.insertOrUpdateBatch(listBean);
    }

    /**
     * 根据Id查询
     */
    public PurchaseRecords getPurchaseRecordsById(Integer id) {
        return this.purchaseRecordsMapper.selectById(id);
    }

    /**
     * 根据Id更新
     */
    public Integer updatePurchaseRecordsById(PurchaseRecords bean, Integer id) {
        return this.purchaseRecordsMapper.updateById(bean, id);
    }

    /**
     * 根据Id删除
     */
    public Integer deletePurchaseRecordsById(Integer id) {
        return this.purchaseRecordsMapper.deleteById(id);
    }


    /**
     * 保存购物记录
     *
     * @param purchaseRecords
     */
    @Override
    @Transactional
    public void savePurchase(List<PurchaseRecords> purchaseRecords,Integer createId) {
        if(purchaseRecords.size()<=0){
            throw new BusinessException("请选择产品");
        }
        //根据电话和姓名查找
        for (PurchaseRecords pur : purchaseRecords) {
            FarmerAccount farmerAccountDB = farmerAccountMapper.selectByPhone(pur.getFarmerPhone());
            //电话已经录入数据库，但是姓名不匹配
            if (farmerAccountDB != null && !farmerAccountDB.getName().equals(pur.getFarmerName())) {
                throw new BusinessException("该电话与已知顾客姓名冲突");
            }
            if (pur.getQuantity() == null || pur.getQuantity() <= 0) {
                throw new BusinessException("请选择产品");
            }

            Date curDate = new Date();

            //更新用户库
            if(farmerAccountDB!=null&&pur.getStatus().equals(0)){
                pur.setFarmerId(farmerAccountDB.getUserId());
                farmerAccountDB.setTotalAmount(farmerAccountDB.getTotalAmount()+pur.getTotalAmount());
                this.farmerAccountMapper.updateByUserId(farmerAccountDB,farmerAccountDB.getUserId());
            }

            //更新库存表 商品表
            Pesticides pesticideDB = pesticidesMapper.selectById(pur.getPesticideId());
            Integer curQuantity=pesticideDB.getQuntity()-pur.getQuantity();
            if(curQuantity<0){
                throw new BusinessException("提交失败，请检查库存");
            }

            pesticideDB.setQuntity(curQuantity);
            this.pesticidesMapper.updateById(pesticideDB,pesticideDB.getId());

            //插入变动明细表
            InventoryChange ivenUpdateInfo = new InventoryChange();
            ivenUpdateInfo.setPesticideId(pur.getPesticideId());
            ivenUpdateInfo.setChangeType(ChangeTypeEnum.OUT.getType());
            ivenUpdateInfo.setQuntity(pur.getQuantity());
            ivenUpdateInfo.setDocument(pur.getInvoiceNumber());
            ivenUpdateInfo.setRemark(pur.getRemark());
            ivenUpdateInfo.setUpdateTime(curDate);
            ivenUpdateInfo.setCreateId(createId);
            ivenUpdateInfo.setPesticideName(pesticideDB.getName());
            String invoiceNumber=StringTools.generateInvoiceNumber();
            if(pur.getStatus().equals(1)){ //如果已经支付成功
                ivenUpdateInfo.setDocument(invoiceNumber);
                pur.setInvoiceNumber(invoiceNumber);
            }
            this.inventoryChangeMapper.insert(ivenUpdateInfo);
            pur.setCreateTime(curDate);
            pur.setPurchaseDate(curDate);
            pur.setCreateId(createId);
            this.purchaseRecordsMapper.insert(pur);
        }
    }
    /**
     * 修改状态
     * @param id
     */
    @Override
    @Transactional
    public void updatePurchaseStatus(Integer id) {
        PurchaseRecords purchaseRecordDB = this.purchaseRecordsMapper.selectById(id);
        if(purchaseRecordDB==null){
            throw new BusinessException(ResponseCodeEnum.CODE_600);
        }
        purchaseRecordDB.setStatus(PayTypeEnum.PAYED.getType());
        purchaseRecordDB.setInvoiceNumber(StringTools.generateInvoiceNumber());
        this.purchaseRecordsMapper.updateById(purchaseRecordDB,purchaseRecordDB.getId());
        //如果是系统用户 修改用户表
        if(purchaseRecordDB.getFarmerId()!=null){
            FarmerAccount farmerAccountDB = this.farmerAccountMapper.selectByUserId(purchaseRecordDB.getFarmerId());
            farmerAccountDB.setTotalAmount(farmerAccountDB.getTotalAmount()-purchaseRecordDB.getTotalAmount());
            this.farmerAccountMapper.updateByUserId(farmerAccountDB,farmerAccountDB.getUserId());
        }
    }
}