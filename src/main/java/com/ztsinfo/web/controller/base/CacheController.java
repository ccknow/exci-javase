package com.ztsinfo.web.controller.base;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import com.ztsinfo.common.utils.StringUtil;
import com.ztsinfo.manager.entity.ZdxtDict;
import com.ztsinfo.web.cache.DictCache;

/**
 *  缓存器入口
 *  @ClassName: CacheController
 *  @date: 2017-02-28
 *  @author Lee  
 */
@Controller
@RequestMapping(value="/cache/")
public class CacheController {
	
	@ResponseBody
	@RequestMapping("dict")
	public Map<String, Object> dict(String parentCode){
		Map<String, Object> dictMap = new HashMap<String, Object>();
		if(StringUtil.isEmpty(parentCode)){
			return null;
		}
		String[] codeArray = parentCode.split(",");
		for(String code : codeArray){
			List<ZdxtDict> dictList = DictCache.getDictCache(code);
			dictMap.put(code, dictList);
		}
		return dictMap;
	}
}
