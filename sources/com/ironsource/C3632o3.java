package com.ironsource;

import androidx.media3.datasource.cache.ContentMetadata;
import com.ironsource.U0;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ironsource.o3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3632o3<Listener extends U0> extends AbstractC3579l3<Listener> implements AdapterAdRewardListener {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private C3531i5 f38556r;

    /* JADX INFO: renamed from: com.ironsource.o3$a */
    class a extends AbstractRunnableC3403ae {
        a() {
        }

        @Override // com.ironsource.AbstractRunnableC3403ae
        public void a() {
            C3632o3.this.U();
        }
    }

    public C3632o3(InterfaceC3606md interfaceC3606md, C3576l0 c3576l0, BaseAdAdapter<?, AdapterAdRewardListener> baseAdAdapter, C3408b1 c3408b1, C3595m2 c3595m2, Listener listener) {
        super(interfaceC3606md, c3576l0, baseAdAdapter, c3408b1, c3595m2, listener);
    }

    @Override // com.ironsource.AbstractC3579l3, com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdClosed() {
        this.f38556r = new C3531i5();
        super.onAdClosed();
    }

    @Override // com.ironsource.AbstractC3649p3, com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdOpened() {
        this.f38556r = null;
        super.onAdOpened();
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener
    public void onAdRewarded() {
        if (u().e()) {
            u().a(new a());
        } else {
            U();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U() {
        if (this.f38632g == null) {
            IronLog.INTERNAL.verbose(a("placement is null "));
            D0 d02 = this.f38629d;
            if (d02 != null) {
                d02.f34530j.g("mCurrentPlacement is null state = " + this.f38630e);
                return;
            }
            return;
        }
        IronLog.INTERNAL.verbose(a("placement name = " + j()));
        if (this.f38629d != null) {
            HashMap map = new HashMap();
            if (com.ironsource.mediationsdk.r.m().r() != null) {
                for (String str : com.ironsource.mediationsdk.r.m().r().keySet()) {
                    map.put(ContentMetadata.KEY_CUSTOM_PREFIX + str, com.ironsource.mediationsdk.r.m().r().get(str));
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f38629d.f34529i.a(j(), this.f38632g.f(), this.f38632g.e(), jCurrentTimeMillis, IronSourceUtils.a(jCurrentTimeMillis, c()), C3531i5.a(this.f38556r), map, com.ironsource.mediationsdk.r.m().l());
        }
        ((U0) this.f38627b).a((C3632o3<?>) this, this.f38632g);
    }
}
