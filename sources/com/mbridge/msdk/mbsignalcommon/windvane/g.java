package com.mbridge.msdk.mbsignalcommon.windvane;

import android.content.Context;

/* JADX INFO: loaded from: classes7.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Context f43695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Object f43696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected WindVaneWebView f43697c;

    public void initialize(Context context, WindVaneWebView windVaneWebView) {
        this.f43695a = context;
        this.f43697c = windVaneWebView;
    }

    public void initialize(Object obj, WindVaneWebView windVaneWebView) {
        this.f43696b = obj;
        this.f43697c = windVaneWebView;
    }
}
