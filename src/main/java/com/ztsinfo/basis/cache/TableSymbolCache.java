package com.ztsinfo.basis.cache;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.ztsinfo.manager.context.CommonContext;
import com.ztsinfo.manager.entity.ZdxtTable;
import com.ztsinfo.manager.mapper.ZdxtTableMapper;

public class TableSymbolCache{
	
	private static Map<String, String> tableMap = null;
	
	private static ZdxtTableMapper tableMapper = (ZdxtTableMapper)CommonContext.getBean("zdxtTableMapper");
	
	/**
	 * 初始化map参数
	 */
	public static void init(){
		List<ZdxtTable> ztList = tableMapper.list(null);
		tableMap = new HashMap<String, String>();
		for(ZdxtTable zt : ztList){
			tableMap.put(zt.getSymbol().toUpperCase(), zt.getTableCode());
		}
	}
	
	/**
	 * 获取缓存器中的数据
	 * @param symbol
	 * @return 
	 */
	public static String getSymbol(String symbol) {
		if(tableMap == null){
			init();
		}
		if(isExist(symbol.toUpperCase())){
			return setSymbol(symbol.toUpperCase());
		}
		return tableMap.get(symbol.toUpperCase());
	}
	/**
	 * 返回table_code的值
	 * @param symbol 即tableCache()方法通过参数
	 *         symbol从数据库查询出来put进进缓存器
	 * @return
	 */
	private static String setSymbol(String symbol) {
		ZdxtTable zdxtTable = tableMapper.tableCache(symbol);
		tableMap.put(symbol, zdxtTable.getTableCode());
		return zdxtTable.getTableCode();
	}
	
	/**
	 * 通过表代号判断缓存空间是否存在
	 * @param symbol
	 * @return true or false
	 */
	public static boolean isExist(String symbol) {
		if(tableMap.get(symbol) == null){
			return true;
		}
		return false;
	}
	
}
