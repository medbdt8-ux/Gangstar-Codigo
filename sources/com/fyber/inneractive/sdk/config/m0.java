package com.fyber.inneractive.sdk.config;

import android.content.Context;
import android.text.TextUtils;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.util.IAlog;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;

/* JADX INFO: loaded from: classes5.dex */
public final class m0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f15358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f15359b;

    public m0(Context context, w wVar) {
        this.f15358a = context;
        this.f15359b = wVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (InneractiveAdManager.isCurrentUserAChild()) {
            return;
        }
        try {
            int i10 = AdvertisingIdClient.f25664a;
            n0.a(this.f15358a, this.f15359b);
            v vVar = u.f15434a.f15442b;
            if (TextUtils.isEmpty(vVar != null ? vVar.f15438a : null)) {
                n.a(this.f15358a, this.f15359b);
            }
        } catch (Throwable th) {
            IAlog.b("SDK internal error: Make sure that Google Play Services for Mobile Ads is added to the compile dependencies of your project" + th.toString(), new Object[0]);
        }
    }
}
