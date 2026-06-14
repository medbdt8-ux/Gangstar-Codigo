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
public final class d extends j<AdLoader.c, a> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final h f71998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.k1.b f71999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f72000d;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final BidRequestData f72001a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f72002b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final String f72003c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final io.odeeo.internal.v1.b f72004d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f72005e;

        public /* synthetic */ a(BidRequestData bidRequestData, String str, String str2, io.odeeo.internal.v1.b bVar, int i10, l lVar) {
            this(bidRequestData, str, str2, bVar, i10);
        }

        /* JADX INFO: renamed from: copy-WbJp-dQ$default, reason: not valid java name */
        public static /* synthetic */ a m8180copyWbJpdQ$default(a aVar, BidRequestData bidRequestData, String str, String str2, io.odeeo.internal.v1.b bVar, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                bidRequestData = aVar.f72001a;
            }
            if ((i11 & 2) != 0) {
                str = aVar.f72002b;
            }
            String str3 = str;
            if ((i11 & 4) != 0) {
                str2 = aVar.f72003c;
            }
            String str4 = str2;
            if ((i11 & 8) != 0) {
                bVar = aVar.f72004d;
            }
            io.odeeo.internal.v1.b bVar2 = bVar;
            if ((i11 & 16) != 0) {
                i10 = aVar.f72005e;
            }
            return aVar.m8182copyWbJpdQ(bidRequestData, str3, str4, bVar2, i10);
        }

        @NotNull
        public final BidRequestData component1() {
            return this.f72001a;
        }

        @NotNull
        public final String component2() {
            return this.f72002b;
        }

        @NotNull
        /* JADX INFO: renamed from: component3-aRVDu34, reason: not valid java name */
        public final String m8181component3aRVDu34() {
            return this.f72003c;
        }

        @NotNull
        public final io.odeeo.internal.v1.b component4() {
            return this.f72004d;
        }

        public final int component5() {
            return this.f72005e;
        }

        @NotNull
        /* JADX INFO: renamed from: copy-WbJp-dQ, reason: not valid java name */
        public final a m8182copyWbJpdQ(@NotNull BidRequestData bidRequestData, @NotNull String requestId, @NotNull String placementId, @NotNull io.odeeo.internal.v1.b placementType, int i10) {
            Intrinsics.checkNotNullParameter(bidRequestData, "bidRequestData");
            Intrinsics.checkNotNullParameter(requestId, "requestId");
            Intrinsics.checkNotNullParameter(placementId, "placementId");
            Intrinsics.checkNotNullParameter(placementType, "placementType");
            return new a(bidRequestData, requestId, placementId, placementType, i10, null);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f72001a, aVar.f72001a) && Intrinsics.areEqual(this.f72002b, aVar.f72002b) && PlacementId.m8224equalsimpl0(this.f72003c, aVar.f72003c) && this.f72004d == aVar.f72004d && this.f72005e == aVar.f72005e;
        }

        @NotNull
        public final BidRequestData getBidRequestData() {
            return this.f72001a;
        }

        @NotNull
        /* JADX INFO: renamed from: getPlacementId-aRVDu34, reason: not valid java name */
        public final String m8183getPlacementIdaRVDu34() {
            return this.f72003c;
        }

        @NotNull
        public final io.odeeo.internal.v1.b getPlacementType() {
            return this.f72004d;
        }

        @NotNull
        public final String getRequestId() {
            return this.f72002b;
        }

        public final int getRetryAmount() {
            return this.f72005e;
        }

        public int hashCode() {
            return (((((((this.f72001a.hashCode() * 31) + this.f72002b.hashCode()) * 31) + PlacementId.m8225hashCodeimpl(this.f72003c)) * 31) + this.f72004d.hashCode()) * 31) + Integer.hashCode(this.f72005e);
        }

        @NotNull
        public String toString() {
            return "Params(bidRequestData=" + this.f72001a + ", requestId=" + this.f72002b + ", placementId=" + ((Object) PlacementId.m8226toStringimpl(this.f72003c)) + ", placementType=" + this.f72004d + ", retryAmount=" + this.f72005e + ')';
        }

        public a(BidRequestData bidRequestData, String str, String str2, io.odeeo.internal.v1.b bVar, int i10) {
            this.f72001a = bidRequestData;
            this.f72002b = str;
            this.f72003c = str2;
            this.f72004d = bVar;
            this.f72005e = i10;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.usecase.bidrequest.MakeBidRequestUseCase", f = "MakeBidRequestUseCase.kt", i = {}, l = {29}, m = "execute", n = {}, s = {})
    public static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f72006a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f72008c;

        public b(jc.c<? super b> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f72006a = obj;
            this.f72008c |= Integer.MIN_VALUE;
            return d.this.a((a) null, this);
        }
    }

    public d(@NotNull h networkManager, @NotNull io.odeeo.internal.k1.b appKeyHolder, @NotNull String bundleId) {
        Intrinsics.checkNotNullParameter(networkManager, "networkManager");
        Intrinsics.checkNotNullParameter(appKeyHolder, "appKeyHolder");
        Intrinsics.checkNotNullParameter(bundleId, "bundleId");
        this.f71998b = networkManager;
        this.f71999c = appKeyHolder;
        this.f72000d = bundleId;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull io.odeeo.internal.f2.d.a r17, @org.jetbrains.annotations.NotNull jc.c<? super io.odeeo.internal.c.c<io.odeeo.sdk.advertisement.AdLoader.c, ? extends io.odeeo.internal.v1.a>> r18) {
        /*
            Method dump skipped, instruction units count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.f2.d.a(io.odeeo.internal.f2.d$a, jc.c):java.lang.Object");
    }

    @Override // io.odeeo.internal.d2.a
    public /* bridge */ /* synthetic */ Object execute(Object obj, jc.c cVar) {
        return a((a) obj, (jc.c<? super io.odeeo.internal.c.c<AdLoader.c, ? extends io.odeeo.internal.v1.a>>) cVar);
    }
}
