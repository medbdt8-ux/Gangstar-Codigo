package com.moloco.sdk.internal.services.bidtoken.providers;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.services.d0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f49157d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f49158e = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0 f49159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f49160c;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        public a() {
        }
    }

    public g(@NotNull d0 audioService) {
        Intrinsics.checkNotNullParameter(audioService, "audioService");
        this.f49159b = audioService;
        this.f49160c = e();
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.providers.j
    public void a() {
        this.f49160c = e();
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.providers.j
    public boolean b() {
        f fVarE = e();
        boolean z10 = !Intrinsics.areEqual(fVarE, this.f49160c);
        MolocoLogger.debugBuildLog$default(MolocoLogger.INSTANCE, "AudSignalProvider", "[CBT] needsRefresh: " + z10 + ", with current: " + fVarE + ", cached: " + this.f49160c, false, 4, null);
        return z10;
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.providers.j
    @NotNull
    public String c() {
        return "AudSignalProvider";
    }

    public final f e() {
        try {
            return new f(this.f49159b.a(), Integer.valueOf(this.f49159b.b()));
        } catch (Exception e10) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "AudSignalProvider", "[CBT] AS Error", e10, false, 8, null);
            return new f(null, null, 3, null);
        }
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.providers.j
    @NotNull
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public f d() {
        return this.f49160c;
    }
}
