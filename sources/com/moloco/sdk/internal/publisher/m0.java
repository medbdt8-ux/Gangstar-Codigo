package com.moloco.sdk.internal.publisher;

import kotlinx.coroutines.Job;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.w f48649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.moloco.sdk.internal.ortb.model.x f48650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e0 f48651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Job f48652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public r0 f48653e;

    public m0() {
        this(null, null, null, null, null, 31, null);
    }

    @Nullable
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.w a() {
        return this.f48649a;
    }

    @Nullable
    public final Job b() {
        return this.f48652d;
    }

    @Nullable
    public final e0 c() {
        return this.f48651c;
    }

    @Nullable
    public final r0 d() {
        return this.f48653e;
    }

    @Nullable
    public final com.moloco.sdk.internal.ortb.model.x e() {
        return this.f48650b;
    }

    public m0(@Nullable com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.w wVar, @Nullable com.moloco.sdk.internal.ortb.model.x xVar, @Nullable e0 e0Var, @Nullable Job job, @Nullable r0 r0Var) {
        this.f48649a = wVar;
        this.f48650b = xVar;
        this.f48651c = e0Var;
        this.f48652d = job;
        this.f48653e = r0Var;
    }

    public final void a(@Nullable com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.w wVar) {
        this.f48649a = wVar;
    }

    public final void a(@Nullable com.moloco.sdk.internal.ortb.model.x xVar) {
        this.f48650b = xVar;
    }

    public final void a(@Nullable e0 e0Var) {
        this.f48651c = e0Var;
    }

    public final void a(@Nullable Job job) {
        this.f48652d = job;
    }

    public final void a(@Nullable r0 r0Var) {
        this.f48653e = r0Var;
    }

    public /* synthetic */ m0(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.w wVar, com.moloco.sdk.internal.ortb.model.x xVar, e0 e0Var, Job job, r0 r0Var, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? null : wVar, (i10 & 2) != 0 ? null : xVar, (i10 & 4) != 0 ? null : e0Var, (i10 & 8) != 0 ? null : job, (i10 & 16) != 0 ? null : r0Var);
    }
}
