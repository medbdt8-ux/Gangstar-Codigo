package com.ironsource;

import java.util.Date;

/* JADX INFO: renamed from: com.ironsource.i5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3531i5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f37396a = new Date().getTime();

    public static long a(C3531i5 c3531i5) {
        if (c3531i5 == null) {
            return 0L;
        }
        return new Date().getTime() - c3531i5.f37396a;
    }
}
