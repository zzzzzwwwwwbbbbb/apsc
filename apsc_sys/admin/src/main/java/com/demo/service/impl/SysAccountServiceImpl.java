package com.demo.service.impl;


import com.demo.config.AppConfig;
import com.demo.entity.dto.SessionUserAdminDto;
import com.demo.entity.enums.MenuTypeEnum;
import com.demo.entity.enums.PageSize;
import com.demo.entity.enums.SysAccountStatusEnum;
import com.demo.entity.enums.UserStatusEnum;
import com.demo.entity.pojo.SysAccount;
import com.demo.entity.pojo.SysMenu;
import com.demo.entity.query.SimplePage;
import com.demo.entity.query.SysAccountQuery;
import com.demo.entity.query.SysMenuQuery;
import com.demo.entity.vo.PaginationResultVO;
import com.demo.entity.vo.SysMenuVO;
import com.demo.exception.BusinessException;
import com.demo.mappers.SysAccountMapper;
import com.demo.service.SysAccountService;
import com.demo.service.SysMenuService;
import com.demo.utils.CopyTools;
import com.demo.utils.StringTools;
import org.apache.commons.lang3.ArrayUtils;
import org.bouncycastle.math.ec.ScaleYPointMap;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * 账号信息 业务接口实现
 */
@Service("sysAccountService")
public class SysAccountServiceImpl implements SysAccountService {

    @Resource
    private SysAccountMapper<SysAccount, SysAccountQuery> sysAccountMapper;

    @Resource
    private SysMenuService sysMenuService;

    @Resource
    private AppConfig appConfig;

    /**
     * 根据条件查询列表
     */
    @Override
    public List<SysAccount> findListByParam(SysAccountQuery param) {
        return this.sysAccountMapper.selectList(param);
    }

    /**
     * 根据条件查询列表
     */
    @Override
    public Integer findCountByParam(SysAccountQuery param) {
        return this.sysAccountMapper.selectCount(param);
    }

    /**
     * 分页查询方法
     */
    @Override
    public PaginationResultVO<SysAccount> findListByPage(SysAccountQuery param) {
        int count = this.findCountByParam(param);
        int pageSize = param.getPageSize() == null ? PageSize.SIZE15.getSize() : param.getPageSize();

        SimplePage page = new SimplePage(param.getPageNo(), count, pageSize);
        param.setSimplePage(page);
        List<SysAccount> list = this.findListByParam(param);
        PaginationResultVO<SysAccount> result = new PaginationResultVO(count, page.getPageSize(), page.getPageNo(), page.getPageTotal(), list);
        return result;
    }

    /**
     * 新增
     */
    @Override
    public Integer add(SysAccount bean) {
        return this.sysAccountMapper.insert(bean);
    }

    /**
     * 批量新增
     */
    @Override
    public Integer addBatch(List<SysAccount> listBean) {
        if (listBean == null || listBean.isEmpty()) {
            return 0;
        }
        return this.sysAccountMapper.insertBatch(listBean);
    }

    /**
     * 批量新增或者修改
     */
    @Override
    public Integer addOrUpdateBatch(List<SysAccount> listBean) {
        if (listBean == null || listBean.isEmpty()) {
            return 0;
        }
        return this.sysAccountMapper.insertOrUpdateBatch(listBean);
    }

    /**
     * 多条件更新
     */
    @Override
    public Integer updateByParam(SysAccount bean, SysAccountQuery param) {
        StringTools.checkParam(param);
        return this.sysAccountMapper.updateByParam(bean, param);
    }

    /**
     * 多条件删除
     */
    @Override
    public Integer deleteByParam(SysAccountQuery param) {
        StringTools.checkParam(param);
        return this.sysAccountMapper.deleteByParam(param);
    }

    /**
     * 根据UserId获取对象
     */
    @Override
    public SysAccount getSysAccountByUserId(Integer userId) {
        return this.sysAccountMapper.selectByUserId(userId);
    }

    /**
     * 根据UserId修改
     */
    @Override
    public Integer updateSysAccountByUserId(SysAccount bean, Integer userId) {
        return this.sysAccountMapper.updateByUserId(bean, userId);
    }

    /**
     * 根据UserId删除
     */
    @Override
    public Integer deleteSysAccountByUserId(Integer userId) {
        return this.sysAccountMapper.deleteByUserId(userId);
    }

    /**
     * 根据Phone获取对象
     */
    @Override
    public SysAccount getSysAccountByPhone(String phone) {
        return this.sysAccountMapper.selectByPhone(phone);
    }

    /**
     * 根据Phone修改
     */
    @Override
    public Integer updateSysAccountByPhone(SysAccount bean, String phone) {
        return this.sysAccountMapper.updateByPhone(bean, phone);
    }

    /**
     * 根据Phone删除
     */
    @Override
    public Integer deleteSysAccountByPhone(String phone) {
        return this.sysAccountMapper.deleteByPhone(phone);
    }

    @Override
    public SessionUserAdminDto login(String phone, String password) {
        SysAccount sysAccount = this.sysAccountMapper.selectByPhone(phone);

        if (sysAccount == null) {
            throw new BusinessException("账号或者密码错误");
        }

        if (SysAccountStatusEnum.DISABLE.getStatus().equals(sysAccount.getStatus())) {
            throw new BusinessException("账号已禁用");
        }
        if (!sysAccount.getPassword().equalsIgnoreCase(password)) {
            throw new BusinessException("账号或者密码错误");
        }

        SessionUserAdminDto adminDto = new SessionUserAdminDto();
        adminDto.setUserId(sysAccount.getUserId());
        adminDto.setUserName(sysAccount.getUserName());

        List<SysMenu> allMenus;
        if (!StringTools.isEmpty(appConfig.getSuperAdminPhones()) &&
                ArrayUtils.contains(appConfig.getSuperAdminPhones().split(","), phone)) {
            adminDto.setSuperAdmin(true);

            SysMenuQuery query = new SysMenuQuery();
            query.setFormate2Tree(false);
            query.setOrderBy("sort asc");
            allMenus = sysMenuService.findListByParam(query);
        } else {
            adminDto.setSuperAdmin(false);
            allMenus = sysMenuService.getAllMenuByRoleIds(sysAccount.getRoles());
        }
        List<String> permissionCodeList = new ArrayList<>();

        List<SysMenu> menuList = new ArrayList<>();
        for (SysMenu sysMenu : allMenus) {
            if (MenuTypeEnum.MEMU.getType().equals(sysMenu.getMenuType())) {
                menuList.add(sysMenu);
            }
            permissionCodeList.add(sysMenu.getPermissionCode());
        }
        menuList = sysMenuService.convertLine2Tree4Menu(menuList, 0);
        if (menuList.isEmpty()) {
            throw new BusinessException("请联系管理员分配角色");
        }
        List<SysMenuVO> menuVOList = new ArrayList<>();
        menuList.forEach(item -> {
            SysMenuVO menuVO = CopyTools.copy(item, SysMenuVO.class);
            menuVO.setChildren(CopyTools.copyList(item.getChildren(), SysMenuVO.class));
            menuVOList.add(menuVO);
        });
        adminDto.setMenuList(menuVOList);
        adminDto.setPermissionCodeList(permissionCodeList);
        return adminDto;
    }

    @Override
    public void saveSysAccount(SysAccount sysAccount) {
        SysAccount phoneDb = sysAccountMapper.selectByPhone(sysAccount.getPhone());
        if (phoneDb != null && (sysAccount.getUserId() == null || !phoneDb.getUserId().equals(sysAccount.getUserId()))) {
            throw new BusinessException("手机号已存在");
        }
        if (sysAccount.getUserId() == null) {
            sysAccount.setCreateTime(new Date());
            sysAccount.setStatus(UserStatusEnum.ENABLE.getStatus());
            sysAccount.setPassword(StringTools.encodeByMD5(sysAccount.getPassword()));
            this.sysAccountMapper.insert(sysAccount);
        } else {
            sysAccount.setPassword(null);
            sysAccount.setStatus(null);
            this.sysAccountMapper.updateByUserId(sysAccount, sysAccount.getUserId());
        }
    }

    @Override
    public void registerAccount(String username, String phone, String password) {
        //根据用户名查询
        SysAccountQuery sysAccountQuery = new SysAccountQuery();
        sysAccountQuery.setPhone(phone);
        sysAccountQuery.setUserName(username);
        List<SysAccount> sysAccountsDB = this.sysAccountMapper.selectList(sysAccountQuery);
        if(sysAccountsDB.size()>=1){
            throw new BusinessException("用户名或电话重复，请检查或联系管理员");
        }
        SysAccount sysAccount = new SysAccount();
        sysAccount.setUserName(username);
        sysAccount.setPassword(password);
        sysAccount.setPhone(phone);
        sysAccount.setCreateTime(new Date());
        sysAccount.setPosition("商家");
        sysAccount.setStatus(UserStatusEnum.DISABLE.getStatus());
        sysAccount.setRoles("0");
        this.sysAccountMapper.insert(sysAccount);
    }
}