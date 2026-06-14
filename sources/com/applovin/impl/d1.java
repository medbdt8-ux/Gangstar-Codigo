package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class d1 extends s2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.applovin.impl.sdk.k f7088e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List f7089f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicBoolean f7090g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List f7091h;

    public enum a {
        RECENT_ADS,
        COUNT
    }

    public d1(Context context) {
        super(context);
        this.f7090g = new AtomicBoolean();
        this.f7091h = new ArrayList();
    }

    public void a(List list, com.applovin.impl.sdk.k kVar) {
        Activity activityU0;
        this.f7088e = kVar;
        this.f7089f = list;
        if (!(this.f8915a instanceof Activity) && (activityU0 = kVar.u0()) != null) {
            this.f8915a = activityU0;
        }
        if (list != null && this.f7090g.compareAndSet(false, true)) {
            this.f7091h = a(this.f7089f);
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.o9
            @Override // java.lang.Runnable
            public final void run() {
                this.f8575a.notifyDataSetChanged();
            }
        });
    }

    @Override // com.applovin.impl.s2
    protected int b() {
        return a.COUNT.ordinal();
    }

    @Override // com.applovin.impl.s2
    protected List c(int i10) {
        return this.f7091h;
    }

    public List d() {
        return this.f7089f;
    }

    public com.applovin.impl.sdk.k e() {
        return this.f7088e;
    }

    public boolean f() {
        return this.f7091h.size() == 0;
    }

    public void g() {
        this.f7090g.compareAndSet(true, false);
    }

    public String toString() {
        return "CreativeDebuggerListAdapter{isInitialized=" + this.f7090g.get() + "}";
    }

    @Override // com.applovin.impl.s2
    protected int d(int i10) {
        return this.f7091h.size();
    }

    @Override // com.applovin.impl.s2
    protected r2 e(int i10) {
        return new v4("RECENT ADS");
    }

    private List a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new p1((q1) it.next(), this.f8915a));
        }
        return arrayList;
    }
}
