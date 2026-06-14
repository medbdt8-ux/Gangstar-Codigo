package com.mbridge.msdk.thrid.okhttp.internal.http;

import com.mbridge.msdk.thrid.okhttp.a0;
import com.mbridge.msdk.thrid.okhttp.o;
import com.mbridge.msdk.thrid.okhttp.t;
import com.mbridge.msdk.thrid.okhttp.y;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements t.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<t> f45156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.mbridge.msdk.thrid.okhttp.internal.connection.g f45157b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f45158c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.mbridge.msdk.thrid.okhttp.internal.connection.c f45159d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f45160e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final y f45161f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.mbridge.msdk.thrid.okhttp.d f45162g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final o f45163h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f45164i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f45165j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f45166k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f45167l;

    public g(List<t> list, com.mbridge.msdk.thrid.okhttp.internal.connection.g gVar, c cVar, com.mbridge.msdk.thrid.okhttp.internal.connection.c cVar2, int i10, y yVar, com.mbridge.msdk.thrid.okhttp.d dVar, o oVar, int i11, int i12, int i13) {
        this.f45156a = list;
        this.f45159d = cVar2;
        this.f45157b = gVar;
        this.f45158c = cVar;
        this.f45160e = i10;
        this.f45161f = yVar;
        this.f45162g = dVar;
        this.f45163h = oVar;
        this.f45164i = i11;
        this.f45165j = i12;
        this.f45166k = i13;
    }

    @Override // com.mbridge.msdk.thrid.okhttp.t.a
    public int a() {
        return this.f45164i;
    }

    @Override // com.mbridge.msdk.thrid.okhttp.t.a
    public int b() {
        return this.f45165j;
    }

    @Override // com.mbridge.msdk.thrid.okhttp.t.a
    public int c() {
        return this.f45166k;
    }

    @Override // com.mbridge.msdk.thrid.okhttp.t.a
    public y d() {
        return this.f45161f;
    }

    public com.mbridge.msdk.thrid.okhttp.d e() {
        return this.f45162g;
    }

    public com.mbridge.msdk.thrid.okhttp.h f() {
        return this.f45159d;
    }

    public o g() {
        return this.f45163h;
    }

    public c h() {
        return this.f45158c;
    }

    public com.mbridge.msdk.thrid.okhttp.internal.connection.g i() {
        return this.f45157b;
    }

    @Override // com.mbridge.msdk.thrid.okhttp.t.a
    public a0 a(y yVar) throws IOException {
        return a(yVar, this.f45157b, this.f45158c, this.f45159d);
    }

    public a0 a(y yVar, com.mbridge.msdk.thrid.okhttp.internal.connection.g gVar, c cVar, com.mbridge.msdk.thrid.okhttp.internal.connection.c cVar2) throws IOException {
        if (this.f45160e < this.f45156a.size()) {
            this.f45167l++;
            if (this.f45158c != null && !this.f45159d.a(yVar.g())) {
                throw new IllegalStateException("network interceptor " + this.f45156a.get(this.f45160e - 1) + " must retain the same host and port");
            }
            if (this.f45158c != null && this.f45167l > 1) {
                throw new IllegalStateException("network interceptor " + this.f45156a.get(this.f45160e - 1) + " must call proceed() exactly once");
            }
            g gVar2 = new g(this.f45156a, gVar, cVar, cVar2, this.f45160e + 1, yVar, this.f45162g, this.f45163h, this.f45164i, this.f45165j, this.f45166k);
            t tVar = this.f45156a.get(this.f45160e);
            a0 a0VarA = tVar.a(gVar2);
            if (cVar != null && this.f45160e + 1 < this.f45156a.size() && gVar2.f45167l != 1) {
                throw new IllegalStateException("network interceptor " + tVar + " must call proceed() exactly once");
            }
            if (a0VarA != null) {
                if (a0VarA.d() != null) {
                    return a0VarA;
                }
                throw new IllegalStateException("interceptor " + tVar + " returned a response with no body");
            }
            throw new NullPointerException("interceptor " + tVar + " returned null");
        }
        throw new AssertionError();
    }
}
