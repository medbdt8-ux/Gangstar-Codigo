package io.odeeo.internal.f2;

import io.odeeo.internal.x1.h;
import io.odeeo.internal.x1.j;
import io.odeeo.sdk.advertisement.AdLoader;
import io.odeeo.sdk.advertisement.data.BidRequestData;
import io.odeeo.sdk.domain.PlacementId;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class e extends j<AdLoader.c, a> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final h f72009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.k1.b f72010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f72011d;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final BidRequestData f72012a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f72013b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f72014c;

        public /* synthetic */ a(BidRequestData bidRequestData, String str, int i10, l lVar) {
            this(bidRequestData, str, i10);
        }

        /* JADX INFO: renamed from: copy-l1PVyxI$default, reason: not valid java name */
        public static /* synthetic */ a m8184copyl1PVyxI$default(a aVar, BidRequestData bidRequestData, String str, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                bidRequestData = aVar.f72012a;
            }
            if ((i11 & 2) != 0) {
                str = aVar.f72013b;
            }
            if ((i11 & 4) != 0) {
                i10 = aVar.f72014c;
            }
            return aVar.m8186copyl1PVyxI(bidRequestData, str, i10);
        }

        @NotNull
        public final BidRequestData component1() {
            return this.f72012a;
        }

        @NotNull
        /* JADX INFO: renamed from: component2-aRVDu34, reason: not valid java name */
        public final String m8185component2aRVDu34() {
            return this.f72013b;
        }

        public final int component3() {
            return this.f72014c;
        }

        @NotNull
        /* JADX INFO: renamed from: copy-l1PVyxI, reason: not valid java name */
        public final a m8186copyl1PVyxI(@NotNull BidRequestData bidRequestData, @NotNull String placementId, int i10) {
            Intrinsics.checkNotNullParameter(bidRequestData, "bidRequestData");
            Intrinsics.checkNotNullParameter(placementId, "placementId");
            return new a(bidRequestData, placementId, i10, null);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f72012a, aVar.f72012a) && PlacementId.m8224equalsimpl0(this.f72013b, aVar.f72013b) && this.f72014c == aVar.f72014c;
        }

        @NotNull
        public final BidRequestData getBidRequestData() {
            return this.f72012a;
        }

        @NotNull
        /* JADX INFO: renamed from: getPlacementId-aRVDu34, reason: not valid java name */
        public final String m8187getPlacementIdaRVDu34() {
            return this.f72013b;
        }

        public final int getRetryAmount() {
            return this.f72014c;
        }

        public int hashCode() {
            return (((this.f72012a.hashCode() * 31) + PlacementId.m8225hashCodeimpl(this.f72013b)) * 31) + Integer.hashCode(this.f72014c);
        }

        @NotNull
        public String toString() {
            return "Params(bidRequestData=" + this.f72012a + ", placementId=" + ((Object) PlacementId.m8226toStringimpl(this.f72013b)) + ", retryAmount=" + this.f72014c + ')';
        }

        public a(BidRequestData bidRequestData, String str, int i10) {
            this.f72012a = bidRequestData;
            this.f72013b = str;
            this.f72014c = i10;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.usecase.bidrequest.MakeDisplayBannerBidRequestUseCase", f = "MakeDisplayBannerBidRequestUseCase.kt", i = {}, l = {29}, m = "execute", n = {}, s = {})
    public static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f72015a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f72017c;

        public b(jc.c<? super b> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f72015a = obj;
            this.f72017c |= Integer.MIN_VALUE;
            return e.this.a((a) null, this);
        }
    }

    public e(@NotNull h networkManager, @NotNull io.odeeo.internal.k1.b appKeyHolder, @NotNull String bundleId) {
        Intrinsics.checkNotNullParameter(networkManager, "networkManager");
        Intrinsics.checkNotNullParameter(appKeyHolder, "appKeyHolder");
        Intrinsics.checkNotNullParameter(bundleId, "bundleId");
        this.f72009b = networkManager;
        this.f72010c = appKeyHolder;
        this.f72011d = bundleId;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull io.odeeo.internal.f2.e.a r18, @org.jetbrains.annotations.NotNull jc.c<? super io.odeeo.internal.c.c<io.odeeo.sdk.advertisement.AdLoader.c, ? extends io.odeeo.internal.v1.a>> r19) {
        /*
            Method dump skipped, instruction units count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.f2.e.a(io.odeeo.internal.f2.e$a, jc.c):java.lang.Object");
    }

    @Override // io.odeeo.internal.d2.a
    public /* bridge */ /* synthetic */ Object execute(Object obj, jc.c cVar) {
        return a((a) obj, (jc.c<? super io.odeeo.internal.c.c<AdLoader.c, ? extends io.odeeo.internal.v1.a>>) cVar);
    }
}
