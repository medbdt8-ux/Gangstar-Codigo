package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.util.q;
import com.vungle.ads.internal.protos.Sdk;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f22396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f22397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f22398c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f22399d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f22400e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f22401f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f22407l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public j f22409n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f22411p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f22412q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f22413r;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long[] f22402g = new long[0];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f22403h = new int[0];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f22404i = new int[0];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long[] f22405j = new long[0];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean[] f22406k = new boolean[0];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean[] f22408m = new boolean[0];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final q f22410o = new q();

    public void fillEncryptionData(l2.g gVar) throws IOException {
        gVar.readFully(this.f22410o.getData(), 0, this.f22410o.limit());
        this.f22410o.setPosition(0);
        this.f22411p = false;
    }

    public long getSamplePresentationTimeUs(int i10) {
        return this.f22405j[i10];
    }

    public void initEncryptionData(int i10) {
        this.f22410o.reset(i10);
        this.f22407l = true;
        this.f22411p = true;
    }

    public void initTables(int i10, int i11) {
        this.f22400e = i10;
        this.f22401f = i11;
        if (this.f22403h.length < i10) {
            this.f22402g = new long[i10];
            this.f22403h = new int[i10];
        }
        if (this.f22404i.length < i11) {
            int i12 = (i11 * Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) / 100;
            this.f22404i = new int[i12];
            this.f22405j = new long[i12];
            this.f22406k = new boolean[i12];
            this.f22408m = new boolean[i12];
        }
    }

    public void reset() {
        this.f22400e = 0;
        this.f22412q = 0L;
        this.f22413r = false;
        this.f22407l = false;
        this.f22411p = false;
        this.f22409n = null;
    }

    public boolean sampleHasSubsampleEncryptionTable(int i10) {
        return this.f22407l && this.f22408m[i10];
    }

    public void fillEncryptionData(q qVar) {
        qVar.readBytes(this.f22410o.getData(), 0, this.f22410o.limit());
        this.f22410o.setPosition(0);
        this.f22411p = false;
    }
}
