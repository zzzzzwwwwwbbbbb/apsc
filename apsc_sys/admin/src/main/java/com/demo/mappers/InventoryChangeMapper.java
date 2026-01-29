package com.demo.mappers;
import org.apache.ibatis.annotations.Param;



/**
 * @Description:库存变动表:mapper
 * @author：zzzzzzz
*/
public interface InventoryChangeMapper<T,P> extends BaseMapper {


	/**
	 * 根据Id查询
	 */
	 T selectById(@Param("id") Integer id);

	/**
	 * 根据Id更新
	 */
	 Integer updateById(@Param("bean")T t, @Param("id") Integer id);

	/**
	 * 根据Id删除
	 */
	 Integer deleteById(@Param("id") Integer id);

}