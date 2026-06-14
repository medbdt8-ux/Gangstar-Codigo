package io.odeeo.internal.g;

/* JADX INFO: loaded from: classes10.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f72034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f72035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f72036c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f72037d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f72038e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f72039f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f72040g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f72041h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f72042i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f72043j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f72044k;

    public final void a(long j10, int i10) {
        this.f72043j += j10;
        this.f72044k += i10;
    }

    public void addVideoFrameProcessingOffset(long j10) {
        a(j10, 1);
    }

    public synchronized void ensureUpdated() {
    }

    public void merge(e eVar) {
        this.f72034a += eVar.f72034a;
        this.f72035b += eVar.f72035b;
        this.f72036c += eVar.f72036c;
        this.f72037d += eVar.f72037d;
        this.f72038e += eVar.f72038e;
        this.f72039f += eVar.f72039f;
        this.f72040g += eVar.f72040g;
        this.f72041h = Math.max(this.f72041h, eVar.f72041h);
        this.f72042i += eVar.f72042i;
        a(eVar.f72043j, eVar.f72044k);
    }
}
