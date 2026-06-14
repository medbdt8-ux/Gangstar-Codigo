package com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls;

import android.net.Uri;
import com.fyber.inneractive.sdk.player.exoplayer2.source.y;
import java.math.BigInteger;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.upstream.h f16753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.upstream.h f16754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f16755c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.playlist.a[] f16756d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.playlist.k f16757e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final y f16758f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f16759g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f16760h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public byte[] f16761i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.exoplayer2.source.g f16762j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.playlist.a f16763k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Uri f16764l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public byte[] f16765m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f16766n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public byte[] f16767o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.exoplayer2.trackselection.b f16768p;

    public f(com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.playlist.k kVar, com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.playlist.a[] aVarArr, b bVar, o oVar, List list) {
        this.f16757e = kVar;
        this.f16756d = aVarArr;
        this.f16755c = oVar;
        this.f16759g = list;
        com.fyber.inneractive.sdk.player.exoplayer2.o[] oVarArr = new com.fyber.inneractive.sdk.player.exoplayer2.o[aVarArr.length];
        int[] iArr = new int[aVarArr.length];
        for (int i10 = 0; i10 < aVarArr.length; i10++) {
            oVarArr[i10] = aVarArr[i10].f16845b;
            iArr[i10] = i10;
        }
        this.f16753a = bVar.f16743a.a();
        this.f16754b = bVar.f16743a.a();
        y yVar = new y(oVarArr);
        this.f16758f = yVar;
        this.f16768p = new e(yVar, iArr);
    }

    public final void a(Uri uri, String str, byte[] bArr) {
        byte[] byteArray = new BigInteger(str.toLowerCase(Locale.getDefault()).startsWith("0x") ? str.substring(2) : str, 16).toByteArray();
        byte[] bArr2 = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr2, (16 - byteArray.length) + length, byteArray.length - length);
        this.f16764l = uri;
        this.f16765m = bArr;
        this.f16766n = str;
        this.f16767o = bArr2;
    }
}
