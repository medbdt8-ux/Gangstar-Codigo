package com.mbridge.msdk.thrid.okhttp.internal.http2;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public final class n extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f45383a;

    public n(b bVar) {
        super("stream was reset: " + bVar);
        this.f45383a = bVar;
    }
}
