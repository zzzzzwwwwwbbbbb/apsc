package com.demo.mappers;
import org.apache.ibatis.annotations.Param;



/**
 * @Description::mapper
 * @author：zzzzzzz
*/
public interface ContactMapper<T,P> extends BaseMapper {


	/**
	 * 根据ContactId查询
	 */
	 T selectByContactId(@Param("contactId") Integer contactId);

	/**
	 * 根据ContactId更新
	 */
	 Integer updateByContactId(@Param("bean")T t, @Param("contactId") Integer contactId);

	/**
	 * 根据ContactId删除
	 */
	 Integer deleteByContactId(@Param("contactId") Integer contactId);

}