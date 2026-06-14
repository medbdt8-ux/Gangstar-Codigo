package com.mbridge.msdk.tracker.network.toolbox;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f45820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<com.mbridge.msdk.tracker.network.g> f45821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f45822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final InputStream f45823d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f45824e;

    public g(int i10, List<com.mbridge.msdk.tracker.network.g> list) {
        this(i10, list, -1, null);
    }

    public final InputStream a() {
        InputStream inputStream = this.f45823d;
        if (inputStream != null) {
            return inputStream;
        }
        if (this.f45824e != null) {
            return new ByteArrayInputStream(this.f45824e);
        }
        return null;
    }

    public final int b() {
        return this.f45822c;
    }

    public final List<com.mbridge.msdk.tracker.network.g> c() {
        return Collections.unmodifiableList(this.f45821b);
    }

    public final int d() {
        return this.f45820a;
    }

    public g(int i10, List<com.mbridge.msdk.tracker.network.g> list, int i11, InputStream inputStream) {
        this.f45820a = i10;
        this.f45821b = list;
        this.f45822c = i11;
        this.f45823d = inputStream;
        this.f45824e = null;
    }
}
