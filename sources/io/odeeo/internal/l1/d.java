package io.odeeo.internal.l1;

import android.os.SystemClock;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import io.odeeo.sdk.advertisement.data.AdInfo;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface d {

    public static final class a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final io.odeeo.internal.f2.b f72980a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final io.odeeo.internal.f2.e f72981b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final io.odeeo.internal.c1.g f72982c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final io.odeeo.internal.m1.a f72983d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public final y f72984e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @NotNull
        public final AtomicReference<b> f72985f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @NotNull
        public final AtomicReference<io.odeeo.internal.b1.a> f72986g;

        /* JADX INFO: renamed from: io.odeeo.internal.l1.d$a$a, reason: collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.displaybanner.AdInfoCacheProvider$Base", f = "AdInfoCacheProvider.kt", i = {0, 0, 1, 1}, l = {77, 96}, m = "loadAdInfo", n = {"this", SDKConstants.PARAM_PLACEMENT_ID, "this", SDKConstants.PARAM_PLACEMENT_ID}, s = {"L$0", "L$1", "L$0", "L$1"})
        public static final class C0983a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Object f72987a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public Object f72988b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public /* synthetic */ Object f72989c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f72991e;

            public C0983a(jc.c<? super C0983a> cVar) {
                super(cVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                this.f72989c = obj;
                this.f72991e |= Integer.MIN_VALUE;
                return a.this.loadAdInfo(null, null, this);
            }
        }

        public a(@NotNull io.odeeo.internal.f2.b generateBidRequestUseCase, @NotNull io.odeeo.internal.f2.e makeBidRequestUseCase, @NotNull io.odeeo.internal.c1.g placementConfigParser, @NotNull io.odeeo.internal.m1.a displayBannerConfig, @NotNull y displayMetricsProvider) {
            Intrinsics.checkNotNullParameter(generateBidRequestUseCase, "generateBidRequestUseCase");
            Intrinsics.checkNotNullParameter(makeBidRequestUseCase, "makeBidRequestUseCase");
            Intrinsics.checkNotNullParameter(placementConfigParser, "placementConfigParser");
            Intrinsics.checkNotNullParameter(displayBannerConfig, "displayBannerConfig");
            Intrinsics.checkNotNullParameter(displayMetricsProvider, "displayMetricsProvider");
            this.f72980a = generateBidRequestUseCase;
            this.f72981b = makeBidRequestUseCase;
            this.f72982c = placementConfigParser;
            this.f72983d = displayBannerConfig;
            this.f72984e = displayMetricsProvider;
            this.f72985f = new AtomicReference<>(null);
            this.f72986g = new AtomicReference<>(null);
        }

        @Override // io.odeeo.internal.l1.d
        @Nullable
        public b getAdInfo() {
            return this.f72985f.get();
        }

        @Override // io.odeeo.internal.l1.d
        public boolean isCacheValid() {
            b bVar = this.f72985f.get();
            return bVar != null && SystemClock.elapsedRealtime() - bVar.getTimestamp() < ((long) this.f72983d.getTTL());
        }

        @Override // io.odeeo.internal.l1.d
        public boolean isPayloadValid() {
            b bVar = this.f72985f.get();
            AdInfo adInfo = bVar == null ? null : bVar.getAdInfo();
            return (adInfo == null || adInfo.getTrackingEventPayload$odeeoSdk_release().length() == 0 || adInfo.getAdm$odeeoSdk_release().length() == 0) ? false : true;
        }

        /* JADX WARN: Removed duplicated region for block: B:47:0x011f  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x016a  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
        @Override // io.odeeo.internal.l1.d
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object loadAdInfo(@org.jetbrains.annotations.NotNull java.lang.String r31, @org.jetbrains.annotations.Nullable java.lang.String r32, @org.jetbrains.annotations.NotNull jc.c<? super io.odeeo.internal.c.c<io.odeeo.internal.l1.d.b, ? extends io.odeeo.internal.v1.a>> r33) {
            /*
                Method dump skipped, instruction units count: 397
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.l1.d.a.loadAdInfo(java.lang.String, java.lang.String, jc.c):java.lang.Object");
        }

        @Override // io.odeeo.internal.l1.d
        @Nullable
        public Object removeAdInfo(@NotNull jc.c<? super kotlin.m> cVar) {
            this.f72985f.set(null);
            return kotlin.m.f77947a;
        }

        @Override // io.odeeo.internal.l1.d
        public void setAdapterInformation(@NotNull io.odeeo.internal.b1.a info) {
            Intrinsics.checkNotNullParameter(info, "info");
            this.f72986g.set(info);
        }
    }

    @Nullable
    b getAdInfo();

    boolean isCacheValid();

    boolean isPayloadValid();

    @Nullable
    Object loadAdInfo(@NotNull String str, @Nullable String str2, @NotNull jc.c<? super io.odeeo.internal.c.c<b, ? extends io.odeeo.internal.v1.a>> cVar);

    @Nullable
    Object removeAdInfo(@NotNull jc.c<? super kotlin.m> cVar);

    void setAdapterInformation(@NotNull io.odeeo.internal.b1.a aVar);

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final AdInfo f72992a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f72993b;

        public b(@NotNull AdInfo adInfo, long j10) {
            Intrinsics.checkNotNullParameter(adInfo, "adInfo");
            this.f72992a = adInfo;
            this.f72993b = j10;
        }

        public static /* synthetic */ b copy$default(b bVar, AdInfo adInfo, long j10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                adInfo = bVar.f72992a;
            }
            if ((i10 & 2) != 0) {
                j10 = bVar.f72993b;
            }
            return bVar.copy(adInfo, j10);
        }

        @NotNull
        public final AdInfo component1() {
            return this.f72992a;
        }

        public final long component2() {
            return this.f72993b;
        }

        @NotNull
        public final b copy(@NotNull AdInfo adInfo, long j10) {
            Intrinsics.checkNotNullParameter(adInfo, "adInfo");
            return new b(adInfo, j10);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.areEqual(this.f72992a, bVar.f72992a) && this.f72993b == bVar.f72993b;
        }

        @NotNull
        public final AdInfo getAdInfo() {
            return this.f72992a;
        }

        public final long getTimestamp() {
            return this.f72993b;
        }

        public int hashCode() {
            return (this.f72992a.hashCode() * 31) + Long.hashCode(this.f72993b);
        }

        @NotNull
        public String toString() {
            return "CachedAdInfo(adInfo=" + this.f72992a + ", timestamp=" + this.f72993b + ')';
        }

        public /* synthetic */ b(AdInfo adInfo, long j10, int i10, kotlin.jvm.internal.l lVar) {
            this(adInfo, (i10 & 2) != 0 ? SystemClock.elapsedRealtime() : j10);
        }
    }
}
