package com.iab.omid.library.jungroup.walking;

import android.os.Handler;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        Handler handler = d.f33421i;
        if (handler != null) {
            handler.post(d.f33422j);
            d.f33421i.postDelayed(d.f33423k, 200L);
        }
    }
}
