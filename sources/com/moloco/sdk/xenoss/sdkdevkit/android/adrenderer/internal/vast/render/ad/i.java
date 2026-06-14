package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad;

import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.y;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.h0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.m;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlinx.coroutines.flow.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface i extends com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.d, h0 {

    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f51857a;

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i$a$a, reason: collision with other inner class name */
        @StabilityInferred(parameters = 0)
        public static final class C0702a extends a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.j f51858b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final boolean f51859c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0702a(@NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.j viewModel, boolean z10) {
                super(z10, null);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                this.f51858b = viewModel;
                this.f51859c = z10;
            }

            @NotNull
            public final C0702a a(@NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.j viewModel, boolean z10) {
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                return new C0702a(viewModel, z10);
            }

            @NotNull
            public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.j b() {
                return this.f51858b;
            }

            public final boolean c() {
                return this.f51859c;
            }

            @NotNull
            public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.j d() {
                return this.f51858b;
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0702a)) {
                    return false;
                }
                C0702a c0702a = (C0702a) obj;
                return Intrinsics.areEqual(this.f51858b, c0702a.f51858b) && this.f51859c == c0702a.f51859c;
            }

            public int hashCode() {
                return (this.f51858b.hashCode() * 31) + Boolean.hashCode(this.f51859c);
            }

            @NotNull
            public String toString() {
                return "Companion(viewModel=" + this.f51858b + ", isLastAdPart=" + this.f51859c + ')';
            }

            public static /* synthetic */ C0702a a(C0702a c0702a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.j jVar, boolean z10, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    jVar = c0702a.f51858b;
                }
                if ((i10 & 2) != 0) {
                    z10 = c0702a.f51859c;
                }
                return c0702a.a(jVar, z10);
            }

            @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i.a
            public boolean a() {
                return this.f51859c;
            }
        }

        @StabilityInferred(parameters = 0)
        public static final class b extends a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.e f51860b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final boolean f51861c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(@NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.e viewModel, boolean z10) {
                super(z10, null);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                this.f51860b = viewModel;
                this.f51861c = z10;
            }

            @NotNull
            public final b a(@NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.e viewModel, boolean z10) {
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                return new b(viewModel, z10);
            }

            @NotNull
            public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.e b() {
                return this.f51860b;
            }

            public final boolean c() {
                return this.f51861c;
            }

            @NotNull
            public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.e d() {
                return this.f51860b;
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return Intrinsics.areEqual(this.f51860b, bVar.f51860b) && this.f51861c == bVar.f51861c;
            }

            public int hashCode() {
                return (this.f51860b.hashCode() * 31) + Boolean.hashCode(this.f51861c);
            }

            @NotNull
            public String toString() {
                return "DEC(viewModel=" + this.f51860b + ", isLastAdPart=" + this.f51861c + ')';
            }

            public static /* synthetic */ b a(b bVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.e eVar, boolean z10, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    eVar = bVar.f51860b;
                }
                if ((i10 & 2) != 0) {
                    z10 = bVar.f51861c;
                }
                return bVar.a(eVar, z10);
            }

            @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i.a
            public boolean a() {
                return this.f51861c;
            }
        }

        @StabilityInferred(parameters = 0)
        public static final class c extends a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final m f51862b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final boolean f51863c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(@NotNull m viewModel, boolean z10) {
                super(z10, null);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                this.f51862b = viewModel;
                this.f51863c = z10;
            }

            @NotNull
            public final c a(@NotNull m viewModel, boolean z10) {
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                return new c(viewModel, z10);
            }

            @NotNull
            public final m b() {
                return this.f51862b;
            }

            public final boolean c() {
                return this.f51863c;
            }

            @NotNull
            public final m d() {
                return this.f51862b;
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof c)) {
                    return false;
                }
                c cVar = (c) obj;
                return Intrinsics.areEqual(this.f51862b, cVar.f51862b) && this.f51863c == cVar.f51863c;
            }

            public int hashCode() {
                return (this.f51862b.hashCode() * 31) + Boolean.hashCode(this.f51863c);
            }

            @NotNull
            public String toString() {
                return "Linear(viewModel=" + this.f51862b + ", isLastAdPart=" + this.f51863c + ')';
            }

            public static /* synthetic */ c a(c cVar, m mVar, boolean z10, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    mVar = cVar.f51862b;
                }
                if ((i10 & 2) != 0) {
                    z10 = cVar.f51863c;
                }
                return cVar.a(mVar, z10);
            }

            @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i.a
            public boolean a() {
                return this.f51863c;
            }
        }

        @StabilityInferred(parameters = 0)
        public static final class d extends a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final y f51864b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final boolean f51865c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(@NotNull y viewModel, boolean z10) {
                super(z10, null);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                this.f51864b = viewModel;
                this.f51865c = z10;
            }

            @NotNull
            public final d a(@NotNull y viewModel, boolean z10) {
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                return new d(viewModel, z10);
            }

            @NotNull
            public final y b() {
                return this.f51864b;
            }

            public final boolean c() {
                return this.f51865c;
            }

            @NotNull
            public final y d() {
                return this.f51864b;
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof d)) {
                    return false;
                }
                d dVar = (d) obj;
                return Intrinsics.areEqual(this.f51864b, dVar.f51864b) && this.f51865c == dVar.f51865c;
            }

            public int hashCode() {
                return (this.f51864b.hashCode() * 31) + Boolean.hashCode(this.f51865c);
            }

            @NotNull
            public String toString() {
                return "Mraid(viewModel=" + this.f51864b + ", isLastAdPart=" + this.f51865c + ')';
            }

            public static /* synthetic */ d a(d dVar, y yVar, boolean z10, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    yVar = dVar.f51864b;
                }
                if ((i10 & 2) != 0) {
                    z10 = dVar.f51865c;
                }
                return dVar.a(yVar, z10);
            }

            @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i.a
            public boolean a() {
                return this.f51865c;
            }
        }

        public /* synthetic */ a(boolean z10, l lVar) {
            this(z10);
        }

        public boolean a() {
            return this.f51857a;
        }

        public a(boolean z10) {
            this.f51857a = z10;
        }
    }

    void A();

    @NotNull
    u O();

    /* synthetic */ void a(@NotNull a.AbstractC0733a.c.EnumC0735a enumC0735a);

    /* synthetic */ void a(@NotNull a.AbstractC0733a.c cVar);

    @NotNull
    u k();

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.d
    @NotNull
    /* synthetic */ u l();

    @NotNull
    u n();

    void x();

    void z();
}
