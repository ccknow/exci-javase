package com.ztsinfo.web.controller.manager;

import java.text.SimpleDateFormat;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.ztsinfo.common.utils.StringUtil;
import com.ztsinfo.manager.entity.ZdxtLog;
import com.ztsinfo.manager.service.ZdxtLogService;
import com.ztsinfo.web.controller.base.BaseController;

/**
 * 日志查询控制器
 * 
 * @ClassName: ZdxtLogController
 * @date: 2017-03-29
 * @author: Lee
 */
@Controller
@RequestMapping(value = "/manager/log")
public class ZdxtLogController extends BaseController {

	@Autowired
	private ZdxtLogService zdxtLogService;

	@ResponseBody
	@RequestMapping("/list")
	public List<ZdxtLog> list(ZdxtLog zdxtLog) {
		List<ZdxtLog> list = zdxtLogService.list(zdxtLog);
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		String logDate = null;
		for (ZdxtLog zdxtLog2 : list) {
			if (StringUtil.isEmpty(zdxtLog2.getContent())) {
				zdxtLog2.setContent("");
			}
			logDate = sdf.format(zdxtLog2.getLogDate());
			zdxtLog2.setLogdate(logDate);
		}
		return list;
	}
}
