package io.bidmachine.media3.exoplayer.source;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.exoplayer.drm.p;
import io.bidmachine.media3.exoplayer.source.h0;
import io.bidmachine.media3.exoplayer.source.z;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import r7.b2;

/* JADX INFO: loaded from: classes9.dex */
public abstract class a implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f60513a = new ArrayList(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashSet f60514b = new HashSet(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h0.a f60515c = new h0.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p.a f60516d = new p.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Looper f60517e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Timeline f60518f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b2 f60519g;

    protected final p.a a(int i10, z.b bVar) {
        return this.f60516d.withParameters(i10, bVar);
    }

    @Override // io.bidmachine.media3.exoplayer.source.z
    public final void addDrmEventListener(Handler handler, io.bidmachine.media3.exoplayer.drm.p pVar) {
        Assertions.checkNotNull(handler);
        Assertions.checkNotNull(pVar);
        this.f60516d.addEventListener(handler, pVar);
    }

    @Override // io.bidmachine.media3.exoplayer.source.z
    public final void addEventListener(Handler handler, h0 h0Var) {
        Assertions.checkNotNull(handler);
        Assertions.checkNotNull(h0Var);
        this.f60515c.addEventListener(handler, h0Var);
    }

    protected final p.a b(z.b bVar) {
        return this.f60516d.withParameters(0, bVar);
    }

    protected final h0.a c(int i10, z.b bVar) {
        return this.f60515c.withParameters(i10, bVar);
    }

    @Override // io.bidmachine.media3.exoplayer.source.z
    public /* bridge */ /* synthetic */ boolean canUpdateMediaItem(MediaItem mediaItem) {
        return super.canUpdateMediaItem(mediaItem);
    }

    @Override // io.bidmachine.media3.exoplayer.source.z
    public abstract /* synthetic */ y createPeriod(z.b bVar, c8.b bVar2, long j10);

    protected final h0.a d(z.b bVar) {
        return this.f60515c.withParameters(0, bVar);
    }

    @Override // io.bidmachine.media3.exoplayer.source.z
    public final void disable(z.c cVar) {
        boolean zIsEmpty = this.f60514b.isEmpty();
        this.f60514b.remove(cVar);
        if (zIsEmpty || !this.f60514b.isEmpty()) {
            return;
        }
        e();
    }

    protected void e() {
    }

    @Override // io.bidmachine.media3.exoplayer.source.z
    public final void enable(z.c cVar) {
        Assertions.checkNotNull(this.f60517e);
        boolean zIsEmpty = this.f60514b.isEmpty();
        this.f60514b.add(cVar);
        if (zIsEmpty) {
            f();
        }
    }

    protected void f() {
    }

    protected final b2 g() {
        return (b2) Assertions.checkStateNotNull(this.f60519g);
    }

    @Override // io.bidmachine.media3.exoplayer.source.z
    @Nullable
    public /* bridge */ /* synthetic */ Timeline getInitialTimeline() {
        return super.getInitialTimeline();
    }

    @Override // io.bidmachine.media3.exoplayer.source.z
    public abstract /* synthetic */ MediaItem getMediaItem();

    protected final boolean h() {
        return !this.f60514b.isEmpty();
    }

    protected abstract void i(p7.i iVar);

    @Override // io.bidmachine.media3.exoplayer.source.z
    public /* bridge */ /* synthetic */ boolean isSingleWindow() {
        return super.isSingleWindow();
    }

    protected final void j(Timeline timeline) {
        this.f60518f = timeline;
        Iterator it = this.f60513a.iterator();
        while (it.hasNext()) {
            ((z.c) it.next()).onSourceInfoRefreshed(this, timeline);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.source.z
    public abstract /* synthetic */ void maybeThrowSourceInfoRefreshError() throws IOException;

    @Override // io.bidmachine.media3.exoplayer.source.z
    public final void prepareSource(z.c cVar, @Nullable p7.i iVar) {
        prepareSource(cVar, iVar, b2.f82171d);
    }

    @Override // io.bidmachine.media3.exoplayer.source.z
    public abstract /* synthetic */ void releasePeriod(y yVar);

    @Override // io.bidmachine.media3.exoplayer.source.z
    public final void releaseSource(z.c cVar) {
        this.f60513a.remove(cVar);
        if (!this.f60513a.isEmpty()) {
            disable(cVar);
            return;
        }
        this.f60517e = null;
        this.f60518f = null;
        this.f60519g = null;
        this.f60514b.clear();
        releaseSourceInternal();
    }

    protected abstract void releaseSourceInternal();

    @Override // io.bidmachine.media3.exoplayer.source.z
    public final void removeDrmEventListener(io.bidmachine.media3.exoplayer.drm.p pVar) {
        this.f60516d.removeEventListener(pVar);
    }

    @Override // io.bidmachine.media3.exoplayer.source.z
    public final void removeEventListener(h0 h0Var) {
        this.f60515c.removeEventListener(h0Var);
    }

    @Override // io.bidmachine.media3.exoplayer.source.z
    public /* bridge */ /* synthetic */ void updateMediaItem(MediaItem mediaItem) {
        super.updateMediaItem(mediaItem);
    }

    @Override // io.bidmachine.media3.exoplayer.source.z
    public final void prepareSource(z.c cVar, @Nullable p7.i iVar, b2 b2Var) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f60517e;
        Assertions.checkArgument(looper == null || looper == looperMyLooper);
        this.f60519g = b2Var;
        Timeline timeline = this.f60518f;
        this.f60513a.add(cVar);
        if (this.f60517e == null) {
            this.f60517e = looperMyLooper;
            this.f60514b.add(cVar);
            i(iVar);
        } else if (timeline != null) {
            enable(cVar);
            cVar.onSourceInfoRefreshed(this, timeline);
        }
    }
}
