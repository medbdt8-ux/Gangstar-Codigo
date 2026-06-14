package com.tiktok.util;

import j$.util.DesugarTimeZone;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes8.dex */
public class TimeUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static DateFormat f53847a = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.getDefault());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final SimpleDateFormat f53848b = new SimpleDateFormat("yyyy-MM-dd");

    public static String dateStr(int i10) {
        Calendar calendar = Calendar.getInstance();
        if (i10 != 0) {
            calendar.add(5, i10);
        }
        return f53848b.format(calendar.getTime());
    }

    public static String getISO8601Timestamp(Date date) {
        f53847a.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        return f53847a.format(date);
    }

    public static boolean isNowAfter(String str, int i10) {
        return dateStr(-i10).equals(str);
    }
}
