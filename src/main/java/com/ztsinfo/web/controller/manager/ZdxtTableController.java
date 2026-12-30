package com.ztsinfo.web.controller.manager;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.ztsinfo.common.utils.StringUtil;
import com.ztsinfo.manager.entity.ZdxtTable;
import com.ztsinfo.manager.entity.ZdxtTableColumn;
import com.ztsinfo.manager.entity.ZdxtTableRef;
import com.ztsinfo.manager.service.ZdxtTableColumnService;
import com.ztsinfo.manager.service.ZdxtTableRefService;
import com.ztsinfo.manager.service.ZdxtTableService;
import com.ztsinfo.web.controller.base.BaseController;

/**
 *  系统表管理控制器
 *  @date: 2017-03-17
 *  @author: Lee  
 */
@Controller
@RequestMapping(value="/manager/table/")
public class ZdxtTableController extends BaseController{

	@Autowired
	private ZdxtTableService zdxtTableService;
	
	@Autowired
	private ZdxtTableColumnService zdxtTableColumnService;
	
	@Autowired
	private ZdxtTableRefService zdxtTableRefService;
	
	@ResponseBody
	@RequestMapping("/list")
	public List<ZdxtTable> list(ZdxtTable zdxtTable){
		return zdxtTableService.list(zdxtTable);
	}
	
	@ResponseBody
	@RequestMapping("/get")
	public ZdxtTable get(String guid){
		return zdxtTableService.get(guid);
	}
	
	@ResponseBody
	@RequestMapping("/ajax")
	public List<ZdxtTable> ajax(ZdxtTable zdxtTable){
		return zdxtTableService.list(zdxtTable);
	}
	
	@ResponseBody
	@RequestMapping("/saveCopy")
	public synchronized int copyTable(ZdxtTable zdxtTable){
		ZdxtTable zdt = zdxtTableService.getByCode(zdxtTable.getTableCode());
		if(zdt!=null){
			return 2;
		}
		
		String guid = StringUtil.getUUID();
		zdxtTable.setGuid(guid);
		
		zdxtTable.setCreateBy(getUserInfo().getUserCode());
		zdxtTable.setOrderBy(0);
		zdxtTable.setStatus("0");
		//字段表
		ZdxtTableColumn ztc = new ZdxtTableColumn();
		ztc.setGuid(StringUtil.getUUID());
		ztc.setColumnCode("guid");
		ztc.setColumnName("主键ID");
		ztc.setColumnType("2");
		ztc.setCreateBy(getUserInfo().getUserCode());
		ztc.setDefaultValue("");
		ztc.setIsKey(1);
		ztc.setIsNull(0);
		ztc.setLength(50);
		ztc.setOrganizationId("");
		ztc.setOrderBy(1);
		ztc.setRadixPoint(0);
		ztc.setRemark("表主键");
		ztc.setStatus("0");
		ztc.setTableId(guid);
		zdxtTable.setZtc(ztc);
		int ii = zdxtTableService.copyAndCreateTable(zdxtTable);
		return ii;
	}
	
	@ResponseBody
	@RequestMapping("/save")
	public synchronized int save(ZdxtTable zdxtTable){
		ZdxtTable zdt = zdxtTableService.getByCode(zdxtTable.getTableCode());
		if(zdt!=null){
			return 2;
		}
		ZdxtTable zd = zdxtTableService.getBySymbol(zdxtTable.getSymbol());
	    if(zd!=null){
			return 3;
		}
		String guid = StringUtil.getUUID();
		zdxtTable.setGuid(guid);
		zdxtTable.setCreateBy(getUserInfo().getUserCode());
		zdxtTable.setOrderBy(0);
		zdxtTable.setStatus("0");
		//字段表
		ZdxtTableColumn ztc = new ZdxtTableColumn();
		ztc.setGuid(StringUtil.getUUID());
		ztc.setColumnCode("guid");
		ztc.setColumnName("主键ID");
		ztc.setColumnType("2");
		ztc.setCreateBy(getUserInfo().getUserCode());
		ztc.setDefaultValue("");
		ztc.setIsKey(1);
		ztc.setIsNull(0);
		ztc.setLength(50);
		ztc.setOrganizationId("");
		ztc.setOrderBy(1);
		ztc.setRadixPoint(0);
		ztc.setRemark("表主键");
		ztc.setStatus("0");
		ztc.setTableId(guid);
		zdxtTable.setZtc(ztc);
		int ii = zdxtTableService.saveAndCreateTable(zdxtTable);
		return ii;
	}
	
	@ResponseBody
	@RequestMapping("/update")
	public int update(ZdxtTable zdxtTable){
		int ii = 0;
		ii = zdxtTableService.update(zdxtTable);
		return ii;
	}
	
	@ResponseBody
	@RequestMapping("/delete")
	public int delete(String guidArray){
		int ii = 0;
		if(StringUtil.isEmpty(guidArray)){
			return ii;
		}
		String array[] = guidArray.split(",");
		ii = zdxtTableService.deleteDataAndTable(array);
		return ii;
	}
	
	@ResponseBody
	@RequestMapping("/saveColumn")
	public int saveColumn(ZdxtTableColumn zdxtTableColumn){
		if(StringUtil.isEmpty(zdxtTableColumn.getTableId()) || 
				StringUtil.isEmpty(zdxtTableColumn.getColumnCode())){
			return 0;
		}
		ZdxtTableColumn ztc = zdxtTableColumnService.getByTableIdAndCode(zdxtTableColumn);
		if(ztc!=null){
			return 2;
		}
		int ii = 0;
		if(StringUtil.isEmpty(zdxtTableColumn.getGuid())){
			zdxtTableColumn.setGuid(StringUtil.getUUID());
			zdxtTableColumn.setCreateBy(getUserInfo().getUserCode());
			zdxtTableColumn.setOrganizationId("");
			zdxtTableColumn.setStatus("0");
			if(zdxtTableColumn.getLength()==null){zdxtTableColumn.setLength(0);}
			if(zdxtTableColumn.getRadixPoint()==null){zdxtTableColumn.setRadixPoint(0);}
			ii = zdxtTableColumnService.saveDataAndColumn(zdxtTableColumn);
		}else{
			ii = zdxtTableColumnService.updateDataAndColumn(zdxtTableColumn);
		}
		return ii;
	}
	
	@ResponseBody
	@RequestMapping("/listColumn")
	public List<ZdxtTableColumn> listColumn(ZdxtTableColumn zdxtTableColumn){
		return zdxtTableColumnService.list(zdxtTableColumn);
	}
	
	@ResponseBody
	@RequestMapping("/getColumn")
	public ZdxtTableColumn getColumn(String guid){
		return zdxtTableColumnService.get(guid);
	}
	
	@ResponseBody
	@RequestMapping("/deleteColumn")
	public int deleteColumn(String columnCode, String tableId){
		int ii = 0;
		if(StringUtil.isEmpty(columnCode) || StringUtil.isEmpty(tableId)){
			return ii;
		}
		ii = zdxtTableColumnService.deleteDataAndColumn(columnCode, tableId);
		return ii;
	}
	
	@ResponseBody
	@RequestMapping("/ajaxColumn")
	public List<ZdxtTableColumn> ajaxColumn(ZdxtTableColumn zdxtTableColumn){
		List<ZdxtTableColumn> ztcList = zdxtTableColumnService.list(zdxtTableColumn);
		return ztcList;
	}
	
	@ResponseBody
	@RequestMapping("/listRef")
	public List<ZdxtTableRef> listRef(String mainTableId){
		ZdxtTableRef zdxtTableRef = new ZdxtTableRef();
		zdxtTableRef.setMainTableId(mainTableId);
		return zdxtTableRefService.listRef(zdxtTableRef);
	}
	
	@ResponseBody
	@RequestMapping("/saveRef")
	public int save(
			String refCode, 
			String refName,
			String mainTableId,
			String mainTableCode,
			String mainTableName,
			String mainColumnId,
			String mainColumnCode,
			String mainColumnName,
			String refTableId,
			String refTableCode,
			String refTableName,
			String refColumnId,
			String refColumnCode,
			String refColumnName
			){
		
		Map<String, Object> map = new HashMap<String,Object>();
		map.put("refName", refName);
		map.put("refCode", refCode.toUpperCase());
		int list = zdxtTableRefService.getByName(map);
		if(list >0){ return 2;}
		
		ZdxtTableRef zdxtTr =new ZdxtTableRef();
		zdxtTr.setGuid(StringUtil.getUUID());
		zdxtTr.setRefCode(refCode);
		zdxtTr.setRefName(refName);
		zdxtTr.setStatus("0");
		zdxtTr.setRemark("");
		zdxtTr.setOrganizationId(getUserInfo().getOrganizationId());
			
		int ii = zdxtTableRefService.save(zdxtTr, 
				mainTableId,
				mainTableCode,
				mainTableName,
				mainColumnId,
				mainColumnCode,
				mainColumnName,
				refTableId,
				refTableCode,
				refTableName,
				refColumnId,
				refColumnCode,
				refColumnName);
		return ii;
	}
	
	@ResponseBody
	@RequestMapping("/deleteRef")
	public int deleteRef(String guid){
		return zdxtTableRefService.deleteRef(guid);
	}
	
	@ResponseBody
	@RequestMapping("/updateOb")
	public int updateOrderBy(String guidArray){
		int ii = 0;
		if(StringUtil.isEmpty(guidArray)){ return ii; }
		String array[] = guidArray.split(",");
		List<ZdxtTableColumn> columnList = new ArrayList<ZdxtTableColumn>();
		ZdxtTableColumn column = null;
		for(int i=0; i<array.length; i++){
			column = new ZdxtTableColumn();
			column.setOrderBy(i+1);
			column.setGuid(array[i]);
			columnList.add(column);
		}
		zdxtTableColumnService.batchUpdate(columnList);
		return 1;
	}
	/**升级后新加的一些东西*/
	@RequestMapping("/getCheckIsHave")
	@ResponseBody
	public int checkIsHave(String tableId,String columnName){
		ZdxtTableColumn zdxtTableColumn=new ZdxtTableColumn();
		zdxtTableColumn.setTableId(tableId);
		zdxtTableColumn.setTableId(columnName);
		ZdxtTableColumn ztc = zdxtTableColumnService.getByTableIdAndCode(zdxtTableColumn);
		if(ztc!=null){
			return 2;
		}
		return 0;
	}
	@RequestMapping("/getCheckTableHave")
	@ResponseBody
	public int checkTableHave(String tableCode){
		ZdxtTable zdt = zdxtTableService.getByCode(tableCode);
		if(zdt!=null){
			return 2;
		}
		return 0;
	}
	
	@RequestMapping("/saveTableNew")
	@ResponseBody
	public ZdxtTable SaveTableNew(ZdxtTable zdxtTable){

		ZdxtTable zdt = zdxtTableService.getByCode(zdxtTable.getTableCode());
		if(zdt!=null&&StringUtil.isEmpty(zdxtTable.getGuid())){
			ZdxtTable zdxt=new ZdxtTable();
			zdxt.setFlag("2");
			return zdxt;
		}
		ZdxtTable zd = zdxtTableService.getBySymbol(zdxtTable.getSymbol());
	    if(zd!=null&&StringUtil.isEmpty(zdxtTable.getGuid())){
	    	ZdxtTable zdxt=new ZdxtTable();
			zdxt.setFlag("3");
			return zdxt;
		}
		if(StringUtil.isEmpty(zdxtTable.getGuid())){
			String guid = StringUtil.getUUID();
			zdxtTable.setGuid(guid);
			zdxtTable.setCreateBy(getUserInfo().getUserCode());
			zdxtTable.setOrderBy(0);
			zdxtTable.setStatus("0");
			//字段表
			ZdxtTableColumn ztc = new ZdxtTableColumn();
			ztc.setGuid(StringUtil.getUUID());
			ztc.setColumnCode("guid");
			ztc.setColumnName("主键ID");
			ztc.setColumnType("2");
			ztc.setCreateBy(getUserInfo().getUserCode());
			ztc.setDefaultValue("");
			ztc.setIsKey(1);
			ztc.setIsNull(0);
			ztc.setLength(50);
			ztc.setOrganizationId("");
			ztc.setOrderBy(1);
			ztc.setRadixPoint(0);
			ztc.setRemark("表主键");
			ztc.setStatus("0");
			ztc.setTableId(guid);
			zdxtTable.setZtc(ztc);
			int ii = zdxtTableService.saveAndCreateTable(zdxtTable);
			ZdxtTable zdxt=new ZdxtTable();
			zdxt.setFlag(ii+"");
			zdxt.setGuid(guid);
			return zdxt;
		}else {
			int ii = zdxtTableService.update(zdxtTable);
			ZdxtTable zdxt=new ZdxtTable();
			zdxt.setFlag(ii+"");
			zdxt.setGuid(zdxtTable.getGuid());
			return zdxt;
		}
	}
	@RequestMapping("/saveColumnNew")
	@ResponseBody
	public int allSave(){
		int  type=0;
		int  type2=0;
		String  tableId=request().getParameter("tableId");
		String []guid= request().getParameterValues("guid");
		List<ZdxtTableColumn>columnList=new ArrayList<ZdxtTableColumn>();
		List<ZdxtTableColumn>addColumnList=new ArrayList<ZdxtTableColumn>();
		List<ZdxtTableColumn>updateColumnList=new ArrayList<ZdxtTableColumn>();
		String []columnName= request().getParameterValues("columnName");
		String []columnCode= request().getParameterValues("columnCode");
		String []columnType= request().getParameterValues("columnType");
		String []length= request().getParameterValues("length");
		String []radixPoint= request().getParameterValues("radixPoint");
		String []isNull= request().getParameterValues("isNull");
		String []isKey= request().getParameterValues("isKey");
		String []defaultValue= request().getParameterValues("defaultValue");
		String []remake= request().getParameterValues("remark");
		String []orderby= request().getParameterValues("orderby");
		for(int i=0;i<columnName.length;i++){
			ZdxtTableColumn column=new ZdxtTableColumn();
			String chineseName=StringUtil.isEmpty(columnName[i])?"":columnName[i];
			column.setColumnName(chineseName);
			String codeStr=StringUtil.isEmpty(columnCode[i])?"":columnCode[i];
			column.setColumnCode(codeStr);
			String  typeStr=StringUtil.isEmpty(columnType[i])?"":columnType[i];
			column.setColumnType(typeStr);			
			Integer  radixPointStr=StringUtil.isEmpty(radixPoint[i])?0:Integer.parseInt(radixPoint[i]);
			column.setRadixPoint(radixPointStr);			
			Integer  lengthStr=StringUtil.isEmpty(length[i])?0:Integer.parseInt(length[i]);
			column.setLength(lengthStr);			
			Integer  isNullStr=StringUtil.isEmpty(isNull[i])?0:Integer.parseInt(isNull[i]);
			column.setIsNull(isNullStr);
			Integer  isKeyStr=StringUtil.isEmpty(isKey[i])?0:Integer.parseInt(isKey[i]);
			column.setIsKey(isKeyStr);
			String  defaultValueStr=StringUtil.isEmpty(defaultValue[i])?"":defaultValue[i];
			column.setDefaultValue(defaultValueStr);			
			String  remakeStr=StringUtil.isEmpty(remake[i])?"":remake[i];
			column.setRemark(remakeStr);
			Integer  orderbyStr=StringUtil.isEmpty(orderby[i])?0:Integer.parseInt(orderby[i]);
			column.setOrderBy(orderbyStr);
			if(StringUtil.isEmpty(guid[i])){	
				type=1;
				column.setGuid(StringUtil.getUUID());
				column.setCreateBy(getUserInfo().getUserCode());
				column.setOrganizationId("");
				column.setStatus("0");
				column.setTableId(tableId);
				addColumnList.add(column);
			}else {
				type2=1;
				column.setTableId(tableId);
				column.setGuid(guid[i]);	
				column.setCreateBy(getUserInfo().getUserCode());
				column.setOrganizationId("");
				column.setStatus("0");
				updateColumnList.add(column);
			}			
			columnList.add(column);
		}
		int statu=0;
		
		/*新增*/
		if (type == 1 && type2 == 1) {
			statu=zdxtTableColumnService.updateAndCreateColumnNew(addColumnList, updateColumnList, tableId);	
		} else if (type == 1) {		
			statu=zdxtTableColumnService.CreateColumnNew(columnList,tableId);			
		} else {
			statu=zdxtTableColumnService.updateColumnNew(columnList);
		}

		return statu;
	}
}
