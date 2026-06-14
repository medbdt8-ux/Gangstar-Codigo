package io.odeeo.internal.o1;

import io.odeeo.internal.e1.d;
import io.odeeo.internal.h1.j;
import io.odeeo.sdk.AdUnit;
import io.odeeo.sdk.callbackData.ImpressionData;
import io.odeeo.sdk.domain.PlacementId;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface a {

    /* JADX INFO: renamed from: io.odeeo.internal.o1.a$a, reason: collision with other inner class name */
    public static final class C0994a implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final d f73589a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final io.odeeo.internal.j2.a f73590b;

        public C0994a(@NotNull d sessionManager, @NotNull io.odeeo.internal.j2.a personalInfoManager) {
            Intrinsics.checkNotNullParameter(sessionManager, "sessionManager");
            Intrinsics.checkNotNullParameter(personalInfoManager, "personalInfoManager");
            this.f73589a = sessionManager;
            this.f73590b = personalInfoManager;
        }

        @NotNull
        public final io.odeeo.internal.j2.a getPersonalInfoManager() {
            return this.f73590b;
        }

        @NotNull
        public final d getSessionManager() {
            return this.f73589a;
        }

        @Override // io.odeeo.internal.o1.a
        @NotNull
        public ImpressionData mapToImpressionData(@NotNull io.odeeo.internal.p1.b data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new ImpressionData(AdUnit.PlacementType.DisplayBannerAd, data.getPlacementId(), this.f73589a.getSessionID$odeeoSdk_release(), this.f73590b.getCountry$odeeoSdk_release(), j.f72437a.m8191getPlacementConfig00XPtyU(PlacementId.m8222constructorimpl(data.getPlacementId())).getTransactionId(), data.getAdInfo().getPricing$odeeoSdk_release() / 1000.0d, data.getAdInfo().getPricing$odeeoSdk_release(), data.getCustomTag());
        }
    }

    @NotNull
    ImpressionData mapToImpressionData(@NotNull io.odeeo.internal.p1.b bVar);
}
