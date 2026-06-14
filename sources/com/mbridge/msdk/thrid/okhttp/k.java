package com.mbridge.msdk.thrid.okhttp;

import com.ironsource.D5;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes8.dex */
public final class k {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Pattern f45437j = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Pattern f45438k = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Pattern f45439l = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Pattern f45440m = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f45441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f45442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f45443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f45444d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f45445e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f45446f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f45447g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f45448h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f45449i;

    private k(String str, String str2, long j10, String str3, String str4, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f45441a = str;
        this.f45442b = str2;
        this.f45443c = j10;
        this.f45444d = str3;
        this.f45445e = str4;
        this.f45446f = z10;
        this.f45447g = z11;
        this.f45449i = z12;
        this.f45448h = z13;
    }

    public String a() {
        return this.f45441a;
    }

    public String b() {
        return this.f45442b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kVar.f45441a.equals(this.f45441a) && kVar.f45442b.equals(this.f45442b) && kVar.f45444d.equals(this.f45444d) && kVar.f45445e.equals(this.f45445e) && kVar.f45443c == this.f45443c && kVar.f45446f == this.f45446f && kVar.f45447g == this.f45447g && kVar.f45448h == this.f45448h && kVar.f45449i == this.f45449i;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f45441a.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.f45442b.hashCode()) * 31) + this.f45444d.hashCode()) * 31) + this.f45445e.hashCode()) * 31;
        long j10 = this.f45443c;
        return ((((((((iHashCode + ((int) (j10 ^ (j10 >>> 32)))) * 31) + (!this.f45446f ? 1 : 0)) * 31) + (!this.f45447g ? 1 : 0)) * 31) + (!this.f45448h ? 1 : 0)) * 31) + (!this.f45449i ? 1 : 0);
    }

    public String toString() {
        return a(false);
    }

    private static boolean a(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        return str.endsWith(str2) && str.charAt((str.length() - str2.length()) - 1) == '.' && !com.mbridge.msdk.thrid.okhttp.internal.c.d(str);
    }

    private static long b(String str) {
        try {
            long j10 = Long.parseLong(str);
            if (j10 <= 0) {
                return Long.MIN_VALUE;
            }
            return j10;
        } catch (NumberFormatException e10) {
            if (str.matches("-?\\d+")) {
                return str.startsWith("-") ? Long.MIN_VALUE : Long.MAX_VALUE;
            }
            throw e10;
        }
    }

    public static k a(s sVar, String str) {
        return a(System.currentTimeMillis(), sVar, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00c1 A[PHI: r0
      0x00c1: PHI (r0v16 long) = (r0v2 long), (r0v6 long) binds: [B:42:0x00bf, B:53:0x00e2] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static com.mbridge.msdk.thrid.okhttp.k a(long r23, com.mbridge.msdk.thrid.okhttp.s r25, java.lang.String r26) {
        /*
            Method dump skipped, instruction units count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.thrid.okhttp.k.a(long, com.mbridge.msdk.thrid.okhttp.s, java.lang.String):com.mbridge.msdk.thrid.okhttp.k");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static long a(java.lang.String r12, int r13, int r14) {
        /*
            Method dump skipped, instruction units count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.thrid.okhttp.k.a(java.lang.String, int, int):long");
    }

    private static int a(String str, int i10, int i11, boolean z10) {
        while (i10 < i11) {
            char cCharAt = str.charAt(i10);
            if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || (cCharAt >= '0' && cCharAt <= '9') || ((cCharAt >= 'a' && cCharAt <= 'z') || ((cCharAt >= 'A' && cCharAt <= 'Z') || cCharAt == ':'))) == (!z10)) {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    private static String a(String str) {
        if (!str.endsWith(".")) {
            if (str.startsWith(".")) {
                str = str.substring(1);
            }
            String strA = com.mbridge.msdk.thrid.okhttp.internal.c.a(str);
            if (strA != null) {
                return strA;
            }
            throw new IllegalArgumentException();
        }
        throw new IllegalArgumentException();
    }

    public static List<k> a(s sVar, r rVar) {
        List<String> listC = rVar.c("Set-Cookie");
        int size = listC.size();
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < size; i10++) {
            k kVarA = a(sVar, listC.get(i10));
            if (kVarA != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(kVarA);
            }
        }
        if (arrayList != null) {
            return Collections.unmodifiableList(arrayList);
        }
        return Collections.emptyList();
    }

    String a(boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f45441a);
        sb2.append(D5.T);
        sb2.append(this.f45442b);
        if (this.f45448h) {
            if (this.f45443c == Long.MIN_VALUE) {
                sb2.append("; max-age=0");
            } else {
                sb2.append("; expires=");
                sb2.append(com.mbridge.msdk.thrid.okhttp.internal.http.d.a(new Date(this.f45443c)));
            }
        }
        if (!this.f45449i) {
            sb2.append("; domain=");
            if (z10) {
                sb2.append(".");
            }
            sb2.append(this.f45444d);
        }
        sb2.append("; path=");
        sb2.append(this.f45445e);
        if (this.f45446f) {
            sb2.append("; secure");
        }
        if (this.f45447g) {
            sb2.append("; httponly");
        }
        return sb2.toString();
    }
}
