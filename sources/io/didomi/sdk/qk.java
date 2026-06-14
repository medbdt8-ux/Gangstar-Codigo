package io.didomi.sdk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class qk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final qk f67414a = new qk();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static long f67415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static long f67416c;

    private qk() {
    }

    public static /* synthetic */ void a(qk qkVar, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "Starting time measure";
        }
        qkVar.b(str);
    }

    public final void b(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        long jCurrentTimeMillis = System.currentTimeMillis();
        f67415b = jCurrentTimeMillis;
        f67416c = jCurrentTimeMillis;
        Log.v$default("TIME MEASUREMENT - " + message, null, 2, null);
    }

    public final void a(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Log.v$default("TIME MEASUREMENT - " + (jCurrentTimeMillis - f67416c) + "ms since last measure - " + (jCurrentTimeMillis - f67415b) + "ms since start -- Log : " + message, null, 2, null);
        f67416c = jCurrentTimeMillis;
    }
}
