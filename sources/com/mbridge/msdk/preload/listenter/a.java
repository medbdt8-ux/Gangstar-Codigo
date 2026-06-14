package com.mbridge.msdk.preload.listenter;

import com.mbridge.msdk.out.PreloadListener;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes7.dex */
public class a implements PreloadListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    WeakReference<PreloadListener> f43936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f43937b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f43938c = false;

    public a(PreloadListener preloadListener) {
        if (preloadListener != null) {
            this.f43936a = new WeakReference<>(preloadListener);
        }
    }

    public boolean a() {
        return this.f43938c;
    }

    @Override // com.mbridge.msdk.out.PreloadListener
    public void onPreloadFaild(String str) {
        WeakReference<PreloadListener> weakReference = this.f43936a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f43936a.get().onPreloadFaild(str);
    }

    @Override // com.mbridge.msdk.out.PreloadListener
    public void onPreloadSucceed() {
        WeakReference<PreloadListener> weakReference = this.f43936a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f43936a.get().onPreloadSucceed();
    }

    public void a(boolean z10) {
        this.f43938c = z10;
    }
}
