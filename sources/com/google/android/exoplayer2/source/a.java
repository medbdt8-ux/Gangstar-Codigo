package com.google.android.exoplayer2.source;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.drm.p;
import com.google.android.exoplayer2.s3;
import com.google.android.exoplayer2.source.d0;
import com.google.android.exoplayer2.source.w;
import com.google.android.exoplayer2.util.Assertions;
import i2.u1;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f23660a = new ArrayList(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashSet f23661b = new HashSet(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d0.a f23662c = new d0.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p.a f23663d = new p.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Looper f23664e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private s3 f23665f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private u1 f23666g;

    protected final p.a a(int i10, w.b bVar) {
        return this.f23663d.withParameters(i10, bVar);
    }

    @Override // com.google.android.exoplayer2.source.w
    public final void addDrmEventListener(Handler handler, com.google.android.exoplayer2.drm.p pVar) {
        Assertions.checkNotNull(handler);
        Assertions.checkNotNull(pVar);
        this.f23663d.addEventListener(handler, pVar);
    }

    @Override // com.google.android.exoplayer2.source.w
    public final void addEventListener(Handler handler, d0 d0Var) {
        Assertions.checkNotNull(handler);
        Assertions.checkNotNull(d0Var);
        this.f23662c.addEventListener(handler, d0Var);
    }

    protected final p.a b(w.b bVar) {
        return this.f23663d.withParameters(0, bVar);
    }

    protected final d0.a c(int i10, w.b bVar, long j10) {
        return this.f23662c.withParameters(i10, bVar, j10);
    }

    @Override // com.google.android.exoplayer2.source.w
    public abstract /* synthetic */ u createPeriod(w.b bVar, f3.b bVar2, long j10);

    protected final d0.a d(w.b bVar) {
        return this.f23662c.withParameters(0, bVar, 0L);
    }

    @Override // com.google.android.exoplayer2.source.w
    public final void disable(w.c cVar) {
        boolean zIsEmpty = this.f23661b.isEmpty();
        this.f23661b.remove(cVar);
        if (zIsEmpty || !this.f23661b.isEmpty()) {
            return;
        }
        e();
    }

    protected void e() {
    }

    @Override // com.google.android.exoplayer2.source.w
    public final void enable(w.c cVar) {
        Assertions.checkNotNull(this.f23664e);
        boolean zIsEmpty = this.f23661b.isEmpty();
        this.f23661b.add(cVar);
        if (zIsEmpty) {
            f();
        }
    }

    protected void f() {
    }

    protected final u1 g() {
        return (u1) Assertions.checkStateNotNull(this.f23666g);
    }

    @Override // com.google.android.exoplayer2.source.w
    @Nullable
    public /* bridge */ /* synthetic */ s3 getInitialTimeline() {
        return super.getInitialTimeline();
    }

    @Override // com.google.android.exoplayer2.source.w
    public abstract /* synthetic */ MediaItem getMediaItem();

    protected final boolean h() {
        return !this.f23661b.isEmpty();
    }

    protected abstract void i(f3.r rVar);

    @Override // com.google.android.exoplayer2.source.w
    public /* bridge */ /* synthetic */ boolean isSingleWindow() {
        return super.isSingleWindow();
    }

    protected final void j(s3 s3Var) {
        this.f23665f = s3Var;
        Iterator it = this.f23660a.iterator();
        while (it.hasNext()) {
            ((w.c) it.next()).onSourceInfoRefreshed(this, s3Var);
        }
    }

    @Override // com.google.android.exoplayer2.source.w
    public abstract /* synthetic */ void maybeThrowSourceInfoRefreshError() throws IOException;

    @Override // com.google.android.exoplayer2.source.w
    public final void prepareSource(w.c cVar, @Nullable f3.r rVar) {
        prepareSource(cVar, rVar, u1.f55202b);
    }

    @Override // com.google.android.exoplayer2.source.w
    public abstract /* synthetic */ void releasePeriod(u uVar);

    @Override // com.google.android.exoplayer2.source.w
    public final void releaseSource(w.c cVar) {
        this.f23660a.remove(cVar);
        if (!this.f23660a.isEmpty()) {
            disable(cVar);
            return;
        }
        this.f23664e = null;
        this.f23665f = null;
        this.f23666g = null;
        this.f23661b.clear();
        releaseSourceInternal();
    }

    protected abstract void releaseSourceInternal();

    @Override // com.google.android.exoplayer2.source.w
    public final void removeDrmEventListener(com.google.android.exoplayer2.drm.p pVar) {
        this.f23663d.removeEventListener(pVar);
    }

    @Override // com.google.android.exoplayer2.source.w
    public final void removeEventListener(d0 d0Var) {
        this.f23662c.removeEventListener(d0Var);
    }

    @Override // com.google.android.exoplayer2.source.w
    public final void prepareSource(w.c cVar, @Nullable f3.r rVar, u1 u1Var) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f23664e;
        Assertions.checkArgument(looper == null || looper == looperMyLooper);
        this.f23666g = u1Var;
        s3 s3Var = this.f23665f;
        this.f23660a.add(cVar);
        if (this.f23664e == null) {
            this.f23664e = looperMyLooper;
            this.f23661b.add(cVar);
            i(rVar);
        } else if (s3Var != null) {
            enable(cVar);
            cVar.onSourceInfoRefreshed(this, s3Var);
        }
    }
}
