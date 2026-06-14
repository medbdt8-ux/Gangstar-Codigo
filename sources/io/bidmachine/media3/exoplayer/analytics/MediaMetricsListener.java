package io.bidmachine.media3.exoplayer.analytics;

import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.PlaybackStateEvent;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.media3.common.MediaLibraryInfo;
import androidx.media3.exoplayer.analytics.h2;
import androidx.media3.exoplayer.analytics.i3;
import androidx.media3.exoplayer.analytics.j3;
import androidx.media3.exoplayer.analytics.l3;
import androidx.media3.exoplayer.analytics.m3;
import androidx.media3.exoplayer.analytics.n3;
import androidx.media3.exoplayer.analytics.s2;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.z5;
import io.bidmachine.media3.common.AudioAttributes;
import io.bidmachine.media3.common.C;
import io.bidmachine.media3.common.DeviceInfo;
import io.bidmachine.media3.common.DrmInitData;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.common.MediaMetadata;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.PlaybackException;
import io.bidmachine.media3.common.PlaybackParameters;
import io.bidmachine.media3.common.Player;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.TrackSelectionParameters;
import io.bidmachine.media3.common.Tracks;
import io.bidmachine.media3.common.VideoSize;
import io.bidmachine.media3.common.r;
import io.bidmachine.media3.common.text.Cue;
import io.bidmachine.media3.common.text.CueGroup;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.BackgroundExecutor;
import io.bidmachine.media3.common.util.NetworkTypeObserver;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.datasource.FileDataSource;
import io.bidmachine.media3.datasource.HttpDataSource;
import io.bidmachine.media3.datasource.UdpDataSource;
import io.bidmachine.media3.exoplayer.ExoPlaybackException;
import io.bidmachine.media3.exoplayer.analytics.a;
import io.bidmachine.media3.exoplayer.analytics.d;
import io.bidmachine.media3.exoplayer.audio.AudioSink;
import io.bidmachine.media3.exoplayer.drm.DefaultDrmSessionManager;
import io.bidmachine.media3.exoplayer.drm.DrmSession;
import io.bidmachine.media3.exoplayer.drm.UnsupportedDrmException;
import io.bidmachine.media3.exoplayer.i;
import io.bidmachine.media3.exoplayer.j;
import io.bidmachine.media3.exoplayer.mediacodec.MediaCodecDecoderException;
import io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer;
import io.bidmachine.media3.exoplayer.source.LoadEventInfo;
import io.bidmachine.media3.exoplayer.source.x;
import io.bidmachine.media3.exoplayer.source.z;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes9.dex */
@RequiresApi(31)
public final class MediaMetricsListener implements io.bidmachine.media3.exoplayer.analytics.a, d.a {
    private int A;
    private boolean B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f58603a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f58605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PlaybackSession f58606d;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f58612j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PlaybackMetrics.Builder f58613k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f58614l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private PlaybackException f58617o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private b f58618p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private b f58619q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private b f58620r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Format f58621s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Format f58622t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Format f58623u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f58624v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f58625w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f58626x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f58627y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f58628z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f58604b = BackgroundExecutor.get();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Timeline.Window f58608f = new Timeline.Window();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Timeline.Period f58609g = new Timeline.Period();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final HashMap f58611i = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HashMap f58610h = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f58607e = SystemClock.elapsedRealtime();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f58615m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f58616n = 0;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f58629a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f58630b;

        public a(int i10, int i11) {
            this.f58629a = i10;
            this.f58630b = i11;
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Format f58631a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f58632b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f58633c;

        public b(Format format, int i10, String str) {
            this.f58631a = format;
            this.f58632b = i10;
            this.f58633c = str;
        }
    }

    private MediaMetricsListener(Context context, PlaybackSession playbackSession) {
        this.f58603a = context.getApplicationContext();
        this.f58606d = playbackSession;
        c cVar = new c();
        this.f58605c = cVar;
        cVar.setListener(this);
    }

    private void A(Player player, a.b bVar) {
        DrmInitData drmInitDataI;
        if (bVar.contains(0)) {
            a.C0837a eventTime = bVar.getEventTime(0);
            if (this.f58613k != null) {
                C(eventTime.f58663b, eventTime.f58665d);
            }
        }
        if (bVar.contains(2) && this.f58613k != null && (drmInitDataI = i(player.getCurrentTracks().getGroups())) != null) {
            h2.a(Util.castNonNull(this.f58613k)).setDrmType(j(drmInitDataI));
        }
        if (bVar.contains(1011)) {
            this.A++;
        }
    }

    private void B(long j10, Format format, int i10) {
        if (Objects.equals(this.f58623u, format)) {
            return;
        }
        if (this.f58623u == null && i10 == 0) {
            i10 = 1;
        }
        this.f58623u = format;
        E(2, j10, format, i10);
    }

    private void C(Timeline timeline, z.b bVar) {
        int indexOfPeriod;
        PlaybackMetrics.Builder builder = this.f58613k;
        if (bVar == null || (indexOfPeriod = timeline.getIndexOfPeriod(bVar.f60800a)) == -1) {
            return;
        }
        timeline.getPeriod(indexOfPeriod, this.f58609g);
        timeline.getWindow(this.f58609g.f57650c, this.f58608f);
        builder.setStreamType(n(this.f58608f.f57667c));
        Timeline.Window window = this.f58608f;
        if (window.f57677m != -9223372036854775807L && !window.f57675k && !window.f57673i && !window.isLive()) {
            builder.setMediaDurationMillis(this.f58608f.getDurationMs());
        }
        builder.setPlaybackType(this.f58608f.isLive() ? 2 : 1);
        this.B = true;
    }

    private void D(long j10, Format format, int i10) {
        if (Objects.equals(this.f58621s, format)) {
            return;
        }
        if (this.f58621s == null && i10 == 0) {
            i10 = 1;
        }
        this.f58621s = format;
        E(1, j10, format, i10);
    }

    private void E(int i10, long j10, Format format, int i11) {
        TrackChangeEvent.Builder timeSinceCreatedMillis = i3.a(i10).setTimeSinceCreatedMillis(j10 - this.f58607e);
        if (format != null) {
            timeSinceCreatedMillis.setTrackState(1);
            timeSinceCreatedMillis.setTrackChangeReason(o(i11));
            String str = format.f57308n;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = format.f57309o;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = format.f57305k;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i12 = format.f57304j;
            if (i12 != -1) {
                timeSinceCreatedMillis.setBitrate(i12);
            }
            int i13 = format.f57316v;
            if (i13 != -1) {
                timeSinceCreatedMillis.setWidth(i13);
            }
            int i14 = format.f57317w;
            if (i14 != -1) {
                timeSinceCreatedMillis.setHeight(i14);
            }
            int i15 = format.E;
            if (i15 != -1) {
                timeSinceCreatedMillis.setChannelCount(i15);
            }
            int i16 = format.F;
            if (i16 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i16);
            }
            String str4 = format.f57298d;
            if (str4 != null) {
                Pair pairL = l(str4);
                timeSinceCreatedMillis.setLanguage((String) pairL.first);
                Object obj = pairL.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f10 = format.f57318x;
            if (f10 != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f10);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.B = true;
        final TrackChangeEvent trackChangeEventBuild = timeSinceCreatedMillis.build();
        this.f58604b.execute(new Runnable() { // from class: r7.y1
            @Override // java.lang.Runnable
            public final void run() {
                this.f82327a.t(trackChangeEventBuild);
            }
        });
    }

    private int F(Player player) {
        int playbackState = player.getPlaybackState();
        if (this.f58624v) {
            return 5;
        }
        if (this.f58626x) {
            return 13;
        }
        if (playbackState == 4) {
            return 11;
        }
        if (playbackState == 2) {
            int i10 = this.f58615m;
            if (i10 == 0 || i10 == 2 || i10 == 12) {
                return 2;
            }
            if (player.getPlayWhenReady()) {
                return player.getPlaybackSuppressionReason() != 0 ? 10 : 6;
            }
            return 7;
        }
        if (playbackState == 3) {
            if (player.getPlayWhenReady()) {
                return player.getPlaybackSuppressionReason() != 0 ? 9 : 3;
            }
            return 4;
        }
        if (playbackState != 1 || this.f58615m == 0) {
            return this.f58615m;
        }
        return 12;
    }

    @Nullable
    public static MediaMetricsListener create(Context context) {
        MediaMetricsManager mediaMetricsManagerA = s2.a(context.getSystemService("media_metrics"));
        if (mediaMetricsManagerA == null) {
            return null;
        }
        return new MediaMetricsListener(context, mediaMetricsManagerA.createPlaybackSession());
    }

    private boolean f(b bVar) {
        return bVar != null && bVar.f58633c.equals(this.f58605c.getActiveSessionId());
    }

    private void g() {
        PlaybackMetrics.Builder builder = this.f58613k;
        if (builder != null && this.B) {
            builder.setAudioUnderrunCount(this.A);
            this.f58613k.setVideoFramesDropped(this.f58627y);
            this.f58613k.setVideoFramesPlayed(this.f58628z);
            Long l10 = (Long) this.f58610h.get(this.f58612j);
            this.f58613k.setNetworkTransferDurationMillis(l10 == null ? 0L : l10.longValue());
            Long l11 = (Long) this.f58611i.get(this.f58612j);
            this.f58613k.setNetworkBytesRead(l11 == null ? 0L : l11.longValue());
            this.f58613k.setStreamSource((l11 == null || l11.longValue() <= 0) ? 0 : 1);
            final PlaybackMetrics playbackMetricsBuild = this.f58613k.build();
            this.f58604b.execute(new Runnable() { // from class: r7.x1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f82321a.p(playbackMetricsBuild);
                }
            });
        }
        this.f58613k = null;
        this.f58612j = null;
        this.A = 0;
        this.f58627y = 0;
        this.f58628z = 0;
        this.f58621s = null;
        this.f58622t = null;
        this.f58623u = null;
        this.B = false;
    }

    private static int h(int i10) {
        switch (Util.getErrorCodeForMediaDrmErrorCode(i10)) {
            case 6002:
                return 24;
            case 6003:
                return 28;
            case androidx.media3.common.PlaybackException.ERROR_CODE_DRM_LICENSE_ACQUISITION_FAILED /* 6004 */:
                return 25;
            case androidx.media3.common.PlaybackException.ERROR_CODE_DRM_DISALLOWED_OPERATION /* 6005 */:
                return 26;
            default:
                return 27;
        }
    }

    private static DrmInitData i(ImmutableList immutableList) {
        DrmInitData drmInitData;
        z5 it = immutableList.iterator();
        while (it.hasNext()) {
            Tracks.Group group = (Tracks.Group) it.next();
            for (int i10 = 0; i10 < group.f57780a; i10++) {
                if (group.isTrackSelected(i10) && (drmInitData = group.getTrackFormat(i10).f57313s) != null) {
                    return drmInitData;
                }
            }
        }
        return null;
    }

    private static int j(DrmInitData drmInitData) {
        for (int i10 = 0; i10 < drmInitData.f57264e; i10++) {
            UUID uuid = drmInitData.get(i10).f57266b;
            if (uuid.equals(C.f57225d)) {
                return 3;
            }
            if (uuid.equals(C.f57226e)) {
                return 2;
            }
            if (uuid.equals(C.f57224c)) {
                return 6;
            }
        }
        return 1;
    }

    private static a k(PlaybackException playbackException, Context context, boolean z10) {
        int i10;
        boolean z11;
        if (playbackException.errorCode == 1001) {
            return new a(20, 0);
        }
        if (playbackException instanceof ExoPlaybackException) {
            ExoPlaybackException exoPlaybackException = (ExoPlaybackException) playbackException;
            z11 = exoPlaybackException.type == 1;
            i10 = exoPlaybackException.rendererFormatSupport;
        } else {
            i10 = 0;
            z11 = false;
        }
        Throwable th = (Throwable) Assertions.checkNotNull(playbackException.getCause());
        if (!(th instanceof IOException)) {
            if (z11 && (i10 == 0 || i10 == 1)) {
                return new a(35, 0);
            }
            if (z11 && i10 == 3) {
                return new a(15, 0);
            }
            if (z11 && i10 == 2) {
                return new a(23, 0);
            }
            if (th instanceof MediaCodecRenderer.DecoderInitializationException) {
                return new a(13, Util.getErrorCodeFromPlatformDiagnosticsInfo(((MediaCodecRenderer.DecoderInitializationException) th).diagnosticInfo));
            }
            if (th instanceof MediaCodecDecoderException) {
                return new a(14, ((MediaCodecDecoderException) th).errorCode);
            }
            if (th instanceof OutOfMemoryError) {
                return new a(14, 0);
            }
            if (th instanceof AudioSink.InitializationException) {
                return new a(17, ((AudioSink.InitializationException) th).audioTrackState);
            }
            if (th instanceof AudioSink.WriteException) {
                return new a(18, ((AudioSink.WriteException) th).errorCode);
            }
            if (!(th instanceof MediaCodec.CryptoException)) {
                return new a(22, 0);
            }
            int errorCode = ((MediaCodec.CryptoException) th).getErrorCode();
            return new a(h(errorCode), errorCode);
        }
        if (th instanceof HttpDataSource.InvalidResponseCodeException) {
            return new a(5, ((HttpDataSource.InvalidResponseCodeException) th).responseCode);
        }
        if ((th instanceof HttpDataSource.InvalidContentTypeException) || (th instanceof ParserException)) {
            return new a(z10 ? 10 : 11, 0);
        }
        boolean z12 = th instanceof HttpDataSource.HttpDataSourceException;
        if (z12 || (th instanceof UdpDataSource.UdpDataSourceException)) {
            if (NetworkTypeObserver.getInstance(context).getNetworkType() == 1) {
                return new a(3, 0);
            }
            Throwable cause = th.getCause();
            return cause instanceof UnknownHostException ? new a(6, 0) : cause instanceof SocketTimeoutException ? new a(7, 0) : (z12 && ((HttpDataSource.HttpDataSourceException) th).type == 1) ? new a(4, 0) : new a(8, 0);
        }
        if (playbackException.errorCode == 1002) {
            return new a(21, 0);
        }
        if (th instanceof DrmSession.DrmSessionException) {
            Throwable th2 = (Throwable) Assertions.checkNotNull(th.getCause());
            if (!(th2 instanceof MediaDrm.MediaDrmStateException)) {
                return (Util.f58026a < 23 || !(th2 instanceof MediaDrmResetException)) ? th2 instanceof NotProvisionedException ? new a(24, 0) : th2 instanceof DeniedByServerException ? new a(29, 0) : th2 instanceof UnsupportedDrmException ? new a(23, 0) : th2 instanceof DefaultDrmSessionManager.MissingSchemeDataException ? new a(28, 0) : new a(30, 0) : new a(27, 0);
            }
            int errorCodeFromPlatformDiagnosticsInfo = Util.getErrorCodeFromPlatformDiagnosticsInfo(((MediaDrm.MediaDrmStateException) th2).getDiagnosticInfo());
            return new a(h(errorCodeFromPlatformDiagnosticsInfo), errorCodeFromPlatformDiagnosticsInfo);
        }
        if (!(th instanceof FileDataSource.FileDataSourceException) || !(th.getCause() instanceof FileNotFoundException)) {
            return new a(9, 0);
        }
        Throwable cause2 = ((Throwable) Assertions.checkNotNull(th.getCause())).getCause();
        return ((cause2 instanceof ErrnoException) && ((ErrnoException) cause2).errno == OsConstants.EACCES) ? new a(32, 0) : new a(31, 0);
    }

    private static Pair l(String str) {
        String[] strArrSplit = Util.split(str, "-");
        return Pair.create(strArrSplit[0], strArrSplit.length >= 2 ? strArrSplit[1] : null);
    }

    private static int m(Context context) {
        switch (NetworkTypeObserver.getInstance(context).getNetworkType()) {
            case 0:
                return 0;
            case 1:
                return 9;
            case 2:
                return 2;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
            case 8:
            default:
                return 1;
            case 7:
                return 3;
            case 9:
                return 8;
            case 10:
                return 7;
        }
    }

    private static int n(MediaItem mediaItem) {
        MediaItem.LocalConfiguration localConfiguration = mediaItem.f57363b;
        if (localConfiguration == null) {
            return 0;
        }
        int iInferContentTypeForUriAndMimeType = Util.inferContentTypeForUriAndMimeType(localConfiguration.f57446a, localConfiguration.f57447b);
        if (iInferContentTypeForUriAndMimeType == 0) {
            return 3;
        }
        if (iInferContentTypeForUriAndMimeType != 1) {
            return iInferContentTypeForUriAndMimeType != 2 ? 1 : 4;
        }
        return 5;
    }

    private static int o(int i10) {
        if (i10 == 1) {
            return 2;
        }
        if (i10 != 2) {
            return i10 != 3 ? 1 : 4;
        }
        return 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(PlaybackMetrics playbackMetrics) {
        this.f58606d.reportPlaybackMetrics(playbackMetrics);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(NetworkEvent networkEvent) {
        this.f58606d.reportNetworkEvent(networkEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(PlaybackErrorEvent playbackErrorEvent) {
        this.f58606d.reportPlaybackErrorEvent(playbackErrorEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(PlaybackStateEvent playbackStateEvent) {
        this.f58606d.reportPlaybackStateEvent(playbackStateEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(TrackChangeEvent trackChangeEvent) {
        this.f58606d.reportTrackChangeEvent(trackChangeEvent);
    }

    private void u(a.b bVar) {
        for (int i10 = 0; i10 < bVar.size(); i10++) {
            int i11 = bVar.get(i10);
            a.C0837a eventTime = bVar.getEventTime(i11);
            if (i11 == 0) {
                this.f58605c.updateSessionsWithTimelineChange(eventTime);
            } else if (i11 == 11) {
                this.f58605c.updateSessionsWithDiscontinuity(eventTime, this.f58614l);
            } else {
                this.f58605c.updateSessions(eventTime);
            }
        }
    }

    private void v(long j10) {
        int iM = m(this.f58603a);
        if (iM != this.f58616n) {
            this.f58616n = iM;
            final NetworkEvent networkEventBuild = j3.a().setNetworkType(iM).setTimeSinceCreatedMillis(j10 - this.f58607e).build();
            this.f58604b.execute(new Runnable() { // from class: r7.w1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f82315a.q(networkEventBuild);
                }
            });
        }
    }

    private void w(long j10) {
        PlaybackException playbackException = this.f58617o;
        if (playbackException == null) {
            return;
        }
        a aVarK = k(playbackException, this.f58603a, this.f58625w == 4);
        final PlaybackErrorEvent playbackErrorEventBuild = m3.a().setTimeSinceCreatedMillis(j10 - this.f58607e).setErrorCode(aVarK.f58629a).setSubErrorCode(aVarK.f58630b).setException(playbackException).build();
        this.f58604b.execute(new Runnable() { // from class: r7.a2
            @Override // java.lang.Runnable
            public final void run() {
                this.f82161a.r(playbackErrorEventBuild);
            }
        });
        this.B = true;
        this.f58617o = null;
    }

    private void x(Player player, a.b bVar, long j10) {
        if (player.getPlaybackState() != 2) {
            this.f58624v = false;
        }
        if (player.getPlayerError() == null) {
            this.f58626x = false;
        } else if (bVar.contains(10)) {
            this.f58626x = true;
        }
        int iF = F(player);
        if (this.f58615m != iF) {
            this.f58615m = iF;
            this.B = true;
            final PlaybackStateEvent playbackStateEventBuild = n3.a().setState(this.f58615m).setTimeSinceCreatedMillis(j10 - this.f58607e).build();
            this.f58604b.execute(new Runnable() { // from class: r7.z1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f82333a.s(playbackStateEventBuild);
                }
            });
        }
    }

    private void y(Player player, a.b bVar, long j10) {
        if (bVar.contains(2)) {
            Tracks currentTracks = player.getCurrentTracks();
            boolean zIsTypeSelected = currentTracks.isTypeSelected(2);
            boolean zIsTypeSelected2 = currentTracks.isTypeSelected(1);
            boolean zIsTypeSelected3 = currentTracks.isTypeSelected(3);
            if (zIsTypeSelected || zIsTypeSelected2 || zIsTypeSelected3) {
                if (!zIsTypeSelected) {
                    D(j10, null, 0);
                }
                if (!zIsTypeSelected2) {
                    z(j10, null, 0);
                }
                if (!zIsTypeSelected3) {
                    B(j10, null, 0);
                }
            }
        }
        if (f(this.f58618p)) {
            b bVar2 = this.f58618p;
            Format format = bVar2.f58631a;
            if (format.f57317w != -1) {
                D(j10, format, bVar2.f58632b);
                this.f58618p = null;
            }
        }
        if (f(this.f58619q)) {
            b bVar3 = this.f58619q;
            z(j10, bVar3.f58631a, bVar3.f58632b);
            this.f58619q = null;
        }
        if (f(this.f58620r)) {
            b bVar4 = this.f58620r;
            B(j10, bVar4.f58631a, bVar4.f58632b);
            this.f58620r = null;
        }
    }

    private void z(long j10, Format format, int i10) {
        if (Objects.equals(this.f58622t, format)) {
            return;
        }
        if (this.f58622t == null && i10 == 0) {
            i10 = 1;
        }
        this.f58622t = format;
        E(0, j10, format, i10);
    }

    public LogSessionId getLogSessionId() {
        return this.f58606d.getSessionId();
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.d.a
    public void onAdPlaybackStarted(a.C0837a c0837a, String str, String str2) {
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onAudioAttributesChanged(a.C0837a c0837a, AudioAttributes audioAttributes) {
        super.onAudioAttributesChanged(c0837a, audioAttributes);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onAudioCodecError(a.C0837a c0837a, Exception exc) {
        super.onAudioCodecError(c0837a, exc);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    @Deprecated
    public /* bridge */ /* synthetic */ void onAudioDecoderInitialized(a.C0837a c0837a, String str, long j10) {
        super.onAudioDecoderInitialized(c0837a, str, j10);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onAudioDecoderReleased(a.C0837a c0837a, String str) {
        super.onAudioDecoderReleased(c0837a, str);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onAudioDisabled(a.C0837a c0837a, i iVar) {
        super.onAudioDisabled(c0837a, iVar);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onAudioEnabled(a.C0837a c0837a, i iVar) {
        super.onAudioEnabled(c0837a, iVar);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onAudioInputFormatChanged(a.C0837a c0837a, Format format, @Nullable j jVar) {
        super.onAudioInputFormatChanged(c0837a, format, jVar);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onAudioPositionAdvancing(a.C0837a c0837a, long j10) {
        super.onAudioPositionAdvancing(c0837a, j10);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onAudioSessionIdChanged(a.C0837a c0837a, int i10) {
        super.onAudioSessionIdChanged(c0837a, i10);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onAudioSinkError(a.C0837a c0837a, Exception exc) {
        super.onAudioSinkError(c0837a, exc);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onAudioTrackInitialized(a.C0837a c0837a, AudioSink.a aVar) {
        super.onAudioTrackInitialized(c0837a, aVar);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onAudioTrackReleased(a.C0837a c0837a, AudioSink.a aVar) {
        super.onAudioTrackReleased(c0837a, aVar);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onAudioUnderrun(a.C0837a c0837a, int i10, long j10, long j11) {
        super.onAudioUnderrun(c0837a, i10, j10, j11);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onAvailableCommandsChanged(a.C0837a c0837a, Player.Commands commands) {
        super.onAvailableCommandsChanged(c0837a, commands);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public void onBandwidthEstimate(a.C0837a c0837a, int i10, long j10, long j11) {
        z.b bVar = c0837a.f58665d;
        if (bVar != null) {
            String sessionForMediaPeriodId = this.f58605c.getSessionForMediaPeriodId(c0837a.f58663b, (z.b) Assertions.checkNotNull(bVar));
            Long l10 = (Long) this.f58611i.get(sessionForMediaPeriodId);
            Long l11 = (Long) this.f58610h.get(sessionForMediaPeriodId);
            this.f58611i.put(sessionForMediaPeriodId, Long.valueOf((l10 == null ? 0L : l10.longValue()) + j10));
            this.f58610h.put(sessionForMediaPeriodId, Long.valueOf((l11 != null ? l11.longValue() : 0L) + ((long) i10)));
        }
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onCues(a.C0837a c0837a, CueGroup cueGroup) {
        super.onCues(c0837a, cueGroup);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onDeviceInfoChanged(a.C0837a c0837a, DeviceInfo deviceInfo) {
        super.onDeviceInfoChanged(c0837a, deviceInfo);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onDeviceVolumeChanged(a.C0837a c0837a, int i10, boolean z10) {
        super.onDeviceVolumeChanged(c0837a, i10, z10);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public void onDownstreamFormatChanged(a.C0837a c0837a, x xVar) {
        if (c0837a.f58665d == null) {
            return;
        }
        b bVar = new b((Format) Assertions.checkNotNull(xVar.f60791c), xVar.f60792d, this.f58605c.getSessionForMediaPeriodId(c0837a.f58663b, (z.b) Assertions.checkNotNull(c0837a.f58665d)));
        int i10 = xVar.f60790b;
        if (i10 != 0) {
            if (i10 == 1) {
                this.f58619q = bVar;
                return;
            } else if (i10 != 2) {
                if (i10 != 3) {
                    return;
                }
                this.f58620r = bVar;
                return;
            }
        }
        this.f58618p = bVar;
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onDrmKeysLoaded(a.C0837a c0837a) {
        super.onDrmKeysLoaded(c0837a);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onDrmKeysRemoved(a.C0837a c0837a) {
        super.onDrmKeysRemoved(c0837a);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onDrmKeysRestored(a.C0837a c0837a) {
        super.onDrmKeysRestored(c0837a);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    @Deprecated
    public /* bridge */ /* synthetic */ void onDrmSessionAcquired(a.C0837a c0837a) {
        super.onDrmSessionAcquired(c0837a);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onDrmSessionManagerError(a.C0837a c0837a, Exception exc) {
        super.onDrmSessionManagerError(c0837a, exc);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onDrmSessionReleased(a.C0837a c0837a) {
        super.onDrmSessionReleased(c0837a);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onDroppedVideoFrames(a.C0837a c0837a, int i10, long j10) {
        super.onDroppedVideoFrames(c0837a, i10, j10);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public void onEvents(Player player, a.b bVar) {
        if (bVar.size() == 0) {
            return;
        }
        u(bVar);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        A(player, bVar);
        w(jElapsedRealtime);
        y(player, bVar, jElapsedRealtime);
        v(jElapsedRealtime);
        x(player, bVar, jElapsedRealtime);
        if (bVar.contains(1028)) {
            this.f58605c.finishAllSessions(bVar.getEventTime(1028));
        }
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onIsLoadingChanged(a.C0837a c0837a, boolean z10) {
        super.onIsLoadingChanged(c0837a, z10);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onIsPlayingChanged(a.C0837a c0837a, boolean z10) {
        super.onIsPlayingChanged(c0837a, z10);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onLoadCanceled(a.C0837a c0837a, LoadEventInfo loadEventInfo, x xVar) {
        super.onLoadCanceled(c0837a, loadEventInfo, xVar);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onLoadCompleted(a.C0837a c0837a, LoadEventInfo loadEventInfo, x xVar) {
        super.onLoadCompleted(c0837a, loadEventInfo, xVar);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public void onLoadError(a.C0837a c0837a, LoadEventInfo loadEventInfo, x xVar, IOException iOException, boolean z10) {
        this.f58625w = xVar.f60789a;
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    @Deprecated
    public /* bridge */ /* synthetic */ void onLoadStarted(a.C0837a c0837a, LoadEventInfo loadEventInfo, x xVar) {
        super.onLoadStarted(c0837a, loadEventInfo, xVar);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    @Deprecated
    public /* bridge */ /* synthetic */ void onLoadingChanged(a.C0837a c0837a, boolean z10) {
        super.onLoadingChanged(c0837a, z10);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onMaxSeekToPreviousPositionChanged(a.C0837a c0837a, long j10) {
        super.onMaxSeekToPreviousPositionChanged(c0837a, j10);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onMediaItemTransition(a.C0837a c0837a, @Nullable MediaItem mediaItem, int i10) {
        super.onMediaItemTransition(c0837a, mediaItem, i10);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onMediaMetadataChanged(a.C0837a c0837a, MediaMetadata mediaMetadata) {
        super.onMediaMetadataChanged(c0837a, mediaMetadata);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onMetadata(a.C0837a c0837a, r rVar) {
        super.onMetadata(c0837a, rVar);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(a.C0837a c0837a, boolean z10, int i10) {
        super.onPlayWhenReadyChanged(c0837a, z10, i10);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(a.C0837a c0837a, PlaybackParameters playbackParameters) {
        super.onPlaybackParametersChanged(c0837a, playbackParameters);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onPlaybackStateChanged(a.C0837a c0837a, int i10) {
        super.onPlaybackStateChanged(c0837a, i10);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(a.C0837a c0837a, int i10) {
        super.onPlaybackSuppressionReasonChanged(c0837a, i10);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public void onPlayerError(a.C0837a c0837a, PlaybackException playbackException) {
        this.f58617o = playbackException;
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onPlayerErrorChanged(a.C0837a c0837a, @Nullable PlaybackException playbackException) {
        super.onPlayerErrorChanged(c0837a, playbackException);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onPlayerReleased(a.C0837a c0837a) {
        super.onPlayerReleased(c0837a);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    @Deprecated
    public /* bridge */ /* synthetic */ void onPlayerStateChanged(a.C0837a c0837a, boolean z10, int i10) {
        super.onPlayerStateChanged(c0837a, z10, i10);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onPlaylistMetadataChanged(a.C0837a c0837a, MediaMetadata mediaMetadata) {
        super.onPlaylistMetadataChanged(c0837a, mediaMetadata);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    @Deprecated
    public /* bridge */ /* synthetic */ void onPositionDiscontinuity(a.C0837a c0837a, int i10) {
        super.onPositionDiscontinuity(c0837a, i10);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onRenderedFirstFrame(a.C0837a c0837a, Object obj, long j10) {
        super.onRenderedFirstFrame(c0837a, obj, j10);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onRendererReadyChanged(a.C0837a c0837a, int i10, int i11, boolean z10) {
        super.onRendererReadyChanged(c0837a, i10, i11, z10);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onRepeatModeChanged(a.C0837a c0837a, int i10) {
        super.onRepeatModeChanged(c0837a, i10);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onSeekBackIncrementChanged(a.C0837a c0837a, long j10) {
        super.onSeekBackIncrementChanged(c0837a, j10);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onSeekForwardIncrementChanged(a.C0837a c0837a, long j10) {
        super.onSeekForwardIncrementChanged(c0837a, j10);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    @Deprecated
    public /* bridge */ /* synthetic */ void onSeekStarted(a.C0837a c0837a) {
        super.onSeekStarted(c0837a);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.d.a
    public void onSessionActive(a.C0837a c0837a, String str) {
        z.b bVar = c0837a.f58665d;
        if (bVar == null || !bVar.isAd()) {
            g();
            this.f58612j = str;
            this.f58613k = l3.a().setPlayerName(MediaLibraryInfo.TAG).setPlayerVersion("1.7.1");
            C(c0837a.f58663b, c0837a.f58665d);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.d.a
    public void onSessionCreated(a.C0837a c0837a, String str) {
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.d.a
    public void onSessionFinished(a.C0837a c0837a, String str, boolean z10) {
        z.b bVar = c0837a.f58665d;
        if ((bVar == null || !bVar.isAd()) && str.equals(this.f58612j)) {
            g();
        }
        this.f58610h.remove(str);
        this.f58611i.remove(str);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onShuffleModeChanged(a.C0837a c0837a, boolean z10) {
        super.onShuffleModeChanged(c0837a, z10);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(a.C0837a c0837a, boolean z10) {
        super.onSkipSilenceEnabledChanged(c0837a, z10);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onSurfaceSizeChanged(a.C0837a c0837a, int i10, int i11) {
        super.onSurfaceSizeChanged(c0837a, i10, i11);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onTimelineChanged(a.C0837a c0837a, int i10) {
        super.onTimelineChanged(c0837a, i10);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(a.C0837a c0837a, TrackSelectionParameters trackSelectionParameters) {
        super.onTrackSelectionParametersChanged(c0837a, trackSelectionParameters);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onTracksChanged(a.C0837a c0837a, Tracks tracks) {
        super.onTracksChanged(c0837a, tracks);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onUpstreamDiscarded(a.C0837a c0837a, x xVar) {
        super.onUpstreamDiscarded(c0837a, xVar);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onVideoCodecError(a.C0837a c0837a, Exception exc) {
        super.onVideoCodecError(c0837a, exc);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    @Deprecated
    public /* bridge */ /* synthetic */ void onVideoDecoderInitialized(a.C0837a c0837a, String str, long j10) {
        super.onVideoDecoderInitialized(c0837a, str, j10);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onVideoDecoderReleased(a.C0837a c0837a, String str) {
        super.onVideoDecoderReleased(c0837a, str);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public void onVideoDisabled(a.C0837a c0837a, i iVar) {
        this.f58627y += iVar.f59861g;
        this.f58628z += iVar.f59859e;
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onVideoEnabled(a.C0837a c0837a, i iVar) {
        super.onVideoEnabled(c0837a, iVar);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onVideoFrameProcessingOffset(a.C0837a c0837a, long j10, int i10) {
        super.onVideoFrameProcessingOffset(c0837a, j10, i10);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onVideoInputFormatChanged(a.C0837a c0837a, Format format, @Nullable j jVar) {
        super.onVideoInputFormatChanged(c0837a, format, jVar);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    @Deprecated
    public /* bridge */ /* synthetic */ void onVideoSizeChanged(a.C0837a c0837a, int i10, int i11, int i12, float f10) {
        super.onVideoSizeChanged(c0837a, i10, i11, i12, f10);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onVolumeChanged(a.C0837a c0837a, float f10) {
        super.onVolumeChanged(c0837a, f10);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onAudioDecoderInitialized(a.C0837a c0837a, String str, long j10, long j11) {
        super.onAudioDecoderInitialized(c0837a, str, j10, j11);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    @Deprecated
    public /* bridge */ /* synthetic */ void onCues(a.C0837a c0837a, List list) {
        super.onCues(c0837a, (List<Cue>) list);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onDrmSessionAcquired(a.C0837a c0837a, int i10) {
        super.onDrmSessionAcquired(c0837a, i10);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onLoadStarted(a.C0837a c0837a, LoadEventInfo loadEventInfo, x xVar, int i10) {
        super.onLoadStarted(c0837a, loadEventInfo, xVar, i10);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public void onPositionDiscontinuity(a.C0837a c0837a, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i10) {
        if (i10 == 1) {
            this.f58624v = true;
        }
        this.f58614l = i10;
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public /* bridge */ /* synthetic */ void onVideoDecoderInitialized(a.C0837a c0837a, String str, long j10, long j11) {
        super.onVideoDecoderInitialized(c0837a, str, j10, j11);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.a
    public void onVideoSizeChanged(a.C0837a c0837a, VideoSize videoSize) {
        b bVar = this.f58618p;
        if (bVar != null) {
            Format format = bVar.f58631a;
            if (format.f57317w == -1) {
                this.f58618p = new b(format.buildUpon().setWidth(videoSize.f57789a).setHeight(videoSize.f57790b).build(), bVar.f58632b, bVar.f58633c);
            }
        }
    }
}
