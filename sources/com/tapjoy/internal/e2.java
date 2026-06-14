package com.tapjoy.internal;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f53289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f53290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f53291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f53292d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f53293e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map f53294f;

    public e2(int i10, String str, String str2, long j10, long j11, Map map) {
        this.f53289a = i10;
        this.f53290b = str;
        this.f53291c = str2;
        this.f53292d = j10;
        this.f53293e = j11;
        this.f53294f = map;
    }

    public final String a(String headerKey) {
        List list;
        String str;
        Intrinsics.checkNotNullParameter(headerKey, "headerKey");
        Map map = this.f53294f;
        return (map == null || (list = (List) map.get(headerKey)) == null || list.isEmpty() || (str = (String) list.get(0)) == null) ? "" : str;
    }
}
