package com.tapjoy;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.tapjoy.internal.d1;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes8.dex */
public class TJCorePlacement {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f53002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TJPlacementData f53003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TJCurrencyParameters f53004d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f53005e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f53006f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f53007g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f53008h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TJAdUnit f53010j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f53001a = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ExecutorService f53009i = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile boolean f53011k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile boolean f53012l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile boolean f53013m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public volatile boolean f53014n = false;

    public TJCorePlacement(String str, String str2, boolean z10) {
        this.f53006f = str;
        this.f53007g = str2;
        this.f53008h = z10;
        Context context = com.tapjoy.internal.h.f53323a;
        if (context == null) {
            WeakReference weakReference = com.tapjoy.internal.h.f53325c.f53342a;
            context = (Context) (weakReference != null ? weakReference.get() : null);
        }
        this.f53002b = context;
        if (context == null) {
            TapjoyLog.d("context is NULL.");
        }
        TJCurrencyParameters tJCurrencyParameters = new TJCurrencyParameters();
        this.f53004d = tJCurrencyParameters;
        tJCurrencyParameters.fetchCurrencyParams(this.f53002b);
        this.f53005e = UUID.randomUUID().toString();
        TJAdUnit tJAdUnit = new TJAdUnit();
        this.f53010j = tJAdUnit;
        tJAdUnit.setWebViewListener(new z(this));
    }

    public final /* synthetic */ void a(Intent intent) {
        this.f53002b.startActivity(intent);
    }

    public final synchronized void b() {
        if (this.f53011k) {
            TapjoyLog.i("Placement " + this.f53006f + " is already requesting content");
            return;
        }
        this.f53010j.resetContentLoadState();
        this.f53011k = false;
        this.f53012l = false;
        this.f53013m = false;
        this.f53014n = false;
        this.f53011k = true;
        final TJPlacement tJPlacementA = a("REQUEST");
        this.f53009i.submit(new Runnable() { // from class: q5.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f81870a.b(tJPlacementA);
            }
        });
    }

    public final void c(TJPlacement tJPlacement) {
        if (TapjoyConnectCore.getInstance().isViewOpen()) {
            TapjoyLog.w("Only one view can be presented at a time.");
            return;
        }
        a("SHOW", tJPlacement);
        TJMemoryDataStorage.getInstance().put(this.f53006f, this.f53003c);
        final Intent intent = new Intent(this.f53002b, (Class<?>) TJAdUnitActivity.class);
        intent.putExtra(TJAdUnitConstants.EXTRA_TJ_PLACEMENT_NAME, this.f53006f);
        intent.setFlags(268435456);
        TapjoyLog.i("Content shown for placement " + this.f53006f);
        TJPlacement tJPlacementA = a("SHOW");
        if (tJPlacementA != null && tJPlacementA.getListener() != null) {
            tJPlacementA.getListener().onContentShow(tJPlacementA);
        }
        if (this.f53010j.getSdkBeacon() != null) {
            com.tapjoy.internal.g0 sdkBeacon = this.f53010j.getSdkBeacon();
            if (!TextUtils.isEmpty(sdkBeacon.f53311c) && !sdkBeacon.f53314f) {
                sdkBeacon.f53314f = true;
                new com.tapjoy.internal.e0(sdkBeacon, new HashMap(sdkBeacon.f53310b)).start();
            }
        }
        TapjoyUtil.runOnMainThread(new Runnable() { // from class: q5.k
            @Override // java.lang.Runnable
            public final void run() {
                this.f81873a.a(intent);
            }
        });
        TJPlacementData tJPlacementData = this.f53003c;
        if (tJPlacementData != null) {
            tJPlacementData.setRequestExpiration(0L);
        }
        this.f53013m = false;
        this.f53014n = false;
    }

    public TJAdUnit getAdUnit() {
        return this.f53010j;
    }

    public Context getContext() {
        return this.f53002b;
    }

    public boolean isContentAvailable() {
        return this.f53013m;
    }

    public boolean isContentReady() {
        return this.f53014n;
    }

    public void setContext(Context context) {
        this.f53002b = context;
    }

    public final void a(String str, TJPlacement tJPlacement) {
        synchronized (this.f53001a) {
            this.f53001a.put(str, tJPlacement);
            TapjoyLog.d("Setting " + str + " placement: " + tJPlacement.getGUID());
        }
    }

    public final TJPlacement a(String str) {
        TJPlacement tJPlacement;
        synchronized (this.f53001a) {
            try {
                tJPlacement = (TJPlacement) this.f53001a.get(str);
                if (tJPlacement != null) {
                    TapjoyLog.d("Returning " + str + " placement: " + tJPlacement.getGUID());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return tJPlacement;
    }

    public final void a(TJPlacement tJPlacement) {
        if (tJPlacement == null || tJPlacement.getListener() == null) {
            return;
        }
        TapjoyLog.i("Content request delivered successfully for placement " + this.f53006f + ", contentAvailable: " + isContentAvailable());
        tJPlacement.getListener().onRequestSuccess(tJPlacement);
    }

    public final /* synthetic */ void b(TJPlacement tJPlacement) {
        new d1().a(this.f53007g, this.f53006f, this.f53008h, tJPlacement.getEntryPoint() != null ? tJPlacement.getEntryPoint().getValue() : null, this.f53004d.getCurrencyMap(), new a0(this, tJPlacement));
        this.f53011k = false;
    }

    public final void a(TJPlacement tJPlacement, TJError tJError) {
        TapjoyLog.e("Content request failed for placement " + this.f53006f + "; Reason= " + tJError.message);
        if (tJPlacement == null || tJPlacement.getListener() == null) {
            return;
        }
        tJPlacement.getListener().onRequestFailure(tJPlacement, tJError);
    }

    public final void a() {
        if (this.f53012l) {
            return;
        }
        this.f53014n = true;
        TapjoyLog.i("Content is ready for placement " + this.f53006f);
        TJPlacement tJPlacementA = a("REQUEST");
        if (tJPlacementA == null || tJPlacementA.getListener() == null) {
            return;
        }
        tJPlacementA.getListener().onContentReady(tJPlacementA);
        this.f53012l = true;
    }
}
