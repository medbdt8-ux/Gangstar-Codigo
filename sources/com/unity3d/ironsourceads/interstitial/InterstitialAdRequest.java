package com.unity3d.ironsourceads.interstitial;

import android.os.Bundle;
import com.ironsource.C3742uc;
import com.ironsource.InterfaceC3692rd;
import com.ironsource.W9;
import com.ironsource.mediationsdk.logger.IronLog;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class InterstitialAdRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f53921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f53922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final Bundle f53923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final InterfaceC3692rd f53924d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final String f53925e;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f53926a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private final String f53927b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private Bundle f53928c;

        public Builder(@NotNull String instanceId, @NotNull String adm) {
            Intrinsics.checkNotNullParameter(instanceId, "instanceId");
            Intrinsics.checkNotNullParameter(adm, "adm");
            this.f53926a = instanceId;
            this.f53927b = adm;
        }

        @NotNull
        public final InterstitialAdRequest build() {
            IronLog.API.info("instanceId: " + this.f53926a);
            return new InterstitialAdRequest(this.f53926a, this.f53927b, this.f53928c, null);
        }

        @NotNull
        public final String getAdm() {
            return this.f53927b;
        }

        @NotNull
        public final String getInstanceId() {
            return this.f53926a;
        }

        @NotNull
        public final Builder withExtraParams(@NotNull Bundle extraParams) {
            Intrinsics.checkNotNullParameter(extraParams, "extraParams");
            this.f53928c = extraParams;
            return this;
        }
    }

    public /* synthetic */ InterstitialAdRequest(String str, String str2, Bundle bundle, l lVar) {
        this(str, str2, bundle);
    }

    @NotNull
    public final String getAdId$mediationsdk_release() {
        return this.f53925e;
    }

    @NotNull
    public final String getAdm() {
        return this.f53922b;
    }

    @Nullable
    public final Bundle getExtraParams() {
        return this.f53923c;
    }

    @NotNull
    public final String getInstanceId() {
        return this.f53921a;
    }

    @NotNull
    public final InterfaceC3692rd getProviderName$mediationsdk_release() {
        return this.f53924d;
    }

    private InterstitialAdRequest(String str, String str2, Bundle bundle) {
        this.f53921a = str;
        this.f53922b = str2;
        this.f53923c = bundle;
        this.f53924d = new C3742uc(str);
        String strB = W9.b();
        Intrinsics.checkNotNullExpressionValue(strB, "generateMultipleUniqueInstanceId()");
        this.f53925e = strB;
    }
}
