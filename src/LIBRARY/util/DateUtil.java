package LIBRARY.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/**
 * Utility xu ly ngay thang dung chung trong ung dung.
 */
public final class DateUtil {
	private static final String DATE_PATTERN = "yyyy-MM-dd";
	private static final long MILLIS_PER_DAY = 24L * 60L * 60L * 1000L;

	private DateUtil() {
	}

	public static Date today() {
		return clearTime(new Date());
	}

	public static Date addDays(Date date, int days) {
		if (date == null) {
			return null;
		}
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(clearTime(date));
		calendar.add(Calendar.DATE, days);
		return calendar.getTime();
	}

	public static String format(Date date) {
		if (date == null) {
			return "";
		}
		return createFormatter().format(date);
	}

	public static Date parse(String value) throws ParseException {
		if (value == null) {
			throw new ParseException("Date value is null", 0);
		}
		return clearTime(createFormatter().parse(value.trim()));
	}

	public static boolean isAfter(Date firstDate, Date secondDate) {
		if (firstDate == null || secondDate == null) {
			return false;
		}
		return clearTime(firstDate).after(clearTime(secondDate));
	}

	public static boolean isSameDay(Date firstDate, Date secondDate) {
		if (firstDate == null || secondDate == null) {
			return false;
		}
		return clearTime(firstDate).equals(clearTime(secondDate));
	}

	public static long daysBetween(Date startDate, Date endDate) {
		if (startDate == null || endDate == null) {
			return 0;
		}
		long start = clearTime(startDate).getTime();
		long end = clearTime(endDate).getTime();
		return (end - start) / MILLIS_PER_DAY;
	}

	private static Date clearTime(Date date) {
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(date);
		calendar.set(Calendar.HOUR_OF_DAY, 0);
		calendar.set(Calendar.MINUTE, 0);
		calendar.set(Calendar.SECOND, 0);
		calendar.set(Calendar.MILLISECOND, 0);
		return calendar.getTime();
	}

	private static SimpleDateFormat createFormatter() {
		SimpleDateFormat formatter = new SimpleDateFormat(DATE_PATTERN);
		formatter.setLenient(false);
		return formatter;
	}
}
