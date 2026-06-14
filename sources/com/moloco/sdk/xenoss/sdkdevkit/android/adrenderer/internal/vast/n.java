package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

import com.moloco.sdk.service_locator.a;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kotlin.f f51762a = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.z
        @Override // oc.a
        public final Object invoke() {
            return n.a();
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Regex f51763b = new Regex("\\[ERRORCODE]");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Regex f51764c = new Regex("\\[CONTENTPLAYHEAD]");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Regex f51765d = new Regex("\\[CACHEBUSTING]");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Regex f51766e = new Regex("\\[ASSETURI]");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Regex f51767f = new Regex("\\[[^]]*]");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Regex f51768g = new Regex("\\[MEDIAPLAYHEAD]");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Regex f51769h = new Regex("\\[ADPLAYHEAD]");

    @NotNull
    public static final l b() {
        return e();
    }

    public static final String d() {
        kotlin.jvm.internal.r rVar = kotlin.jvm.internal.r.f77944a;
        String str = String.format("%08d", Arrays.copyOf(new Object[]{Integer.valueOf(Random.f77961a.nextInt(1, 99999999))}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final m e() {
        return (m) f51762a.getValue();
    }

    public static final m a() {
        return new m(a.i.f49618a.c());
    }

    public static final String b(String str, Integer num, Integer num2, String str2, String str3) {
        if (num != null) {
            str = f51763b.replace(str, num.toString());
        }
        if (num2 != null) {
            str = f51768g.replace(f51769h.replace(f51764c.replace(str, b(num2.intValue())), a(num2.intValue())), c(num2.intValue()));
        }
        if (str2 != null) {
            str = f51766e.replace(str, a(str2));
        }
        if (str3 != null) {
            str = f51765d.replace(str, str3);
        }
        return f51767f.replace(str, "");
    }

    public static final String c(int i10) {
        return "-1";
    }

    public static final String a(int i10) {
        return b(i10);
    }

    public static final String a(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (Exception unused) {
            return "";
        }
    }

    public static final String b(int i10) {
        long j10 = i10;
        kotlin.jvm.internal.r rVar = kotlin.jvm.internal.r.f77944a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        String str = String.format("%02d:%02d:%02d.%03d", Arrays.copyOf(new Object[]{Long.valueOf(timeUnit.toHours(j10)), Long.valueOf(timeUnit.toMinutes(j10) % TimeUnit.HOURS.toMinutes(1L)), Long.valueOf(timeUnit.toSeconds(j10) % TimeUnit.MINUTES.toSeconds(1L)), Long.valueOf(j10 % ((long) 1000))}, 4));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
