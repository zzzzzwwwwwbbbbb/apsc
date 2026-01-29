package com.demo.mappers;
import com.demo.entity.dto.QuarterData;
import com.demo.entity.dto.StatisticsDataDto;
import com.demo.entity.dto.StatisticsDataTotalMonthSalesDto;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * @Description::mapper
 * @author：zzzzzzzz
*/
public interface PurchaseRecordsMapper<T,P> extends BaseMapper {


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

	/**
	 * 根据年份查询
	 * @param year
	 * @return
	 */
    List<QuarterData> selectQuarterSales(@Param("year") Integer year,@Param("createId") Integer createId);


	/**
	 * 根据年查询
	 * @param year
	 * @return
	 */
	List<StatisticsDataDto> selectMonthSales(@Param("year") Integer year,@Param("createId") Integer createId);


    List<StatisticsDataDto> selectWeekSale(@Param("year") Integer year,@Param("categoryName") String categoryName,@Param("createId") Integer createId);
}