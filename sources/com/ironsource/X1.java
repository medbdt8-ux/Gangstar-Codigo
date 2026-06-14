package com.ironsource;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class X1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final X1 f36023a = new X1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final String f36024b = "trials_fail";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final String f36025c = "parsing";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final String f36026d = "other";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final String f36027e = "disabled";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final String f36028f = "-1";

    private X1() {
    }

    @NotNull
    public final String a(boolean z10) {
        if (!z10) {
            return "-1";
        }
        return "fallback_" + System.currentTimeMillis();
    }

    public static /* synthetic */ String a(X1 x12, boolean z10, Integer num, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            num = null;
        }
        return x12.a(z10, num);
    }

    @NotNull
    public final String a(boolean z10, @Nullable Integer num) {
        if (z10) {
            return ((num != null && num.intValue() == 1003) || (num != null && num.intValue() == 1008) || (num != null && num.intValue() == 1002)) ? f36025c : ((num != null && num.intValue() == 1006) || (num != null && num.intValue() == 1001)) ? f36024b : "other";
        }
        return f36027e;
    }
}
