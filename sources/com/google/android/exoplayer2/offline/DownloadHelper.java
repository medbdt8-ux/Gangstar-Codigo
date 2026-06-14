package com.google.android.exoplayer2.offline;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.SparseIntArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.RendererCapabilities;
import com.google.android.exoplayer2.audio.m;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.h3;
import com.google.android.exoplayer2.j3;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.offline.DownloadHelper;
import com.google.android.exoplayer2.offline.DownloadRequest;
import com.google.android.exoplayer2.s3;
import com.google.android.exoplayer2.source.b1;
import com.google.android.exoplayer2.source.u;
import com.google.android.exoplayer2.source.w;
import com.google.android.exoplayer2.source.z0;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.trackselection.TrackSelectionUtil;
import com.google.android.exoplayer2.trackselection.q;
import com.google.android.exoplayer2.trackselection.s;
import com.google.android.exoplayer2.trackselection.t;
import com.google.android.exoplayer2.trackselection.y;
import com.google.android.exoplayer2.trackselection.z;
import com.google.android.exoplayer2.upstream.b;
import com.google.android.exoplayer2.upstream.c;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.p;
import com.google.android.exoplayer2.video.r;
import com.google.android.exoplayer2.x3;
import com.google.common.collect.z5;
import i2.u1;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import l2.j;
import z2.o;

/* JADX INFO: loaded from: classes5.dex */
public final class DownloadHelper {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final DefaultTrackSelector.Parameters f23366n = DefaultTrackSelector.Parameters.T.buildUpon().setForceHighestSupportedBitrate(true).setConstrainAudioChannelCountToDeviceCapabilities(false).build();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MediaItem.h f23367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w f23368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final DefaultTrackSelector f23369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final RendererCapabilities[] f23370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final SparseIntArray f23371e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Handler f23372f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final s3.d f23373g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f23374h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private f f23375i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private b1[] f23376j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private s.a[] f23377k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private List[][] f23378l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private List[][] f23379m;

    public static class LiveContentUnsupportedException extends IOException {
    }

    class a implements p {
        a() {
        }

        @Override // com.google.android.exoplayer2.video.p
        public /* bridge */ /* synthetic */ void onDroppedFrames(int i10, long j10) {
            super.onDroppedFrames(i10, j10);
        }

        @Override // com.google.android.exoplayer2.video.p
        public /* bridge */ /* synthetic */ void onRenderedFirstFrame(Object obj, long j10) {
            super.onRenderedFirstFrame(obj, j10);
        }

        @Override // com.google.android.exoplayer2.video.p
        public /* bridge */ /* synthetic */ void onVideoCodecError(Exception exc) {
            super.onVideoCodecError(exc);
        }

        @Override // com.google.android.exoplayer2.video.p
        public /* bridge */ /* synthetic */ void onVideoDecoderInitialized(String str, long j10, long j11) {
            super.onVideoDecoderInitialized(str, j10, j11);
        }

        @Override // com.google.android.exoplayer2.video.p
        public /* bridge */ /* synthetic */ void onVideoDecoderReleased(String str) {
            super.onVideoDecoderReleased(str);
        }

        @Override // com.google.android.exoplayer2.video.p
        public /* bridge */ /* synthetic */ void onVideoDisabled(k2.e eVar) {
            super.onVideoDisabled(eVar);
        }

        @Override // com.google.android.exoplayer2.video.p
        public /* bridge */ /* synthetic */ void onVideoEnabled(k2.e eVar) {
            super.onVideoEnabled(eVar);
        }

        @Override // com.google.android.exoplayer2.video.p
        public /* bridge */ /* synthetic */ void onVideoFrameProcessingOffset(long j10, int i10) {
            super.onVideoFrameProcessingOffset(j10, i10);
        }

        @Override // com.google.android.exoplayer2.video.p
        @Deprecated
        public /* bridge */ /* synthetic */ void onVideoInputFormatChanged(Format format) {
            super.onVideoInputFormatChanged(format);
        }

        @Override // com.google.android.exoplayer2.video.p
        public /* bridge */ /* synthetic */ void onVideoSizeChanged(r rVar) {
            super.onVideoSizeChanged(rVar);
        }

        @Override // com.google.android.exoplayer2.video.p
        public /* bridge */ /* synthetic */ void onVideoInputFormatChanged(Format format, @Nullable k2.g gVar) {
            super.onVideoInputFormatChanged(format, gVar);
        }
    }

    class b implements m {
        b() {
        }

        @Override // com.google.android.exoplayer2.audio.m
        public /* bridge */ /* synthetic */ void onAudioCodecError(Exception exc) {
            super.onAudioCodecError(exc);
        }

        @Override // com.google.android.exoplayer2.audio.m
        public /* bridge */ /* synthetic */ void onAudioDecoderInitialized(String str, long j10, long j11) {
            super.onAudioDecoderInitialized(str, j10, j11);
        }

        @Override // com.google.android.exoplayer2.audio.m
        public /* bridge */ /* synthetic */ void onAudioDecoderReleased(String str) {
            super.onAudioDecoderReleased(str);
        }

        @Override // com.google.android.exoplayer2.audio.m
        public /* bridge */ /* synthetic */ void onAudioDisabled(k2.e eVar) {
            super.onAudioDisabled(eVar);
        }

        @Override // com.google.android.exoplayer2.audio.m
        public /* bridge */ /* synthetic */ void onAudioEnabled(k2.e eVar) {
            super.onAudioEnabled(eVar);
        }

        @Override // com.google.android.exoplayer2.audio.m
        @Deprecated
        public /* bridge */ /* synthetic */ void onAudioInputFormatChanged(Format format) {
            super.onAudioInputFormatChanged(format);
        }

        @Override // com.google.android.exoplayer2.audio.m
        public /* bridge */ /* synthetic */ void onAudioPositionAdvancing(long j10) {
            super.onAudioPositionAdvancing(j10);
        }

        @Override // com.google.android.exoplayer2.audio.m
        public /* bridge */ /* synthetic */ void onAudioSinkError(Exception exc) {
            super.onAudioSinkError(exc);
        }

        @Override // com.google.android.exoplayer2.audio.m
        public /* bridge */ /* synthetic */ void onAudioUnderrun(int i10, long j10, long j11) {
            super.onAudioUnderrun(i10, j10, j11);
        }

        @Override // com.google.android.exoplayer2.audio.m
        public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(boolean z10) {
            super.onSkipSilenceEnabledChanged(z10);
        }

        @Override // com.google.android.exoplayer2.audio.m
        public /* bridge */ /* synthetic */ void onAudioInputFormatChanged(Format format, @Nullable k2.g gVar) {
            super.onAudioInputFormatChanged(format, gVar);
        }
    }

    public interface c {
        void a(DownloadHelper downloadHelper);
    }

    private static final class e implements com.google.android.exoplayer2.upstream.b {
        private e() {
        }

        @Override // com.google.android.exoplayer2.upstream.b
        public void addEventListener(Handler handler, b.a aVar) {
        }

        @Override // com.google.android.exoplayer2.upstream.b
        public long getBitrateEstimate() {
            return 0L;
        }

        @Override // com.google.android.exoplayer2.upstream.b
        public /* bridge */ /* synthetic */ long getTimeToFirstByteEstimateUs() {
            return super.getTimeToFirstByteEstimateUs();
        }

        @Override // com.google.android.exoplayer2.upstream.b
        @Nullable
        public f3.r getTransferListener() {
            return null;
        }

        @Override // com.google.android.exoplayer2.upstream.b
        public void removeEventListener(b.a aVar) {
        }

        /* synthetic */ e(a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class f implements w.c, u.a, Handler.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final w f23380a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final DownloadHelper f23381b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final f3.b f23382c = new f3.h(true, 65536);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final ArrayList f23383e = new ArrayList();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Handler f23384f = Util.createHandlerForCurrentOrMainLooper(new Handler.Callback() { // from class: com.google.android.exoplayer2.offline.c
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f23445a.b(message);
            }
        });

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final HandlerThread f23385g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Handler f23386h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public s3 f23387i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public u[] f23388j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f23389k;

        public f(w wVar, DownloadHelper downloadHelper) {
            this.f23380a = wVar;
            this.f23381b = downloadHelper;
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DownloadHelper");
            this.f23385g = handlerThread;
            handlerThread.start();
            Handler handlerCreateHandler = Util.createHandler(handlerThread.getLooper(), this);
            this.f23386h = handlerCreateHandler;
            handlerCreateHandler.sendEmptyMessage(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean b(Message message) {
            if (this.f23389k) {
                return false;
            }
            int i10 = message.what;
            if (i10 == 0) {
                try {
                    this.f23381b.v();
                } catch (ExoPlaybackException e10) {
                    this.f23384f.obtainMessage(1, new IOException(e10)).sendToTarget();
                }
                return true;
            }
            if (i10 != 1) {
                return false;
            }
            release();
            this.f23381b.u((IOException) Util.castNonNull(message.obj));
            return true;
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 0) {
                this.f23380a.prepareSource(this, null, u1.f55202b);
                this.f23386h.sendEmptyMessage(1);
                return true;
            }
            int i11 = 0;
            if (i10 == 1) {
                try {
                    if (this.f23388j == null) {
                        this.f23380a.maybeThrowSourceInfoRefreshError();
                    } else {
                        while (i11 < this.f23383e.size()) {
                            ((u) this.f23383e.get(i11)).maybeThrowPrepareError();
                            i11++;
                        }
                    }
                    this.f23386h.sendEmptyMessageDelayed(1, 100L);
                } catch (IOException e10) {
                    this.f23384f.obtainMessage(1, e10).sendToTarget();
                }
                return true;
            }
            if (i10 == 2) {
                u uVar = (u) message.obj;
                if (this.f23383e.contains(uVar)) {
                    uVar.continueLoading(0L);
                }
                return true;
            }
            if (i10 != 3) {
                return false;
            }
            u[] uVarArr = this.f23388j;
            if (uVarArr != null) {
                int length = uVarArr.length;
                while (i11 < length) {
                    this.f23380a.releasePeriod(uVarArr[i11]);
                    i11++;
                }
            }
            this.f23380a.releaseSource(this);
            this.f23386h.removeCallbacksAndMessages(null);
            this.f23385g.quit();
            return true;
        }

        @Override // com.google.android.exoplayer2.source.u.a
        public void onPrepared(u uVar) {
            this.f23383e.remove(uVar);
            if (this.f23383e.isEmpty()) {
                this.f23386h.removeMessages(1);
                this.f23384f.sendEmptyMessage(0);
            }
        }

        @Override // com.google.android.exoplayer2.source.w.c
        public void onSourceInfoRefreshed(w wVar, s3 s3Var) {
            u[] uVarArr;
            if (this.f23387i != null) {
                return;
            }
            if (s3Var.getWindow(0, new s3.d()).isLive()) {
                this.f23384f.obtainMessage(1, new LiveContentUnsupportedException()).sendToTarget();
                return;
            }
            this.f23387i = s3Var;
            this.f23388j = new u[s3Var.getPeriodCount()];
            int i10 = 0;
            while (true) {
                uVarArr = this.f23388j;
                if (i10 >= uVarArr.length) {
                    break;
                }
                u uVarCreatePeriod = this.f23380a.createPeriod(new w.b(s3Var.getUidOfPeriod(i10)), this.f23382c, 0L);
                this.f23388j[i10] = uVarCreatePeriod;
                this.f23383e.add(uVarCreatePeriod);
                i10++;
            }
            for (u uVar : uVarArr) {
                uVar.prepare(this, 0L);
            }
        }

        public void release() {
            if (this.f23389k) {
                return;
            }
            this.f23389k = true;
            this.f23386h.sendEmptyMessage(3);
        }

        @Override // com.google.android.exoplayer2.source.u.a, com.google.android.exoplayer2.source.r0.a
        public void onContinueLoadingRequested(u uVar) {
            if (this.f23383e.contains(uVar)) {
                this.f23386h.obtainMessage(2, uVar).sendToTarget();
            }
        }
    }

    public DownloadHelper(MediaItem mediaItem, @Nullable w wVar, TrackSelectionParameters trackSelectionParameters, RendererCapabilities[] rendererCapabilitiesArr) {
        this.f23367a = (MediaItem.h) Assertions.checkNotNull(mediaItem.f21141b);
        this.f23368b = wVar;
        a aVar = null;
        DefaultTrackSelector defaultTrackSelector = new DefaultTrackSelector(trackSelectionParameters, new d.a(aVar));
        this.f23369c = defaultTrackSelector;
        this.f23370d = rendererCapabilitiesArr;
        this.f23371e = new SparseIntArray();
        defaultTrackSelector.init(new y.a() { // from class: v2.d
            @Override // com.google.android.exoplayer2.trackselection.y.a
            public final void onTrackSelectionsInvalidated() {
                DownloadHelper.q();
            }
        }, new e(aVar));
        this.f23372f = Util.createHandlerForCurrentOrMainLooper();
        this.f23373g = new s3.d();
    }

    public static w createMediaSource(DownloadRequest downloadRequest, c.a aVar) {
        return createMediaSource(downloadRequest, aVar, null);
    }

    @Deprecated
    public static DownloadHelper forDash(Context context, Uri uri, c.a aVar, j3 j3Var) {
        return forDash(uri, aVar, j3Var, null, getDefaultTrackSelectorParameters(context));
    }

    @Deprecated
    public static DownloadHelper forHls(Context context, Uri uri, c.a aVar, j3 j3Var) {
        return forHls(uri, aVar, j3Var, null, getDefaultTrackSelectorParameters(context));
    }

    public static DownloadHelper forMediaItem(Context context, MediaItem mediaItem) {
        Assertions.checkArgument(m((MediaItem.h) Assertions.checkNotNull(mediaItem.f21141b)));
        return forMediaItem(mediaItem, getDefaultTrackSelectorParameters(context), null, null, null);
    }

    @Deprecated
    public static DownloadHelper forProgressive(Context context, Uri uri) {
        return forMediaItem(context, new MediaItem.c().setUri(uri).build());
    }

    @Deprecated
    public static DownloadHelper forSmoothStreaming(Uri uri, c.a aVar, j3 j3Var) {
        return forSmoothStreaming(uri, aVar, j3Var, null, f23366n);
    }

    public static DefaultTrackSelector.Parameters getDefaultTrackSelectorParameters(Context context) {
        return DefaultTrackSelector.Parameters.getDefaults(context).buildUpon().setForceHighestSupportedBitrate(true).setConstrainAudioChannelCountToDeviceCapabilities(false).build();
    }

    public static RendererCapabilities[] getRendererCapabilities(j3 j3Var) {
        h3[] h3VarArrCreateRenderers = j3Var.createRenderers(Util.createHandlerForCurrentOrMainLooper(), new a(), new b(), new o() { // from class: v2.f
            @Override // z2.o
            public final void onCues(z2.f fVar) {
                DownloadHelper.o(fVar);
            }
        }, new p2.d() { // from class: v2.g
            @Override // p2.d
            public final void onMetadata(Metadata metadata) {
                DownloadHelper.p(metadata);
            }
        });
        RendererCapabilities[] rendererCapabilitiesArr = new RendererCapabilities[h3VarArrCreateRenderers.length];
        for (int i10 = 0; i10 < h3VarArrCreateRenderers.length; i10++) {
            rendererCapabilitiesArr[i10] = h3VarArrCreateRenderers[i10].getCapabilities();
        }
        return rendererCapabilitiesArr;
    }

    private void j(int i10, TrackSelectionParameters trackSelectionParameters) throws ExoPlaybackException {
        this.f23369c.setParameters(trackSelectionParameters);
        w(i10);
        z5 it = trackSelectionParameters.f24313z.values().iterator();
        while (it.hasNext()) {
            this.f23369c.setParameters(trackSelectionParameters.buildUpon().setOverrideForType((com.google.android.exoplayer2.trackselection.w) it.next()).build());
            w(i10);
        }
    }

    private void k() {
        Assertions.checkState(this.f23374h);
    }

    private static w l(MediaItem mediaItem, c.a aVar, final DrmSessionManager drmSessionManager) {
        com.google.android.exoplayer2.source.o oVar = new com.google.android.exoplayer2.source.o(aVar, j.f79709a);
        if (drmSessionManager != null) {
            oVar.setDrmSessionManagerProvider(new com.google.android.exoplayer2.drm.r() { // from class: v2.c
                @Override // com.google.android.exoplayer2.drm.r
                public final DrmSessionManager get(MediaItem mediaItem2) {
                    return DownloadHelper.n(drmSessionManager, mediaItem2);
                }
            });
        }
        return oVar.createMediaSource(mediaItem);
    }

    private static boolean m(MediaItem.h hVar) {
        return Util.inferContentTypeForUriAndMimeType(hVar.f21209a, hVar.f21210b) == 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ DrmSessionManager n(DrmSessionManager drmSessionManager, MediaItem mediaItem) {
        return drmSessionManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void p(Metadata metadata) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void q() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(IOException iOException) {
        coil.intercept.a.a(Assertions.checkNotNull(null));
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s() {
        coil.intercept.a.a(Assertions.checkNotNull(null));
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(c cVar) {
        cVar.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u(final IOException iOException) {
        ((Handler) Assertions.checkNotNull(this.f23372f)).post(new Runnable() { // from class: v2.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f82830a.r(iOException);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        Assertions.checkNotNull(this.f23375i);
        Assertions.checkNotNull(this.f23375i.f23388j);
        Assertions.checkNotNull(this.f23375i.f23387i);
        int length = this.f23375i.f23388j.length;
        int length2 = this.f23370d.length;
        this.f23378l = (List[][]) Array.newInstance((Class<?>) List.class, length, length2);
        this.f23379m = (List[][]) Array.newInstance((Class<?>) List.class, length, length2);
        for (int i10 = 0; i10 < length; i10++) {
            for (int i11 = 0; i11 < length2; i11++) {
                this.f23378l[i10][i11] = new ArrayList();
                this.f23379m[i10][i11] = Collections.unmodifiableList(this.f23378l[i10][i11]);
            }
        }
        this.f23376j = new b1[length];
        this.f23377k = new s.a[length];
        for (int i12 = 0; i12 < length; i12++) {
            this.f23376j[i12] = this.f23375i.f23388j[i12].getTrackGroups();
            this.f23369c.onSelectionActivated(w(i12).f24405e);
            this.f23377k[i12] = (s.a) Assertions.checkNotNull(this.f23369c.getCurrentMappedTrackInfo());
        }
        x();
        ((Handler) Assertions.checkNotNull(this.f23372f)).post(new Runnable() { // from class: v2.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f82832a.s();
            }
        });
    }

    private z w(int i10) throws ExoPlaybackException {
        z zVarSelectTracks = this.f23369c.selectTracks(this.f23370d, this.f23376j[i10], new w.b(this.f23375i.f23387i.getUidOfPeriod(i10)), this.f23375i.f23387i);
        for (int i11 = 0; i11 < zVarSelectTracks.f24401a; i11++) {
            q qVar = zVarSelectTracks.f24403c[i11];
            if (qVar != null) {
                List list = this.f23378l[i10][i11];
                int i12 = 0;
                while (true) {
                    if (i12 >= list.size()) {
                        list.add(qVar);
                        break;
                    }
                    q qVar2 = (q) list.get(i12);
                    if (qVar2.getTrackGroup().equals(qVar.getTrackGroup())) {
                        this.f23371e.clear();
                        for (int i13 = 0; i13 < qVar2.length(); i13++) {
                            this.f23371e.put(qVar2.getIndexInTrackGroup(i13), 0);
                        }
                        for (int i14 = 0; i14 < qVar.length(); i14++) {
                            this.f23371e.put(qVar.getIndexInTrackGroup(i14), 0);
                        }
                        int[] iArr = new int[this.f23371e.size()];
                        for (int i15 = 0; i15 < this.f23371e.size(); i15++) {
                            iArr[i15] = this.f23371e.keyAt(i15);
                        }
                        list.set(i12, new d(qVar2.getTrackGroup(), iArr));
                    } else {
                        i12++;
                    }
                }
            }
        }
        return zVarSelectTracks;
    }

    private void x() {
        this.f23374h = true;
    }

    public void addAudioLanguagesToSelection(String... strArr) {
        try {
            k();
            DefaultTrackSelector.Parameters.a aVarBuildUpon = f23366n.buildUpon();
            aVarBuildUpon.setForceHighestSupportedBitrate(true);
            for (RendererCapabilities rendererCapabilities : this.f23370d) {
                int trackType = rendererCapabilities.getTrackType();
                aVarBuildUpon.setTrackTypeDisabled(trackType, trackType != 1);
            }
            int periodCount = getPeriodCount();
            for (String str : strArr) {
                TrackSelectionParameters trackSelectionParametersBuild = aVarBuildUpon.setPreferredAudioLanguage(str).build();
                for (int i10 = 0; i10 < periodCount; i10++) {
                    j(i10, trackSelectionParametersBuild);
                }
            }
        } catch (ExoPlaybackException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public void addTextLanguagesToSelection(boolean z10, String... strArr) {
        try {
            k();
            DefaultTrackSelector.Parameters.a aVarBuildUpon = f23366n.buildUpon();
            aVarBuildUpon.setSelectUndeterminedTextLanguage(z10);
            aVarBuildUpon.setForceHighestSupportedBitrate(true);
            for (RendererCapabilities rendererCapabilities : this.f23370d) {
                int trackType = rendererCapabilities.getTrackType();
                aVarBuildUpon.setTrackTypeDisabled(trackType, trackType != 3);
            }
            int periodCount = getPeriodCount();
            for (String str : strArr) {
                TrackSelectionParameters trackSelectionParametersBuild = aVarBuildUpon.setPreferredTextLanguage(str).build();
                for (int i10 = 0; i10 < periodCount; i10++) {
                    j(i10, trackSelectionParametersBuild);
                }
            }
        } catch (ExoPlaybackException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public void addTrackSelection(int i10, TrackSelectionParameters trackSelectionParameters) {
        try {
            k();
            j(i10, trackSelectionParameters);
        } catch (ExoPlaybackException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public void addTrackSelectionForSingleRenderer(int i10, int i11, DefaultTrackSelector.Parameters parameters, List<DefaultTrackSelector.d> list) {
        try {
            k();
            DefaultTrackSelector.Parameters.a aVarBuildUpon = parameters.buildUpon();
            int i12 = 0;
            while (i12 < this.f23377k[i10].getRendererCount()) {
                aVarBuildUpon.setRendererDisabled(i12, i12 != i11);
                i12++;
            }
            if (list.isEmpty()) {
                j(i10, aVarBuildUpon.build());
                return;
            }
            b1 trackGroups = this.f23377k[i10].getTrackGroups(i11);
            for (int i13 = 0; i13 < list.size(); i13++) {
                aVarBuildUpon.setSelectionOverride(i11, trackGroups, list.get(i13));
                j(i10, aVarBuildUpon.build());
            }
        } catch (ExoPlaybackException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public void clearTrackSelections(int i10) {
        k();
        for (int i11 = 0; i11 < this.f23370d.length; i11++) {
            this.f23378l[i10][i11].clear();
        }
    }

    public DownloadRequest getDownloadRequest(@Nullable byte[] bArr) {
        return getDownloadRequest(this.f23367a.f21209a.toString(), bArr);
    }

    @Nullable
    public Object getManifest() {
        if (this.f23368b == null) {
            return null;
        }
        k();
        if (this.f23375i.f23387i.getWindowCount() > 0) {
            return this.f23375i.f23387i.getWindow(0, this.f23373g).f23565e;
        }
        return null;
    }

    public s.a getMappedTrackInfo(int i10) {
        k();
        return this.f23377k[i10];
    }

    public int getPeriodCount() {
        if (this.f23368b == null) {
            return 0;
        }
        k();
        return this.f23376j.length;
    }

    public b1 getTrackGroups(int i10) {
        k();
        return this.f23376j[i10];
    }

    public List<q> getTrackSelections(int i10, int i11) {
        k();
        return this.f23379m[i10][i11];
    }

    public x3 getTracks(int i10) {
        k();
        return TrackSelectionUtil.buildTracks(this.f23377k[i10], (List<? extends t>[]) this.f23379m[i10]);
    }

    public void prepare(final c cVar) {
        Assertions.checkState(true);
        w wVar = this.f23368b;
        if (wVar != null) {
            this.f23375i = new f(wVar, this);
        } else {
            this.f23372f.post(new Runnable(cVar) { // from class: v2.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f82829a.t(null);
                }
            });
        }
    }

    public void release() {
        f fVar = this.f23375i;
        if (fVar != null) {
            fVar.release();
        }
        this.f23369c.release();
    }

    public void replaceTrackSelections(int i10, TrackSelectionParameters trackSelectionParameters) {
        try {
            k();
            clearTrackSelections(i10);
            j(i10, trackSelectionParameters);
        } catch (ExoPlaybackException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static w createMediaSource(DownloadRequest downloadRequest, c.a aVar, @Nullable DrmSessionManager drmSessionManager) {
        return l(downloadRequest.toMediaItem(), aVar, drmSessionManager);
    }

    @Deprecated
    public static DownloadHelper forProgressive(Context context, Uri uri, @Nullable String str) {
        return forMediaItem(context, new MediaItem.c().setUri(uri).setCustomCacheKey(str).build());
    }

    @Deprecated
    public static DownloadHelper forSmoothStreaming(Context context, Uri uri, c.a aVar, j3 j3Var) {
        return forSmoothStreaming(uri, aVar, j3Var, null, getDefaultTrackSelectorParameters(context));
    }

    public DownloadRequest getDownloadRequest(String str, @Nullable byte[] bArr) {
        DownloadRequest.b mimeType = new DownloadRequest.b(str, this.f23367a.f21209a).setMimeType(this.f23367a.f21210b);
        MediaItem.f fVar = this.f23367a.f21211c;
        DownloadRequest.b data = mimeType.setKeySetId(fVar != null ? fVar.getKeySetId() : null).setCustomCacheKey(this.f23367a.f21214f).setData(bArr);
        if (this.f23368b == null) {
            return data.build();
        }
        k();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int length = this.f23378l.length;
        for (int i10 = 0; i10 < length; i10++) {
            arrayList2.clear();
            int length2 = this.f23378l[i10].length;
            for (int i11 = 0; i11 < length2; i11++) {
                arrayList2.addAll(this.f23378l[i10][i11]);
            }
            arrayList.addAll(this.f23375i.f23388j[i10].getStreamKeys(arrayList2));
        }
        return data.setStreamKeys(arrayList).build();
    }

    @Deprecated
    public static DownloadHelper forDash(Uri uri, c.a aVar, j3 j3Var, @Nullable DrmSessionManager drmSessionManager, TrackSelectionParameters trackSelectionParameters) {
        return forMediaItem(new MediaItem.c().setUri(uri).setMimeType("application/dash+xml").build(), trackSelectionParameters, j3Var, aVar, drmSessionManager);
    }

    @Deprecated
    public static DownloadHelper forHls(Uri uri, c.a aVar, j3 j3Var, @Nullable DrmSessionManager drmSessionManager, TrackSelectionParameters trackSelectionParameters) {
        return forMediaItem(new MediaItem.c().setUri(uri).setMimeType("application/x-mpegURL").build(), trackSelectionParameters, j3Var, aVar, drmSessionManager);
    }

    public static DownloadHelper forMediaItem(Context context, MediaItem mediaItem, @Nullable j3 j3Var, @Nullable c.a aVar) {
        return forMediaItem(mediaItem, getDefaultTrackSelectorParameters(context), j3Var, aVar, null);
    }

    @Deprecated
    public static DownloadHelper forSmoothStreaming(Uri uri, c.a aVar, j3 j3Var, @Nullable DrmSessionManager drmSessionManager, TrackSelectionParameters trackSelectionParameters) {
        return forMediaItem(new MediaItem.c().setUri(uri).setMimeType("application/vnd.ms-sstr+xml").build(), trackSelectionParameters, j3Var, aVar, drmSessionManager);
    }

    public static DownloadHelper forMediaItem(MediaItem mediaItem, TrackSelectionParameters trackSelectionParameters, @Nullable j3 j3Var, @Nullable c.a aVar) {
        return forMediaItem(mediaItem, trackSelectionParameters, j3Var, aVar, null);
    }

    public static DownloadHelper forMediaItem(MediaItem mediaItem, TrackSelectionParameters trackSelectionParameters, @Nullable j3 j3Var, @Nullable c.a aVar, @Nullable DrmSessionManager drmSessionManager) {
        RendererCapabilities[] rendererCapabilities;
        boolean zM = m((MediaItem.h) Assertions.checkNotNull(mediaItem.f21141b));
        Assertions.checkArgument(zM || aVar != null);
        w wVarL = zM ? null : l(mediaItem, (c.a) Util.castNonNull(aVar), drmSessionManager);
        if (j3Var != null) {
            rendererCapabilities = getRendererCapabilities(j3Var);
        } else {
            rendererCapabilities = new RendererCapabilities[0];
        }
        return new DownloadHelper(mediaItem, wVarL, trackSelectionParameters, rendererCapabilities);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void o(z2.f fVar) {
    }

    private static final class d extends com.google.android.exoplayer2.trackselection.c {

        private static final class a implements q.b {
            private a() {
            }

            @Override // com.google.android.exoplayer2.trackselection.q.b
            public q[] createTrackSelections(q.a[] aVarArr, com.google.android.exoplayer2.upstream.b bVar, w.b bVar2, s3 s3Var) {
                q[] qVarArr = new q[aVarArr.length];
                for (int i10 = 0; i10 < aVarArr.length; i10++) {
                    q.a aVar = aVarArr[i10];
                    qVarArr[i10] = aVar == null ? null : new d(aVar.f24380a, aVar.f24381b);
                }
                return qVarArr;
            }

            /* synthetic */ a(a aVar) {
                this();
            }
        }

        public d(z0 z0Var, int[] iArr) {
            super(z0Var, iArr);
        }

        @Override // com.google.android.exoplayer2.trackselection.c, com.google.android.exoplayer2.trackselection.q
        public int getSelectedIndex() {
            return 0;
        }

        @Override // com.google.android.exoplayer2.trackselection.c, com.google.android.exoplayer2.trackselection.q
        @Nullable
        public Object getSelectionData() {
            return null;
        }

        @Override // com.google.android.exoplayer2.trackselection.c, com.google.android.exoplayer2.trackselection.q
        public int getSelectionReason() {
            return 0;
        }

        @Override // com.google.android.exoplayer2.trackselection.c, com.google.android.exoplayer2.trackselection.q
        public /* bridge */ /* synthetic */ void onDiscontinuity() {
            super.onDiscontinuity();
        }

        @Override // com.google.android.exoplayer2.trackselection.c, com.google.android.exoplayer2.trackselection.q
        public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(boolean z10) {
            super.onPlayWhenReadyChanged(z10);
        }

        @Override // com.google.android.exoplayer2.trackselection.c, com.google.android.exoplayer2.trackselection.q
        public /* bridge */ /* synthetic */ void onRebuffer() {
            super.onRebuffer();
        }

        @Override // com.google.android.exoplayer2.trackselection.c, com.google.android.exoplayer2.trackselection.q
        public /* bridge */ /* synthetic */ boolean shouldCancelChunkLoad(long j10, y2.a aVar, List list) {
            return super.shouldCancelChunkLoad(j10, aVar, list);
        }

        @Override // com.google.android.exoplayer2.trackselection.c, com.google.android.exoplayer2.trackselection.q
        public void updateSelectedTrack(long j10, long j11, long j12, List<? extends y2.b> list, y2.c[] cVarArr) {
        }
    }
}
