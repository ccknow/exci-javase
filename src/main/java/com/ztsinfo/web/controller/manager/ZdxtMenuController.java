package com.ztsinfo.web.controller.manager;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import com.ztsinfo.common.utils.StringUtil;
import com.ztsinfo.manager.entity.ZdxtColumnQuery;
import com.ztsinfo.manager.entity.ZdxtColumnShow;
import com.ztsinfo.manager.entity.ZdxtColumnTmptype;
import com.ztsinfo.manager.entity.ZdxtDict;
import com.ztsinfo.manager.entity.ZdxtMenu;
import com.ztsinfo.manager.entity.ZdxtMenuData;
import com.ztsinfo.manager.entity.ZdxtTableColumn;
import com.ztsinfo.manager.entity.Ztree;
import com.ztsinfo.manager.service.ZdxtColumnQueryService;
import com.ztsinfo.manager.service.ZdxtColumnShowService;
import com.ztsinfo.manager.service.ZdxtColumnTmptypeService;
import com.ztsinfo.manager.service.ZdxtDictService;
import com.ztsinfo.manager.service.ZdxtMenuDataService;
import com.ztsinfo.manager.service.ZdxtMenuService;
import com.ztsinfo.manager.service.ZdxtTableColumnService;
import com.ztsinfo.model.entity.ZdxtResult;
import com.ztsinfo.web.controller.base.BaseController;
import com.ztsinfo.web.core.HtmlTemplate;
import com.ztsinfo.web.core.SystemProperties;

@Controller
@RequestMapping(value = "manager/menu")
public class ZdxtMenuController extends BaseController {
	
	@Autowired
	private ZdxtMenuService zdxtMenuService;
	
	@Autowired
	private ZdxtMenuDataService zdxtMenuDataService;
	
	@Autowired
	private ZdxtTableColumnService zdxtTableColumnService;
	
	@Autowired
	private ZdxtColumnShowService zdxtColumnShowService;
	
	@Autowired
	private ZdxtColumnQueryService zdxtColumnQueryService;
	
	@Autowired
	private ZdxtDictService zdxtDictService;
	
	@Autowired
	private ZdxtColumnTmptypeService zdxtColumnTmptypeService;
	
	@ResponseBody
	@RequestMapping("/listLoad")
	public List<Ztree> load(ZdxtMenu zdxtMenu) {
		List<ZdxtMenu> menuList = zdxtMenuService.list(zdxtMenu);
		List<Ztree> ztreeList = new ArrayList<Ztree>();
		Ztree ztree = null;
		for (ZdxtMenu menu : menuList) {
			ztree = new Ztree();
			ztree.setId(menu.getGuid());
			ztree.setpId(menu.getParent());
			ztree.setName(menu.getMfName());
			ztree.setOtherFlag(menu.getBelongSystem());
			ztree.setOpen(true);
			ztreeList.add(ztree);
		}
		return ztreeList;
	}
	
	/**
	 * 初始化角色模块选择的角色对应的菜单页面数据
	 * @return zfList 
	 */
	@ResponseBody
	@RequestMapping("/listInitRoleMenu")
	public List<ZdxtMenu> initFunc(){
		ZdxtMenu zm = new ZdxtMenu();
		zm.setParent("0");
		List<ZdxtMenu> zfList = zdxtMenuService.listByParent(zm);
		return zfList;
	}

	@ResponseBody
	@RequestMapping("/get")
	public ZdxtMenu get(String guid) {
		ZdxtMenu zdxtMenu = zdxtMenuService.get(guid);
		return zdxtMenu;
	}

	@ResponseBody
	@RequestMapping("/listParent")
	public List<ZdxtMenu> listParent(ZdxtMenu zdxtMenu) {
		List<ZdxtMenu> zdxtMenuList = zdxtMenuService.listParent(zdxtMenu);
		return zdxtMenuList;
	}
	
	@ResponseBody
	@RequestMapping("/list")
	public Map<String, Object> list(ZdxtMenu zdxtMenu) {
		if (StringUtil.isEmpty(zdxtMenu.getParent())) {
			zdxtMenu.setParent("0");
		}
		Map<String, Object> map = new HashMap<String, Object>();
		List<ZdxtMenu> list = zdxtMenuService.list(zdxtMenu);
		String array[] = {"", "空栏目", "链接栏目", "列表栏目", "自定义栏目"};
		for (ZdxtMenu menu : list) {
			menu.setMfTypeName(array[menu.getMfType()]);
			if (StringUtil.isEmpty(menu.getRemark())) {
				menu.setRemark("");
			}
		}
		List<ZdxtMenu> zdxtMenuList = zdxtMenuService.listParent(zdxtMenu);
		String menuName = "";
		for ( int i = zdxtMenuList.size()-1; i >= 0 ; i--) {
			menuName += '》' + zdxtMenuList.get(i).getMfName() + ' ';
		}
		map.put("menuList", list);
		map.put("menuName", menuName);
		return map;
	}
	
	@ResponseBody
	@RequestMapping("/save")
	public int save(ZdxtMenu zdxtMenu){
		String oldmcode = request().getParameter("oldmcode");
		if(StringUtil.isEmpty(zdxtMenu.getGuid())){
			ZdxtMenu menu = zdxtMenuService.getCode(zdxtMenu.getMfCode());
			if(menu != null){
				return 2;
			}
			zdxtMenu.setGuid(StringUtil.getUUID());
			zdxtMenu.setCreateBy(getUserInfo().getUserCode());
			zdxtMenu.setOrganizationId(getUserInfo().getOrganizationId());
			if (StringUtil.isEmpty(zdxtMenu.getParent())) {
				zdxtMenu.setParent("0");
			}
			zdxtMenu.setIsMenuBtn(0);
			if(StringUtil.isEmpty(zdxtMenu.getFlowCode())){
				zdxtMenu.setFlowCode("");
			}
			return zdxtMenuService.save(zdxtMenu);
		}else {
			if(oldmcode.equals(zdxtMenu.getMfCode())){
				return zdxtMenuService.update(zdxtMenu);
			}else {
				ZdxtMenu menu = zdxtMenuService.getCode(zdxtMenu.getMfCode());
				if(menu == null){
					return zdxtMenuService.update(zdxtMenu);
				}else {
					return 2;
				}
			}
		}
	}
	
	@ResponseBody
	@RequestMapping("/delete")
	public int delete(String guidArray){
		int ii = 0;
		if(StringUtil.isEmpty(guidArray)){
			return ii;
		}
		String array[] = guidArray.split(",");
		for(int i=0; i<array.length; i++){
			int flag = zdxtMenuService.findParent(array[i]);
			if(flag > 0){
				return -2;
			}
		}
		return zdxtMenuService.delete(array);
	}
	
	/**
	 * 通过菜单id查询列表数据源
	 * @param menuId
	 * @return
	 */
	@ResponseBody
	@RequestMapping("/getMenuData")
	public ZdxtMenuData getMenuData(String menuId){
		return zdxtMenuDataService.getMenuData(menuId);
	}
	
	/**
	 * 通过数据源表查询数据列表
	 * @param tableColumn
	 * @return
	 */
	@ResponseBody
	@RequestMapping("listTableClould")
	public List<ZdxtTableColumn> listTableClould(ZdxtTableColumn tableColumn){
		return zdxtTableColumnService.list(tableColumn);
	}
	
	/**
	 * 通过数据源视图查询数据列表
	 * @param tableColumn
	 * @return
	 */
	@ResponseBody
	@RequestMapping("listViewClould")
	public List<ZdxtTableColumn> listViewClould(String viewCode, String tableCode){
		Map<String, String> map = new HashMap<String, String>();
		map.put("viewCode", viewCode.toUpperCase());
		map.put("tableCode", tableCode);
		map.put("menuId", "");
		return zdxtTableColumnService.listByView(map);
	}
	
	/**
	 * 列表定义
	 * @param menuId 菜单id
	 * @param codeStr 显示列表字段英文名
	 * @param nameStr 显示列表字段中文名
	 * @param dataSource 数据源 (table | view)
	 * @param queryCodeStr 查询列表字段英文名
	 * @param queryNameStr 查询列表字段英文名
	 * @param queryTypeStr 查询列表字段类型
	 * @param queryWhere 查询列表条件
	 * @param dictCodeStr 查询列表字典项
	 * @param tableCode	表名
	 * @param sourceName 主表名称
	 * @param orderBy 排序
	 * @return
	 */
	@ResponseBody
	@RequestMapping("/saveColumnShow")
	public int saveColumnShow(String menuId, String codeStr, String nameStr, String dataSource, String queryCodeStr, String queryNameStr, String queryTypeStr,
			String queryWhere, String dictCodeStr, String tableCode, String sourceName, String orderBy, String showColumnId, String queryColumnId){
		if(StringUtil.isEmpty(menuId)||StringUtil.isEmpty(codeStr)){
			return 0;
		}
		// 组装 zdxt_menu_data 表数据
		ZdxtMenuData zdxtMenuData = new ZdxtMenuData();
		zdxtMenuData.setGuid(StringUtil.getUUID());
		zdxtMenuData.setMenuId(menuId);
		zdxtMenuData.setSourceName(tableCode); //选择表
		zdxtMenuData.setMtableName(sourceName); //主表名称
		zdxtMenuData.setStatus("0");
		if (dataSource.equals("view")) {
			zdxtMenuData.setSourceType("1");
		} else if (dataSource.equals("table")) {
			zdxtMenuData.setSourceType("0");
		}
		String codeStrArry[] = codeStr.split(",");	//显示列表英文名
		String nameStrArry[] = nameStr.split(",");	//显示列表中文名
		String zindexStrArry[] = orderBy.split(","); 
		String showColumns[] = showColumnId.split(",");
		ZdxtColumnShow zdxtColumnShow = null;
		List<ZdxtColumnShow> columnShowList = new ArrayList<ZdxtColumnShow>();
		// 组装 zdxt_menu_show 表数据
		for (int i = 0; i < codeStrArry.length; i++) {
			zdxtColumnShow = new ZdxtColumnShow();
			zdxtColumnShow.setGuid(StringUtil.getUUID());
			zdxtColumnShow.setMenuId(menuId);
			zdxtColumnShow.setColumnCode(codeStrArry[i]);
			zdxtColumnShow.setOrderby(zindexStrArry[i]);
			zdxtColumnShow.setColumnId(showColumns[i]);
			if ("0".equals(nameStrArry[i])) {
				zdxtColumnShow.setColumnName("");
			} else {
				zdxtColumnShow.setColumnName(nameStrArry[i]);
			}
			zdxtColumnShow.setStatus("0");
			columnShowList.add(zdxtColumnShow);
		}
		String targ = "add";
		if (StringUtil.isEmpty(queryCodeStr)) {
			targ = "notAdd";
		}
		String queryNameStrArry[] = queryNameStr.split(",");
		String queryCodeStrArry[] = queryCodeStr.split(",");
		String queryTypeStrArry[] = queryTypeStr.split(",");
		String queryWhereArry[] = queryWhere.split(",");
		String dictCodeStrArry[] = dictCodeStr.split(",");
		String queryColumns[] = queryColumnId.split(",");
		ZdxtColumnQuery zdxtColumnQuery = null;
		List<ZdxtColumnQuery> columnQueryList = new ArrayList<ZdxtColumnQuery>();
		// 组装 zdxt_menu_query 表数据
		for (int i = 0; i < queryCodeStrArry.length; i++) {
			zdxtColumnQuery = new ZdxtColumnQuery();
			zdxtColumnQuery.setGuid(StringUtil.getUUID());
			if ("0".equals(queryWhereArry[i])) {
				zdxtColumnQuery.setColumnName(queryNameStrArry[i]);
			} else {
				zdxtColumnQuery.setColumnName(queryWhereArry[i]);
			}
			zdxtColumnQuery.setColumnCode(queryCodeStrArry[i]);
			zdxtColumnQuery.setColumnType(queryTypeStrArry[i]);
			zdxtColumnQuery.setChineseName(queryNameStrArry[i]);
			zdxtColumnQuery.setColumnId(queryColumns[i]);
			if ("0".equals(dictCodeStrArry[i])) {
				zdxtColumnQuery.setDictCode("");
			} else {
				zdxtColumnQuery.setDictCode(dictCodeStrArry[i]);
			}
			zdxtColumnQuery.setMenuId(menuId);
			zdxtColumnQuery.setCreateBy("admin");
			columnQueryList.add(zdxtColumnQuery);
		}
		int mark = zdxtMenuService.saveBatch(columnShowList, columnQueryList, zdxtMenuData, menuId, targ);
		return mark;
	}
	
	@ResponseBody
	@RequestMapping("/listCloum")
	public List<ZdxtTableColumn> listCloum(String tableCode,String menuId,String name,String sourceType){
		Map<String, String> map = new HashMap<String, String>();
		map.put("menuId", menuId);
		List<ZdxtTableColumn> list=null;
		
		//视图查询
		if("1".equals(sourceType)){
			map.put("viewCode", tableCode.toUpperCase());
			map.put("tableCode", name);
			list = zdxtTableColumnService.listByView(map);
		}else{
			map.put("tableCode", tableCode);
			list = zdxtTableColumnService.listByTable(map);
		}
		for(ZdxtTableColumn ztc : list){
			if(ztc.getShowColumnId() != null){
				ztc.setFlag("check");
			}
			if(ztc.getQueryColumnId() != null){
				ztc.setQueryFlag("check");
				ztc.setOrganizationId("isShow");
			}
		}
		return list;
	}
	
	/**
	 * 列表定义字典项显示
	 * @param menuId 菜单id
	 * @param columnCode 列名
	 * @return
	 */
	@ResponseBody
	@RequestMapping("/getDict")
	public ZdxtDict getDict(String menuId, String columnCode){
		return zdxtDictService.getDictByDictCode(menuId, columnCode);
	}
	
	/**
	 * 根据菜单id查询按钮
	 * @param menuId
	 * @return
	 */
	@ResponseBody
	@RequestMapping("/getMenuBtn")
	public List<ZdxtMenu> getMenuBtn(String menuId){
		List<ZdxtMenu> menu = zdxtMenuService.getMenuBtn(menuId);
		return menu;
	}
	
	/**
	 * 保存按钮
	 * @param zdxtMenuFunc
	 * @return
	 */
	@ResponseBody
	@RequestMapping("/saveBtn")
	public int saveBtn(ZdxtMenu zdxtMenu){
		// 用栏目id查询数据
		ZdxtMenu menu = zdxtMenuService.get(zdxtMenu.getParent());
		int ii = 0;
		if(StringUtil.isEmpty(zdxtMenu.getGuid())){
			zdxtMenu.setGuid(StringUtil.getUUID());
			if(StringUtil.isEmpty(zdxtMenu.getQueryWhere())){
				zdxtMenu.setQueryWhere("");
			}
			zdxtMenu.setCreateBy(getUserInfo().getUserCode());
			zdxtMenu.setOrganizationId(getUserInfo().getOrganizationId());
			zdxtMenu.setBelongSystem(menu.getBelongSystem());
			zdxtMenu.setIsMenuBtn(1);
			zdxtMenu.setStatus("0");
			if(StringUtil.isEmpty(zdxtMenu.getFlowCode())){
				zdxtMenu.setFlowCode("");
			}
			ii = zdxtMenuService.save(zdxtMenu);
			return ii;
		}else {
			return zdxtMenuService.update(zdxtMenu);
		}
	}
	
	/**
	 * 按钮编号
	 * @param menuId
	 * @return
	 */
	@ResponseBody
	@RequestMapping("/getNewBtnCode")
	public String getNewBtnCode(String menuId, String mfCode) {	
		String maxCode = zdxtMenuService.getMenuBtnMaxCode(menuId);
		String num = "";
		if (StringUtil.isEmpty(maxCode)) {
			num = StringUtil.fillStr("1", 2);
		} else {
			int no = Integer.valueOf(maxCode.substring(mfCode.length(),maxCode.length())) + 1 ;
			num = StringUtil.fillStr(String.valueOf(no), 2);
		}
		
		return mfCode + num;
	}
	
	/**
	 * 查询按钮
	 * @param menuId
	 * @param mfCode
	 * @param mfName
	 * @return
	 */
	@ResponseBody
	@RequestMapping("/listMenuBtn")
	public List<ZdxtMenu> listMenuFunc(String menuId, String mfCode, String mfName){
		ZdxtMenu zdxtMenu =new ZdxtMenu();
		zdxtMenu.setParent(menuId);
		if(StringUtil.isEmpty(mfCode)){
			zdxtMenu.setMfCode("");
		}else {
			zdxtMenu.setMfCode(mfCode.trim());
		}
		if(StringUtil.isEmpty(mfName)){
			zdxtMenu.setMfName("");
		}else {
			zdxtMenu.setMfName(mfName.trim());
		}
		zdxtMenu.setIsMenuBtn(1);
		
		return zdxtMenuService.list(zdxtMenu);
	}
	
	/**
	 * 验证列表定义及数据源
	 * @param guid
	 * @return
	 */
	@ResponseBody
	@RequestMapping("/getCheckMenu")
	public String [] getCheckMenu(String guid){
		String[] str = { "", "" };
		ZdxtMenu zdxtMenu = zdxtMenuService.get(guid);
		str[0] = zdxtMenu.getMfType().toString();
		ZdxtMenuData dat = zdxtMenuDataService.getMenuData(guid);
		str[1] = dat == null ? "" : dat.getMtableName();
		return str;
	}
	
	/**
	 * 详细页显示字段
	 * @param tableCode
	 * @param menuId
	 * @return
	 */
	@ResponseBody
	@RequestMapping("/listDetailColumn")
	public ZdxtResult listDetailColumn(String tableCode,String menuId){
		ZdxtResult re=new ZdxtResult();
		//总的列表
		List<ZdxtTableColumn> list = zdxtTableColumnService.listColumn(tableCode);
		
		//存储到数据库的列表
		List<ZdxtColumnTmptype> zdxtDetailPageList = zdxtColumnTmptypeService.listDetailColumn(menuId);
		//第一次未定义任何东西的时候
		if(zdxtDetailPageList==null||zdxtDetailPageList.size()==0||zdxtDetailPageList.get(0)==null){
			for(int i=0;i<list.size();i++){
					list.get(i).setFlag("");
					list.get(i).setDictValue("");
					list.get(i).setIsKey(100);
					list.get(i).setCreateBy("");
			}
			re.setData(list);
			re.setStatus(0);
			return re;
		}
		for(int i=0;i<list.size();i++){
			boolean flag = true;
			for(int j=0;j<zdxtDetailPageList.size();j++){
				if(list.get(i).getColumnCode().equals(zdxtDetailPageList.get(j).getColumnCode())){
					//借用全部list里面的一些用不着的属性，来装一些已经定义的属性
					list.get(i).setFlag("check");
					list.get(i).setColumnName(zdxtDetailPageList.get(j).getColumnName());
					list.get(i).setOrderBy(zdxtDetailPageList.get(j).getOrderBy());
					list.get(i).setDictValue(zdxtDetailPageList.get(j).getDictCode());
					list.get(i).setIsKey(zdxtDetailPageList.get(j).getTemplateType());
					list.get(i).setCreateBy(zdxtDetailPageList.get(j).getDataSource());
					flag = false;
				}
			}
			if(flag){
				list.get(i).setFlag("");
				list.get(i).setDictValue("");
				list.get(i).setIsKey(100);
				list.get(i).setCreateBy("");
			}
		}
		
		re.setData(list);
		re.setStatus(1);
		return  re;
	}
	
	/**
	 * 保存详细页字段信息
	 * @return
	 */
	@ResponseBody
	@RequestMapping("/saveTemplateType") 
	public int savetemplateType(){
		int mark=0;
		String menuId=request().getParameter("menuId");
		String []columnName= request().getParameterValues("columnName");
		String []columnCode= request().getParameterValues("columnCode");
		String []columnType= request().getParameterValues("columnType");
		String []dictCode= request().getParameterValues("dictCode");
		String []templateType= request().getParameterValues("templateType");
		String []indexnum= request().getParameterValues("indexnum");
		String []length= request().getParameterValues("length");
		String []radix= request().getParameterValues("radix");
		
		String []isNull= request().getParameterValues("isNull");
		String []defaultValue= request().getParameterValues("defaultValue");		
		String []source= request().getParameterValues("source");
		
		List<ZdxtColumnTmptype> zdxtDetailPageList = new ArrayList<ZdxtColumnTmptype>();
		for(int i=0;i<columnName.length;i++){
			ZdxtColumnTmptype column=new ZdxtColumnTmptype();
			String chineseName=StringUtil.isEmpty(columnName[i])?"":columnName[i];
			column.setColumnName(chineseName);
			String codeStr=StringUtil.isEmpty(columnCode[i])?"":columnCode[i];
			column.setColumnCode(codeStr);
			String  typeStr=StringUtil.isEmpty(columnType[i])?"":columnType[i];
			column.setColumnType(typeStr);			
			
			String  dictCodeStr=StringUtil.isEmpty(dictCode[i])?"":dictCode[i];
			column.setDictCode(dictCodeStr);
			
			Integer  templateTypeStr=StringUtil.isEmpty(templateType[i])?0:Integer.parseInt(templateType[i]);
			column.setTemplateType(templateTypeStr);	
			
			Integer  indexnumInt=StringUtil.isEmpty(indexnum[i])?0:Integer.parseInt(indexnum[i]);
			column.setOrderBy(indexnumInt);
			
			Integer  lengthStr=StringUtil.isEmpty(length[i])?0:Integer.parseInt(length[i]);
			column.setColumnLength(lengthStr);
			
			Integer  radixInt=StringUtil.isEmpty(radix[i])?0:Integer.parseInt(radix[i]);
			column.setColumnRadix(radixInt);			

			Integer isNullStr=StringUtil.isEmpty(isNull[i])?1:Integer.parseInt(isNull[i]);
			column.setIsNull(isNullStr);
			
			String  defaultValueStr=StringUtil.isEmpty(defaultValue[i])?"":defaultValue[i];
			column.setDefaultValue(defaultValueStr);

			String  sourceStr=StringUtil.isEmpty(source[i])?"":source[i];
			column.setDataSource(sourceStr);
			
			column.setGuid(StringUtil.getUUID());
			column.setCreateBy(getUserInfo().getUserCode());
		
			column.setMenuId(menuId);
			column.setStatus("0");				
			zdxtDetailPageList.add(column);			
		}
		
		mark = zdxtColumnTmptypeService.saveBatch(zdxtDetailPageList, menuId);
		return mark;
	}
	
	@ResponseBody
	@RequestMapping("/saveTemplate")
	public int saveTemplate(String menuId,String tableId){
		// 根据栏目Id查询对应的栏目
		ZdxtMenu zdxtMenu = zdxtMenuService.get(menuId);
		
		// 根据栏目ID查询栏目下面子所有父节点的栏目名称
		List<ZdxtMenu> ls = zdxtMenuService.listParent(zdxtMenu);
		String menName = "";
		for (int i = ls.size() - 1; i >= 0; i--) {
			menName += '》' + ls.get(i).getMfName();
		}
		menName = menName.substring(1);
		// 详细页定义字段
		List<ZdxtColumnTmptype> zdxtDetailPageList = zdxtColumnTmptypeService.listDetailColumn(menuId);
		// 根据menuId查询zdxt_menu_show是否会生成数据
		ZdxtColumnShow zdxtColumnShow = new ZdxtColumnShow();
		zdxtColumnShow.setMenuId(menuId);
		List<ZdxtColumnShow>columnShowLsit = zdxtColumnShowService.list(zdxtColumnShow);
		if (columnShowLsit == null || columnShowLsit.size() == 0) {
			return 4;
		}
		// 根据根据menuId查询zdxt_menu_query是否会生成查询条件
		ZdxtColumnQuery zdxtColumnQuery = new ZdxtColumnQuery();
		zdxtColumnQuery.setMenuId(menuId);
		List<ZdxtColumnQuery> columnQueryList = zdxtColumnQueryService.list(zdxtColumnQuery);
		// 查询字典表
		ZdxtDict zdxtDict = new ZdxtDict();
		zdxtDict.setParent("");
		List<ZdxtDict> dictList = zdxtDictService.list(zdxtDict);
		// 根据根据menuId查询zdxt_menu是否会生成button操作
		List<ZdxtMenu> menus = zdxtMenuService.getMenuBtn(menuId);
		String createBy = getUserInfo().getUserCode();
		ZdxtMenuData zdxtMenuData = zdxtMenuDataService.getMenuData(menuId);
		String symbol = "";
		if(zdxtMenuData.getSourceName().equals(zdxtMenuData.getMtableName())){
			symbol = zdxtMenuData.getSymbol();
		}else{
			symbol = zdxtMenuData.getSourceName();
		}
		String listHtml = HtmlTemplate.listModel(columnShowLsit, menus, columnQueryList, zdxtMenu, 
				dictList, menName, symbol, zdxtMenuData.getSymbol());
		createHtml(listHtml, menuId, "", 1);
		zdxtMenuService.createForm(zdxtMenu, createBy, menuId, "list", "列表页");
		
		String title = zdxtMenu.getMfName() + "新增页";
		String addHtml = HtmlTemplate.addModel(menuId, zdxtDetailPageList, zdxtMenuData.getSymbol());
		createHtml(addHtml, menuId, title, 2);
		zdxtMenuService.createForm(zdxtMenu, createBy, menuId, "add", "新增页");
		
		String title1 = zdxtMenu.getMfName() + "修改页";
		String updateHtml = HtmlTemplate.updateModel(menuId, zdxtDetailPageList, zdxtMenuData.getSymbol());
		createHtml(updateHtml, menuId, title1, 3);
		zdxtMenuService.createForm(zdxtMenu, createBy, menuId, "update", "修改页");
		return 0;
	}
	
	/**
	 * 获取文件内容
	 * @param buffer
	 * @param filePath
	 * @throws IOException
	 */
	public void readToBuffer(StringBuffer buffer, String filePath)throws IOException {
		InputStream is = new FileInputStream(filePath);
		String line;
		BufferedReader reader = new BufferedReader(new InputStreamReader(is, "utf-8"));
		line = reader.readLine();
		while(line != null){
			buffer.append(line);
			buffer.append("\r\n");
			line = reader.readLine();
		}
		reader.close();
		is.close();
	}
	
	/**
	 * 创建模版
	 * @param sbf 列表模版字符串
	 * @param menuId 菜单id
	 */
	public void createHtml(String sbf, String menuId, String title, int flag){
		String modelType = "";
		String strPath = request().getSession().getServletContext().getRealPath("/");
		strPath = strPath.replace("\\", "/");
		String filePath = strPath + "html/application/fatherModel.html";
		if(flag == 1){
			filePath = strPath + "html/application/fatherModel.html";
			modelType = menuId + "_list.html";
		}else if(flag == 2){
			filePath = strPath + "html/application/fatherAddModel.html";
			modelType = menuId + "_add.html";
		}else if(flag == 3){
			filePath = strPath + "html/application/fatherAddModel.html";
			modelType = menuId + "_update.html";
		}
		StringBuffer sb = new StringBuffer();
		PrintWriter pw = null;
		try {
			readToBuffer(sb, filePath);
			String sbb = sb.toString();
			sbb = sbb.replace("0createModele0", sbf);
			sbb = sbb.replace("0data0", sbf);
			sbb = sbb.replace("1title1", title);
			String path = SystemProperties.getFileUrl();
			// 将字符串写入文件，先判断文件是否存在
			File folder = new File(path);
			if (!folder.exists() && !folder.isDirectory()) {
				folder.mkdir();
			}
			//FTPUtil.upload("/upload", "dd", new FileInputStream("D:/ttt.txt"));
			
			// 将生成好的html写出 
			FileOutputStream fos = new FileOutputStream(path + "/" + modelType);
			OutputStreamWriter osw = new OutputStreamWriter(fos, "utf-8");
			// 中间添加一层osw就可以指定字符集了，不然不可以
			pw = new PrintWriter(osw);
			pw.println(sbb);
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			if (pw != null) {
				pw.close();
			}
		}
	}
	
	/**
	 * 排序
	 * @param guidArray
	 * @return
	 */
	@ResponseBody
	@RequestMapping("/updateOb")
	public int updateOrderBy(String guidArray){
		int ii = 0;
		if(StringUtil.isEmpty(guidArray)){ return ii; }
		String array[] = guidArray.split(",");
		List<ZdxtMenu> menuList = new ArrayList<ZdxtMenu>();
		ZdxtMenu menu = null;
		for(int i=0; i<array.length; i++){
			menu = new ZdxtMenu();
			menu.setOrderBy(i+1);
			menu.setGuid(array[i]);
			menuList.add(menu);
		}
		zdxtMenuService.batchUpdate(menuList);
		return 1;
	}
	
}
