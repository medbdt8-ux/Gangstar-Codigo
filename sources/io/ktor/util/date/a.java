package io.ktor.util.date;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import ta.c;

/* JADX INFO: loaded from: classes10.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0936a f69894b = new C0936a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f69895a;

    /* JADX INFO: renamed from: io.ktor.util.date.a$a, reason: collision with other inner class name */
    public static final class C0936a {
        public /* synthetic */ C0936a(l lVar) {
            this();
        }

        private C0936a() {
        }
    }

    public a(@NotNull String pattern) {
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        this.f69895a = pattern;
        if (pattern.length() <= 0) {
            throw new IllegalStateException("Date parser pattern shouldn't be empty.");
        }
    }

    private final void a(c cVar, char c10, String str) {
        if (c10 != '*') {
            if (c10 == 'M') {
                cVar.setMonth(Month.f69869a.from(str));
                return;
            }
            if (c10 == 'Y') {
                cVar.setYear(Integer.valueOf(Integer.parseInt(str)));
                return;
            }
            if (c10 == 'd') {
                cVar.setDayOfMonth(Integer.valueOf(Integer.parseInt(str)));
                return;
            }
            if (c10 == 'h') {
                cVar.setHours(Integer.valueOf(Integer.parseInt(str)));
                return;
            }
            if (c10 == 'm') {
                cVar.setMinutes(Integer.valueOf(Integer.parseInt(str)));
                return;
            }
            if (c10 == 's') {
                cVar.setSeconds(Integer.valueOf(Integer.parseInt(str)));
                return;
            }
            if (c10 == 'z') {
                if (!Intrinsics.areEqual(str, "GMT")) {
                    throw new IllegalStateException("Check failed.");
                }
                return;
            }
            for (int i10 = 0; i10 < str.length(); i10++) {
                if (str.charAt(i10) != c10) {
                    throw new IllegalStateException("Check failed.");
                }
            }
        }
    }

    @NotNull
    public final GMTDate parse(@NotNull String dateString) {
        Intrinsics.checkNotNullParameter(dateString, "dateString");
        c cVar = new c();
        char cCharAt = this.f69895a.charAt(0);
        int i10 = 0;
        int i11 = 1;
        int i12 = 0;
        while (i11 < this.f69895a.length()) {
            try {
                if (this.f69895a.charAt(i11) == cCharAt) {
                    i11++;
                } else {
                    int i13 = (i12 + i11) - i10;
                    String strSubstring = dateString.substring(i12, i13);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    a(cVar, cCharAt, strSubstring);
                    try {
                        cCharAt = this.f69895a.charAt(i11);
                        i10 = i11;
                        i11++;
                        i12 = i13;
                    } catch (Throwable unused) {
                        i12 = i13;
                        throw new InvalidDateStringException(dateString, i12, this.f69895a);
                    }
                }
            } catch (Throwable unused2) {
            }
        }
        if (i12 < dateString.length()) {
            String strSubstring2 = dateString.substring(i12);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            a(cVar, cCharAt, strSubstring2);
        }
        return cVar.build();
    }
}
