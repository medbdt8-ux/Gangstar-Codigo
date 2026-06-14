package com.google.android.datatransport.cct;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.runtime.f;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public final class CCTDestination implements f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String f20512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final String f20513d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f20514e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Set f20515f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final CCTDestination f20516g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final CCTDestination f20517h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f20518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f20519b;

    static {
        String strA = d.a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f20512c = strA;
        String strA2 = d.a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        f20513d = strA2;
        String strA3 = d.a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f20514e = strA3;
        f20515f = Collections.unmodifiableSet(new HashSet(Arrays.asList(Encoding.of("proto"), Encoding.of("json"))));
        f20516g = new CCTDestination(strA, null);
        f20517h = new CCTDestination(strA2, strA3);
    }

    public CCTDestination(@NonNull String str, @Nullable String str2) {
        this.f20518a = str;
        this.f20519b = str2;
    }

    @NonNull
    public static CCTDestination fromByteArray(@NonNull byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            throw new IllegalArgumentException("Version marker missing from extras");
        }
        String[] strArrSplit = str.substring(2).split(Pattern.quote("\\"), 2);
        if (strArrSplit.length != 2) {
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        String str2 = strArrSplit[0];
        if (str2.isEmpty()) {
            throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            str3 = null;
        }
        return new CCTDestination(str2, str3);
    }

    @Nullable
    public byte[] asByteArray() {
        String str = this.f20519b;
        if (str == null && this.f20518a == null) {
            return null;
        }
        String str2 = this.f20518a;
        if (str == null) {
            str = "";
        }
        return String.format("%s%s%s%s", "1$", str2, "\\", str).getBytes(Charset.forName("UTF-8"));
    }

    @Nullable
    public String getAPIKey() {
        return this.f20519b;
    }

    @NonNull
    public String getEndPoint() {
        return this.f20518a;
    }

    @Override // com.google.android.datatransport.runtime.f, com.google.android.datatransport.runtime.e
    @Nullable
    public byte[] getExtras() {
        return asByteArray();
    }

    @Override // com.google.android.datatransport.runtime.f, com.google.android.datatransport.runtime.e
    @NonNull
    public String getName() {
        return "cct";
    }

    @Override // com.google.android.datatransport.runtime.f
    public Set<Encoding> getSupportedEncodings() {
        return f20515f;
    }
}
