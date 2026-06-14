package com.fyber.inneractive.sdk.flow;

import com.fyber.inneractive.sdk.config.IAConfigManager;

/* JADX INFO: loaded from: classes5.dex */
public abstract class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f15922a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f15923b;

    public boolean getAllowFullscreen() {
        return this.f15922a;
    }

    public String getMediationName() {
        return IAConfigManager.O.f15241l;
    }

    public String getMediationVersion() {
        return IAConfigManager.O.f15243n;
    }
}
