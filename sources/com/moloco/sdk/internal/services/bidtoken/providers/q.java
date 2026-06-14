package com.moloco.sdk.internal.services.bidtoken.providers;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.services.j0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class q implements j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f49195e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f49196f = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j0 f49197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.moloco.sdk.internal.services.j f49198c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public n f49199d;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        public a() {
        }
    }

    public q(@NotNull j0 deviceInfoService, @NotNull com.moloco.sdk.internal.services.j screenInfoService) {
        Intrinsics.checkNotNullParameter(deviceInfoService, "deviceInfoService");
        Intrinsics.checkNotNullParameter(screenInfoService, "screenInfoService");
        this.f49197b = deviceInfoService;
        this.f49198c = screenInfoService;
        this.f49199d = e();
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.providers.j
    public void a() {
        this.f49199d = e();
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.providers.j
    public boolean b() {
        n nVarE = e();
        boolean z10 = !Intrinsics.areEqual(nVarE, this.f49199d);
        MolocoLogger.debugBuildLog$default(MolocoLogger.INSTANCE, "DSignalProvider", "[CBT] DSP needsRefresh: " + z10 + ", with current: " + nVarE + ", cached: " + this.f49199d, false, 4, null);
        return z10;
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.providers.j
    @NotNull
    public String c() {
        return "DSignalProvider";
    }

    public final n e() {
        try {
            return new n(this.f49198c.b(), this.f49197b.c(), this.f49197b.d());
        } catch (Exception e10) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "DSignalProvider", "[CBT] DSP Error", e10, false, 8, null);
            return new n(null, null, null, 7, null);
        }
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.providers.j
    @NotNull
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public n d() {
        return this.f49199d;
    }
}
