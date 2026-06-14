package io.bidmachine.media3.extractor.mp4;

import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.media3.common.util.v;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f62071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f62072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f62073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f62074d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f62075e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f62076f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f62082l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public n f62084n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f62086p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f62087q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f62088r;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long[] f62077g = new long[0];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f62078h = new int[0];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f62079i = new int[0];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long[] f62080j = new long[0];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean[] f62081k = new boolean[0];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean[] f62083m = new boolean[0];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final v f62085o = new v();

    public void fillEncryptionData(e8.f fVar) throws IOException {
        fVar.readFully(this.f62085o.getData(), 0, this.f62085o.limit());
        this.f62085o.setPosition(0);
        this.f62086p = false;
    }

    public long getSamplePresentationTimeUs(int i10) {
        return this.f62080j[i10];
    }

    public void initEncryptionData(int i10) {
        this.f62085o.reset(i10);
        this.f62082l = true;
        this.f62086p = true;
    }

    public void initTables(int i10, int i11) {
        this.f62075e = i10;
        this.f62076f = i11;
        if (this.f62078h.length < i10) {
            this.f62077g = new long[i10];
            this.f62078h = new int[i10];
        }
        if (this.f62079i.length < i11) {
            int i12 = (i11 * Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) / 100;
            this.f62079i = new int[i12];
            this.f62080j = new long[i12];
            this.f62081k = new boolean[i12];
            this.f62083m = new boolean[i12];
        }
    }

    public void reset() {
        this.f62075e = 0;
        this.f62087q = 0L;
        this.f62088r = false;
        this.f62082l = false;
        this.f62086p = false;
        this.f62084n = null;
    }

    public boolean sampleHasSubsampleEncryptionTable(int i10) {
        return this.f62082l && this.f62083m[i10];
    }

    public void fillEncryptionData(v vVar) {
        vVar.readBytes(this.f62085o.getData(), 0, this.f62085o.limit());
        this.f62085o.setPosition(0);
        this.f62086p = false;
    }
}
