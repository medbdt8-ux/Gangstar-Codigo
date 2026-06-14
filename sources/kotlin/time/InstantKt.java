package kotlin.time;

import androidx.media3.common.PlaybackException;
import com.applovin.sdk.AppLovinErrorCodes;
import com.applovin.shadow.okhttp3.internal.http2.Http2Connection;
import io.didomi.sdk.config.app.SyncConfiguration;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.k;

/* JADX INFO: loaded from: classes10.dex */
public final class InstantKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f78331a = {1, 10, 100, 1000, 10000, 100000, PlaybackException.CUSTOM_ERROR_CODE_BASE, 10000000, 100000000, Http2Connection.DEGRADED_PONG_TIMEOUT_NS};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f78332b = {1, 2, 4, 5, 7, 8, 10, 11, 13, 14};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f78333c = {3, 6};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f78334d = {1, 2, 4, 5, 7, 8};

    /* JADX INFO: Access modifiers changed from: private */
    public static final String g(Instant instant) throws IOException {
        int[] iArr;
        StringBuilder sb2 = new StringBuilder();
        m mVarFromInstant = m.f78349h.fromInstant(instant);
        int year = mVarFromInstant.getYear();
        int i10 = 0;
        if (Math.abs(year) < 1000) {
            StringBuilder sb3 = new StringBuilder();
            if (year >= 0) {
                sb3.append(year + 10000);
                Intrinsics.checkNotNullExpressionValue(sb3.deleteCharAt(0), "deleteCharAt(...)");
            } else {
                sb3.append(year - 10000);
                Intrinsics.checkNotNullExpressionValue(sb3.deleteCharAt(1), "deleteCharAt(...)");
            }
            sb2.append((CharSequence) sb3);
        } else {
            if (year >= 10000) {
                sb2.append('+');
            }
            sb2.append(year);
        }
        sb2.append('-');
        h(sb2, sb2, mVarFromInstant.getMonth());
        sb2.append('-');
        h(sb2, sb2, mVarFromInstant.getDay());
        sb2.append('T');
        h(sb2, sb2, mVarFromInstant.getHour());
        sb2.append(':');
        h(sb2, sb2, mVarFromInstant.getMinute());
        sb2.append(':');
        h(sb2, sb2, mVarFromInstant.getSecond());
        if (mVarFromInstant.getNanosecond() != 0) {
            sb2.append('.');
            while (true) {
                int nanosecond = mVarFromInstant.getNanosecond();
                iArr = f78331a;
                int i11 = i10 + 1;
                if (nanosecond % iArr[i11] != 0) {
                    break;
                }
                i10 = i11;
            }
            int i12 = i10 - (i10 % 3);
            String strValueOf = String.valueOf((mVarFromInstant.getNanosecond() / iArr[i12]) + iArr[9 - i12]);
            Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
            String strSubstring = strValueOf.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb2.append(strSubstring);
        }
        sb2.append('Z');
        return sb2.toString();
    }

    private static final void h(Appendable appendable, StringBuilder sb2, int i10) throws IOException {
        if (i10 < 10) {
            appendable.append('0');
        }
        sb2.append(i10);
    }

    private static final int i(int i10, boolean z10) {
        return i10 != 2 ? (i10 == 4 || i10 == 6 || i10 == 9 || i10 == 11) ? 30 : 31 : z10 ? 29 : 28;
    }

    public static /* synthetic */ void isDistantFuture$annotations(Instant instant) {
    }

    public static /* synthetic */ void isDistantPast$annotations(Instant instant) {
    }

    public static final boolean isLeapYear(int i10) {
        return (i10 & 3) == 0 && (i10 % 100 != 0 || i10 % 400 == 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k j(CharSequence charSequence) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        char cCharAt;
        char cCharAt2;
        if (charSequence.length() == 0) {
            return new k.a("An empty string is not a valid Instant", charSequence);
        }
        char cCharAt3 = charSequence.charAt(0);
        if (cCharAt3 == '+' || cCharAt3 == '-') {
            i10 = 1;
        } else {
            i10 = 0;
            cCharAt3 = ' ';
        }
        int iCharAt = 0;
        int i15 = i10;
        while (i15 < charSequence.length() && '0' <= (cCharAt2 = charSequence.charAt(i15)) && cCharAt2 < ':') {
            iCharAt = (iCharAt * 10) + (charSequence.charAt(i15) - '0');
            i15++;
        }
        int i16 = i15 - i10;
        if (i16 > 10) {
            return r(charSequence, "Expected at most 10 digits for the year number, got " + i16 + " digits");
        }
        if (i16 == 10 && Intrinsics.compare((int) charSequence.charAt(i10), 50) >= 0) {
            return r(charSequence, "Expected at most 9 digits for the year number or year 1000000000, got " + i16 + " digits");
        }
        if (i16 < 4) {
            return r(charSequence, "The year number must be padded to 4 digits, got " + i16 + " digits");
        }
        if (cCharAt3 == '+' && i16 == 4) {
            return r(charSequence, "The '+' sign at the start is only valid for year numbers longer than 4 digits");
        }
        if (cCharAt3 == ' ' && i16 != 4) {
            return r(charSequence, "A '+' or '-' sign is required for year numbers longer than 4 digits");
        }
        if (cCharAt3 == '-') {
            iCharAt = -iCharAt;
        }
        int i17 = i15 + 16;
        if (charSequence.length() < i17) {
            return r(charSequence, "The input string is too short");
        }
        k.a aVarK = k(charSequence, "'-'", i15, new oc.l() { // from class: kotlin.time.e
            @Override // oc.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(InstantKt.l(((Character) obj).charValue()));
            }
        });
        if (aVarK != null) {
            return aVarK;
        }
        k.a aVarK2 = k(charSequence, "'-'", i15 + 3, new oc.l() { // from class: kotlin.time.f
            @Override // oc.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(InstantKt.n(((Character) obj).charValue()));
            }
        });
        if (aVarK2 != null) {
            return aVarK2;
        }
        k.a aVarK3 = k(charSequence, "'T' or 't'", i15 + 6, new oc.l() { // from class: kotlin.time.g
            @Override // oc.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(InstantKt.o(((Character) obj).charValue()));
            }
        });
        if (aVarK3 != null) {
            return aVarK3;
        }
        k.a aVarK4 = k(charSequence, "':'", i15 + 9, new oc.l() { // from class: kotlin.time.h
            @Override // oc.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(InstantKt.p(((Character) obj).charValue()));
            }
        });
        if (aVarK4 != null) {
            return aVarK4;
        }
        k.a aVarK5 = k(charSequence, "':'", i15 + 12, new oc.l() { // from class: kotlin.time.i
            @Override // oc.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(InstantKt.q(((Character) obj).charValue()));
            }
        });
        if (aVarK5 != null) {
            return aVarK5;
        }
        for (int i18 : f78332b) {
            k.a aVarK6 = k(charSequence, "an ASCII digit", i15 + i18, new oc.l() { // from class: kotlin.time.j
                @Override // oc.l
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(InstantKt.m(((Character) obj).charValue()));
                }
            });
            if (aVarK6 != null) {
                return aVarK6;
            }
        }
        int iS = s(charSequence, i15 + 1);
        int iS2 = s(charSequence, i15 + 4);
        int iS3 = s(charSequence, i15 + 7);
        int iS4 = s(charSequence, i15 + 10);
        int iS5 = s(charSequence, i15 + 13);
        int i19 = i15 + 15;
        if (charSequence.charAt(i19) == '.') {
            i19 = i17;
            int iCharAt2 = 0;
            while (i19 < charSequence.length() && '0' <= (cCharAt = charSequence.charAt(i19)) && cCharAt < ':') {
                iCharAt2 = (iCharAt2 * 10) + (charSequence.charAt(i19) - '0');
                i19++;
            }
            int i20 = i19 - i17;
            if (1 > i20 || i20 >= 10) {
                return r(charSequence, "1..9 digits are supported for the fraction of the second, got " + i20 + " digits");
            }
            i11 = iCharAt2 * f78331a[9 - i20];
        } else {
            i11 = 0;
        }
        if (i19 >= charSequence.length()) {
            return r(charSequence, "The UTC offset at the end of the string is missing");
        }
        char cCharAt4 = charSequence.charAt(i19);
        if (cCharAt4 == '+' || cCharAt4 == '-') {
            int length = charSequence.length() - i19;
            if (length > 9) {
                return r(charSequence, "The UTC offset string \"" + t(charSequence.subSequence(i19, charSequence.length()).toString(), 16) + "\" is too long");
            }
            if (length % 3 != 0) {
                return r(charSequence, "Invalid UTC offset string \"" + charSequence.subSequence(i19, charSequence.length()).toString() + '\"');
            }
            int[] iArr = f78333c;
            int length2 = iArr.length;
            int i21 = 0;
            while (i21 < length2) {
                int i22 = i19 + iArr[i21];
                if (i22 >= charSequence.length()) {
                    break;
                }
                int i23 = length2;
                if (charSequence.charAt(i22) != ':') {
                    return r(charSequence, "Expected ':' at index " + i22 + ", got '" + charSequence.charAt(i22) + '\'');
                }
                i21++;
                length2 = i23;
            }
            int[] iArr2 = f78334d;
            int length3 = iArr2.length;
            int i24 = 0;
            while (i24 < length3) {
                int i25 = iArr2[i24] + i19;
                if (i25 >= charSequence.length()) {
                    break;
                }
                char cCharAt5 = charSequence.charAt(i25);
                int[] iArr3 = iArr2;
                if ('0' > cCharAt5 || cCharAt5 >= ':') {
                    return r(charSequence, "Expected an ASCII digit at index " + i25 + ", got '" + charSequence.charAt(i25) + '\'');
                }
                i24++;
                iArr2 = iArr3;
            }
            int iS6 = s(charSequence, i19 + 1);
            i12 = 3;
            int iS7 = length > 3 ? s(charSequence, i19 + 4) : 0;
            int iS8 = length > 6 ? s(charSequence, i19 + 7) : 0;
            if (iS7 > 59) {
                return r(charSequence, "Expected offset-minute-of-hour in 0..59, got " + iS7);
            }
            if (iS8 > 59) {
                return r(charSequence, "Expected offset-second-of-minute in 0..59, got " + iS8);
            }
            if (iS6 > 17 && (iS6 != 18 || iS7 != 0 || iS8 != 0)) {
                return r(charSequence, "Expected an offset in -18:00..+18:00, got " + charSequence.subSequence(i19, charSequence.length()).toString());
            }
            i13 = (cCharAt4 == '-' ? -1 : 1) * ((iS6 * 3600) + (iS7 * 60) + iS8);
            i14 = 1;
        } else {
            if (cCharAt4 != 'Z' && cCharAt4 != 'z') {
                return r(charSequence, "Expected the UTC offset at position " + i19 + ", got '" + cCharAt4 + '\'');
            }
            int i26 = i19 + 1;
            if (charSequence.length() != i26) {
                return r(charSequence, "Extra text after the instant at position " + i26);
            }
            i14 = 1;
            i13 = 0;
            i12 = 3;
        }
        if (i14 > iS || iS >= 13) {
            return r(charSequence, "Expected a month number in 1..12, got " + iS);
        }
        if (i14 > iS2 || iS2 > i(iS, isLeapYear(iCharAt))) {
            return r(charSequence, "Expected a valid day-of-month for month " + iS + " of year " + iCharAt + ", got " + iS2);
        }
        if (iS3 > 23) {
            return r(charSequence, "Expected hour in 0..23, got " + iS3);
        }
        if (iS4 > 59) {
            return r(charSequence, "Expected minute-of-hour in 0..59, got " + iS4);
        }
        if (iS5 > 59) {
            return r(charSequence, "Expected second-of-minute in 0..59, got " + iS5);
        }
        int i27 = i12;
        m mVar = new m(iCharAt, iS, iS2, iS3, iS4, iS5, i11);
        long year = mVar.getYear();
        long j10 = ((long) 365) * year;
        long month = (year >= 0 ? j10 + (((((long) i27) + year) / ((long) 4)) - ((((long) 99) + year) / ((long) 100))) + ((year + ((long) 399)) / ((long) 400)) : j10 - (((year / ((long) (-4))) - (year / ((long) (-100)))) + (year / ((long) AppLovinErrorCodes.INCENTIVIZED_UNKNOWN_SERVER_ERROR)))) + ((long) (((mVar.getMonth() * 367) - 362) / 12)) + ((long) (mVar.getDay() - 1));
        if (mVar.getMonth() > 2) {
            month = !isLeapYear(mVar.getYear()) ? month - 2 : (-1) + month;
        }
        return new k.b((((month - ((long) 719528)) * ((long) SyncConfiguration.DEFAULT_FREQUENCY)) + ((long) (((mVar.getHour() * 3600) + (mVar.getMinute() * 60)) + mVar.getSecond()))) - ((long) i13), mVar.getNanosecond());
    }

    private static final k.a k(CharSequence charSequence, String str, int i10, oc.l lVar) {
        char cCharAt = charSequence.charAt(i10);
        if (((Boolean) lVar.invoke(Character.valueOf(cCharAt))).booleanValue()) {
            return null;
        }
        return r(charSequence, "Expected " + str + ", but got '" + cCharAt + "' at position " + i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(char c10) {
        return c10 == '-';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m(char c10) {
        return '0' <= c10 && c10 < ':';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n(char c10) {
        return c10 == '-';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean o(char c10) {
        return c10 == 'T' || c10 == 't';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(char c10) {
        return c10 == ':';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean q(char c10) {
        return c10 == ':';
    }

    private static final k.a r(CharSequence charSequence, String str) {
        return new k.a(str + " when parsing an Instant from \"" + t(charSequence, 64) + '\"', charSequence);
    }

    private static final int s(CharSequence charSequence, int i10) {
        return ((charSequence.charAt(i10) - '0') * 10) + (charSequence.charAt(i10 + 1) - '0');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String t(CharSequence charSequence, int i10) {
        if (charSequence.length() <= i10) {
            return charSequence.toString();
        }
        return charSequence.subSequence(0, i10).toString() + "...";
    }
}
