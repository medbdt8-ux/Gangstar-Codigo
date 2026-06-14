package com.ironsource;

import android.app.Activity;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.ironsource.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3575l implements hg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakReference<Activity> f37535a;

    public C3575l(Activity activity) {
        this.f37535a = new WeakReference<>(activity);
    }

    @Override // com.ironsource.hg
    public void a() {
        Activity activity = this.f37535a.get();
        if (activity != null) {
            activity.requestWindowFeature(1);
        }
    }
}
