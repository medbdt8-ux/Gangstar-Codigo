package io.didomi.sdk;

import com.vungle.ads.internal.signals.SignalManager;
import io.didomi.sdk.config.app.SyncConfiguration;
import j$.util.DesugarTimeZone;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class d2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final d2 f65521a = new d2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private static Calendar f65522b;

    private d2() {
    }

    @NotNull
    public final Date a() {
        Calendar calendar = f65522b;
        if (calendar == null) {
            calendar = Calendar.getInstance();
        }
        Date time = calendar.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        return time;
    }

    public final long b() {
        Calendar calendar = f65522b;
        if (calendar == null) {
            calendar = Calendar.getInstance();
        }
        return calendar.getTimeInMillis();
    }

    @NotNull
    public final SimpleDateFormat c() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.ENGLISH);
        simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        return simpleDateFormat;
    }

    @Nullable
    public final String d(@Nullable Date date) {
        if (date == null) {
            return null;
        }
        return c().format(date);
    }

    @Nullable
    public final Date a(@Nullable String str) {
        if (str == null) {
            return null;
        }
        String[] strArr = {"yyyy-MM-dd'T'HH:mm:ss'Z'", "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'"};
        for (int i10 = 0; i10 < 2; i10++) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(strArr[i10], Locale.ENGLISH);
            simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
            try {
                return simpleDateFormat.parse(str);
            } catch (ParseException unused) {
            }
        }
        return null;
    }

    public final int b(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return (int) ((b() - date.getTime()) / ((long) 1000));
    }

    @NotNull
    public final String b(@NotNull h9 languagesHelper, long j10) {
        Intrinsics.checkNotNullParameter(languagesHelper, "languagesHelper");
        String strA = a(this, languagesHelper, j10, (String) null, false, 12, (Object) null);
        if (j10 < 60) {
            return strA;
        }
        return strA + " (" + a(languagesHelper, j10, "second", true) + ")";
    }

    public final boolean c(@Nullable Date date) {
        return date != null && date.getTime() < b();
    }

    @NotNull
    public final String a(long j10) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss", Locale.ENGLISH);
        simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("GMT"));
        return simpleDateFormat.format(Long.valueOf(j10)) + " GMT";
    }

    public final int a(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return (int) ((b() - date.getTime()) / SignalManager.TWENTY_FOUR_HOURS_MILLIS);
    }

    public static /* synthetic */ String a(d2 d2Var, h9 h9Var, long j10, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str = null;
        }
        String str2 = str;
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        return d2Var.a(h9Var, j10, str2, z10);
    }

    @NotNull
    public final String a(@NotNull h9 languagesHelper, long j10, @Nullable String str, boolean z10) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(languagesHelper, "languagesHelper");
        if (str == null) {
            return a(languagesHelper, j10);
        }
        if (j10 == 1) {
            r rVar = r.f77944a;
            String str2 = String.format("%s_singular", Arrays.copyOf(new Object[]{str}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return h9.a(languagesHelper, str2, null, null, null, 14, null);
        }
        if (z10) {
            strValueOf = NumberFormat.getNumberInstance(new Locale(languagesHelper.e())).format(j10);
        } else {
            strValueOf = String.valueOf(j10);
        }
        r rVar2 = r.f77944a;
        String str3 = String.format("%s_plural", Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        return h9.a(languagesHelper, str3, ie.f66101a, kotlin.collections.o0.mapOf(TuplesKt.to("{nb}", strValueOf)), null, 8, null);
    }

    private final String a(h9 h9Var, long j10) {
        long j11 = 31536000;
        int i10 = (int) (j10 / j11);
        int i11 = (int) (j10 % j11);
        if (i11 == 0 && i10 > 0) {
            return a(h9Var, i10, "year", 0L, (String) null, 0L, (String) null);
        }
        if (i11 > 31104000) {
            return a(h9Var, i10 + 1, "year", 0L, (String) null, 0L, (String) null);
        }
        long j12 = ((long) (i11 % 31536000)) / 2592000;
        if (j12 == 12) {
            i10++;
            j12 = 0;
        }
        long j13 = (((long) i11) % 2592000) / ((long) SyncConfiguration.DEFAULT_FREQUENCY);
        if (i10 > 0) {
            return a(h9Var, i10, "year", j12, "month", j13, "day");
        }
        long j14 = (i11 % SyncConfiguration.DEFAULT_FREQUENCY) / 3600;
        if (j12 > 0) {
            return a(h9Var, j12, "month", j13, "day", j14, "hour");
        }
        int i12 = (i11 % 3600) / 60;
        if (j13 > 0) {
            return a(h9Var, j13, "day", j14, "hour", i12, "minute");
        }
        int i13 = i11 % 60;
        if (j14 > 0) {
            return a(h9Var, j14, "hour", i12, "minute", i13, "second");
        }
        if (i12 > 0) {
            return a(h9Var, i12, "minute", i13, "second", 0L, (String) null);
        }
        return a(this, h9Var, i13, "second", false, 8, (Object) null);
    }

    private final String a(h9 h9Var, String str, String str2) {
        return h9.a(h9Var, "composed_duration", ie.f66101a, kotlin.collections.o0.mapOf(TuplesKt.to("{unit1}", str), TuplesKt.to("{unit2}", str2)), null, 8, null);
    }

    private final String a(h9 h9Var, long j10, String str, long j11, String str2, long j12, String str3) {
        String strA = a(this, h9Var, j10, str, false, 8, (Object) null);
        if (j11 > 0) {
            return a(h9Var, strA, a(this, h9Var, j11, str2, false, 8, (Object) null));
        }
        return j12 > 0 ? a(h9Var, strA, a(this, h9Var, j12, str3, false, 8, (Object) null)) : strA;
    }
}
