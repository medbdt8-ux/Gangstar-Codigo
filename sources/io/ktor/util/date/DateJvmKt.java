package io.ktor.util.date;

import j$.util.DesugarTimeZone;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class DateJvmKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final TimeZone f69856a = DesugarTimeZone.getTimeZone("GMT");

    @NotNull
    public static final GMTDate GMTDate(@Nullable Long l10) {
        Calendar calendar = Calendar.getInstance(f69856a, Locale.ROOT);
        Intrinsics.checkNotNull(calendar);
        return toDate(calendar, l10);
    }

    public static /* synthetic */ GMTDate GMTDate$default(Long l10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            l10 = null;
        }
        return GMTDate(l10);
    }

    public static final long getTimeMillis() {
        return System.currentTimeMillis();
    }

    @NotNull
    public static final GMTDate toDate(@NotNull Calendar calendar, @Nullable Long l10) {
        Intrinsics.checkNotNullParameter(calendar, "<this>");
        if (l10 != null) {
            calendar.setTimeInMillis(l10.longValue());
        }
        int i10 = calendar.get(15) + calendar.get(16);
        return new GMTDate(calendar.get(13), calendar.get(12), calendar.get(11), WeekDay.f69884a.from((calendar.get(7) + 5) % 7), calendar.get(5), calendar.get(6), Month.f69869a.from(calendar.get(2)), calendar.get(1), calendar.getTimeInMillis() + ((long) i10));
    }

    @NotNull
    public static final Date toJvmDate(@NotNull GMTDate gMTDate) {
        Intrinsics.checkNotNullParameter(gMTDate, "<this>");
        return new Date(gMTDate.getTimestamp());
    }

    @NotNull
    public static final GMTDate GMTDate(int i10, int i11, int i12, int i13, @NotNull Month month, int i14) {
        Intrinsics.checkNotNullParameter(month, "month");
        Calendar calendar = Calendar.getInstance(f69856a, Locale.ROOT);
        Intrinsics.checkNotNull(calendar);
        calendar.set(1, i14);
        calendar.set(2, month.ordinal());
        calendar.set(5, i13);
        calendar.set(11, i12);
        calendar.set(12, i11);
        calendar.set(13, i10);
        calendar.set(14, 0);
        return toDate(calendar, null);
    }
}
