package com.ztsinfo.common.utils;

/**
 * @ClassName: PageResult
 * @date: 2017-02-23
 * @author: Lee
 */
public class PageResult{
	
	//每页数量
	private Integer pageSize = 30;
	private Integer countSize;
	private Integer pageNum;
	
	public Integer getCountSize() {
		return countSize;
	}

	public void setCountSize(Integer countSize) {
		this.countSize = countSize;
	}

	public Integer getPageNum() {
		return pageNum;
	}

	public void setPageNum(Integer pageNum) {
		this.pageNum = pageNum;
	}
	
	public PageResult(Integer countSize, Integer pageNum){
		this.countSize = countSize;
		this.pageNum = pageNum;
	}
	
	//总页数
	public Integer countPageNum(){
		if(countSize==null || countSize==0){
			return 1;
		}
		Integer c = countSize / pageSize;
		Integer d = countSize % pageSize;
		return d>0 ? c+1 : c;
	}
	
	
	public Integer getPageSize(){
		return pageSize;
	}
	
	//当前页数
	public Integer currentPageNum(){
		return pageNum < 1 ? 1 : pageNum;
	}
	
	//超始数
	public Integer beginPageSize(){
		return (currentPageNum()-1) * pageSize;
	}
	
	//结束数
	public Integer endPageSize(){
		return (currentPageNum() * pageSize) -1;
	}
	
	//下一页
	public Integer nextPage(){
		return pageNum +1;
	}
	
	//上一页
	public Integer upPage(){
		return pageNum ==1 ? 1 : pageNum-1;
	}
	
	//是否有下一页
	public boolean isNextPage(){
		if(currentPageNum() * pageSize >= countSize){
			return false;
		}
		return true;
	}
	
	//是有否上一页
	public boolean isUpPage(){
		return currentPageNum() == 1 ? false : true;
	}
	
	//尾页
	public Integer isLastPageNum(){
		return countPageNum();
	}
	
	//首页
	public Integer isFirstPageNum(){
		return 1;
	}
}
