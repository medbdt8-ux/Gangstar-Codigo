package io.bidmachine.media3.exoplayer.hls.playlist;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import androidx.work.WorkRequest;
import c8.d;
import com.google.common.collect.Iterables;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.datasource.DataSpec;
import io.bidmachine.media3.datasource.HttpDataSource;
import io.bidmachine.media3.exoplayer.hls.f;
import io.bidmachine.media3.exoplayer.hls.playlist.HlsMultivariantPlaylist;
import io.bidmachine.media3.exoplayer.hls.playlist.HlsPlaylistParser;
import io.bidmachine.media3.exoplayer.hls.playlist.HlsPlaylistTracker;
import io.bidmachine.media3.exoplayer.hls.playlist.c;
import io.bidmachine.media3.exoplayer.source.LoadEventInfo;
import io.bidmachine.media3.exoplayer.source.h0;
import io.bidmachine.media3.exoplayer.source.x;
import io.bidmachine.media3.exoplayer.upstream.Loader;
import io.bidmachine.media3.exoplayer.upstream.ParsingLoadable;
import io.bidmachine.media3.exoplayer.upstream.d;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import v7.e;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements HlsPlaylistTracker, Loader.b {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final HlsPlaylistTracker.a f59709r = new HlsPlaylistTracker.a() { // from class: v7.b
        @Override // io.bidmachine.media3.exoplayer.hls.playlist.HlsPlaylistTracker.a
        public final HlsPlaylistTracker createTracker(f fVar, io.bidmachine.media3.exoplayer.upstream.d dVar, e eVar, c8.c cVar) {
            return new io.bidmachine.media3.exoplayer.hls.playlist.a(fVar, dVar, eVar, cVar);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f59710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f59711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f59712c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashMap f59713e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final CopyOnWriteArrayList f59714f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final double f59715g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final c8.c f59716h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private h0.a f59717i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Loader f59718j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Handler f59719k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private HlsPlaylistTracker.c f59720l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private HlsMultivariantPlaylist f59721m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Uri f59722n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private io.bidmachine.media3.exoplayer.hls.playlist.c f59723o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f59724p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f59725q;

    private class b implements HlsPlaylistTracker.b {
        private b() {
        }

        @Override // io.bidmachine.media3.exoplayer.hls.playlist.HlsPlaylistTracker.b
        public void onPlaylistChanged() {
            a.this.f59714f.remove(this);
        }

        @Override // io.bidmachine.media3.exoplayer.hls.playlist.HlsPlaylistTracker.b
        public boolean onPlaylistError(Uri uri, d.c cVar, boolean z10) {
            c cVar2;
            if (a.this.f59723o == null) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                List list = ((HlsMultivariantPlaylist) Util.castNonNull(a.this.f59721m)).f59642e;
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    c cVar3 = (c) a.this.f59713e.get(((HlsMultivariantPlaylist.Variant) list.get(i11)).f59651a);
                    if (cVar3 != null && jElapsedRealtime < cVar3.f59734i) {
                        i10++;
                    }
                }
                d.b fallbackSelectionFor = a.this.f59712c.getFallbackSelectionFor(new d.a(1, 0, a.this.f59721m.f59642e.size(), i10), cVar);
                if (fallbackSelectionFor != null && fallbackSelectionFor.f61067a == 2 && (cVar2 = (c) a.this.f59713e.get(uri)) != null) {
                    cVar2.h(fallbackSelectionFor.f61068b);
                }
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class c implements Loader.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Uri f59727a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Loader f59728b = new Loader("DefaultHlsPlaylistTracker:MediaPlaylist");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final io.bidmachine.media3.datasource.a f59729c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private io.bidmachine.media3.exoplayer.hls.playlist.c f59730e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f59731f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f59732g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f59733h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f59734i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f59735j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private IOException f59736k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f59737l;

        public c(Uri uri) {
            this.f59727a = uri;
            this.f59729c = a.this.f59710a.createDataSource(4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean h(long j10) {
            this.f59734i = SystemClock.elapsedRealtime() + j10;
            return this.f59727a.equals(a.this.f59722n) && !a.this.y();
        }

        private Uri i() {
            io.bidmachine.media3.exoplayer.hls.playlist.c cVar = this.f59730e;
            if (cVar != null) {
                c.h hVar = cVar.f59759v;
                if (hVar.f59797a != -9223372036854775807L || hVar.f59801e) {
                    Uri.Builder builderBuildUpon = this.f59727a.buildUpon();
                    io.bidmachine.media3.exoplayer.hls.playlist.c cVar2 = this.f59730e;
                    if (cVar2.f59759v.f59801e) {
                        builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(cVar2.f59748k + ((long) cVar2.f59755r.size())));
                        io.bidmachine.media3.exoplayer.hls.playlist.c cVar3 = this.f59730e;
                        if (cVar3.f59751n != -9223372036854775807L) {
                            List list = cVar3.f59756s;
                            int size = list.size();
                            if (!list.isEmpty() && ((c.d) Iterables.getLast(list)).f59780n) {
                                size--;
                            }
                            builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                        }
                    }
                    c.h hVar2 = this.f59730e.f59759v;
                    if (hVar2.f59797a != -9223372036854775807L) {
                        builderBuildUpon.appendQueryParameter("_HLS_skip", hVar2.f59798b ? "v2" : "YES");
                    }
                    return builderBuildUpon.build();
                }
            }
            return this.f59727a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void j(Uri uri) {
            this.f59735j = false;
            k(uri);
        }

        private void k(Uri uri) {
            ParsingLoadable.a aVarCreatePlaylistParser = a.this.f59711b.createPlaylistParser(a.this.f59721m, this.f59730e);
            DataSpec dataSpecBuild = new DataSpec.b().setUri(uri).setFlags(1).build();
            if (a.this.f59716h != null) {
                d.a objectType = new d.a(a.this.f59716h, "h").setObjectType("m");
                if (a.this.f59723o != null) {
                    objectType.setIsLive(true ^ a.this.f59723o.f59752o);
                }
                dataSpecBuild = objectType.createCmcdData().a(dataSpecBuild);
            }
            ParsingLoadable parsingLoadable = new ParsingLoadable(this.f59729c, dataSpecBuild, 4, aVarCreatePlaylistParser);
            this.f59728b.startLoading(parsingLoadable, this, a.this.f59712c.getMinimumLoadableRetryCount(parsingLoadable.f61050c));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void l(final Uri uri) {
            this.f59734i = 0L;
            if (this.f59735j || this.f59728b.isLoading() || this.f59728b.hasFatalError()) {
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime >= this.f59733h) {
                k(uri);
            } else {
                this.f59735j = true;
                a.this.f59719k.postDelayed(new Runnable() { // from class: io.bidmachine.media3.exoplayer.hls.playlist.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f59739a.j(uri);
                    }
                }, this.f59733h - jElapsedRealtime);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void m(io.bidmachine.media3.exoplayer.hls.playlist.c cVar, LoadEventInfo loadEventInfo) {
            boolean z10;
            io.bidmachine.media3.exoplayer.hls.playlist.c cVar2 = this.f59730e;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.f59731f = jElapsedRealtime;
            io.bidmachine.media3.exoplayer.hls.playlist.c cVarS = a.this.s(cVar2, cVar);
            this.f59730e = cVarS;
            IOException playlistStuckException = null;
            if (cVarS != cVar2) {
                this.f59736k = null;
                this.f59732g = jElapsedRealtime;
                a.this.B(this.f59727a, cVarS);
            } else if (!cVarS.f59752o) {
                if (cVar.f59748k + ((long) cVar.f59755r.size()) < this.f59730e.f59748k) {
                    playlistStuckException = new HlsPlaylistTracker.PlaylistResetException(this.f59727a);
                    z10 = true;
                } else {
                    z10 = false;
                    if (jElapsedRealtime - this.f59732g > Util.usToMs(r13.f59750m) * a.this.f59715g) {
                        playlistStuckException = new HlsPlaylistTracker.PlaylistStuckException(this.f59727a);
                    }
                }
                if (playlistStuckException != null) {
                    this.f59736k = playlistStuckException;
                    a.this.A(this.f59727a, new d.c(loadEventInfo, new x(4), playlistStuckException, 1), z10);
                }
            }
            io.bidmachine.media3.exoplayer.hls.playlist.c cVar3 = this.f59730e;
            this.f59733h = (jElapsedRealtime + Util.usToMs(!cVar3.f59759v.f59801e ? cVar3 != cVar2 ? cVar3.f59750m : cVar3.f59750m / 2 : 0L)) - loadEventInfo.f60446f;
            if (this.f59730e.f59752o) {
                return;
            }
            if (this.f59727a.equals(a.this.f59722n) || this.f59737l) {
                l(i());
            }
        }

        @Nullable
        public io.bidmachine.media3.exoplayer.hls.playlist.c getPlaylistSnapshot() {
            return this.f59730e;
        }

        public boolean isActiveForPlayback() {
            return this.f59737l;
        }

        public boolean isSnapshotValid() {
            int i10;
            if (this.f59730e == null) {
                return false;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long jMax = Math.max(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, Util.usToMs(this.f59730e.f59758u));
            io.bidmachine.media3.exoplayer.hls.playlist.c cVar = this.f59730e;
            return cVar.f59752o || (i10 = cVar.f59741d) == 2 || i10 == 1 || this.f59731f + jMax > jElapsedRealtime;
        }

        public void loadPlaylist(boolean z10) {
            l(z10 ? i() : this.f59727a);
        }

        public void maybeThrowPlaylistRefreshError() throws IOException {
            this.f59728b.maybeThrowError();
            IOException iOException = this.f59736k;
            if (iOException != null) {
                throw iOException;
            }
        }

        public void release() {
            this.f59728b.release();
        }

        public void setActiveForPlayback(boolean z10) {
            this.f59737l = z10;
        }

        @Override // io.bidmachine.media3.exoplayer.upstream.Loader.b
        public void onLoadCanceled(ParsingLoadable<v7.d> parsingLoadable, long j10, long j11, boolean z10) {
            LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.f61048a, parsingLoadable.f61049b, parsingLoadable.getUri(), parsingLoadable.getResponseHeaders(), j10, j11, parsingLoadable.bytesLoaded());
            a.this.f59712c.onLoadTaskConcluded(parsingLoadable.f61048a);
            a.this.f59717i.loadCanceled(loadEventInfo, 4);
        }

        @Override // io.bidmachine.media3.exoplayer.upstream.Loader.b
        public void onLoadCompleted(ParsingLoadable<v7.d> parsingLoadable, long j10, long j11) {
            v7.d result = parsingLoadable.getResult();
            LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.f61048a, parsingLoadable.f61049b, parsingLoadable.getUri(), parsingLoadable.getResponseHeaders(), j10, j11, parsingLoadable.bytesLoaded());
            if (result instanceof io.bidmachine.media3.exoplayer.hls.playlist.c) {
                m((io.bidmachine.media3.exoplayer.hls.playlist.c) result, loadEventInfo);
                a.this.f59717i.loadCompleted(loadEventInfo, 4);
            } else {
                this.f59736k = ParserException.createForMalformedManifest("Loaded playlist has unexpected type.", null);
                a.this.f59717i.loadError(loadEventInfo, 4, this.f59736k, true);
            }
            a.this.f59712c.onLoadTaskConcluded(parsingLoadable.f61048a);
        }

        @Override // io.bidmachine.media3.exoplayer.upstream.Loader.b
        public Loader.c onLoadError(ParsingLoadable<v7.d> parsingLoadable, long j10, long j11, IOException iOException, int i10) {
            Loader.c cVarCreateRetryAction;
            LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.f61048a, parsingLoadable.f61049b, parsingLoadable.getUri(), parsingLoadable.getResponseHeaders(), j10, j11, parsingLoadable.bytesLoaded());
            boolean z10 = iOException instanceof HlsPlaylistParser.DeltaUpdateException;
            if ((parsingLoadable.getUri().getQueryParameter("_HLS_msn") != null) || z10) {
                int i11 = iOException instanceof HttpDataSource.InvalidResponseCodeException ? ((HttpDataSource.InvalidResponseCodeException) iOException).responseCode : Integer.MAX_VALUE;
                if (z10 || i11 == 400 || i11 == 503) {
                    this.f59733h = SystemClock.elapsedRealtime();
                    loadPlaylist(false);
                    ((h0.a) Util.castNonNull(a.this.f59717i)).loadError(loadEventInfo, parsingLoadable.f61050c, iOException, true);
                    return Loader.f61030f;
                }
            }
            d.c cVar = new d.c(loadEventInfo, new x(parsingLoadable.f61050c), iOException, i10);
            if (a.this.A(this.f59727a, cVar, false)) {
                long retryDelayMsFor = a.this.f59712c.getRetryDelayMsFor(cVar);
                cVarCreateRetryAction = retryDelayMsFor != -9223372036854775807L ? Loader.createRetryAction(false, retryDelayMsFor) : Loader.f61031g;
            } else {
                cVarCreateRetryAction = Loader.f61030f;
            }
            boolean zIsRetry = cVarCreateRetryAction.isRetry();
            a.this.f59717i.loadError(loadEventInfo, parsingLoadable.f61050c, iOException, !zIsRetry);
            if (!zIsRetry) {
                a.this.f59712c.onLoadTaskConcluded(parsingLoadable.f61048a);
            }
            return cVarCreateRetryAction;
        }

        @Override // io.bidmachine.media3.exoplayer.upstream.Loader.b
        public void onLoadStarted(ParsingLoadable<v7.d> parsingLoadable, long j10, long j11, int i10) {
            a.this.f59717i.loadStarted(i10 == 0 ? new LoadEventInfo(parsingLoadable.f61048a, parsingLoadable.f61049b, j10) : new LoadEventInfo(parsingLoadable.f61048a, parsingLoadable.f61049b, parsingLoadable.getUri(), parsingLoadable.getResponseHeaders(), j10, j11, parsingLoadable.bytesLoaded()), parsingLoadable.f61050c, i10);
        }
    }

    public a(f fVar, io.bidmachine.media3.exoplayer.upstream.d dVar, e eVar, @Nullable c8.c cVar) {
        this(fVar, dVar, eVar, cVar, 3.5d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A(Uri uri, d.c cVar, boolean z10) {
        Iterator it = this.f59714f.iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            z11 |= !((HlsPlaylistTracker.b) it.next()).onPlaylistError(uri, cVar, z10);
        }
        return z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B(Uri uri, io.bidmachine.media3.exoplayer.hls.playlist.c cVar) {
        if (uri.equals(this.f59722n)) {
            if (this.f59723o == null) {
                this.f59724p = !cVar.f59752o;
                this.f59725q = cVar.f59745h;
            }
            this.f59723o = cVar;
            this.f59720l.onPrimaryPlaylistRefreshed(cVar);
        }
        Iterator it = this.f59714f.iterator();
        while (it.hasNext()) {
            ((HlsPlaylistTracker.b) it.next()).onPlaylistChanged();
        }
    }

    private void q(List list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Uri uri = (Uri) list.get(i10);
            this.f59713e.put(uri, new c(uri));
        }
    }

    private static c.f r(io.bidmachine.media3.exoplayer.hls.playlist.c cVar, io.bidmachine.media3.exoplayer.hls.playlist.c cVar2) {
        int i10 = (int) (cVar2.f59748k - cVar.f59748k);
        List list = cVar.f59755r;
        if (i10 < list.size()) {
            return (c.f) list.get(i10);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public io.bidmachine.media3.exoplayer.hls.playlist.c s(io.bidmachine.media3.exoplayer.hls.playlist.c cVar, io.bidmachine.media3.exoplayer.hls.playlist.c cVar2) {
        return !cVar2.isNewerThan(cVar) ? cVar2.f59752o ? cVar.copyWithEndTag() : cVar : cVar2.copyWith(u(cVar, cVar2), t(cVar, cVar2));
    }

    private int t(io.bidmachine.media3.exoplayer.hls.playlist.c cVar, io.bidmachine.media3.exoplayer.hls.playlist.c cVar2) {
        c.f fVarR;
        if (cVar2.f59746i) {
            return cVar2.f59747j;
        }
        io.bidmachine.media3.exoplayer.hls.playlist.c cVar3 = this.f59723o;
        int i10 = cVar3 != null ? cVar3.f59747j : 0;
        return (cVar == null || (fVarR = r(cVar, cVar2)) == null) ? i10 : (cVar.f59747j + fVarR.f59789e) - ((c.f) cVar2.f59755r.get(0)).f59789e;
    }

    private long u(io.bidmachine.media3.exoplayer.hls.playlist.c cVar, io.bidmachine.media3.exoplayer.hls.playlist.c cVar2) {
        if (cVar2.f59753p) {
            return cVar2.f59745h;
        }
        io.bidmachine.media3.exoplayer.hls.playlist.c cVar3 = this.f59723o;
        long j10 = cVar3 != null ? cVar3.f59745h : 0L;
        if (cVar == null) {
            return j10;
        }
        int size = cVar.f59755r.size();
        c.f fVarR = r(cVar, cVar2);
        return fVarR != null ? cVar.f59745h + fVarR.f59790f : ((long) size) == cVar2.f59748k - cVar.f59748k ? cVar.getEndTimeUs() : j10;
    }

    private Uri v(Uri uri) {
        c.e eVar;
        io.bidmachine.media3.exoplayer.hls.playlist.c cVar = this.f59723o;
        if (cVar == null || !cVar.f59759v.f59801e || (eVar = (c.e) cVar.f59757t.get(uri)) == null) {
            return uri;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(eVar.f59782b));
        int i10 = eVar.f59783c;
        if (i10 != -1) {
            builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(i10));
        }
        return builderBuildUpon.build();
    }

    private boolean w(Uri uri) {
        List list = this.f59721m.f59642e;
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (uri.equals(((HlsMultivariantPlaylist.Variant) list.get(i10)).f59651a)) {
                return true;
            }
        }
        return false;
    }

    private void x(Uri uri) {
        c cVar = (c) this.f59713e.get(uri);
        io.bidmachine.media3.exoplayer.hls.playlist.c playlistSnapshot = cVar.getPlaylistSnapshot();
        if (cVar.isActiveForPlayback()) {
            return;
        }
        cVar.setActiveForPlayback(true);
        if (playlistSnapshot == null || playlistSnapshot.f59752o) {
            return;
        }
        cVar.loadPlaylist(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean y() {
        List list = this.f59721m.f59642e;
        int size = list.size();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        for (int i10 = 0; i10 < size; i10++) {
            c cVar = (c) Assertions.checkNotNull((c) this.f59713e.get(((HlsMultivariantPlaylist.Variant) list.get(i10)).f59651a));
            if (jElapsedRealtime > cVar.f59734i) {
                Uri uri = cVar.f59727a;
                this.f59722n = uri;
                cVar.l(v(uri));
                return true;
            }
        }
        return false;
    }

    private void z(Uri uri) {
        if (uri.equals(this.f59722n) || !w(uri)) {
            return;
        }
        io.bidmachine.media3.exoplayer.hls.playlist.c cVar = this.f59723o;
        if (cVar == null || !cVar.f59752o) {
            this.f59722n = uri;
            c cVar2 = (c) this.f59713e.get(uri);
            io.bidmachine.media3.exoplayer.hls.playlist.c cVar3 = cVar2.f59730e;
            if (cVar3 == null || !cVar3.f59752o) {
                cVar2.l(v(uri));
            } else {
                this.f59723o = cVar3;
                this.f59720l.onPrimaryPlaylistRefreshed(cVar3);
            }
        }
    }

    @Override // io.bidmachine.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    public void addListener(HlsPlaylistTracker.b bVar) {
        Assertions.checkNotNull(bVar);
        this.f59714f.add(bVar);
    }

    @Override // io.bidmachine.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    public void deactivatePlaylistForPlayback(Uri uri) {
        c cVar = (c) this.f59713e.get(uri);
        if (cVar != null) {
            cVar.setActiveForPlayback(false);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    public boolean excludeMediaPlaylist(Uri uri, long j10) {
        if (((c) this.f59713e.get(uri)) != null) {
            return !r2.h(j10);
        }
        return false;
    }

    @Override // io.bidmachine.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    public long getInitialStartTimeUs() {
        return this.f59725q;
    }

    @Override // io.bidmachine.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    @Nullable
    public HlsMultivariantPlaylist getMultivariantPlaylist() {
        return this.f59721m;
    }

    @Override // io.bidmachine.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    @Nullable
    public io.bidmachine.media3.exoplayer.hls.playlist.c getPlaylistSnapshot(Uri uri, boolean z10) {
        io.bidmachine.media3.exoplayer.hls.playlist.c playlistSnapshot = ((c) this.f59713e.get(uri)).getPlaylistSnapshot();
        if (playlistSnapshot != null && z10) {
            z(uri);
            x(uri);
        }
        return playlistSnapshot;
    }

    @Override // io.bidmachine.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    public boolean isLive() {
        return this.f59724p;
    }

    @Override // io.bidmachine.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    public boolean isSnapshotValid(Uri uri) {
        return ((c) this.f59713e.get(uri)).isSnapshotValid();
    }

    @Override // io.bidmachine.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    public void maybeThrowPlaylistRefreshError(Uri uri) throws IOException {
        ((c) this.f59713e.get(uri)).maybeThrowPlaylistRefreshError();
    }

    @Override // io.bidmachine.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    public void maybeThrowPrimaryPlaylistRefreshError() throws IOException {
        Loader loader = this.f59718j;
        if (loader != null) {
            loader.maybeThrowError();
        }
        Uri uri = this.f59722n;
        if (uri != null) {
            maybeThrowPlaylistRefreshError(uri);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    public void refreshPlaylist(Uri uri) {
        ((c) this.f59713e.get(uri)).loadPlaylist(true);
    }

    @Override // io.bidmachine.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    public void removeListener(HlsPlaylistTracker.b bVar) {
        this.f59714f.remove(bVar);
    }

    @Override // io.bidmachine.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    public void start(Uri uri, h0.a aVar, HlsPlaylistTracker.c cVar) {
        this.f59719k = Util.createHandlerForCurrentLooper();
        this.f59717i = aVar;
        this.f59720l = cVar;
        DataSpec dataSpecBuild = new DataSpec.b().setUri(uri).setFlags(1).build();
        if (this.f59716h != null) {
            dataSpecBuild = new d.a(this.f59716h, "h").setObjectType("m").createCmcdData().a(dataSpecBuild);
        }
        ParsingLoadable parsingLoadable = new ParsingLoadable(this.f59710a.createDataSource(4), dataSpecBuild, 4, this.f59711b.createPlaylistParser());
        Assertions.checkState(this.f59718j == null);
        Loader loader = new Loader("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        this.f59718j = loader;
        loader.startLoading(parsingLoadable, this, this.f59712c.getMinimumLoadableRetryCount(parsingLoadable.f61050c));
    }

    @Override // io.bidmachine.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    public void stop() {
        this.f59722n = null;
        this.f59723o = null;
        this.f59721m = null;
        this.f59725q = -9223372036854775807L;
        this.f59718j.release();
        this.f59718j = null;
        Iterator it = this.f59713e.values().iterator();
        while (it.hasNext()) {
            ((c) it.next()).release();
        }
        this.f59719k.removeCallbacksAndMessages(null);
        this.f59719k = null;
        this.f59713e.clear();
    }

    public a(f fVar, io.bidmachine.media3.exoplayer.upstream.d dVar, e eVar, @Nullable c8.c cVar, double d10) {
        this.f59710a = fVar;
        this.f59711b = eVar;
        this.f59712c = dVar;
        this.f59716h = cVar;
        this.f59715g = d10;
        this.f59714f = new CopyOnWriteArrayList();
        this.f59713e = new HashMap();
        this.f59725q = -9223372036854775807L;
    }

    @Override // io.bidmachine.media3.exoplayer.upstream.Loader.b
    public void onLoadCanceled(ParsingLoadable<v7.d> parsingLoadable, long j10, long j11, boolean z10) {
        LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.f61048a, parsingLoadable.f61049b, parsingLoadable.getUri(), parsingLoadable.getResponseHeaders(), j10, j11, parsingLoadable.bytesLoaded());
        this.f59712c.onLoadTaskConcluded(parsingLoadable.f61048a);
        this.f59717i.loadCanceled(loadEventInfo, 4);
    }

    @Override // io.bidmachine.media3.exoplayer.upstream.Loader.b
    public void onLoadCompleted(ParsingLoadable<v7.d> parsingLoadable, long j10, long j11) {
        v7.d result = parsingLoadable.getResult();
        boolean z10 = result instanceof io.bidmachine.media3.exoplayer.hls.playlist.c;
        HlsMultivariantPlaylist hlsMultivariantPlaylistCreateSingleVariantMultivariantPlaylist = z10 ? HlsMultivariantPlaylist.createSingleVariantMultivariantPlaylist(result.f82865a) : (HlsMultivariantPlaylist) result;
        this.f59721m = hlsMultivariantPlaylistCreateSingleVariantMultivariantPlaylist;
        this.f59722n = ((HlsMultivariantPlaylist.Variant) hlsMultivariantPlaylistCreateSingleVariantMultivariantPlaylist.f59642e.get(0)).f59651a;
        this.f59714f.add(new b());
        q(hlsMultivariantPlaylistCreateSingleVariantMultivariantPlaylist.f59641d);
        LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.f61048a, parsingLoadable.f61049b, parsingLoadable.getUri(), parsingLoadable.getResponseHeaders(), j10, j11, parsingLoadable.bytesLoaded());
        c cVar = (c) this.f59713e.get(this.f59722n);
        if (z10) {
            cVar.m((io.bidmachine.media3.exoplayer.hls.playlist.c) result, loadEventInfo);
        } else {
            cVar.loadPlaylist(false);
        }
        this.f59712c.onLoadTaskConcluded(parsingLoadable.f61048a);
        this.f59717i.loadCompleted(loadEventInfo, 4);
    }

    @Override // io.bidmachine.media3.exoplayer.upstream.Loader.b
    public Loader.c onLoadError(ParsingLoadable<v7.d> parsingLoadable, long j10, long j11, IOException iOException, int i10) {
        LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.f61048a, parsingLoadable.f61049b, parsingLoadable.getUri(), parsingLoadable.getResponseHeaders(), j10, j11, parsingLoadable.bytesLoaded());
        long retryDelayMsFor = this.f59712c.getRetryDelayMsFor(new d.c(loadEventInfo, new x(parsingLoadable.f61050c), iOException, i10));
        boolean z10 = retryDelayMsFor == -9223372036854775807L;
        this.f59717i.loadError(loadEventInfo, parsingLoadable.f61050c, iOException, z10);
        if (z10) {
            this.f59712c.onLoadTaskConcluded(parsingLoadable.f61048a);
        }
        return z10 ? Loader.f61031g : Loader.createRetryAction(false, retryDelayMsFor);
    }

    @Override // io.bidmachine.media3.exoplayer.upstream.Loader.b
    public void onLoadStarted(ParsingLoadable<v7.d> parsingLoadable, long j10, long j11, int i10) {
        this.f59717i.loadStarted(i10 == 0 ? new LoadEventInfo(parsingLoadable.f61048a, parsingLoadable.f61049b, j10) : new LoadEventInfo(parsingLoadable.f61048a, parsingLoadable.f61049b, parsingLoadable.getUri(), parsingLoadable.getResponseHeaders(), j10, j11, parsingLoadable.bytesLoaded()), parsingLoadable.f61050c, i10);
    }
}
