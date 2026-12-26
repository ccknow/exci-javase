package com.ztsinfo.web.cache;

import java.util.ArrayList;
import java.util.List;
import com.ztsinfo.manager.context.CommonContext;
import com.ztsinfo.manager.entity.ZdxtLog;
import com.ztsinfo.manager.mapper.ZdxtLogMapper;

/**
 *  日志缓存管理器
 *  @ClassName: LogCache
 *  @date: 2017-03-29
 *  @author Lee  
 */
public class LogCache {
	
	private static List<ZdxtLog> logList = new ArrayList<ZdxtLog>();
	
	static ZdxtLogMapper logMapper = (ZdxtLogMapper)CommonContext.getBean("zdxtLogMapper");
	
	public static void saveLog(ZdxtLog zdxtLog){
		logMapper.save(zdxtLog);
	}
	
	public static void batchSaveLog(List<ZdxtLog> logList){
		logMapper.batchSave(logList);
	}
    
    public static void putData(ZdxtLog zdxtLog){
    	if(logList==null){
    		logList = new ArrayList<ZdxtLog>();
    	}
    	if(logList.size()==30){
    		List<ZdxtLog> zlList = new ArrayList<ZdxtLog>();
    		zlList.addAll(logList);
    		batchSaveLog(zlList);
    		logList = new ArrayList<ZdxtLog>();
    	}else{
    		logList.add(zdxtLog);
    	}
    }
    
}
