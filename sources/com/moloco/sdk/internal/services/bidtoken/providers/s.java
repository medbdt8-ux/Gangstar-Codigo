package com.moloco.sdk.internal.services.bidtoken.providers;

import com.moloco.sdk.internal.MolocoLogger;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class s implements j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f49203d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f49204e = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final oc.a f49205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p f49206c;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        public a() {
        }
    }

    public s(@NotNull oc.a _ilrdService) {
        Intrinsics.checkNotNullParameter(_ilrdService, "_ilrdService");
        this.f49205b = _ilrdService;
        this.f49206c = f();
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.providers.j
    public void a() {
        this.f49206c = f();
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.providers.j
    public boolean b() {
        p pVarF = f();
        boolean z10 = !Intrinsics.areEqual(pVarF, this.f49206c);
        MolocoLogger.debugBuildLog$default(MolocoLogger.INSTANCE, "IlrdSignalProvider", "[Ilrd] needsRefresh: " + z10 + ", with current: " + pVarF + ", cached: " + this.f49206c, false, 4, null);
        return z10;
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.providers.j
    @NotNull
    public String c() {
        return "IlrdSignalProvider";
    }

    public final p e() {
        return new p("", -1L, -1L, -1, -1, -1, -1, -1);
    }

    public final p f() {
        p pVarB;
        try {
            com.moloco.sdk.internal.ilrd.e eVar = (com.moloco.sdk.internal.ilrd.e) this.f49205b.invoke();
            if (eVar != null && (pVarB = eVar.b()) != null) {
                return pVarB;
            }
            return e();
        } catch (Exception e10) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "IlrdSignalProvider", "Error retrieving ILRD signal", e10, false, 8, null);
            return e();
        }
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.providers.j
    @NotNull
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public p d() {
        return this.f49206c;
    }
}
