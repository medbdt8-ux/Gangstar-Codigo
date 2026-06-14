package na;

import io.ktor.http.CookieUtilsKt;
import io.ktor.http.InvalidCookieDateException;
import io.ktor.util.date.GMTDate;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class q {
    private final void j(String str, String str2, Object obj) {
        if (obj != null) {
            return;
        }
        throw new InvalidCookieDateException(str, "Could not find " + str2);
    }

    private final void k(String str, boolean z10, oc.a aVar) {
        if (!z10) {
            throw new InvalidCookieDateException(str, (String) aVar.invoke());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(char c10) {
        return CookieUtilsKt.isDelimiter(c10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m(char c10) {
        return CookieUtilsKt.isNonDelimiter(c10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n(char c10) {
        return CookieUtilsKt.isNonDelimiter(c10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean o(char c10) {
        return CookieUtilsKt.isDelimiter(c10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String p() {
        return "day-of-month not in [1,31]";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String q() {
        return "year >= 1601";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String r() {
        return "hours > 23";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String s() {
        return "minutes > 59";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String t() {
        return "seconds > 59";
    }

    @NotNull
    public final GMTDate parse(@NotNull String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        m0 m0Var = new m0(source);
        g gVar = new g();
        m0Var.acceptWhile(new oc.l() { // from class: na.h
            @Override // oc.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(q.l(((Character) obj).charValue()));
            }
        });
        while (m0Var.getHasRemaining()) {
            if (m0Var.test(new oc.l() { // from class: na.i
                @Override // oc.l
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(q.m(((Character) obj).charValue()));
                }
            })) {
                int index = m0Var.getIndex();
                m0Var.acceptWhile(new oc.l() { // from class: na.j
                    @Override // oc.l
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(q.n(((Character) obj).charValue()));
                    }
                });
                String strSubstring = m0Var.getSource().substring(index, m0Var.getIndex());
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                CookieUtilsKt.handleToken(gVar, strSubstring);
                m0Var.acceptWhile(new oc.l() { // from class: na.k
                    @Override // oc.l
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(q.o(((Character) obj).charValue()));
                    }
                });
            }
        }
        Integer year = gVar.getYear();
        IntRange intRange = new IntRange(70, 99);
        if (year == null || !intRange.contains(year.intValue())) {
            IntRange intRange2 = new IntRange(0, 69);
            if (year != null && intRange2.contains(year.intValue())) {
                Integer year2 = gVar.getYear();
                Intrinsics.checkNotNull(year2);
                gVar.setYear(Integer.valueOf(year2.intValue() + 2000));
            }
        } else {
            Integer year3 = gVar.getYear();
            Intrinsics.checkNotNull(year3);
            gVar.setYear(Integer.valueOf(year3.intValue() + 1900));
        }
        j(source, "day-of-month", gVar.getDayOfMonth());
        j(source, "month", gVar.getMonth());
        j(source, "year", gVar.getYear());
        j(source, "time", gVar.getHours());
        j(source, "time", gVar.getMinutes());
        j(source, "time", gVar.getSeconds());
        IntRange intRange3 = new IntRange(1, 31);
        Integer dayOfMonth = gVar.getDayOfMonth();
        k(source, dayOfMonth != null && intRange3.contains(dayOfMonth.intValue()), new oc.a() { // from class: na.l
            @Override // oc.a
            public final Object invoke() {
                return q.p();
            }
        });
        Integer year4 = gVar.getYear();
        Intrinsics.checkNotNull(year4);
        k(source, year4.intValue() >= 1601, new oc.a() { // from class: na.m
            @Override // oc.a
            public final Object invoke() {
                return q.q();
            }
        });
        Integer hours = gVar.getHours();
        Intrinsics.checkNotNull(hours);
        k(source, hours.intValue() <= 23, new oc.a() { // from class: na.n
            @Override // oc.a
            public final Object invoke() {
                return q.r();
            }
        });
        Integer minutes = gVar.getMinutes();
        Intrinsics.checkNotNull(minutes);
        k(source, minutes.intValue() <= 59, new oc.a() { // from class: na.o
            @Override // oc.a
            public final Object invoke() {
                return q.s();
            }
        });
        Integer seconds = gVar.getSeconds();
        Intrinsics.checkNotNull(seconds);
        k(source, seconds.intValue() <= 59, new oc.a() { // from class: na.p
            @Override // oc.a
            public final Object invoke() {
                return q.t();
            }
        });
        return gVar.build();
    }
}
