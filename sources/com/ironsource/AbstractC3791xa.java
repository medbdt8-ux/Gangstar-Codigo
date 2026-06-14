package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.xa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC3791xa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final C3612n0 f39839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private String f39840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f39841c;

    public AbstractC3791xa(@NotNull C3612n0 adTools) {
        Intrinsics.checkNotNullParameter(adTools, "adTools");
        this.f39839a = adTools;
        this.f39840b = "";
    }

    @NotNull
    public final C3612n0 a() {
        return this.f39839a;
    }

    @NotNull
    public final String b() {
        return this.f39840b;
    }

    protected final boolean c() {
        return this.f39841c;
    }

    public abstract boolean d();

    public final void a(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f39840b = str;
    }

    public final void b(@NotNull Runnable callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f39839a.e(callback);
    }

    protected final void a(boolean z10) {
        this.f39841c = z10;
    }

    public final void a(@NotNull Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.f39839a.d(runnable);
    }

    public final void a(@NotNull C3475f0 adProperties) {
        Intrinsics.checkNotNullParameter(adProperties, "adProperties");
        this.f39839a.e().a(new B0(this.f39839a, adProperties, null, 4, null));
    }
}
