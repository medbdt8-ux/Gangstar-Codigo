package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C f48580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.moloco.sdk.internal.ortb.model.x f48581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e0 f48582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Job f48583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f48584e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f48585f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f48586g;

    public f0() {
        this(null, null, null, null, null, null, false, 127, null);
    }

    public final void a(@Nullable C<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f0> c10) {
        this.f48580a = c10;
    }

    @Nullable
    public final e0 b() {
        return this.f48582c;
    }

    @Nullable
    public final String c() {
        return this.f48585f;
    }

    @Nullable
    public final String d() {
        return this.f48584e;
    }

    @Nullable
    public final com.moloco.sdk.internal.ortb.model.x e() {
        return this.f48581b;
    }

    @Nullable
    public final C<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f0> f() {
        return this.f48580a;
    }

    public final boolean g() {
        return this.f48586g;
    }

    public f0(@Nullable C<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f0> c10, @Nullable com.moloco.sdk.internal.ortb.model.x xVar, @Nullable e0 e0Var, @Nullable Job job, @Nullable String str, @Nullable String str2, boolean z10) {
        this.f48580a = c10;
        this.f48581b = xVar;
        this.f48582c = e0Var;
        this.f48583d = job;
        this.f48584e = str;
        this.f48585f = str2;
        this.f48586g = z10;
    }

    public final void a(@Nullable com.moloco.sdk.internal.ortb.model.x xVar) {
        this.f48581b = xVar;
    }

    public final void b(@Nullable String str) {
        this.f48584e = str;
    }

    public final void a(@Nullable e0 e0Var) {
        this.f48582c = e0Var;
    }

    @Nullable
    public final Job a() {
        return this.f48583d;
    }

    public final void a(@Nullable Job job) {
        this.f48583d = job;
    }

    public final void a(@Nullable String str) {
        this.f48585f = str;
    }

    public final void a(boolean z10) {
        this.f48586g = z10;
    }

    public /* synthetic */ f0(C c10, com.moloco.sdk.internal.ortb.model.x xVar, e0 e0Var, Job job, String str, String str2, boolean z10, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? null : c10, (i10 & 2) != 0 ? null : xVar, (i10 & 4) != 0 ? null : e0Var, (i10 & 8) != 0 ? null : job, (i10 & 16) != 0 ? null : str, (i10 & 32) == 0 ? str2 : null, (i10 & 64) != 0 ? false : z10);
    }
}
