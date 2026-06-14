package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final AbstractC3747v0 f34942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final NetworkSettings f34943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final kotlin.f f34944c;

    static final class a extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ V0 f34945a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ G f34946b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(V0 v02, G g10) {
            super(0);
            this.f34945a = v02;
            this.f34946b = g10;
        }

        @Override // oc.a
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final BaseAdAdapter<?, ?> invoke() {
            return this.f34945a.a(this.f34946b.e(), this.f34946b.a(), this.f34946b.d());
        }
    }

    public G(@NotNull V0 adTools, @NotNull AbstractC3747v0 adUnitData, @NotNull NetworkSettings providerSettings) {
        Intrinsics.checkNotNullParameter(adTools, "adTools");
        Intrinsics.checkNotNullParameter(adUnitData, "adUnitData");
        Intrinsics.checkNotNullParameter(providerSettings, "providerSettings");
        this.f34942a = adUnitData;
        this.f34943b = providerSettings;
        this.f34944c = kotlin.g.lazy(new a(adTools, this));
    }

    @NotNull
    public final IronSource.a a() {
        return this.f34942a.b().a();
    }

    @Nullable
    public final BaseAdAdapter<?, ?> b() {
        return (BaseAdAdapter) this.f34944c.getValue();
    }

    @NotNull
    public final String c() {
        String providerName = this.f34943b.getProviderName();
        Intrinsics.checkNotNullExpressionValue(providerName, "providerSettings.providerName");
        return providerName;
    }

    @NotNull
    public final UUID d() {
        return this.f34942a.b().b();
    }

    @NotNull
    public final NetworkSettings e() {
        return this.f34943b;
    }
}
