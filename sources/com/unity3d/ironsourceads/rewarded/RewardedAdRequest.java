package com.unity3d.ironsourceads.rewarded;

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
public final class RewardedAdRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f53934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f53935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final Bundle f53936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final InterfaceC3692rd f53937d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final String f53938e;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f53939a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private final String f53940b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private Bundle f53941c;

        public Builder(@NotNull String instanceId, @NotNull String adm) {
            Intrinsics.checkNotNullParameter(instanceId, "instanceId");
            Intrinsics.checkNotNullParameter(adm, "adm");
            this.f53939a = instanceId;
            this.f53940b = adm;
        }

        @NotNull
        public final RewardedAdRequest build() {
            IronLog.API.info("instanceId: " + this.f53939a);
            return new RewardedAdRequest(this.f53939a, this.f53940b, this.f53941c, null);
        }

        @NotNull
        public final String getAdm() {
            return this.f53940b;
        }

        @NotNull
        public final String getInstanceId() {
            return this.f53939a;
        }

        @NotNull
        public final Builder withExtraParams(@NotNull Bundle extraParams) {
            Intrinsics.checkNotNullParameter(extraParams, "extraParams");
            this.f53941c = extraParams;
            return this;
        }
    }

    public /* synthetic */ RewardedAdRequest(String str, String str2, Bundle bundle, l lVar) {
        this(str, str2, bundle);
    }

    @NotNull
    public final String getAdId$mediationsdk_release() {
        return this.f53938e;
    }

    @NotNull
    public final String getAdm() {
        return this.f53935b;
    }

    @Nullable
    public final Bundle getExtraParams() {
        return this.f53936c;
    }

    @NotNull
    public final String getInstanceId() {
        return this.f53934a;
    }

    @NotNull
    public final InterfaceC3692rd getProviderName$mediationsdk_release() {
        return this.f53937d;
    }

    private RewardedAdRequest(String str, String str2, Bundle bundle) {
        this.f53934a = str;
        this.f53935b = str2;
        this.f53936c = bundle;
        this.f53937d = new C3742uc(str);
        String strB = W9.b();
        Intrinsics.checkNotNullExpressionValue(strB, "generateMultipleUniqueInstanceId()");
        this.f53938e = strB;
    }
}
