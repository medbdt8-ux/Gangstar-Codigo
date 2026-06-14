package com.ironsource;

import android.text.TextUtils;
import com.ironsource.AbstractC3596m3;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.ads.nativead.internal.InternalNativeAdListener;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class Wb extends AbstractC3596m3<C3401ac, AdapterAdListener> implements Q0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Wb(@Nullable List<? extends NetworkSettings> list, @NotNull Nb configs, @Nullable String str, @NotNull C3603ma publisherDataHolder, @Nullable C3417ba c3417ba) {
        super(new Xb(str, list, configs), publisherDataHolder, c3417ba);
        Intrinsics.checkNotNullParameter(configs, "configs");
        Intrinsics.checkNotNullParameter(publisherDataHolder, "publisherDataHolder");
    }

    @Override // com.ironsource.AbstractC3596m3
    protected void G() {
    }

    @Override // com.ironsource.AbstractC3596m3
    protected boolean H() {
        return false;
    }

    public final void M() {
        Sf sf;
        int iIntValue;
        C3792xb c3792xb;
        IronLog.INTERNAL.verbose();
        try {
            C3401ac c3401ac = (C3401ac) this.f37679a.d();
            if (c3401ac != null) {
                Integer numR = c3401ac.r();
                if (numR == null) {
                    iIntValue = this.C.a(this.f37693o.b());
                } else {
                    Intrinsics.checkNotNullExpressionValue(numR, "it.sessionDepth ?: sessi…epth(mManagerData.adUnit)");
                    iIntValue = numR.intValue();
                }
                D0 d02 = this.f37697s;
                if (d02 != null && (c3792xb = d02.f34526f) != null) {
                    c3792xb.a(iIntValue);
                }
                c3401ac.P();
                this.f37679a.a(null);
                this.f37679a.b(null);
            }
            this.f37687i = null;
            a(AbstractC3596m3.f.NONE);
        } catch (Throwable th) {
            C3633o4.d().a(th);
            String str = "destroyNativeAd - exception = " + th.getLocalizedMessage();
            IronLog.INTERNAL.error(b(str));
            D0 d03 = this.f37697s;
            if (d03 == null || (sf = d03.f34530j) == null) {
                return;
            }
            sf.g(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ironsource.AbstractC3596m3
    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C3401ac a(@NotNull NetworkSettings providerSettings, @NotNull BaseAdAdapter<?, AdapterAdListener> adapter, int i10, @NotNull String currentAuctionId, @NotNull C3595m2 item) {
        Intrinsics.checkNotNullParameter(providerSettings, "providerSettings");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(currentAuctionId, "currentAuctionId");
        Intrinsics.checkNotNullParameter(item, "item");
        return new C3401ac(this, new C3576l0(IronSource.a.NATIVE_AD, this.f37693o.o(), i10, this.f37685g, currentAuctionId, this.f37683e, this.f37684f, providerSettings, this.f37693o.n()), adapter, this.f37687i, item, this);
    }

    @Override // com.ironsource.AbstractC3596m3
    @NotNull
    protected K0 g() {
        return new C3547j5();
    }

    @Override // com.ironsource.AbstractC3596m3
    @NotNull
    protected String l() {
        return "NA";
    }

    @Override // com.ironsource.AbstractC3596m3
    @NotNull
    protected String o() {
        return IronSourceConstants.OPW_NT_MANAGER_NAME;
    }

    @Override // com.ironsource.AbstractC3596m3
    protected boolean v() {
        return false;
    }

    public final void a(@Nullable C3454dd c3454dd) {
        String str;
        int iB;
        IronLog.INTERNAL.verbose("placement = " + c3454dd);
        if (c3454dd == null || TextUtils.isEmpty(c3454dd.c())) {
            kotlin.jvm.internal.r rVar = kotlin.jvm.internal.r.f77944a;
            str = String.format("can't load native ad - %s", Arrays.copyOf(new Object[]{c3454dd == null ? "placement is null" : "placement name is empty"}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
            iB = C3815z0.b(this.f37693o.b());
        } else if (this.E.c(ContextProvider.getInstance().getApplicationContext(), c3454dd, this.f37693o.b())) {
            kotlin.jvm.internal.r rVar2 = kotlin.jvm.internal.r.f77944a;
            str = String.format("placement %s is capped", Arrays.copyOf(new Object[]{c3454dd.c()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
            iB = C3815z0.f(this.f37693o.b());
        } else {
            str = null;
            iB = 510;
        }
        if (TextUtils.isEmpty(str)) {
            this.f37687i = c3454dd;
            A();
        } else {
            IronLog.API.error(b(str));
            a(iB, str, false);
        }
    }

    @Override // com.ironsource.AbstractC3596m3
    @NotNull
    protected JSONObject b(@NotNull NetworkSettings providerSettings) {
        Intrinsics.checkNotNullParameter(providerSettings, "providerSettings");
        JSONObject nativeAdSettings = providerSettings.getNativeAdSettings();
        Intrinsics.checkNotNullExpressionValue(nativeAdSettings, "providerSettings.nativeAdSettings");
        return nativeAdSettings;
    }

    public final void a(@NotNull InternalNativeAdListener nativeAdListener) {
        Intrinsics.checkNotNullParameter(nativeAdListener, "nativeAdListener");
        a(new Vb(nativeAdListener));
    }

    @Override // com.ironsource.AbstractC3596m3
    protected void a(@Nullable AbstractC3649p3<?> abstractC3649p3, @Nullable AdInfo adInfo) {
        if (abstractC3649p3 instanceof C3401ac) {
            C3401ac c3401ac = (C3401ac) abstractC3649p3;
            this.f37698t.a(c3401ac.Q(), c3401ac.R(), adInfo);
        }
    }

    @Override // com.ironsource.AbstractC3596m3
    protected void a(@Nullable IronSourceError ironSourceError) {
        this.f37698t.a(ironSourceError);
    }

    @Override // com.ironsource.AbstractC3596m3, com.ironsource.C0
    @NotNull
    public Map<String, Object> a(@NotNull A0 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Map<String, Object> data = super.a(event);
        C3454dd c3454dd = this.f37687i;
        if (c3454dd != null) {
            Intrinsics.checkNotNullExpressionValue(data, "data");
            data.put("placement", c3454dd.c());
        }
        UUID uuid = this.f37701w;
        if (uuid != null) {
            Intrinsics.checkNotNullExpressionValue(data, "data");
            data.put("objectId", uuid);
        }
        Intrinsics.checkNotNullExpressionValue(data, "data");
        return data;
    }
}
