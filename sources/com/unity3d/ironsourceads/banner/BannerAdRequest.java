package com.unity3d.ironsourceads.banner;

import android.content.Context;
import android.os.Bundle;
import com.ironsource.C3742uc;
import com.ironsource.InterfaceC3692rd;
import com.ironsource.W9;
import com.ironsource.mediationsdk.logger.IronLog;
import com.unity3d.ironsourceads.AdSize;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class BannerAdRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Context f53887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f53888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final String f53889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final AdSize f53890d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private final Bundle f53891e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final InterfaceC3692rd f53892f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final String f53893g;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final Context f53894a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private final String f53895b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        private final String f53896c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        private final AdSize f53897d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        private Bundle f53898e;

        public Builder(@NotNull Context context, @NotNull String instanceId, @NotNull String adm, @NotNull AdSize size) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(instanceId, "instanceId");
            Intrinsics.checkNotNullParameter(adm, "adm");
            Intrinsics.checkNotNullParameter(size, "size");
            this.f53894a = context;
            this.f53895b = instanceId;
            this.f53896c = adm;
            this.f53897d = size;
        }

        @NotNull
        public final BannerAdRequest build() {
            IronLog.API.info("instanceId: " + this.f53895b + ", size: " + this.f53897d.getSizeDescription());
            return new BannerAdRequest(this.f53894a, this.f53895b, this.f53896c, this.f53897d, this.f53898e, null);
        }

        @NotNull
        public final String getAdm() {
            return this.f53896c;
        }

        @NotNull
        public final Context getContext() {
            return this.f53894a;
        }

        @NotNull
        public final String getInstanceId() {
            return this.f53895b;
        }

        @NotNull
        public final AdSize getSize() {
            return this.f53897d;
        }

        @NotNull
        public final Builder withExtraParams(@NotNull Bundle extraParams) {
            Intrinsics.checkNotNullParameter(extraParams, "extraParams");
            this.f53898e = extraParams;
            return this;
        }
    }

    public /* synthetic */ BannerAdRequest(Context context, String str, String str2, AdSize adSize, Bundle bundle, l lVar) {
        this(context, str, str2, adSize, bundle);
    }

    @NotNull
    public final String getAdId$mediationsdk_release() {
        return this.f53893g;
    }

    @NotNull
    public final String getAdm() {
        return this.f53889c;
    }

    @NotNull
    public final Context getContext() {
        return this.f53887a;
    }

    @Nullable
    public final Bundle getExtraParams() {
        return this.f53891e;
    }

    @NotNull
    public final String getInstanceId() {
        return this.f53888b;
    }

    @NotNull
    public final InterfaceC3692rd getProviderName$mediationsdk_release() {
        return this.f53892f;
    }

    @NotNull
    public final AdSize getSize() {
        return this.f53890d;
    }

    private BannerAdRequest(Context context, String str, String str2, AdSize adSize, Bundle bundle) {
        this.f53887a = context;
        this.f53888b = str;
        this.f53889c = str2;
        this.f53890d = adSize;
        this.f53891e = bundle;
        this.f53892f = new C3742uc(str);
        String strB = W9.b();
        Intrinsics.checkNotNullExpressionValue(strB, "generateMultipleUniqueInstanceId()");
        this.f53893g = strB;
    }
}
