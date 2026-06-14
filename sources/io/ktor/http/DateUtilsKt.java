package io.ktor.http;

import io.ktor.util.date.GMTDate;
import io.ktor.util.date.InvalidDateStringException;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.j;
import na.q;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class DateUtilsKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List f69357a = b0.listOf((Object[]) new String[]{"***, dd MMM YYYY hh:mm:ss zzz", "****, dd-MMM-YYYY hh:mm:ss zzz", "*** MMM d hh:mm:ss YYYY", "***, dd-MMM-YYYY hh:mm:ss zzz", "***, dd-MMM-YYYY hh-mm-ss zzz", "***, dd MMM YYYY hh:mm:ss zzz", "*** dd-MMM-YYYY hh:mm:ss zzz", "*** dd MMM YYYY hh:mm:ss zzz", "*** dd-MMM-YYYY hh-mm-ss zzz", "***,dd-MMM-YYYY hh:mm:ss zzz", "*** MMM d YYYY hh:mm:ss zzz"});

    private static final String a(int i10, int i11) {
        return j.padStart(String.valueOf(i10), i11, '0');
    }

    @NotNull
    public static final GMTDate fromCookieToGmtDate(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String string = j.trim(str).toString();
        try {
            return new q().parse(string);
        } catch (InvalidCookieDateException unused) {
            return fromHttpToGmtDate(string);
        }
    }

    @NotNull
    public static final GMTDate fromHttpToGmtDate(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String string = j.trim(str).toString();
        Iterator it = f69357a.iterator();
        while (it.hasNext()) {
            try {
                return new io.ktor.util.date.a((String) it.next()).parse(str);
            } catch (InvalidDateStringException unused) {
            }
        }
        throw new IllegalStateException(("Failed to parse date: " + string).toString());
    }

    @NotNull
    public static final String toHttpDate(@NotNull GMTDate gMTDate) {
        Intrinsics.checkNotNullParameter(gMTDate, "<this>");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(gMTDate.getDayOfWeek().getValue() + ", ");
        sb2.append(a(gMTDate.getDayOfMonth(), 2) + ' ');
        sb2.append(gMTDate.getMonth().getValue() + ' ');
        sb2.append(a(gMTDate.getYear(), 4));
        sb2.append(' ' + a(gMTDate.getHours(), 2) + ':' + a(gMTDate.getMinutes(), 2) + ':' + a(gMTDate.getSeconds(), 2) + ' ');
        sb2.append("GMT");
        return sb2.toString();
    }
}
