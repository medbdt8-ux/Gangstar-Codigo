package com.google.android.exoplayer2.source;

import android.os.Handler;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.drm.p;
import com.google.android.exoplayer2.s3;
import com.google.android.exoplayer2.source.d0;
import com.google.android.exoplayer2.source.w;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public abstract class e extends com.google.android.exoplayer2.source.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HashMap f23724h = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Handler f23725i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private f3.r f23726j;

    private final class a implements d0, com.google.android.exoplayer2.drm.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f23727a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private d0.a f23728b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private p.a f23729c;

        public a(Object obj) {
            this.f23728b = e.this.d(null);
            this.f23729c = e.this.b(null);
            this.f23727a = obj;
        }

        private boolean a(int i10, w.b bVar) {
            w.b bVarL;
            if (bVar != null) {
                bVarL = e.this.l(this.f23727a, bVar);
                if (bVarL == null) {
                    return false;
                }
            } else {
                bVarL = null;
            }
            int iN = e.this.n(this.f23727a, i10);
            d0.a aVar = this.f23728b;
            if (aVar.f23718a != iN || !Util.areEqual(aVar.f23719b, bVarL)) {
                this.f23728b = e.this.c(iN, bVarL, 0L);
            }
            p.a aVar2 = this.f23729c;
            if (aVar2.f21904a == iN && Util.areEqual(aVar2.f21905b, bVarL)) {
                return true;
            }
            this.f23729c = e.this.a(iN, bVarL);
            return true;
        }

        private t b(t tVar) {
            long jM = e.this.m(this.f23727a, tVar.f23886f);
            long jM2 = e.this.m(this.f23727a, tVar.f23887g);
            return (jM == tVar.f23886f && jM2 == tVar.f23887g) ? tVar : new t(tVar.f23881a, tVar.f23882b, tVar.f23883c, tVar.f23884d, tVar.f23885e, jM, jM2);
        }

        @Override // com.google.android.exoplayer2.source.d0
        public void onDownstreamFormatChanged(int i10, @Nullable w.b bVar, t tVar) {
            if (a(i10, bVar)) {
                this.f23728b.downstreamFormatChanged(b(tVar));
            }
        }

        @Override // com.google.android.exoplayer2.drm.p
        public void onDrmKeysLoaded(int i10, @Nullable w.b bVar) {
            if (a(i10, bVar)) {
                this.f23729c.drmKeysLoaded();
            }
        }

        @Override // com.google.android.exoplayer2.drm.p
        public void onDrmKeysRemoved(int i10, @Nullable w.b bVar) {
            if (a(i10, bVar)) {
                this.f23729c.drmKeysRemoved();
            }
        }

        @Override // com.google.android.exoplayer2.drm.p
        public void onDrmKeysRestored(int i10, @Nullable w.b bVar) {
            if (a(i10, bVar)) {
                this.f23729c.drmKeysRestored();
            }
        }

        @Override // com.google.android.exoplayer2.drm.p
        @Deprecated
        public /* bridge */ /* synthetic */ void onDrmSessionAcquired(int i10, @Nullable w.b bVar) {
            super.onDrmSessionAcquired(i10, bVar);
        }

        @Override // com.google.android.exoplayer2.drm.p
        public void onDrmSessionManagerError(int i10, @Nullable w.b bVar, Exception exc) {
            if (a(i10, bVar)) {
                this.f23729c.drmSessionManagerError(exc);
            }
        }

        @Override // com.google.android.exoplayer2.drm.p
        public void onDrmSessionReleased(int i10, @Nullable w.b bVar) {
            if (a(i10, bVar)) {
                this.f23729c.drmSessionReleased();
            }
        }

        @Override // com.google.android.exoplayer2.source.d0
        public void onLoadCanceled(int i10, @Nullable w.b bVar, LoadEventInfo loadEventInfo, t tVar) {
            if (a(i10, bVar)) {
                this.f23728b.loadCanceled(loadEventInfo, b(tVar));
            }
        }

        @Override // com.google.android.exoplayer2.source.d0
        public void onLoadCompleted(int i10, @Nullable w.b bVar, LoadEventInfo loadEventInfo, t tVar) {
            if (a(i10, bVar)) {
                this.f23728b.loadCompleted(loadEventInfo, b(tVar));
            }
        }

        @Override // com.google.android.exoplayer2.source.d0
        public void onLoadError(int i10, @Nullable w.b bVar, LoadEventInfo loadEventInfo, t tVar, IOException iOException, boolean z10) {
            if (a(i10, bVar)) {
                this.f23728b.loadError(loadEventInfo, b(tVar), iOException, z10);
            }
        }

        @Override // com.google.android.exoplayer2.source.d0
        public void onLoadStarted(int i10, @Nullable w.b bVar, LoadEventInfo loadEventInfo, t tVar) {
            if (a(i10, bVar)) {
                this.f23728b.loadStarted(loadEventInfo, b(tVar));
            }
        }

        @Override // com.google.android.exoplayer2.source.d0
        public void onUpstreamDiscarded(int i10, @Nullable w.b bVar, t tVar) {
            if (a(i10, bVar)) {
                this.f23728b.upstreamDiscarded(b(tVar));
            }
        }

        @Override // com.google.android.exoplayer2.drm.p
        public void onDrmSessionAcquired(int i10, @Nullable w.b bVar, int i11) {
            if (a(i10, bVar)) {
                this.f23729c.drmSessionAcquired(i11);
            }
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final w f23731a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final w.c f23732b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a f23733c;

        public b(w wVar, w.c cVar, com.google.android.exoplayer2.source.e.a aVar) {
            this.f23731a = wVar;
            this.f23732b = cVar;
            this.f23733c = aVar;
        }
    }

    protected e() {
    }

    @Override // com.google.android.exoplayer2.source.a, com.google.android.exoplayer2.source.w
    public abstract /* synthetic */ u createPeriod(w.b bVar, f3.b bVar2, long j10);

    @Override // com.google.android.exoplayer2.source.a
    protected void e() {
        for (b bVar : this.f23724h.values()) {
            bVar.f23731a.disable(bVar.f23732b);
        }
    }

    @Override // com.google.android.exoplayer2.source.a
    protected void f() {
        for (b bVar : this.f23724h.values()) {
            bVar.f23731a.enable(bVar.f23732b);
        }
    }

    @Override // com.google.android.exoplayer2.source.a, com.google.android.exoplayer2.source.w
    @Nullable
    public /* bridge */ /* synthetic */ s3 getInitialTimeline() {
        return super.getInitialTimeline();
    }

    @Override // com.google.android.exoplayer2.source.a, com.google.android.exoplayer2.source.w
    public abstract /* synthetic */ MediaItem getMediaItem();

    @Override // com.google.android.exoplayer2.source.a
    protected void i(f3.r rVar) {
        this.f23726j = rVar;
        this.f23725i = Util.createHandlerForCurrentLooper();
    }

    @Override // com.google.android.exoplayer2.source.a, com.google.android.exoplayer2.source.w
    public /* bridge */ /* synthetic */ boolean isSingleWindow() {
        return super.isSingleWindow();
    }

    protected abstract w.b l(Object obj, w.b bVar);

    protected long m(Object obj, long j10) {
        return j10;
    }

    @Override // com.google.android.exoplayer2.source.a, com.google.android.exoplayer2.source.w
    @CallSuper
    public void maybeThrowSourceInfoRefreshError() throws IOException {
        Iterator it = this.f23724h.values().iterator();
        while (it.hasNext()) {
            ((b) it.next()).f23731a.maybeThrowSourceInfoRefreshError();
        }
    }

    protected int n(Object obj, int i10) {
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public abstract void o(Object obj, w wVar, s3 s3Var);

    protected final void q(final Object obj, w wVar) {
        Assertions.checkArgument(!this.f23724h.containsKey(obj));
        w.c cVar = new w.c() { // from class: com.google.android.exoplayer2.source.d
            @Override // com.google.android.exoplayer2.source.w.c
            public final void onSourceInfoRefreshed(w wVar2, s3 s3Var) {
                this.f23716a.o(obj, wVar2, s3Var);
            }
        };
        a aVar = new a(obj);
        this.f23724h.put(obj, new b(wVar, cVar, aVar));
        wVar.addEventListener((Handler) Assertions.checkNotNull(this.f23725i), aVar);
        wVar.addDrmEventListener((Handler) Assertions.checkNotNull(this.f23725i), aVar);
        wVar.prepareSource(cVar, this.f23726j, g());
        if (h()) {
            return;
        }
        wVar.disable(cVar);
    }

    @Override // com.google.android.exoplayer2.source.a, com.google.android.exoplayer2.source.w
    public abstract /* synthetic */ void releasePeriod(u uVar);

    @Override // com.google.android.exoplayer2.source.a
    protected void releaseSourceInternal() {
        for (b bVar : this.f23724h.values()) {
            bVar.f23731a.releaseSource(bVar.f23732b);
            bVar.f23731a.removeEventListener(bVar.f23733c);
            bVar.f23731a.removeDrmEventListener(bVar.f23733c);
        }
        this.f23724h.clear();
    }
}
