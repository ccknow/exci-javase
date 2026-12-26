package com.ztsinfo.web.cache;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.ztsinfo.common.utils.StringUtil;
import com.ztsinfo.manager.context.CommonContext;
import com.ztsinfo.manager.entity.ZdxtDict;
import com.ztsinfo.manager.mapper.ZdxtDictMapper;

/**
 *  字典缓存管理器
 *  @ClassName: DictCache
 *  @date: 2017-03-01
 *  @author Lee  
 */
public class DictCache {
	
	private static Map<String, List<ZdxtDict>> dictMap = new HashMap<String, List<ZdxtDict>>();
	
	private static ZdxtDictMapper dictMapper = (ZdxtDictMapper)CommonContext.getBean("zdxtDictMapper");
	
	public static List<ZdxtDict> getDictCache(String parent){
		if(StringUtil.isEmpty(parent)){
			return null;
		}
		if(getSimpleFlag(parent)){
			return putCache(parent);
		}
		return dictMap.get(parent);
	}
    
    /** 判断缓存是否存在  */
    public static boolean getSimpleFlag(String parent){
    	if(dictMap.get(parent)==null){
    		return true;
    	}
    	return false;
    }
    
    public static List<ZdxtDict> putCache(String parent){
    	List<ZdxtDict> dictList = dictMapper.listCache(parent);
    	dictMap.put(parent, dictList);
    	return dictList;
    }
}
