package com.ironsource.mediationsdk;

import com.ironsource.C3417ba;
import com.ironsource.C3595m2;
import com.ironsource.C3809yb;
import com.ironsource.W8;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.HashSet;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashSet<ImpressionDataListener> f38131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected com.ironsource.r f38132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected C3417ba f38133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected AdInfo f38134d;

    public m(HashSet<ImpressionDataListener> hashSet, C3417ba c3417ba) {
        new HashSet();
        this.f38131a = hashSet;
        this.f38132b = new com.ironsource.r();
        this.f38133c = c3417ba;
    }

    public void a(@NotNull ImpressionDataListener impressionDataListener) {
        synchronized (this) {
            this.f38131a.remove(impressionDataListener);
        }
    }

    public void b(@NotNull ImpressionDataListener impressionDataListener) {
        synchronized (this) {
            this.f38131a.add(impressionDataListener);
        }
    }

    public void c() {
        synchronized (this) {
            this.f38131a.clear();
        }
    }

    protected String e() {
        return "fallback_" + System.currentTimeMillis();
    }

    public void f() {
        this.f38134d = null;
    }

    public void a(C3417ba c3417ba) {
        this.f38133c = c3417ba;
    }

    public void a(W8 w82, C3809yb c3809yb) {
        if (w82 != null) {
            this.f38134d = new AdInfo(w82, c3809yb);
        }
    }

    protected void a(C3595m2 c3595m2, String str) {
        HashSet<ImpressionDataListener> hashSet;
        if (c3595m2 != null) {
            W8 w8A = c3595m2.a(str);
            if (w8A != null) {
                synchronized (this) {
                    hashSet = (HashSet) this.f38131a.clone();
                }
                for (ImpressionDataListener impressionDataListener : hashSet) {
                    IronLog.CALLBACK.info("onImpressionSuccess " + impressionDataListener.getClass().getSimpleName() + ": " + w8A);
                    impressionDataListener.onImpressionSuccess(w8A);
                }
                return;
            }
            return;
        }
        IronLog.INTERNAL.verbose("no auctionResponseItem or listener");
    }

    protected void a(JSONObject jSONObject, IronSource.a aVar) {
        this.f38132b.a(aVar, jSONObject != null ? jSONObject.optBoolean(d.f37854f, false) : false);
    }

    protected void a(IronSource.a aVar) {
        this.f38132b.a(aVar, false);
    }
}
