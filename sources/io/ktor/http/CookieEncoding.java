package io.ktor.http;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class CookieEncoding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CookieEncoding f69329a = new CookieEncoding("RAW", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final CookieEncoding f69330b = new CookieEncoding("DQUOTES", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final CookieEncoding f69331c = new CookieEncoding("URI_ENCODING", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final CookieEncoding f69332e = new CookieEncoding("BASE64_ENCODING", 3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ CookieEncoding[] f69333f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ kc.a f69334g;

    static {
        CookieEncoding[] cookieEncodingArrD = d();
        f69333f = cookieEncodingArrD;
        f69334g = EnumEntriesKt.enumEntries(cookieEncodingArrD);
    }

    private CookieEncoding(String str, int i10) {
    }

    private static final /* synthetic */ CookieEncoding[] d() {
        return new CookieEncoding[]{f69329a, f69330b, f69331c, f69332e};
    }

    @NotNull
    public static kc.a getEntries() {
        return f69334g;
    }

    public static CookieEncoding valueOf(String str) {
        return (CookieEncoding) Enum.valueOf(CookieEncoding.class, str);
    }

    public static CookieEncoding[] values() {
        return (CookieEncoding[]) f69333f.clone();
    }
}
