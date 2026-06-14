package com.hyprmx.android.sdk.calendar;

import com.hyprmx.android.sdk.utility.HyprMXLog;
import j$.util.DesugarTimeZone;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    public static final Date a(String str) {
        StringBuilder sb2;
        Iterator it = f.f31637a.iterator();
        String str2 = null;
        Date date = null;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str3 = (String) it.next();
            try {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str3, Locale.US);
                simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
                date = simpleDateFormat.parse(str);
            } catch (IllegalArgumentException unused) {
            } catch (ParseException unused2) {
                HyprMXLog.e("Error parsing date " + str);
            }
            if (date != null) {
                str2 = str3;
                break;
            }
        }
        if (date == null) {
            sb2 = new StringBuilder("No parser for ");
            sb2.append(str);
        } else {
            sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(" parsed with ");
            sb2.append(str2);
        }
        HyprMXLog.d(sb2.toString());
        return date;
    }
}
