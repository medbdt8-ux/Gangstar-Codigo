package com.iab.omid.library.jungroup.internal;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes7.dex */
public final class j implements d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static j f33383f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f33384a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.iab.omid.library.jungroup.devicevolume.d f33385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.iab.omid.library.jungroup.devicevolume.b f33386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.iab.omid.library.jungroup.devicevolume.c f33387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f33388e;

    public j(com.iab.omid.library.jungroup.devicevolume.d dVar, com.iab.omid.library.jungroup.devicevolume.b bVar) {
        this.f33385b = dVar;
        this.f33386c = bVar;
    }

    @Override // com.iab.omid.library.jungroup.internal.d
    public final void a(boolean z10) {
        if (!z10) {
            com.iab.omid.library.jungroup.walking.d.f33419g.getClass();
            Handler handler = com.iab.omid.library.jungroup.walking.d.f33421i;
            if (handler != null) {
                handler.removeCallbacks(com.iab.omid.library.jungroup.walking.d.f33423k);
                com.iab.omid.library.jungroup.walking.d.f33421i = null;
                return;
            }
            return;
        }
        com.iab.omid.library.jungroup.walking.d.f33419g.getClass();
        if (com.iab.omid.library.jungroup.walking.d.f33421i == null) {
            Handler handler2 = new Handler(Looper.getMainLooper());
            com.iab.omid.library.jungroup.walking.d.f33421i = handler2;
            handler2.post(com.iab.omid.library.jungroup.walking.d.f33422j);
            com.iab.omid.library.jungroup.walking.d.f33421i.postDelayed(com.iab.omid.library.jungroup.walking.d.f33423k, 200L);
        }
    }
}
