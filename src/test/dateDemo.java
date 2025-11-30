package test;

import java.util.Calendar;

public class dateDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Create a date object
		java.util.Date date = new java.util.Date();
		// Print the current date and time
		System.out.println("Current date and time: " + date);
		// Create a calendar object
		java.util.Calendar calendar = java.util.Calendar.getInstance();
		// Print the current date and time using calendar
		System.out.println("Current date and time using calendar: " + calendar.getTime());
		// Set a specific date
		calendar.set(2023, java.util.Calendar.OCTOBER, 1);
		// Print the specific date
		System.out.println("Specific date: " + calendar.getTime());
		// Format the date using SimpleDateFormat
		java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd/MM/yyyy");
		String formattedDate = sdf.format(calendar.getTime());
		// Print the formatted date
		System.out.println("Formatted date: " + formattedDate);
		// Parse a date string
		try {
			String dateString = "15/10/2023";
			java.util.Date parsedDate = sdf.parse(dateString);
			// Print the parsed date
			System.out.println("Parsed date: " + parsedDate);
		} catch (java.text.ParseException e) {
			System.out.println("Error parsing date: " + e.getMessage());
		}

		// Get the current time in milliseconds
		long currentTimeMillis = System.currentTimeMillis();
		// Print the current time in milliseconds
		System.out.println("Current time in milliseconds: " + currentTimeMillis);
		// Create a date object from milliseconds
		java.util.Date dateFromMillis = new java.util.Date(currentTimeMillis);
		// Print the date from milliseconds
		System.out.println("Date from milliseconds: " + dateFromMillis);
		// Get the current time in seconds
		long currentTimeSeconds = currentTimeMillis / 1000;
		// Print the current time in seconds
		System.out.println("Current time in seconds: " + currentTimeSeconds);
		// Create a date object from seconds
		java.util.Date dateFromSeconds = new java.util.Date(currentTimeSeconds * 1000);
		// Print the date from seconds
		System.out.println("Date from seconds: " + dateFromSeconds);
		// Get the current time in nanoseconds
		long currentTimeNanos = System.nanoTime();
		// Print the current time in nanoseconds
		System.out.println("Current time in nanoseconds: " + currentTimeNanos);
		// Create a date object from nanoseconds
		java.util.Date dateFromNanos = new java.util.Date(currentTimeNanos / 1000000);
		// Print the date from nanoseconds
		System.out.println("Date from nanoseconds: " + dateFromNanos);
		// Get the current time in ISO 8601 format
		java.text.SimpleDateFormat isoFormat = new java.text.SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ");
		String isoDate = isoFormat.format(date);
		// Print the current time in ISO 8601 format
		System.out.println("Current time in ISO 8601 format: " + isoDate);
		// Get the current time in UTC
		java.text.SimpleDateFormat utcFormat = new java.text.SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
		utcFormat.setTimeZone(java.util.TimeZone.getTimeZone("UTC"));
		String utcDate = utcFormat.format(date);
		// Print the current time in UTC
		System.out.println("Current time in UTC: " + utcDate);
		// Get the current time in a specific time zone
		java.text.SimpleDateFormat timeZoneFormat = new java.text.SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ");
		timeZoneFormat.setTimeZone(java.util.TimeZone.getTimeZone("America/New_York"));
		String timeZoneDate = timeZoneFormat.format(date);
		// Print the current time in a specific time zone
		System.out.println("Current time in America/New_York time zone: " + timeZoneDate);
		// Get the current time in a specific format
		java.text.SimpleDateFormat customFormat = new java.text.SimpleDateFormat("EEEE, MMMM d, yyyy 'at' h:mm a");
		String customDate = customFormat.format(date);
		// Print the current time in a specific format
		System.out.println("Current time in custom format: " + customDate);
		// Get the current time in milliseconds since epoch
		long epochMillis = date.getTime();
		// Print the current time in milliseconds since epoch
		System.out.println("Current time in milliseconds since epoch: " + epochMillis);
		// Get the current time in seconds since epoch
		long epochSeconds = epochMillis / 1000;
		// Print the current time in seconds since epoch
		System.out.println("Current time in seconds since epoch: " + epochSeconds);
		// Get the current time in nanoseconds since epoch
		long epochNanos = System.nanoTime();
		// Print the current time in nanoseconds since epoch
		System.out.println("Current time in nanoseconds since epoch: " + epochNanos);
		// Get the current time in a specific locale
		java.text.SimpleDateFormat localeFormat = new java.text.SimpleDateFormat("dd MMMM yyyy",
				java.util.Locale.FRANCE);
		String localeDate = localeFormat.format(date);
		// Print the current time in a specific locale
		System.out.println("Current time in French locale: " + localeDate);
		// Get the current time in a specific locale and time zone
		java.text.SimpleDateFormat localeTimeZoneFormat = new java.text.SimpleDateFormat("dd MMMM yyyy 'at' h:mm a",
				java.util.Locale.FRANCE);
		localeTimeZoneFormat.setTimeZone(java.util.TimeZone.getTimeZone("Europe/Paris"));
		String localeTimeZoneDate = localeTimeZoneFormat.format(date);
		// Print the current time in a specific locale and time zone
		System.out.println("Current time in French locale and Europe/Paris time zone: " + localeTimeZoneDate);
		// Get the current time in a specific format with time zone
		java.text.SimpleDateFormat timeZoneCustomFormat = new java.text.SimpleDateFormat("dd MMMM yyyy 'at' h:mm a z");
		timeZoneCustomFormat.setTimeZone(java.util.TimeZone.getTimeZone("Asia/Tokyo"));
		String timeZoneCustomDate = timeZoneCustomFormat.format(date);
		// Print the current time in a specific format with time zone
		System.out.println("Current time in Tokyo time zone with custom format: " + timeZoneCustomDate);
		// Get the current time in a specific format with time zone and locale
		java.text.SimpleDateFormat timeZoneLocaleFormat = new java.text.SimpleDateFormat("dd MMMM yyyy 'at' h:mm a z",
				java.util.Locale.GERMANY);
		timeZoneLocaleFormat.setTimeZone(java.util.TimeZone.getTimeZone("Europe/Berlin"));
		String timeZoneLocaleDate = timeZoneLocaleFormat.format(date);
		// Print the current time in a specific format with time zone and locale
		System.out.println(
				"Current time in German locale and Europe/Berlin time zone with custom format: " + timeZoneLocaleDate);
		// Get the current time in a specific format with time zone, locale, and custom
		// pattern
		java.text.SimpleDateFormat customTimeZoneLocaleFormat = new java.text.SimpleDateFormat(
				"dd MMMM yyyy 'at' h:mm a z", java.util.Locale.ITALY);
		customTimeZoneLocaleFormat.setTimeZone(java.util.TimeZone.getTimeZone("Europe/Rome"));
		String customTimeZoneLocaleDate = customTimeZoneLocaleFormat.format(date);
		// Print the current time in a specific format with time zone, locale, and
		// custom pattern
		System.out.println("Current time in Italian locale and Europe/Rome time zone with custom format: "
				+ customTimeZoneLocaleDate);
		// Get the current time in a specific format with time zone, locale, and custom
		// pattern
		java.text.SimpleDateFormat customTimeZoneLocalePatternFormat = new java.text.SimpleDateFormat(
				"dd MMMM yyyy 'at' h:mm a z", java.util.Locale.JAPAN);
		customTimeZoneLocalePatternFormat.setTimeZone(java.util.TimeZone.getTimeZone("Asia/Tokyo"));
		String customTimeZoneLocalePatternDate = customTimeZoneLocalePatternFormat.format(date);
		// Print the current time in a specific format with time zone, locale, and
		// custom pattern
		System.out.println("Current time in Japanese locale and Asia/Tokyo time zone with custom format: "
				+ customTimeZoneLocalePatternDate);
		// Get the current time in a specific format with time zone, locale, and custom
		// pattern
		java.text.SimpleDateFormat customTimeZoneLocalePatternFormat2 = new java.text.SimpleDateFormat(
				"dd MMMM yyyy 'at' h:mm a z", java.util.Locale.US);
		customTimeZoneLocalePatternFormat2.setTimeZone(java.util.TimeZone.getTimeZone("America/New_York"));
		String customTimeZoneLocalePatternDate2 = customTimeZoneLocalePatternFormat2.format(date);
		// Print the current time in a specific format with time zone, locale, and
		// custom pattern
		System.out.println("Current time in US locale and America/New_York time zone with custom format: "
				+ customTimeZoneLocalePatternDate2);
		// Get the current time in a specific format with time zone, locale, and custom
		// pattern
		java.text.SimpleDateFormat customTimeZoneLocalePatternFormat3 = new java.text.SimpleDateFormat(
				"dd MMMM yyyy 'at' h:mm a z", java.util.Locale.CHINA);
		customTimeZoneLocalePatternFormat3.setTimeZone(java.util.TimeZone.getTimeZone("Asia/Shanghai"));
		String customTimeZoneLocalePatternDate3 = customTimeZoneLocalePatternFormat3.format(date);
		// Print the current time in a specific format with time zone, locale, and
		// custom pattern
		System.out.println("Current time in Chinese locale and Asia/Shanghai time zone with custom format: "
				+ customTimeZoneLocalePatternDate3);
		// Get the current time in a specific format with time zone, locale, and custom
		// pattern
		java.text.SimpleDateFormat customTimeZoneLocalePatternFormat4 = new java.text.SimpleDateFormat(
				"dd MMMM yyyy 'at' h:mm a z", java.util.Locale.KOREA);
		customTimeZoneLocalePatternFormat4.setTimeZone(java.util.TimeZone.getTimeZone("Asia/Seoul"));
		String customTimeZoneLocalePatternDate4 = customTimeZoneLocalePatternFormat4.format(date);
		// Print the current time in a specific format with time zone, locale, and
		// custom pattern
		System.out.println("Current time in Korean locale and Asia/Seoul time zone with custom format: "
				+ customTimeZoneLocalePatternDate4);
		// Get the current time in a specific format with time zone, locale, and custom
		// pattern	
		java.text.SimpleDateFormat customTimeZoneLocalePatternFormat5 = new java.text.SimpleDateFormat(
				"dd MMMM yyyy 'at' h:mm a z", java.util.Locale.CANADA);
		customTimeZoneLocalePatternFormat5.setTimeZone(java.util.TimeZone.getTimeZone("Europe/Moscow"));
		String customTimeZoneLocalePatternDate5 = customTimeZoneLocalePatternFormat5.format(date);
		// Print the current time in a specific format with time zone, locale, and
		// custom pattern
		System.out.println("Current time in Russian locale and Europe/Moscow time zone with custom format: "
				+ customTimeZoneLocalePatternDate5);
		// Get the current time in a specific format with time zone, locale, and custom
		// pattern
		java.text.SimpleDateFormat customTimeZoneLocalePatternFormat6 = new java.text.SimpleDateFormat(
				"dd MMMM yyyy 'at' h:mm a z", java.util.Locale.FRANCE);
		customTimeZoneLocalePatternFormat6.setTimeZone(java.util.TimeZone.getTimeZone("America/Sao_Paulo"));
		String customTimeZoneLocalePatternDate6 = customTimeZoneLocalePatternFormat6.format(date);
		// Print the current time in a specific format with time zone, locale, and
		// custom pattern
		
		
		
		
		

	}

}
