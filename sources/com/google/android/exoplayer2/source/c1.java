package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.s3;
import com.google.android.exoplayer2.source.w;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c1 extends e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Void f23714l = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected final w f23715k;

    protected c1(w wVar) {
        this.f23715k = wVar;
    }

    @Override // com.google.android.exoplayer2.source.e, com.google.android.exoplayer2.source.a, com.google.android.exoplayer2.source.w
    public u createPeriod(w.b bVar, f3.b bVar2, long j10) {
        return this.f23715k.createPeriod(bVar, bVar2, j10);
    }

    @Override // com.google.android.exoplayer2.source.e, com.google.android.exoplayer2.source.a, com.google.android.exoplayer2.source.w
    @Nullable
    public s3 getInitialTimeline() {
        return this.f23715k.getInitialTimeline();
    }

    @Override // com.google.android.exoplayer2.source.e, com.google.android.exoplayer2.source.a, com.google.android.exoplayer2.source.w
    public MediaItem getMediaItem() {
        return this.f23715k.getMediaItem();
    }

    @Override // com.google.android.exoplayer2.source.e, com.google.android.exoplayer2.source.a
    protected final void i(f3.r rVar) {
        super.i(rVar);
        prepareSourceInternal();
    }

    @Override // com.google.android.exoplayer2.source.e, com.google.android.exoplayer2.source.a, com.google.android.exoplayer2.source.w
    public boolean isSingleWindow() {
        return this.f23715k.isSingleWindow();
    }

    protected void prepareSourceInternal() {
        z();
    }

    protected w.b r(w.b bVar) {
        return bVar;
    }

    @Override // com.google.android.exoplayer2.source.e, com.google.android.exoplayer2.source.a, com.google.android.exoplayer2.source.w
    public void releasePeriod(u uVar) {
        this.f23715k.releasePeriod(uVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.source.e
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final w.b l(Void r12, w.b bVar) {
        return r(bVar);
    }

    protected long t(long j10) {
        return j10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.source.e
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public final long m(Void r12, long j10) {
        return t(j10);
    }

    protected int v(int i10) {
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.source.e
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public final int n(Void r12, int i10) {
        return v(i10);
    }

    protected abstract void x(s3 s3Var);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.source.e
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public final void o(Void r12, w wVar, s3 s3Var) {
        x(s3Var);
    }

    protected final void z() {
        q(f23714l, this.f23715k);
    }
}
