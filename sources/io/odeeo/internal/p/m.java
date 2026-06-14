package io.odeeo.internal.p;

import androidx.annotation.Nullable;
import com.vungle.ads.internal.protos.Sdk;
import io.odeeo.internal.s0.x;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f73768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f73769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f73770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f73771d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f73772e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f73773f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f73779l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public l f73781n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f73783p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f73784q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f73785r;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long[] f73774g = new long[0];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f73775h = new int[0];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f73776i = new int[0];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long[] f73777j = new long[0];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean[] f73778k = new boolean[0];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean[] f73780m = new boolean[0];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final x f73782o = new x();

    public void fillEncryptionData(io.odeeo.internal.i.i iVar) throws IOException {
        iVar.readFully(this.f73782o.getData(), 0, this.f73782o.limit());
        this.f73782o.setPosition(0);
        this.f73783p = false;
    }

    public long getSamplePresentationTimeUs(int i10) {
        return this.f73777j[i10];
    }

    public void initEncryptionData(int i10) {
        this.f73782o.reset(i10);
        this.f73779l = true;
        this.f73783p = true;
    }

    public void initTables(int i10, int i11) {
        this.f73772e = i10;
        this.f73773f = i11;
        if (this.f73775h.length < i10) {
            this.f73774g = new long[i10];
            this.f73775h = new int[i10];
        }
        if (this.f73776i.length < i11) {
            int i12 = (i11 * Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) / 100;
            this.f73776i = new int[i12];
            this.f73777j = new long[i12];
            this.f73778k = new boolean[i12];
            this.f73780m = new boolean[i12];
        }
    }

    public void reset() {
        this.f73772e = 0;
        this.f73784q = 0L;
        this.f73785r = false;
        this.f73779l = false;
        this.f73783p = false;
        this.f73781n = null;
    }

    public boolean sampleHasSubsampleEncryptionTable(int i10) {
        return this.f73779l && this.f73780m[i10];
    }

    public void fillEncryptionData(x xVar) {
        xVar.readBytes(this.f73782o.getData(), 0, this.f73782o.limit());
        this.f73782o.setPosition(0);
        this.f73783p = false;
    }
}
