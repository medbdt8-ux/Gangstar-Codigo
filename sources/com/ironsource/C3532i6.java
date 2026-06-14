package com.ironsource;

import android.app.Activity;
import androidx.media3.datasource.cache.ContentMetadata;
import com.ironsource.C3411b4;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.InterstitialAdListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.RewardedVideoAdListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.unity3d.mediation.rewarded.LevelPlayReward;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.i6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3532i6 extends AbstractC3814z implements InterstitialAdListener, RewardedVideoAdListener, AdapterAdRewardListener {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NotNull
    private WeakReference<InterfaceC3548j6> f37397x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private C3531i5 f37398y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3532i6(@NotNull V0 adTools, @NotNull A instanceData, @NotNull G adInstancePayload, @NotNull InterfaceC3548j6 listener) {
        super(adTools, instanceData, adInstancePayload, listener);
        Intrinsics.checkNotNullParameter(adTools, "adTools");
        Intrinsics.checkNotNullParameter(instanceData, "instanceData");
        Intrinsics.checkNotNullParameter(adInstancePayload, "adInstancePayload");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f37397x = new WeakReference<>(listener);
    }

    private final void O() {
        IronLog.INTERNAL.verbose(AbstractC3814z.a(this, (String) null, 1, (Object) null));
        f().e().a().i(k());
    }

    private final void P() {
        IronLog.INTERNAL.verbose(AbstractC3814z.a(this, (String) null, 1, (Object) null));
        f().e().a().k(k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(C3532i6 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.L();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(C3532i6 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.M();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(C3532i6 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(C3532i6 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.P();
    }

    @Override // com.ironsource.AbstractC3814z
    protected void A() {
        if (!(g() instanceof AdapterAdFullScreenInterface)) {
            IronLog.INTERNAL.error(a("adapter not instance of AdapterAdFullScreenInterface"));
            return;
        }
        Object objG = g();
        Intrinsics.checkNotNull(objG, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface<com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener>");
        ((AdapterAdFullScreenInterface) objG).loadAd(n().g(), ContextProvider.getInstance().getActiveContext(), this);
    }

    @Override // com.ironsource.AbstractC3814z
    public void a(@NotNull I adInstancePresenter) {
        Intrinsics.checkNotNullParameter(adInstancePresenter, "adInstancePresenter");
        adInstancePresenter.a(this);
    }

    @Override // com.ironsource.AbstractC3814z
    public void c() {
        if (!(g() instanceof AdapterAdFullScreenInterface)) {
            IronLog.INTERNAL.error(a("adapter not instance of AdapterAdFullScreenInterface"));
            return;
        }
        Object objG = g();
        Intrinsics.checkNotNull(objG, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface<*>");
        ((AdapterAdFullScreenInterface) objG).destroyAd(n().g());
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdClosed() {
        a(new Runnable() { // from class: com.ironsource.hk
            @Override // java.lang.Runnable
            public final void run() {
                C3532i6.a(this.f37329a);
            }
        });
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdEnded() {
        a(new Runnable() { // from class: com.ironsource.gk
            @Override // java.lang.Runnable
            public final void run() {
                C3532i6.b(this.f37239a);
            }
        });
    }

    @Override // com.ironsource.AbstractC3814z, com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdOpened() {
        onAdOpened(new LinkedHashMap());
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener
    public void onAdRewarded() {
        a(new Runnable() { // from class: com.ironsource.lk
            @Override // java.lang.Runnable
            public final void run() {
                C3532i6.d(this.f37643a);
            }
        });
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdStarted() {
        a(new Runnable() { // from class: com.ironsource.jk
            @Override // java.lang.Runnable
            public final void run() {
                C3532i6.e(this.f37463a);
            }
        });
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdVisible() {
        a(new Runnable() { // from class: com.ironsource.kk
            @Override // java.lang.Runnable
            public final void run() {
                C3532i6.f(this.f37531a);
            }
        });
    }

    private final List<String> I() {
        JSONObject jSONObjectOptJSONObject = new P6().a(new String[]{N6.f35439u}).optJSONObject(N6.f35439u);
        if (jSONObjectOptJSONObject == null) {
            return kotlin.collections.b0.emptyList();
        }
        Object objOpt = jSONObjectOptJSONObject.opt(N6.C);
        List list = objOpt instanceof List ? (List) objOpt : null;
        if (list == null) {
            return kotlin.collections.b0.emptyList();
        }
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(it.next()));
        }
        return arrayList;
    }

    private final Map<String, Object> J() {
        Map mapCreateMapBuilder = kotlin.collections.o0.createMapBuilder();
        for (String str : I()) {
            List listSplit$default = kotlin.text.j.split$default((CharSequence) str, new String[]{C3411b4.j.f36696b}, false, 2, 2, (Object) null);
            if (listSplit$default.size() < 2) {
                IronLog.INTERNAL.warning(a("\"" + str + "\" is not a valid key=value format"));
            } else {
                String str2 = (String) listSplit$default.get(0);
                mapCreateMapBuilder.put(ContentMetadata.KEY_CUSTOM_PREFIX + str2, (String) listSplit$default.get(1));
            }
        }
        return kotlin.collections.o0.build(mapCreateMapBuilder);
    }

    private final void K() {
        this.f37398y = new C3531i5();
        IronLog.INTERNAL.verbose(AbstractC3814z.a(this, (String) null, 1, (Object) null));
        f().e().a().a(k(), "");
        InterfaceC3548j6 interfaceC3548j6 = this.f37397x.get();
        if (interfaceC3548j6 != null) {
            interfaceC3548j6.b(this);
        }
        c();
    }

    private final void L() {
        IronLog.INTERNAL.verbose(AbstractC3814z.a(this, (String) null, 1, (Object) null));
        f().e().a().d(k());
    }

    private final void M() {
        Map<String, Object> mapJ = J();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strA = f().a(jCurrentTimeMillis, p());
        long jA = C3531i5.a(this.f37398y);
        LevelPlayReward levelPlayRewardA = Ib.f35102s.d().B().a(k(), n().i().b().c());
        if (levelPlayRewardA == null) {
            levelPlayRewardA = J4.f35178a.a();
        }
        LevelPlayReward levelPlayReward = levelPlayRewardA;
        f().e().a().a(k(), levelPlayReward.getName(), levelPlayReward.getAmount(), jCurrentTimeMillis, strA, jA, mapJ, f().j());
        InterfaceC3548j6 interfaceC3548j6 = this.f37397x.get();
        if (interfaceC3548j6 != null) {
            interfaceC3548j6.a(this, levelPlayReward);
        }
    }

    private final void N() {
        IronLog.INTERNAL.verbose(AbstractC3814z.a(this, (String) null, 1, (Object) null));
        InterfaceC3548j6 interfaceC3548j6 = this.f37397x.get();
        if (interfaceC3548j6 != null) {
            interfaceC3548j6.a(this);
        }
    }

    public final void a(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(a("placementName = " + k()));
        try {
            f().e().a().a(activity, k());
            if (g() instanceof AdapterAdFullScreenInterface) {
                Object objG = g();
                Intrinsics.checkNotNull(objG, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface<com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener>");
                ((AdapterAdFullScreenInterface) objG).showAd(i(), activity, this);
            } else {
                ironLog.error(a("showAd - adapter not instance of AdapterAdFullScreenInterface"));
                f().e().h().g("showAd - adapter not instance of AdapterAdFullScreenInterface");
            }
        } catch (Throwable th) {
            C3633o4.d().a(th);
            String str = "showAd - exception = " + th.getMessage();
            IronLog.INTERNAL.error(a(str));
            f().e().h().g(str);
            a(C3815z0.h(n().h()), str);
        }
    }

    @Override // com.ironsource.AbstractC3814z, com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdOpened(@NotNull Map<String, Object> extraData) {
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        super.onAdOpened(extraData);
        a(new Runnable() { // from class: com.ironsource.ik
            @Override // java.lang.Runnable
            public final void run() {
                C3532i6.c(this.f37419a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(C3532i6 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.N();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(C3532i6 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.K();
    }
}
