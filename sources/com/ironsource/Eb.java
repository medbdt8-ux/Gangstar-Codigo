package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class Eb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f34742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f34743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f34744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f34745d;

    public Eb(@NotNull JSONObject applicationLogger) {
        Intrinsics.checkNotNullParameter(applicationLogger, "applicationLogger");
        this.f34742a = applicationLogger.optInt(Fb.f34921a, 3);
        this.f34743b = applicationLogger.optInt(Fb.f34922b, 3);
        this.f34744c = applicationLogger.optInt("console", 3);
        this.f34745d = applicationLogger.optBoolean(Fb.f34924d, false);
    }

    public final int a() {
        return this.f34744c;
    }

    public final int b() {
        return this.f34743b;
    }

    public final int c() {
        return this.f34742a;
    }

    public final boolean d() {
        return this.f34745d;
    }
}
