package com.ironsource.adqualitysdk.sdk.i;

/* JADX INFO: loaded from: classes7.dex */
public final class hs {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static hs f2375;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private final hq f2376 = new hq();

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private final hx f2377 = new hx();

    private hs() {
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static synchronized hs m6907() {
        try {
            if (f2375 == null) {
                f2375 = new hs();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f2375;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static synchronized void m6908() {
        f2375 = null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final hq m6909() {
        return this.f2376;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final hx m6910() {
        return this.f2377;
    }
}
