package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import android.content.Context;
import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f50268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f50269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f50270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f50271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f50272e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Rect f50273f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Rect f50274g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Rect f50275h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Rect f50276i;

    public d0(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.f50268a = applicationContext;
        this.f50269b = new Rect();
        this.f50270c = new Rect();
        this.f50271d = new Rect();
        this.f50272e = new Rect();
        this.f50273f = new Rect();
        this.f50274g = new Rect();
        this.f50275h = new Rect();
        this.f50276i = new Rect();
    }

    public final void a(Rect rect, Rect rect2) {
        j jVar = j.f50319a;
        rect2.set(jVar.f(rect.left, this.f50268a), jVar.f(rect.top, this.f50268a), jVar.f(rect.right, this.f50268a), jVar.f(rect.bottom, this.f50268a));
    }

    public final void b(int i10, int i11, int i12, int i13) {
        this.f50275h.set(i10, i11, i12 + i10, i13 + i11);
        a(this.f50275h, this.f50276i);
    }

    public final void c(int i10, int i11, int i12, int i13) {
        this.f50271d.set(i10, i11, i12 + i10, i13 + i11);
        a(this.f50271d, this.f50272e);
    }

    @NotNull
    public final Rect d() {
        return this.f50276i;
    }

    @NotNull
    public final Rect e() {
        return this.f50271d;
    }

    @NotNull
    public final Rect f() {
        return this.f50272e;
    }

    @NotNull
    public final Rect g() {
        return this.f50270c;
    }

    @NotNull
    public final Rect b() {
        return this.f50274g;
    }

    @NotNull
    public final Rect c() {
        return this.f50275h;
    }

    public final void a(int i10, int i11) {
        this.f50269b.set(0, 0, i10, i11);
        a(this.f50269b, this.f50270c);
    }

    public final void a(int i10, int i11, int i12, int i13) {
        this.f50273f.set(i10, i11, i12 + i10, i13 + i11);
        a(this.f50273f, this.f50274g);
    }

    @NotNull
    public final Rect a() {
        return this.f50273f;
    }
}
