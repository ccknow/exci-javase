package com.ztsinfo.common.utils;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;

/**
 * Date utility class
 * @date: 2017-02-22
 * @author: Lee
 */
public class DateUtil {
	
	/**
	 * 取得格式化效果的系统日期
	 * @param 日期格式标准如：YYYY-MM-DD hh:mm:ss
	 * @return
	 */
	public static String getFormateDate(String formate) {
		SimpleDateFormat f = new SimpleDateFormat(formate, Locale.US);
		return f.format(new Date());
	}
	
	public static Date getCurrentDate(){
		return new Date();
	}
	
	/**
	 * 取得格式化效果的系统日期
	 * @param 日期格式标准如：YYYY-MM-DD hh:mm:ss
	 * @return
	 */
	public static String getFormateDate(Date date, String formate) {
		SimpleDateFormat f = new SimpleDateFormat(formate, Locale.US);
		return f.format(date);
	}
	
	public static void main(String[] args) {
		System.out.println(getFormateDate("yyyy-MM-dd"));
	}

	/**
	 * 获取默认格式的日期和时间.形如：2017-02-22 14:22:22
	 * @return
	 */
	public final static String getDateTime() {
		return getFormateDate("yyyy-MM-dd HH:mm:ss");
	}

	/**
	 * 获取默认格式的日期.形如：2017-02-22
	 * @return
	 */
	public final static String getDate() {
		return getFormateDate("yyyy-MM-dd");
	}

	/**
	 * 获取当前的年份
	 * @return
	 */
	public final static String getYear() {
		return getFormateDate("yyyy");
	}
	
	/**
	 * 获取当前的月份
	 * @return
	 */
	public final static String getMonth() {
		return getFormateDate("MM");
	}
	
	/**
	 * 获取当前的日期
	 * @return
	 */
	public final static String getDay() {
		return getFormateDate("dd");
	}

	/**
	 * 判断指定的字符串是否是正确的日期时间字符串.
	 * 该方法支持日期或日期时间的判断.
	 * @param dateStr
	 */
	public final static boolean isDate(String dateStr) {
		Date dt = parseSimpleDate(dateStr);
		if (dt != null)
			return true;
		return parseSimpleDateTime(dateStr) != null;

	}
	
	/**
	 * 使用简单化的方式来解析日期时间格式.
	 * @param dateStr
	 * @return
	 */
	public final static Date parseSimpleDateTime(String dateStr) {
		return parseSimpleDT("yyyy-MM-dd HH:mm:ss", dateStr);
	}

	public final static Date parseSimpleDate(String dateStr) {
		return parseSimpleDT("yyyy-MM-dd", dateStr);
	}

	public final static Date parseSimpleTime(String timeStr) {
		return parseSimpleDT("HH:mm:ss", timeStr);
	}
	
	/**
	 * 使用指定的模式来解析字符串日期时间.
	 * @param formate
	 * @param dateStr
	 * @return
	 */
	public final static Date parseSimpleDT(String formate, String dateStr) {
		try {
			return new SimpleDateFormat(formate, Locale.US).parse(dateStr);
		} catch (ParseException ex) {
			ex.printStackTrace();
			return null;
		}
	}

	/**
	 * 使用指定的模式来判断字符串是否是日期时间字符串.
	 * @param formate
	 * @param dateStr
	 * @return
	 */
	public final static boolean isDate(String formate, String dateStr) {
		return parseSimpleDT(formate, dateStr) != null;
	}

	/**
	 * 将指定的日期时间格式的字符串转换成日期对象.
	 * @param dateStr
	 * @return
	 */
	public final static Date parseDateTime(String dateStr) {
		try {
			return DateFormat.getDateTimeInstance().parse(dateStr);
		} catch (ParseException ex) {
			return null;
		}
	}
	
	/**
	 * 将日期格式转换成Long
	 * @param Date
	 * @return
	 */
	public final static Long parseDateLong(String dateStr) {
		try {
			Date dates = DateFormat.getDateTimeInstance().parse(dateStr);
			return dates.getTime();
		} catch (ParseException ex) {
			return 0l;
		}
	}

	/**
	 * 将指定日期格式的字符串转换成日期对象.
	 * @param dateStr
	 * @return
	 */
	public final static Date parseDate(String dateStr) {
		try {
			return DateFormat.getDateInstance().parse(dateStr);
		} catch (ParseException ex) {
			return null;
		}
	}

	/**
	 * 计算一个日期的距离今天的天数
	 */
	public final static int defferDate(Date date1) {
		Date date2 = new Date();
		Calendar d1 = new GregorianCalendar();
		d1.setTime(date1);
		Calendar d2 = new GregorianCalendar();
		d2.setTime(date2);
		int days = d2.get(Calendar.DAY_OF_YEAR) - d1.get(Calendar.DAY_OF_YEAR);
		int y2 = d2.get(Calendar.YEAR);
		if (d1.get(Calendar.YEAR) != y2) {
			do {
				days += d1.getActualMaximum(Calendar.DAY_OF_YEAR);
				d1.add(Calendar.YEAR, 1);
			} while (d1.get(Calendar.YEAR) != y2);
		}
		return Math.abs(days);
	}

	/**
	 * 比较两个日期的大小.返回-1表示date1在date2之前，返回0表示两者相等，返回1 则表示date1在date2之后.
	 * @param date1
	 * @param date2
	 * @return
	 */
	public final static int compareDate(Date date1, Date date2) {
		if (date1.before(date2))
			return -1;
		if (date1.after(date2))
			return 1;
		return 0;
	}

	/**
	 * 测试日期date1是否在date2之前.
	 * @param date1
	 * @param date2
	 * @return
	 */
	public final static boolean isBefore(Date date1, Date date2) {
		if (date1 == null || date2 == null)
			return false;
		return date1.before(date2);
	}

	public final static boolean isBeforeNow(Date date1) {
		return isBefore(date1, Calendar.getInstance().getTime());
	}

	/**
	 * 测试日期date1是否在date2之后.
	 * @param date1
	 * @param date2
	 * @return
	 */
	public final static boolean isAfter(Date date1, Date date2) {
		if (date1 == null || date2 == null)
			return false;
		return date1.after(date2);
	}

	public final static boolean isAfterNow(Date date1) {
		return isAfter(date1, Calendar.getInstance().getTime());
	}

	/**
	 * 测试日期date1和date2是否相等.
	 * @param date1
	 * @param date2
	 * @return
	 */
	public final static boolean isEquals(Date date1, Date date2) {
		if (date1 == null || date2 == null)
			return false;
		return date1.equals(date2);
	}

	public final static boolean isEqualsNow(Date date1) {
		return isEquals(date1, Calendar.getInstance().getTime());
	}

	/**
	 * 获取当前日期时间，参数表示在此基础上的偏差，参数依次表示年、月、日、时、分、秒。
	 * 为正则表示在此日期上加、为负则表示在此日期上减。
	 * @param deviation
	 * @return
	 */
	public final static Date getNowDate(int... deviation) {
		return setDate(new Date(), deviation);
	}

	/**
	 * 在某一指定的日期基础上进行日期的偏差设置，参数意义同getNowDate
	 * @param date
	 * @param deviation
	 * @return
	 */
	public final static Date setDate(Date date, int... deviation) {
		Calendar cal = Calendar.getInstance(Locale.US);
		cal.setTime(date);
		if (deviation.length < 1)
			return cal.getTime();
		final int[] filed = { Calendar.YEAR, Calendar.MONTH,
				Calendar.DAY_OF_MONTH, Calendar.HOUR_OF_DAY, Calendar.MINUTE,
				Calendar.SECOND };
		for (int i = 0; i < deviation.length; i++) {
			cal.add(filed[i], deviation[i]);
		}
		return cal.getTime();
	}

	/**
	 * 对日期时间字符串的提示字符串生成方法.
	 * <P>
	 * 
	 * 该方法主要是对日期时间字符串的提示,类似:1分钟前,1小时前等.对于大于1天的,则会提示 1天前,2天前等等这样的提示.
	 * 
	 * @param dateTime
	 *            日期时间字符串,必须包含时间
	 * @return
	 */
	public final static String dateTimeTips(Date dt) {
		Calendar cal = Calendar.getInstance(); // 获取当前日期时间
		long times = cal.getTimeInMillis() - dt.getTime(); // 获取时间差
		if (times <= 60 * 1000L)
			return "1 分钟前";
		else if (times <= 60 * 60 * 1000L)
			return (times / (60 * 1000)) + " 分钟前";
		else if (times <= 24 * 60 * 60 * 1000L)
			return (times / (60 * 60 * 1000L)) + " 小时前";
		else if (times <= 7 * 24 * 60 * 60 * 1000L)
			return (times / (24 * 60 * 60 * 1000L)) + " 天前";
		else if (times <= 30 * 24 * 60 * 60 * 1000L)
			return (times / (7 * 24 * 60 * 60 * 1000L)) + " 星期前";
		else if (times <= 12 * 30 * 24 * 60 * 60 * 1000L)
			return (times / (30 * 24 * 60 * 60 * 1000L)) + " 个月前";
		return (times / (12 * 30 * 24 * 60 * 60 * 1000L)) + " 年前";
	}

	public final static String dateTips(String dateStr) {
		Date dt = parseSimpleDate(dateStr);
		if (dt == null)
			return dateStr;
		return dateTimeTips(dt);
	}

	public final static String dateTimeTips(String dateTime) {
		Date dt = parseSimpleDateTime(dateTime); // 转换成日期时间类型
		if (dt == null)
			return dateTime;
		return dateTimeTips(dt);
	}

	public static Date addMinutes(Date date, int minutes) {
		Calendar c = Calendar.getInstance();
		c.setTime(date);
		c.add(Calendar.MINUTE, minutes);
		return c.getTime();
	}

	/**
	 * 得到当前时间，指定时分秒
	 * 
	 * @param hour
	 *            时
	 * @param minute
	 *            分
	 * @param second
	 *            秒
	 * @return
	 */
	public static Date getDate(int hour, int minute, int second) {
		Calendar c = Calendar.getInstance();
		c.set(Calendar.HOUR_OF_DAY, hour);
		c.set(Calendar.MINUTE, minute);
		c.set(Calendar.SECOND, second);
		return c.getTime();
	}

	/**
	 * @Title: getWeekBefore
	 * 时间: 2015-08-13 上午10:36:04 〈获得当前过去一周的时间 精确到时分秒〉
	 */
	public static String getWeekBefore() {
		Calendar cal = Calendar.getInstance();
		SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		cal.add(Calendar.WEEK_OF_YEAR, -1);
		return df.format(cal.getTime());
	}

	/**
	 * @Title: getWeekAfter
	 * 时间: 2015-08-13上午10:36:04 〈获得当前之后一周的时间 精确到时分秒〉
	 */
	public static String getWeekAfter() {
		Calendar cal = Calendar.getInstance();
		SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		cal.add(Calendar.WEEK_OF_YEAR, 1);
		return df.format(cal.getTime());
	}

	/**
	 * @Title: getMonthBefore
	 * 时间: 2015-08-13上午10:36:01 〈获得当前过去一个月的时间 精确到时分秒〉
	 */
	public static String getMonthBefore() {
		Calendar cal = Calendar.getInstance();
		SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		cal.add(Calendar.MONTH, -1);
		return df.format(cal.getTime());
	}

	/**
	 * @Title: getMonthAfter
	 * 时间: 2015-08-13 上午10:36:01 〈获得当前之后一个月的时间 精确到时分秒〉
	 */
	public static String getMonthAfter() {
		Calendar cal = Calendar.getInstance();
		SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		cal.add(Calendar.MONTH, 1);
		return df.format(cal.getTime());
	}

	/**
	 * @Title: getYearBefore
	 * 时间: 2015年7月3日 下午4:31:45 〈获得当前过去一年的时间 精确到时分秒〉
	 */
	public static String getYearBefore() {
		Calendar cal = Calendar.getInstance();
		SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		cal.add(Calendar.YEAR, -1);
		return df.format(cal.getTime());
	}

}
