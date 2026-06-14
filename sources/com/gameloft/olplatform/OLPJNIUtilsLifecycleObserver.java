package com.gameloft.olplatform;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: loaded from: classes5.dex */
class OLPJNIUtilsLifecycleObserver implements DefaultLifecycleObserver {
    OLPJNIUtilsLifecycleObserver() {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onPause(LifecycleOwner lifecycleOwner) {
        OLPJNIUtils.OnPause();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onResume(LifecycleOwner lifecycleOwner) {
        OLPJNIUtils.OnResume();
    }
}
