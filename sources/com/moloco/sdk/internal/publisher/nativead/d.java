package com.moloco.sdk.internal.publisher.nativead;

import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.internal.h;
import com.moloco.sdk.internal.ortb.model.x;
import com.moloco.sdk.internal.publisher.A;
import com.moloco.sdk.internal.publisher.e0;
import com.moloco.sdk.internal.publisher.nativead.model.a;
import com.moloco.sdk.internal.publisher.r0;
import com.moloco.sdk.internal.services.w;
import com.moloco.sdk.internal.y;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.publisher.MolocoAdKt;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.l0;
import com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.m;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f48758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.moloco.sdk.internal.ortb.model.c f48759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.moloco.sdk.internal.publisher.nativead.model.a f48760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w f48761d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a f48762e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AdFormatType f48763f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final m f48764g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final l0 f48765h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MetricsRecorder f48766i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final r0 f48767j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a f48768k;

    public d(@NotNull String adUnitId, @NotNull com.moloco.sdk.internal.ortb.model.c bid, @NotNull com.moloco.sdk.internal.publisher.nativead.model.a ortbResponse, @NotNull w appLifecycleTrackerService, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a customUserEventBuilderService, @NotNull AdFormatType adFormatType, @NotNull m persistentHttpRequest, @NotNull l0 externalLinkHandler, @NotNull MetricsRecorder metricsRecorder) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(ortbResponse, "ortbResponse");
        Intrinsics.checkNotNullParameter(appLifecycleTrackerService, "appLifecycleTrackerService");
        Intrinsics.checkNotNullParameter(customUserEventBuilderService, "customUserEventBuilderService");
        Intrinsics.checkNotNullParameter(adFormatType, "adFormatType");
        Intrinsics.checkNotNullParameter(persistentHttpRequest, "persistentHttpRequest");
        Intrinsics.checkNotNullParameter(externalLinkHandler, "externalLinkHandler");
        Intrinsics.checkNotNullParameter(metricsRecorder, "metricsRecorder");
        this.f48758a = adUnitId;
        this.f48759b = bid;
        this.f48760c = ortbResponse;
        this.f48761d = appLifecycleTrackerService;
        this.f48762e = customUserEventBuilderService;
        this.f48763f = adFormatType;
        this.f48764g = persistentHttpRequest;
        this.f48765h = externalLinkHandler;
        this.f48766i = metricsRecorder;
        this.f48767j = a();
        this.f48768k = b();
    }

    public final r0 a() {
        final com.moloco.sdk.internal.ortb.model.c cVar = this.f48759b;
        w wVar = this.f48761d;
        com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a aVar = this.f48762e;
        oc.a aVar2 = new oc.a() { // from class: com.moloco.sdk.internal.publisher.nativead.e
            @Override // oc.a
            public final Object invoke() {
                return d.a(cVar);
            }
        };
        oc.a aVar3 = new oc.a() { // from class: com.moloco.sdk.internal.publisher.nativead.f
            @Override // oc.a
            public final Object invoke() {
                return d.a(this.f48774a);
            }
        };
        AdFormatType adFormatType = this.f48763f;
        MetricsRecorder metricsRecorder = this.f48766i;
        return A.a(null, wVar, aVar, aVar2, aVar3, (608 & 32) != 0 ? y.b() : null, (608 & 64) != 0 ? h.a() : null, adFormatType, metricsRecorder, (608 & 512) != 0 ? new com.moloco.sdk.internal.client_metrics_data.a(metricsRecorder) : null);
    }

    public final a b() {
        com.moloco.sdk.internal.publisher.nativead.model.a aVar = this.f48760c;
        return new a(aVar.c(), aVar.b(), this.f48764g);
    }

    public final void c() {
        a.c cVarD = this.f48760c.d();
        if (cVarD != null) {
            this.f48768k.a(cVarD.a());
            this.f48765h.a(cVarD.c());
        }
        this.f48767j.onAdClicked(MolocoAdKt.createAdInfo$default(this.f48758a, null, null, 6, null));
    }

    public final void d() {
        this.f48768k.a();
        this.f48767j.onAdShowSuccess(MolocoAdKt.createAdInfo$default(this.f48758a, null, null, 6, null));
    }

    public static final x a(com.moloco.sdk.internal.ortb.model.c cVar) {
        return cVar.g().i();
    }

    public static final e0 a(d dVar) {
        String strC = dVar.f48759b.c();
        if (strC != null) {
            return new e0(strC, Float.valueOf(dVar.f48759b.i()));
        }
        return null;
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public List f48769a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List f48770b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final m f48771c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Set f48772d;

        public a(@Nullable List<String> list, @Nullable List<a.b> list2, @NotNull m persistentHttpRequest) {
            Intrinsics.checkNotNullParameter(persistentHttpRequest, "persistentHttpRequest");
            this.f48769a = list;
            this.f48770b = list2;
            this.f48771c = persistentHttpRequest;
            this.f48772d = new LinkedHashSet();
        }

        public final void a() {
            List list = this.f48769a;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    this.f48771c.a((String) it.next());
                }
            }
            this.f48769a = null;
            List<a.b> list2 = this.f48770b;
            if (list2 != null) {
                for (a.b bVar : list2) {
                    if (bVar.c() != null && bVar.a() == 1 && bVar.b() == 1) {
                        this.f48771c.a(bVar.c());
                    }
                }
            }
            this.f48770b = null;
        }

        public final void a(@NotNull List<String> urls) {
            Intrinsics.checkNotNullParameter(urls, "urls");
            for (String str : urls) {
                if (!this.f48772d.contains(str)) {
                    this.f48771c.a(str);
                    this.f48772d.add(str);
                }
            }
        }
    }
}
