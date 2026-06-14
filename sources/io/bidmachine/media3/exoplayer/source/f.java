package io.bidmachine.media3.exoplayer.source;

import android.os.Handler;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.drm.p;
import io.bidmachine.media3.exoplayer.source.h0;
import io.bidmachine.media3.exoplayer.source.z;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public abstract class f extends io.bidmachine.media3.exoplayer.source.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HashMap f60594h = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Handler f60595i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private p7.i f60596j;

    private final class a implements h0, io.bidmachine.media3.exoplayer.drm.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f60597a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private h0.a f60598b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private p.a f60599c;

        public a(Object obj) {
            this.f60598b = f.this.d(null);
            this.f60599c = f.this.b(null);
            this.f60597a = obj;
        }

        private boolean a(int i10, z.b bVar) {
            z.b bVarL;
            if (bVar != null) {
                bVarL = f.this.l(this.f60597a, bVar);
                if (bVarL == null) {
                    return false;
                }
            } else {
                bVarL = null;
            }
            int iN = f.this.n(this.f60597a, i10);
            h0.a aVar = this.f60598b;
            if (aVar.f60619a != iN || !Objects.equals(aVar.f60620b, bVarL)) {
                this.f60598b = f.this.c(iN, bVarL);
            }
            p.a aVar2 = this.f60599c;
            if (aVar2.f59320a == iN && Objects.equals(aVar2.f59321b, bVarL)) {
                return true;
            }
            this.f60599c = f.this.a(iN, bVarL);
            return true;
        }

        private x b(x xVar, z.b bVar) {
            long jM = f.this.m(this.f60597a, xVar.f60794f, bVar);
            long jM2 = f.this.m(this.f60597a, xVar.f60795g, bVar);
            return (jM == xVar.f60794f && jM2 == xVar.f60795g) ? xVar : new x(xVar.f60789a, xVar.f60790b, xVar.f60791c, xVar.f60792d, xVar.f60793e, jM, jM2);
        }

        @Override // io.bidmachine.media3.exoplayer.source.h0
        public void onDownstreamFormatChanged(int i10, @Nullable z.b bVar, x xVar) {
            if (a(i10, bVar)) {
                this.f60598b.downstreamFormatChanged(b(xVar, bVar));
            }
        }

        @Override // io.bidmachine.media3.exoplayer.drm.p
        public void onDrmKeysLoaded(int i10, @Nullable z.b bVar) {
            if (a(i10, bVar)) {
                this.f60599c.drmKeysLoaded();
            }
        }

        @Override // io.bidmachine.media3.exoplayer.drm.p
        public void onDrmKeysRemoved(int i10, @Nullable z.b bVar) {
            if (a(i10, bVar)) {
                this.f60599c.drmKeysRemoved();
            }
        }

        @Override // io.bidmachine.media3.exoplayer.drm.p
        public void onDrmKeysRestored(int i10, @Nullable z.b bVar) {
            if (a(i10, bVar)) {
                this.f60599c.drmKeysRestored();
            }
        }

        @Override // io.bidmachine.media3.exoplayer.drm.p
        public void onDrmSessionAcquired(int i10, @Nullable z.b bVar, int i11) {
            if (a(i10, bVar)) {
                this.f60599c.drmSessionAcquired(i11);
            }
        }

        @Override // io.bidmachine.media3.exoplayer.drm.p
        public void onDrmSessionManagerError(int i10, @Nullable z.b bVar, Exception exc) {
            if (a(i10, bVar)) {
                this.f60599c.drmSessionManagerError(exc);
            }
        }

        @Override // io.bidmachine.media3.exoplayer.drm.p
        public void onDrmSessionReleased(int i10, @Nullable z.b bVar) {
            if (a(i10, bVar)) {
                this.f60599c.drmSessionReleased();
            }
        }

        @Override // io.bidmachine.media3.exoplayer.source.h0
        public void onLoadCanceled(int i10, @Nullable z.b bVar, LoadEventInfo loadEventInfo, x xVar) {
            if (a(i10, bVar)) {
                this.f60598b.loadCanceled(loadEventInfo, b(xVar, bVar));
            }
        }

        @Override // io.bidmachine.media3.exoplayer.source.h0
        public void onLoadCompleted(int i10, @Nullable z.b bVar, LoadEventInfo loadEventInfo, x xVar) {
            if (a(i10, bVar)) {
                this.f60598b.loadCompleted(loadEventInfo, b(xVar, bVar));
            }
        }

        @Override // io.bidmachine.media3.exoplayer.source.h0
        public void onLoadError(int i10, @Nullable z.b bVar, LoadEventInfo loadEventInfo, x xVar, IOException iOException, boolean z10) {
            if (a(i10, bVar)) {
                this.f60598b.loadError(loadEventInfo, b(xVar, bVar), iOException, z10);
            }
        }

        @Override // io.bidmachine.media3.exoplayer.source.h0
        public void onLoadStarted(int i10, @Nullable z.b bVar, LoadEventInfo loadEventInfo, x xVar, int i11) {
            if (a(i10, bVar)) {
                this.f60598b.loadStarted(loadEventInfo, b(xVar, bVar), i11);
            }
        }

        @Override // io.bidmachine.media3.exoplayer.source.h0
        public void onUpstreamDiscarded(int i10, @Nullable z.b bVar, x xVar) {
            if (a(i10, bVar)) {
                this.f60598b.upstreamDiscarded(b(xVar, bVar));
            }
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final z f60601a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final z.c f60602b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a f60603c;

        public b(z zVar, z.c cVar, io.bidmachine.media3.exoplayer.source.f.a aVar) {
            this.f60601a = zVar;
            this.f60602b = cVar;
            this.f60603c = aVar;
        }
    }

    protected f() {
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public /* bridge */ /* synthetic */ boolean canUpdateMediaItem(MediaItem mediaItem) {
        return super.canUpdateMediaItem(mediaItem);
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public abstract /* synthetic */ y createPeriod(z.b bVar, c8.b bVar2, long j10);

    @Override // io.bidmachine.media3.exoplayer.source.a
    protected void e() {
        for (b bVar : this.f60594h.values()) {
            bVar.f60601a.disable(bVar.f60602b);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.source.a
    protected void f() {
        for (b bVar : this.f60594h.values()) {
            bVar.f60601a.enable(bVar.f60602b);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    @Nullable
    public /* bridge */ /* synthetic */ Timeline getInitialTimeline() {
        return super.getInitialTimeline();
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public abstract /* synthetic */ MediaItem getMediaItem();

    @Override // io.bidmachine.media3.exoplayer.source.a
    protected void i(p7.i iVar) {
        this.f60596j = iVar;
        this.f60595i = Util.createHandlerForCurrentLooper();
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public /* bridge */ /* synthetic */ boolean isSingleWindow() {
        return super.isSingleWindow();
    }

    protected abstract z.b l(Object obj, z.b bVar);

    protected long m(Object obj, long j10, z.b bVar) {
        return j10;
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    @CallSuper
    public void maybeThrowSourceInfoRefreshError() throws IOException {
        Iterator it = this.f60594h.values().iterator();
        while (it.hasNext()) {
            ((b) it.next()).f60601a.maybeThrowSourceInfoRefreshError();
        }
    }

    protected int n(Object obj, int i10) {
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public abstract void o(Object obj, z zVar, Timeline timeline);

    protected final void q(final Object obj, z zVar) {
        Assertions.checkArgument(!this.f60594h.containsKey(obj));
        z.c cVar = new z.c() { // from class: io.bidmachine.media3.exoplayer.source.e
            @Override // io.bidmachine.media3.exoplayer.source.z.c
            public final void onSourceInfoRefreshed(z zVar2, Timeline timeline) {
                this.f60586a.o(obj, zVar2, timeline);
            }
        };
        a aVar = new a(obj);
        this.f60594h.put(obj, new b(zVar, cVar, aVar));
        zVar.addEventListener((Handler) Assertions.checkNotNull(this.f60595i), aVar);
        zVar.addDrmEventListener((Handler) Assertions.checkNotNull(this.f60595i), aVar);
        zVar.prepareSource(cVar, this.f60596j, g());
        if (h()) {
            return;
        }
        zVar.disable(cVar);
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public abstract /* synthetic */ void releasePeriod(y yVar);

    @Override // io.bidmachine.media3.exoplayer.source.a
    protected void releaseSourceInternal() {
        for (b bVar : this.f60594h.values()) {
            bVar.f60601a.releaseSource(bVar.f60602b);
            bVar.f60601a.removeEventListener(bVar.f60603c);
            bVar.f60601a.removeDrmEventListener(bVar.f60603c);
        }
        this.f60594h.clear();
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public /* bridge */ /* synthetic */ void updateMediaItem(MediaItem mediaItem) {
        super.updateMediaItem(mediaItem);
    }
}
