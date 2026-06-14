package com.mbridge.msdk.thrid.okhttp.internal.connection;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private IOException f45120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IOException f45121b;

    public e(IOException iOException) {
        super(iOException);
        this.f45120a = iOException;
        this.f45121b = iOException;
    }

    public void a(IOException iOException) {
        com.mbridge.msdk.thrid.okhttp.internal.c.a((Throwable) this.f45120a, (Throwable) iOException);
        this.f45121b = iOException;
    }

    public IOException d() {
        return this.f45120a;
    }

    public IOException g() {
        return this.f45121b;
    }
}
