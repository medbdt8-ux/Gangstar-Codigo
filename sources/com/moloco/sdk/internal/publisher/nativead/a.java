package com.moloco.sdk.internal.publisher.nativead;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.VisibleForTesting;
import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.publisher.NativeAd;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.j;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class a implements NativeAd.Assets {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C0605a f48659k = new C0605a(null);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f48660l = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f48661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0 f48662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.moloco.sdk.internal.a f48663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h0 f48664d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l f48665e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public oc.a f48666f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.moloco.sdk.internal.publisher.nativead.model.d f48667g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Uri f48668h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ViewGroup f48669i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.moloco.sdk.internal.publisher.nativead.ui.d f48670j;

    /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.nativead.a$a, reason: collision with other inner class name */
    public static final class C0605a {
        public /* synthetic */ C0605a(kotlin.jvm.internal.l lVar) {
            this();
        }

        public C0605a() {
        }
    }

    public a(@NotNull Context context, @NotNull d0 viewVisibilityTracker, @NotNull com.moloco.sdk.internal.a viewLifecycleOwner, @NotNull h0 watermark, @NotNull l vastAdPlaylistController) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewVisibilityTracker, "viewVisibilityTracker");
        Intrinsics.checkNotNullParameter(viewLifecycleOwner, "viewLifecycleOwner");
        Intrinsics.checkNotNullParameter(watermark, "watermark");
        Intrinsics.checkNotNullParameter(vastAdPlaylistController, "vastAdPlaylistController");
        this.f48661a = context;
        this.f48662b = viewVisibilityTracker;
        this.f48663c = viewLifecycleOwner;
        this.f48664d = watermark;
        this.f48665e = vastAdPlaylistController;
        com.moloco.sdk.internal.publisher.nativead.model.d dVar = this.f48667g;
        this.f48668h = dVar != null ? dVar.b(1) : null;
    }

    @VisibleForTesting
    public static /* synthetic */ void e() {
    }

    public final void a(@Nullable oc.a aVar) {
        this.f48666f = aVar;
    }

    @Nullable
    public final oc.a b() {
        return this.f48666f;
    }

    @Nullable
    public final com.moloco.sdk.internal.publisher.nativead.model.d c() {
        return this.f48667g;
    }

    @Nullable
    public final com.moloco.sdk.internal.publisher.nativead.ui.d d() {
        return this.f48670j;
    }

    @Override // com.moloco.sdk.publisher.NativeAd.Assets
    @Nullable
    public String getCallToActionText() {
        com.moloco.sdk.internal.publisher.nativead.model.d dVar = this.f48667g;
        if (dVar != null) {
            return dVar.a(7);
        }
        return null;
    }

    @Override // com.moloco.sdk.publisher.NativeAd.Assets
    @Nullable
    public String getDescription() {
        com.moloco.sdk.internal.publisher.nativead.model.d dVar = this.f48667g;
        if (dVar != null) {
            return dVar.a(5);
        }
        return null;
    }

    @Override // com.moloco.sdk.publisher.NativeAd.Assets
    @Nullable
    public Uri getIconUri() {
        com.moloco.sdk.internal.publisher.nativead.model.d dVar = this.f48667g;
        if (dVar != null) {
            return dVar.b(0);
        }
        return null;
    }

    @Override // com.moloco.sdk.publisher.NativeAd.Assets
    @Nullable
    public Uri getMainImageUri() {
        return this.f48668h;
    }

    @Override // com.moloco.sdk.publisher.NativeAd.Assets
    @Nullable
    public View getMediaView() {
        Uri uriB;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a aVarD;
        com.moloco.sdk.internal.publisher.nativead.ui.d dVar = this.f48670j;
        if (dVar != null) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "NativeAdAssetsProvider", "Using cached video view", null, false, 12, null);
            a((ViewGroup) dVar);
            return dVar;
        }
        com.moloco.sdk.internal.publisher.nativead.model.d dVar2 = this.f48667g;
        if (dVar2 != null && (aVarD = dVar2.d(2)) != null) {
            com.moloco.sdk.internal.publisher.nativead.ui.d dVarA = a(aVarD);
            this.f48670j = dVarA;
            return dVarA;
        }
        ViewGroup viewGroup = this.f48669i;
        if (viewGroup != null) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "NativeAdAssetsProvider", "Using cached image view", null, false, 12, null);
            a(viewGroup);
            return viewGroup;
        }
        com.moloco.sdk.internal.publisher.nativead.model.d dVar3 = this.f48667g;
        if (dVar3 == null || (uriB = dVar3.b(1)) == null) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "NativeAdAssetsProvider", "Missing video and image asset", new Exception(), false, 8, null);
            return null;
        }
        ViewGroup viewGroupA = a(uriB);
        this.f48669i = viewGroupA;
        return viewGroupA;
    }

    @Override // com.moloco.sdk.publisher.NativeAd.Assets
    @Nullable
    public Float getRating() {
        String strA;
        com.moloco.sdk.internal.publisher.nativead.model.d dVar = this.f48667g;
        if (dVar == null || (strA = dVar.a(6)) == null) {
            return null;
        }
        return j.toFloatOrNull(strA);
    }

    @Override // com.moloco.sdk.publisher.NativeAd.Assets
    @Nullable
    public String getSponsorText() {
        com.moloco.sdk.internal.publisher.nativead.model.d dVar = this.f48667g;
        if (dVar != null) {
            return dVar.a(4);
        }
        return null;
    }

    @Override // com.moloco.sdk.publisher.NativeAd.Assets
    @Nullable
    public String getTitle() {
        com.moloco.sdk.internal.publisher.nativead.model.d dVar = this.f48667g;
        if (dVar != null) {
            return dVar.c(3);
        }
        return null;
    }

    public final void a(@Nullable com.moloco.sdk.internal.publisher.nativead.model.d dVar) {
        this.f48667g = dVar;
    }

    public final void a(@Nullable com.moloco.sdk.internal.publisher.nativead.ui.d dVar) {
        this.f48670j = dVar;
    }

    public final com.moloco.sdk.internal.publisher.nativead.ui.d a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a aVar) {
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.a aVar2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.a) this.f48665e.invoke(aVar);
        aVar2.d();
        return new com.moloco.sdk.internal.publisher.nativead.ui.d(this.f48661a, aVar2, this.f48662b, this.f48663c, this.f48664d, this.f48666f);
    }

    public final ViewGroup a(Uri uri) {
        return new com.moloco.sdk.internal.publisher.nativead.ui.c(this.f48661a, uri, this.f48664d, this.f48666f, null, null, 48, null);
    }

    public final void a() {
        com.moloco.sdk.internal.publisher.nativead.ui.d dVar = this.f48670j;
        if (dVar != null) {
            dVar.a();
        }
        this.f48670j = null;
    }

    public final void a(ViewGroup viewGroup) {
        ViewParent parent = viewGroup.getParent();
        ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup2 != null) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "NativeAdAssetsProvider", "Detaching view " + viewGroup.getClass().getSimpleName() + " from parent " + viewGroup2.getClass().getSimpleName(), null, false, 12, null);
            viewGroup2.removeView(viewGroup);
        }
    }
}
