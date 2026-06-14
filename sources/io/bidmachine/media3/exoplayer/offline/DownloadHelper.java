package io.bidmachine.media3.exoplayer.offline;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.SparseIntArray;
import androidx.annotation.Nullable;
import com.google.common.collect.z5;
import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.TrackGroup;
import io.bidmachine.media3.common.TrackSelectionOverride;
import io.bidmachine.media3.common.TrackSelectionParameters;
import io.bidmachine.media3.common.Tracks;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.datasource.a;
import io.bidmachine.media3.exoplayer.ExoPlaybackException;
import io.bidmachine.media3.exoplayer.RendererCapabilities;
import io.bidmachine.media3.exoplayer.k4;
import io.bidmachine.media3.exoplayer.l3;
import io.bidmachine.media3.exoplayer.n;
import io.bidmachine.media3.exoplayer.n4;
import io.bidmachine.media3.exoplayer.offline.DownloadRequest;
import io.bidmachine.media3.exoplayer.source.TrackGroupArray;
import io.bidmachine.media3.exoplayer.source.y;
import io.bidmachine.media3.exoplayer.source.z;
import io.bidmachine.media3.exoplayer.trackselection.DefaultTrackSelector;
import io.bidmachine.media3.exoplayer.trackselection.TrackSelectionUtil;
import io.bidmachine.media3.exoplayer.trackselection.t;
import io.bidmachine.media3.exoplayer.trackselection.v;
import io.bidmachine.media3.exoplayer.trackselection.y;
import io.bidmachine.media3.exoplayer.upstream.b;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import r7.b2;

/* JADX INFO: loaded from: classes9.dex */
public final class DownloadHelper {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final DefaultTrackSelector.Parameters f60166n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final DefaultTrackSelector.Parameters f60167o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MediaItem.LocalConfiguration f60168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.bidmachine.media3.exoplayer.source.z f60169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final DefaultTrackSelector f60170c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final k4 f60171d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final SparseIntArray f60172e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Handler f60173f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Timeline.Window f60174g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f60175h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private e f60176i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private TrackGroupArray[] f60177j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private v.a[] f60178k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private List[][] f60179l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private List[][] f60180m;

    public static class LiveContentUnsupportedException extends IOException {
    }

    public interface b {
        void a(DownloadHelper downloadHelper);
    }

    private static final class d implements io.bidmachine.media3.exoplayer.upstream.b {
        private d() {
        }

        @Override // io.bidmachine.media3.exoplayer.upstream.b
        public void addEventListener(Handler handler, b.a aVar) {
        }

        @Override // io.bidmachine.media3.exoplayer.upstream.b
        public long getBitrateEstimate() {
            return 0L;
        }

        @Override // io.bidmachine.media3.exoplayer.upstream.b
        public /* bridge */ /* synthetic */ long getTimeToFirstByteEstimateUs() {
            return super.getTimeToFirstByteEstimateUs();
        }

        @Override // io.bidmachine.media3.exoplayer.upstream.b
        @Nullable
        public p7.i getTransferListener() {
            return null;
        }

        @Override // io.bidmachine.media3.exoplayer.upstream.b
        public void removeEventListener(b.a aVar) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class e implements z.c, y.a, Handler.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final io.bidmachine.media3.exoplayer.source.z f60181a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final DownloadHelper f60182b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final c8.b f60183c = new c8.e(true, 65536);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final ArrayList f60184e = new ArrayList();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Handler f60185f = Util.createHandlerForCurrentOrMainLooper(new Handler.Callback() { // from class: io.bidmachine.media3.exoplayer.offline.j
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f60255a.b(message);
            }
        });

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final HandlerThread f60186g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Handler f60187h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Timeline f60188i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public io.bidmachine.media3.exoplayer.source.y[] f60189j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f60190k;

        public e(io.bidmachine.media3.exoplayer.source.z zVar, DownloadHelper downloadHelper) {
            this.f60181a = zVar;
            this.f60182b = downloadHelper;
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DownloadHelper");
            this.f60186g = handlerThread;
            handlerThread.start();
            Handler handlerCreateHandler = Util.createHandler(handlerThread.getLooper(), this);
            this.f60187h = handlerCreateHandler;
            handlerCreateHandler.sendEmptyMessage(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean b(Message message) {
            if (this.f60190k) {
                return false;
            }
            int i10 = message.what;
            if (i10 == 1) {
                try {
                    this.f60182b.r();
                } catch (ExoPlaybackException e10) {
                    this.f60185f.obtainMessage(2, new IOException(e10)).sendToTarget();
                }
                return true;
            }
            if (i10 != 2) {
                return false;
            }
            release();
            this.f60182b.q((IOException) Util.castNonNull(message.obj));
            return true;
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 1) {
                this.f60181a.prepareSource(this, null, b2.f82171d);
                this.f60187h.sendEmptyMessage(2);
                return true;
            }
            int i11 = 0;
            if (i10 == 2) {
                try {
                    if (this.f60189j == null) {
                        this.f60181a.maybeThrowSourceInfoRefreshError();
                    } else {
                        while (i11 < this.f60184e.size()) {
                            ((io.bidmachine.media3.exoplayer.source.y) this.f60184e.get(i11)).maybeThrowPrepareError();
                            i11++;
                        }
                    }
                    this.f60187h.sendEmptyMessageDelayed(2, 100L);
                } catch (IOException e10) {
                    this.f60185f.obtainMessage(2, e10).sendToTarget();
                }
                return true;
            }
            if (i10 == 3) {
                io.bidmachine.media3.exoplayer.source.y yVar = (io.bidmachine.media3.exoplayer.source.y) message.obj;
                if (this.f60184e.contains(yVar)) {
                    yVar.continueLoading(new l3.b().setPlaybackPositionUs(0L).build());
                }
                return true;
            }
            if (i10 != 4) {
                return false;
            }
            io.bidmachine.media3.exoplayer.source.y[] yVarArr = this.f60189j;
            if (yVarArr != null) {
                int length = yVarArr.length;
                while (i11 < length) {
                    this.f60181a.releasePeriod(yVarArr[i11]);
                    i11++;
                }
            }
            this.f60181a.releaseSource(this);
            this.f60187h.removeCallbacksAndMessages(null);
            this.f60186g.quit();
            return true;
        }

        @Override // io.bidmachine.media3.exoplayer.source.y.a
        public void onPrepared(io.bidmachine.media3.exoplayer.source.y yVar) {
            this.f60184e.remove(yVar);
            if (this.f60184e.isEmpty()) {
                this.f60187h.removeMessages(2);
                this.f60185f.sendEmptyMessage(1);
            }
        }

        @Override // io.bidmachine.media3.exoplayer.source.z.c
        public void onSourceInfoRefreshed(io.bidmachine.media3.exoplayer.source.z zVar, Timeline timeline) {
            io.bidmachine.media3.exoplayer.source.y[] yVarArr;
            if (this.f60188i != null) {
                return;
            }
            if (timeline.getWindow(0, new Timeline.Window()).isLive()) {
                this.f60185f.obtainMessage(2, new LiveContentUnsupportedException()).sendToTarget();
                return;
            }
            this.f60188i = timeline;
            this.f60189j = new io.bidmachine.media3.exoplayer.source.y[timeline.getPeriodCount()];
            int i10 = 0;
            while (true) {
                yVarArr = this.f60189j;
                if (i10 >= yVarArr.length) {
                    break;
                }
                io.bidmachine.media3.exoplayer.source.y yVarCreatePeriod = this.f60181a.createPeriod(new z.b(timeline.getUidOfPeriod(i10)), this.f60183c, 0L);
                this.f60189j[i10] = yVarCreatePeriod;
                this.f60184e.add(yVarCreatePeriod);
                i10++;
            }
            for (io.bidmachine.media3.exoplayer.source.y yVar : yVarArr) {
                yVar.prepare(this, 0L);
            }
        }

        public void release() {
            if (this.f60190k) {
                return;
            }
            this.f60190k = true;
            this.f60187h.sendEmptyMessage(4);
        }

        @Override // io.bidmachine.media3.exoplayer.source.y.a, io.bidmachine.media3.exoplayer.source.x0.a
        public void onContinueLoadingRequested(io.bidmachine.media3.exoplayer.source.y yVar) {
            if (this.f60184e.contains(yVar)) {
                this.f60187h.obtainMessage(3, yVar).sendToTarget();
            }
        }
    }

    private static final class f implements k4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final RendererCapabilities[] f60191a;

        @Override // io.bidmachine.media3.exoplayer.k4
        public RendererCapabilities[] getRendererCapabilities() {
            return this.f60191a;
        }

        @Override // io.bidmachine.media3.exoplayer.k4
        public void release() {
        }

        @Override // io.bidmachine.media3.exoplayer.k4
        public int size() {
            return this.f60191a.length;
        }

        private f(RendererCapabilities[] rendererCapabilitiesArr) {
            this.f60191a = rendererCapabilitiesArr;
        }
    }

    static {
        DefaultTrackSelector.Parameters parametersBuild = DefaultTrackSelector.Parameters.G0.buildUpon().setForceHighestSupportedBitrate(true).setConstrainAudioChannelCountToDeviceCapabilities(false).build();
        f60166n = parametersBuild;
        f60167o = parametersBuild;
    }

    public DownloadHelper(MediaItem mediaItem, @Nullable io.bidmachine.media3.exoplayer.source.z zVar, TrackSelectionParameters trackSelectionParameters, k4 k4Var) {
        this.f60168a = (MediaItem.LocalConfiguration) Assertions.checkNotNull(mediaItem.f57363b);
        this.f60169b = zVar;
        DefaultTrackSelector defaultTrackSelector = new DefaultTrackSelector(trackSelectionParameters, new c.a());
        this.f60170c = defaultTrackSelector;
        this.f60171d = k4Var;
        this.f60172e = new SparseIntArray();
        defaultTrackSelector.init(new y.a() { // from class: io.bidmachine.media3.exoplayer.offline.g
            @Override // io.bidmachine.media3.exoplayer.trackselection.y.a
            public final void onTrackSelectionsInvalidated() {
                DownloadHelper.m();
            }
        }, new d());
        this.f60173f = Util.createHandlerForCurrentOrMainLooper();
        this.f60174g = new Timeline.Window();
    }

    public static io.bidmachine.media3.exoplayer.source.z createMediaSource(DownloadRequest downloadRequest, a.InterfaceC0832a interfaceC0832a) {
        return createMediaSource(downloadRequest, interfaceC0832a, null);
    }

    public static DownloadHelper forMediaItem(Context context, MediaItem mediaItem) {
        Assertions.checkArgument(k((MediaItem.LocalConfiguration) Assertions.checkNotNull(mediaItem.f57363b)));
        return forMediaItem(mediaItem, f60166n, null, null, null);
    }

    @Deprecated
    public static DefaultTrackSelector.Parameters getDefaultTrackSelectorParameters(Context context) {
        return f60166n;
    }

    private void h(int i10, TrackSelectionParameters trackSelectionParameters) throws ExoPlaybackException {
        this.f60170c.setParameters(trackSelectionParameters);
        s(i10);
        z5 it = trackSelectionParameters.D.values().iterator();
        while (it.hasNext()) {
            this.f60170c.setParameters(trackSelectionParameters.buildUpon().setOverrideForType((TrackSelectionOverride) it.next()).build());
            s(i10);
        }
    }

    private void i() {
        Assertions.checkState(this.f60175h);
    }

    private static io.bidmachine.media3.exoplayer.source.z j(MediaItem mediaItem, a.InterfaceC0832a interfaceC0832a, final io.bidmachine.media3.exoplayer.drm.q qVar) {
        io.bidmachine.media3.exoplayer.source.p pVar = new io.bidmachine.media3.exoplayer.source.p(interfaceC0832a, e8.i.f54611a);
        if (qVar != null) {
            pVar.setDrmSessionManagerProvider(new io.bidmachine.media3.exoplayer.drm.s() { // from class: io.bidmachine.media3.exoplayer.offline.e
                @Override // io.bidmachine.media3.exoplayer.drm.s
                public final io.bidmachine.media3.exoplayer.drm.q get(MediaItem mediaItem2) {
                    return DownloadHelper.l(qVar, mediaItem2);
                }
            });
        }
        return pVar.createMediaSource(mediaItem);
    }

    private static boolean k(MediaItem.LocalConfiguration localConfiguration) {
        return Util.inferContentTypeForUriAndMimeType(localConfiguration.f57446a, localConfiguration.f57447b) == 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ io.bidmachine.media3.exoplayer.drm.q l(io.bidmachine.media3.exoplayer.drm.q qVar, MediaItem mediaItem) {
        return qVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void m() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(IOException iOException) {
        coil.intercept.a.a(Assertions.checkNotNull(null));
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o() {
        coil.intercept.a.a(Assertions.checkNotNull(null));
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(b bVar) {
        bVar.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(final IOException iOException) {
        ((Handler) Assertions.checkNotNull(this.f60173f)).post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.offline.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f60253a.n(iOException);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        Assertions.checkNotNull(this.f60176i);
        Assertions.checkNotNull(this.f60176i.f60189j);
        Assertions.checkNotNull(this.f60176i.f60188i);
        int length = this.f60176i.f60189j.length;
        int size = this.f60171d.size();
        this.f60179l = (List[][]) Array.newInstance((Class<?>) List.class, length, size);
        this.f60180m = (List[][]) Array.newInstance((Class<?>) List.class, length, size);
        for (int i10 = 0; i10 < length; i10++) {
            for (int i11 = 0; i11 < size; i11++) {
                this.f60179l[i10][i11] = new ArrayList();
                this.f60180m[i10][i11] = Collections.unmodifiableList(this.f60179l[i10][i11]);
            }
        }
        this.f60177j = new TrackGroupArray[length];
        this.f60178k = new v.a[length];
        for (int i12 = 0; i12 < length; i12++) {
            this.f60177j[i12] = this.f60176i.f60189j[i12].getTrackGroups();
            this.f60170c.onSelectionActivated(s(i12).f60986e);
            this.f60178k[i12] = (v.a) Assertions.checkNotNull(this.f60170c.getCurrentMappedTrackInfo());
        }
        t();
        ((Handler) Assertions.checkNotNull(this.f60173f)).post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.offline.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f60252a.o();
            }
        });
    }

    private io.bidmachine.media3.exoplayer.trackselection.z s(int i10) throws ExoPlaybackException {
        io.bidmachine.media3.exoplayer.trackselection.z zVarSelectTracks = this.f60170c.selectTracks(this.f60171d.getRendererCapabilities(), this.f60177j[i10], new z.b(this.f60176i.f60188i.getUidOfPeriod(i10)), this.f60176i.f60188i);
        for (int i11 = 0; i11 < zVarSelectTracks.f60982a; i11++) {
            io.bidmachine.media3.exoplayer.trackselection.t tVar = zVarSelectTracks.f60984c[i11];
            if (tVar != null) {
                List list = this.f60179l[i10][i11];
                int i12 = 0;
                while (true) {
                    if (i12 >= list.size()) {
                        list.add(tVar);
                        break;
                    }
                    io.bidmachine.media3.exoplayer.trackselection.t tVar2 = (io.bidmachine.media3.exoplayer.trackselection.t) list.get(i12);
                    if (tVar2.getTrackGroup().equals(tVar.getTrackGroup())) {
                        this.f60172e.clear();
                        for (int i13 = 0; i13 < tVar2.length(); i13++) {
                            this.f60172e.put(tVar2.getIndexInTrackGroup(i13), 0);
                        }
                        for (int i14 = 0; i14 < tVar.length(); i14++) {
                            this.f60172e.put(tVar.getIndexInTrackGroup(i14), 0);
                        }
                        int[] iArr = new int[this.f60172e.size()];
                        for (int i15 = 0; i15 < this.f60172e.size(); i15++) {
                            iArr[i15] = this.f60172e.keyAt(i15);
                        }
                        list.set(i12, new c(tVar2.getTrackGroup(), iArr));
                    } else {
                        i12++;
                    }
                }
            }
        }
        return zVarSelectTracks;
    }

    private void t() {
        this.f60175h = true;
    }

    public void addAudioLanguagesToSelection(String... strArr) {
        try {
            i();
            DefaultTrackSelector.Parameters.a aVarBuildUpon = f60166n.buildUpon();
            aVarBuildUpon.setForceHighestSupportedBitrate(true);
            for (RendererCapabilities rendererCapabilities : this.f60171d.getRendererCapabilities()) {
                int trackType = rendererCapabilities.getTrackType();
                aVarBuildUpon.setTrackTypeDisabled(trackType, trackType != 1);
            }
            int periodCount = getPeriodCount();
            for (String str : strArr) {
                TrackSelectionParameters trackSelectionParametersBuild = aVarBuildUpon.setPreferredAudioLanguage(str).build();
                for (int i10 = 0; i10 < periodCount; i10++) {
                    h(i10, trackSelectionParametersBuild);
                }
            }
        } catch (ExoPlaybackException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public void addTextLanguagesToSelection(boolean z10, String... strArr) {
        try {
            i();
            DefaultTrackSelector.Parameters.a aVarBuildUpon = f60166n.buildUpon();
            aVarBuildUpon.setSelectUndeterminedTextLanguage(z10);
            aVarBuildUpon.setForceHighestSupportedBitrate(true);
            for (RendererCapabilities rendererCapabilities : this.f60171d.getRendererCapabilities()) {
                int trackType = rendererCapabilities.getTrackType();
                aVarBuildUpon.setTrackTypeDisabled(trackType, trackType != 3);
            }
            int periodCount = getPeriodCount();
            for (String str : strArr) {
                TrackSelectionParameters trackSelectionParametersBuild = aVarBuildUpon.setPreferredTextLanguage(str).build();
                for (int i10 = 0; i10 < periodCount; i10++) {
                    h(i10, trackSelectionParametersBuild);
                }
            }
        } catch (ExoPlaybackException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public void addTrackSelection(int i10, TrackSelectionParameters trackSelectionParameters) {
        try {
            i();
            h(i10, trackSelectionParameters);
        } catch (ExoPlaybackException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public void addTrackSelectionForSingleRenderer(int i10, int i11, DefaultTrackSelector.Parameters parameters, List<DefaultTrackSelector.SelectionOverride> list) {
        try {
            i();
            DefaultTrackSelector.Parameters.a aVarBuildUpon = parameters.buildUpon();
            int i12 = 0;
            while (i12 < this.f60178k[i10].getRendererCount()) {
                aVarBuildUpon.setRendererDisabled(i12, i12 != i11);
                i12++;
            }
            if (list.isEmpty()) {
                h(i10, aVarBuildUpon.build());
                return;
            }
            TrackGroupArray trackGroups = this.f60178k[i10].getTrackGroups(i11);
            for (int i13 = 0; i13 < list.size(); i13++) {
                aVarBuildUpon.setSelectionOverride(i11, trackGroups, list.get(i13));
                h(i10, aVarBuildUpon.build());
            }
        } catch (ExoPlaybackException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public void clearTrackSelections(int i10) {
        i();
        for (int i11 = 0; i11 < this.f60171d.size(); i11++) {
            this.f60179l[i10][i11].clear();
        }
    }

    public DownloadRequest getDownloadRequest(@Nullable byte[] bArr) {
        return getDownloadRequest(this.f60168a.f57446a.toString(), bArr);
    }

    @Nullable
    public Object getManifest() {
        if (this.f60169b == null) {
            return null;
        }
        i();
        if (this.f60176i.f60188i.getWindowCount() > 0) {
            return this.f60176i.f60188i.getWindow(0, this.f60174g).f57668d;
        }
        return null;
    }

    public v.a getMappedTrackInfo(int i10) {
        i();
        return this.f60178k[i10];
    }

    public int getPeriodCount() {
        if (this.f60169b == null) {
            return 0;
        }
        i();
        return this.f60177j.length;
    }

    public TrackGroupArray getTrackGroups(int i10) {
        i();
        return this.f60177j[i10];
    }

    public List<io.bidmachine.media3.exoplayer.trackselection.t> getTrackSelections(int i10, int i11) {
        i();
        return this.f60180m[i10][i11];
    }

    public Tracks getTracks(int i10) {
        i();
        return TrackSelectionUtil.buildTracks(this.f60178k[i10], (List<? extends io.bidmachine.media3.exoplayer.trackselection.w>[]) this.f60180m[i10]);
    }

    public void prepare(final b bVar) {
        Assertions.checkState(true);
        io.bidmachine.media3.exoplayer.source.z zVar = this.f60169b;
        if (zVar != null) {
            this.f60176i = new e(zVar, this);
        } else {
            this.f60173f.post(new Runnable(bVar) { // from class: io.bidmachine.media3.exoplayer.offline.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f60251a.p(null);
                }
            });
        }
    }

    public void release() {
        e eVar = this.f60176i;
        if (eVar != null) {
            eVar.release();
        }
        this.f60170c.release();
        this.f60171d.release();
    }

    public void replaceTrackSelections(int i10, TrackSelectionParameters trackSelectionParameters) {
        try {
            i();
            clearTrackSelections(i10);
            h(i10, trackSelectionParameters);
        } catch (ExoPlaybackException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static io.bidmachine.media3.exoplayer.source.z createMediaSource(DownloadRequest downloadRequest, a.InterfaceC0832a interfaceC0832a, @Nullable io.bidmachine.media3.exoplayer.drm.q qVar) {
        return j(downloadRequest.toMediaItem(), interfaceC0832a, qVar);
    }

    public DownloadRequest getDownloadRequest(String str, @Nullable byte[] bArr) {
        DownloadRequest.b mimeType = new DownloadRequest.b(str, this.f60168a.f57446a).setMimeType(this.f60168a.f57447b);
        MediaItem.DrmConfiguration drmConfiguration = this.f60168a.f57448c;
        DownloadRequest.b data = mimeType.setKeySetId(drmConfiguration != null ? drmConfiguration.getKeySetId() : null).setCustomCacheKey(this.f60168a.f57451f).setData(bArr);
        if (this.f60169b == null) {
            return data.build();
        }
        i();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int length = this.f60179l.length;
        for (int i10 = 0; i10 < length; i10++) {
            arrayList2.clear();
            int length2 = this.f60179l[i10].length;
            for (int i11 = 0; i11 < length2; i11++) {
                arrayList2.addAll(this.f60179l[i10][i11]);
            }
            arrayList.addAll(this.f60176i.f60189j[i10].getStreamKeys(arrayList2));
        }
        return data.setStreamKeys(arrayList).build();
    }

    public static DownloadHelper forMediaItem(Context context, MediaItem mediaItem, @Nullable n4 n4Var, @Nullable a.InterfaceC0832a interfaceC0832a) {
        return forMediaItem(mediaItem, f60166n, n4Var, interfaceC0832a, null);
    }

    public static DownloadHelper forMediaItem(MediaItem mediaItem, TrackSelectionParameters trackSelectionParameters, @Nullable n4 n4Var, @Nullable a.InterfaceC0832a interfaceC0832a) {
        return forMediaItem(mediaItem, trackSelectionParameters, n4Var, interfaceC0832a, null);
    }

    public static DownloadHelper forMediaItem(MediaItem mediaItem, TrackSelectionParameters trackSelectionParameters, @Nullable n4 n4Var, @Nullable a.InterfaceC0832a interfaceC0832a, @Nullable io.bidmachine.media3.exoplayer.drm.q qVar) {
        k4 fVar;
        boolean zK = k((MediaItem.LocalConfiguration) Assertions.checkNotNull(mediaItem.f57363b));
        Assertions.checkArgument(zK || interfaceC0832a != null);
        io.bidmachine.media3.exoplayer.source.z zVarJ = zK ? null : j(mediaItem, (a.InterfaceC0832a) Util.castNonNull(interfaceC0832a), qVar);
        if (n4Var != null) {
            fVar = new n.b(n4Var).createRendererCapabilitiesList();
        } else {
            fVar = new f(new RendererCapabilities[0]);
        }
        return new DownloadHelper(mediaItem, zVarJ, trackSelectionParameters, fVar);
    }

    private static final class c extends io.bidmachine.media3.exoplayer.trackselection.c {

        private static final class a implements t.b {
            private a() {
            }

            @Override // io.bidmachine.media3.exoplayer.trackselection.t.b
            public io.bidmachine.media3.exoplayer.trackselection.t[] createTrackSelections(t.a[] aVarArr, io.bidmachine.media3.exoplayer.upstream.b bVar, z.b bVar2, Timeline timeline) {
                io.bidmachine.media3.exoplayer.trackselection.t[] tVarArr = new io.bidmachine.media3.exoplayer.trackselection.t[aVarArr.length];
                for (int i10 = 0; i10 < aVarArr.length; i10++) {
                    t.a aVar = aVarArr[i10];
                    tVarArr[i10] = aVar == null ? null : new c(aVar.f60964a, aVar.f60965b);
                }
                return tVarArr;
            }
        }

        public c(TrackGroup trackGroup, int[] iArr) {
            super(trackGroup, iArr);
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.c, io.bidmachine.media3.exoplayer.trackselection.t
        public /* bridge */ /* synthetic */ long getLatestBitrateEstimate() {
            return super.getLatestBitrateEstimate();
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.c, io.bidmachine.media3.exoplayer.trackselection.t
        public int getSelectedIndex() {
            return 0;
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.c, io.bidmachine.media3.exoplayer.trackselection.t
        @Nullable
        public Object getSelectionData() {
            return null;
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.c, io.bidmachine.media3.exoplayer.trackselection.t
        public int getSelectionReason() {
            return 0;
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.c, io.bidmachine.media3.exoplayer.trackselection.t
        public /* bridge */ /* synthetic */ void onDiscontinuity() {
            super.onDiscontinuity();
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.c, io.bidmachine.media3.exoplayer.trackselection.t
        public /* bridge */ /* synthetic */ void onRebuffer() {
            super.onRebuffer();
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.c, io.bidmachine.media3.exoplayer.trackselection.t
        public /* bridge */ /* synthetic */ boolean shouldCancelChunkLoad(long j10, a8.e eVar, List list) {
            return super.shouldCancelChunkLoad(j10, eVar, list);
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.c, io.bidmachine.media3.exoplayer.trackselection.t
        public void updateSelectedTrack(long j10, long j11, long j12, List<? extends a8.m> list, a8.n[] nVarArr) {
        }
    }
}
