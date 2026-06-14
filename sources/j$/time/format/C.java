package j$.time.format;

import java.text.DateFormatSymbols;
import java.util.AbstractMap;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ConcurrentHashMap f77050a = new ConcurrentHashMap(16, 0.75f, 2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Comparator f77051b = new A();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final C f77052c = new C();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f77053d = 0;

    static C c() {
        return f77052c;
    }

    public String e(j$.time.temporal.q qVar, long j10, H h10, Locale locale) {
        Object objB = b(qVar, locale);
        if (objB instanceof B) {
            return ((B) objB).a(j10, h10);
        }
        return null;
    }

    public String d(j$.time.chrono.m mVar, j$.time.temporal.q qVar, long j10, H h10, Locale locale) {
        if (mVar == j$.time.chrono.t.f77032d || !(qVar instanceof j$.time.temporal.a)) {
            return e(qVar, j10, h10, locale);
        }
        return null;
    }

    public Iterator g(j$.time.temporal.q qVar, H h10, Locale locale) {
        Object objB = b(qVar, locale);
        if (objB instanceof B) {
            return ((B) objB).b(h10);
        }
        return null;
    }

    public Iterator f(j$.time.chrono.m mVar, j$.time.temporal.q qVar, H h10, Locale locale) {
        if (mVar == j$.time.chrono.t.f77032d || !(qVar instanceof j$.time.temporal.a)) {
            return g(qVar, h10, locale);
        }
        return null;
    }

    private static Object b(j$.time.temporal.q qVar, Locale locale) {
        Object b10;
        AbstractMap.SimpleImmutableEntry simpleImmutableEntry = new AbstractMap.SimpleImmutableEntry(qVar, locale);
        ConcurrentHashMap concurrentHashMap = f77050a;
        Object obj = concurrentHashMap.get(simpleImmutableEntry);
        if (obj != null) {
            return obj;
        }
        HashMap map = new HashMap();
        if (qVar == j$.time.temporal.a.ERA) {
            DateFormatSymbols dateFormatSymbols = DateFormatSymbols.getInstance(locale);
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            String[] eras = dateFormatSymbols.getEras();
            for (int i10 = 0; i10 < eras.length; i10++) {
                if (!eras[i10].isEmpty()) {
                    long j10 = i10;
                    map2.put(Long.valueOf(j10), eras[i10]);
                    Long lValueOf = Long.valueOf(j10);
                    String str = eras[i10];
                    map3.put(lValueOf, str.substring(0, Character.charCount(str.codePointAt(0))));
                }
            }
            if (!map2.isEmpty()) {
                map.put(H.FULL, map2);
                map.put(H.SHORT, map2);
                map.put(H.NARROW, map3);
            }
            b10 = new B(map);
        } else if (qVar == j$.time.temporal.a.MONTH_OF_YEAR) {
            j$.time.f.e(map, DateFormatSymbols.getInstance(locale), locale);
            b10 = new B(map);
        } else if (qVar == j$.time.temporal.a.DAY_OF_WEEK) {
            j$.time.f.d(map, DateFormatSymbols.getInstance(locale), locale);
            b10 = new B(map);
        } else if (qVar == j$.time.temporal.a.AMPM_OF_DAY) {
            DateFormatSymbols dateFormatSymbols2 = DateFormatSymbols.getInstance(locale);
            HashMap map4 = new HashMap();
            HashMap map5 = new HashMap();
            String[] amPmStrings = dateFormatSymbols2.getAmPmStrings();
            for (int i11 = 0; i11 < amPmStrings.length; i11++) {
                if (!amPmStrings[i11].isEmpty()) {
                    long j11 = i11;
                    map4.put(Long.valueOf(j11), amPmStrings[i11]);
                    Long lValueOf2 = Long.valueOf(j11);
                    String str2 = amPmStrings[i11];
                    map5.put(lValueOf2, str2.substring(0, Character.charCount(str2.codePointAt(0))));
                }
            }
            if (!map4.isEmpty()) {
                map.put(H.FULL, map4);
                map.put(H.SHORT, map4);
                map.put(H.NARROW, map5);
            }
            b10 = new B(map);
        } else {
            b10 = "";
        }
        concurrentHashMap.putIfAbsent(simpleImmutableEntry, b10);
        return concurrentHashMap.get(simpleImmutableEntry);
    }
}
