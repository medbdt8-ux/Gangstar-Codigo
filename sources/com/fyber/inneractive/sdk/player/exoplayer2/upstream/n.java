package com.fyber.inneractive.sdk.player.exoplayer2.upstream;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes5.dex */
public final class n implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f17985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f17986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f17987c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f17988d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h f17989e;

    public n(Context context, m mVar, h hVar) {
        hVar.getClass();
        this.f17985a = hVar;
        this.f17986b = new s(mVar);
        this.f17987c = new d(context, mVar);
        this.f17988d = new f(context, mVar);
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.h
    public final long a(k kVar) {
        if (this.f17989e != null) {
            throw new IllegalStateException();
        }
        String scheme = kVar.f17968a.getScheme();
        Uri uri = kVar.f17968a;
        int i10 = com.fyber.inneractive.sdk.player.exoplayer2.util.z.f18094a;
        String scheme2 = uri.getScheme();
        if (TextUtils.isEmpty(scheme2) || scheme2.equals("file")) {
            if (kVar.f17968a.getPath().startsWith("/android_asset/")) {
                this.f17989e = this.f17987c;
            } else {
                this.f17989e = this.f17986b;
            }
        } else if ("asset".equals(scheme)) {
            this.f17989e = this.f17987c;
        } else if ("content".equals(scheme)) {
            this.f17989e = this.f17988d;
        } else {
            this.f17989e = this.f17985a;
        }
        return this.f17989e.a(kVar);
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.h
    public final void close() {
        h hVar = this.f17989e;
        if (hVar != null) {
            try {
                hVar.close();
            } finally {
                this.f17989e = null;
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.h
    public final int read(byte[] bArr, int i10, int i11) {
        return this.f17989e.read(bArr, i10, i11);
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.h
    public final Uri a() {
        h hVar = this.f17989e;
        if (hVar == null) {
            return null;
        }
        return hVar.a();
    }
}
