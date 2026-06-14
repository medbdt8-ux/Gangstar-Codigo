package com.explorestack.protobuf.ext;

import com.explorestack.protobuf.Duration;
import com.explorestack.protobuf.Timestamp;
import j$.util.DesugarTimeZone;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class Timestamps {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadLocal f14694a = new a();

    class a extends ThreadLocal {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SimpleDateFormat initialValue() {
            return Timestamps.f();
        }
    }

    public static Timestamp add(Timestamp timestamp, Duration duration) {
        checkValid(timestamp);
        return h(c(timestamp.getSeconds(), duration.getSeconds()), c(timestamp.getNanos(), duration.getNanos()));
    }

    private static void b(boolean z10, String str, long j10, long j11) {
        if (z10) {
            return;
        }
        throw new ArithmeticException("overflow: " + str + "(" + j10 + ", " + j11 + ")");
    }

    private static int c(long j10, long j11) {
        long j12 = j10 + j11;
        int i10 = (int) j12;
        b(j12 == ((long) i10), "checkedAdd", j10, j11);
        return i10;
    }

    public static Timestamp checkValid(Timestamp timestamp) {
        long seconds = timestamp.getSeconds();
        int nanos = timestamp.getNanos();
        if (isValid(seconds, nanos)) {
            return timestamp;
        }
        throw new IllegalArgumentException(String.format("Timestamp is not valid. See proto definition for valid values. Seconds (%s) must be in range [-62,135,596,800, +253,402,300,799]. Nanos (%s) must be in range [0, +999,999,999].", Long.valueOf(seconds), Integer.valueOf(nanos)));
    }

    private static int d(long j10, long j11) {
        long j12 = j10 * j11;
        int i10 = (int) j12;
        b(j12 == ((long) i10), "checkedMultiply", j10, j11);
        return i10;
    }

    private static int e(long j10, long j11) {
        long j12 = j10 - j11;
        int i10 = (int) j12;
        b(j12 == ((long) i10), "checkedSubtract", j10, j11);
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static SimpleDateFormat f() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.ENGLISH);
        GregorianCalendar gregorianCalendar = new GregorianCalendar(DesugarTimeZone.getTimeZone("UTC"));
        gregorianCalendar.setGregorianChange(new Date(Long.MIN_VALUE));
        simpleDateFormat.setCalendar(gregorianCalendar);
        return simpleDateFormat;
    }

    public static Timestamp fromMillis(long j10) {
        return h(j10 / 1000, (int) ((j10 % 1000) * 1000000));
    }

    private static String g(int i10) {
        long j10 = i10;
        return j10 % 1000000 == 0 ? String.format(Locale.ENGLISH, "%1$03d", Long.valueOf(j10 / 1000000)) : j10 % 1000 == 0 ? String.format(Locale.ENGLISH, "%1$06d", Long.valueOf(j10 / 1000)) : String.format(Locale.ENGLISH, "%1$09d", Integer.valueOf(i10));
    }

    private static Timestamp h(long j10, int i10) {
        long j11 = i10;
        if (j11 <= -1000000000 || j11 >= 1000000000) {
            j10 = c(j10, j11 / 1000000000);
            i10 = (int) (j11 % 1000000000);
        }
        if (i10 < 0) {
            i10 = (int) (((long) i10) + 1000000000);
            j10 = e(j10, 1L);
        }
        return checkValid(Timestamp.newBuilder().setSeconds(j10).setNanos(i10).build());
    }

    public static boolean isValid(long j10, int i10) {
        return j10 >= -62135596800L && j10 <= 253402300799L && i10 >= 0 && ((long) i10) < 1000000000;
    }

    public static long toMillis(Timestamp timestamp) {
        checkValid(timestamp);
        return c(d(timestamp.getSeconds(), 1000L), ((long) timestamp.getNanos()) / 1000000);
    }

    public static String toString(Timestamp timestamp) {
        checkValid(timestamp);
        long seconds = timestamp.getSeconds();
        int nanos = timestamp.getNanos();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(((SimpleDateFormat) f14694a.get()).format(new Date(seconds * 1000)));
        if (nanos != 0) {
            sb2.append(".");
            sb2.append(g(nanos));
        }
        sb2.append("Z");
        return sb2.toString();
    }

    public static Timestamp checkValid(Timestamp.Builder builder) {
        return checkValid(builder.build());
    }
}
