package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import android.app.Activity;
import androidx.annotation.VisibleForTesting;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h0;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
@VisibleForTesting
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static oc.w f50244d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static oc.a f50246f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static c f50247g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static h0 f50248h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static oc.a f50249i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f50241a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static WeakReference f50242b = new WeakReference(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static WeakReference f50243c = new WeakReference(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static oc.p f50245e = a.f50252a;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static oc.a f50250j = new oc.a() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.n
        @Override // oc.a
        public final Object invoke() {
            return b.j();
        }
    };

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f50251k = 8;

    public static final class a implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f50252a = new a();

        @Composable
        public final oc.b a(Composer composer, int i10) {
            composer.startReplaceableGroup(-631904177);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-631904177, i10, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidActivityDataHolder.closeButton.<anonymous> (MraidActivity.kt:264)");
            }
            oc.b bVarA = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.q.a(null, null, 0L, 0L, 0L, null, null, null, composer, 0, 255);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceableGroup();
            return bVarA;
        }

        @Override // oc.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((Composer) obj, ((Number) obj2).intValue());
        }
    }

    public static final kotlin.m j() {
        return kotlin.m.f77947a;
    }

    public final void a(@Nullable z zVar) {
        f50242b = new WeakReference(zVar);
    }

    @NotNull
    public final oc.p b() {
        return f50245e;
    }

    @Nullable
    public final oc.w c() {
        return f50244d;
    }

    @Nullable
    public final oc.a d() {
        return f50246f;
    }

    @NotNull
    public final oc.a e() {
        return f50250j;
    }

    @Nullable
    public final oc.a f() {
        return f50249i;
    }

    @Nullable
    public final h0 g() {
        return f50248h;
    }

    @Nullable
    public final Activity h() {
        return (Activity) f50243c.get();
    }

    @Nullable
    public final z i() {
        return (z) f50242b.get();
    }

    public final void a(@Nullable Activity activity) {
        f50243c = new WeakReference(activity);
    }

    public final void b(@NotNull oc.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        f50250j = aVar;
    }

    public final void c(@Nullable oc.a aVar) {
        f50249i = aVar;
    }

    public final void a(@Nullable oc.w wVar) {
        f50244d = wVar;
    }

    public final void a(@NotNull oc.p pVar) {
        Intrinsics.checkNotNullParameter(pVar, "<set-?>");
        f50245e = pVar;
    }

    public final void a(@Nullable oc.a aVar) {
        f50246f = aVar;
    }

    @Nullable
    public final c a() {
        return f50247g;
    }

    public final void a(@Nullable c cVar) {
        f50247g = cVar;
    }

    public final void a(@Nullable h0 h0Var) {
        f50248h = h0Var;
    }
}
