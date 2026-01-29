package com.demo.mappers;
import org.apache.ibatis.annotations.Param;



/**
 * @Description::mapper
 * @author：zzzzzzz
*/
public interface Contact2InfoMapper<T,P> extends BaseMapper {


	/**
	 * 根据IdANDContactId查询
	 */
	 T selectByIdANDContactId(@Param("id") Integer id,@Param("contactId") Integer contactId);

	/**
	 * 根据IdANDContactId更新
	 */
	 Integer updateByIdANDContactId(@Param("bean")T t, @Param("id") Integer id,@Param("contactId") Integer contactId);

	/**
	 * 根据IdANDContactId删除
	 */
	 Integer deleteByIdANDContactId(@Param("id") Integer id,@Param("contactId") Integer contactId);

}