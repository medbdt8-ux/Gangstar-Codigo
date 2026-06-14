package com.google.android.exoplayer2.analytics;

import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.media3.exoplayer.analytics.h2;
import androidx.media3.exoplayer.analytics.i3;
import androidx.media3.exoplayer.analytics.j3;
import androidx.media3.exoplayer.analytics.l3;
import androidx.media3.exoplayer.analytics.m3;
import androidx.media3.exoplayer.analytics.n3;
import androidx.media3.exoplayer.analytics.s2;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.a3;
import com.google.android.exoplayer2.analytics.a;
import com.google.android.exoplayer2.analytics.d;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.audio.AudioSink;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManager;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.UnsupportedDrmException;
import com.google.android.exoplayer2.m;
import com.google.android.exoplayer2.mediacodec.MediaCodecDecoderException;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.n2;
import com.google.android.exoplayer2.s3;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.t;
import com.google.android.exoplayer2.source.w;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.upstream.FileDataSource;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.UdpDataSource;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.NetworkTypeObserver;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.r;
import com.google.android.exoplayer2.x3;
import com.google.android.exoplayer2.z2;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.z5;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import k2.e;
import k2.g;
import z2.f;

/* JADX INFO: loaded from: classes5.dex */
@RequiresApi(31)
public final class MediaMetricsListener implements com.google.android.exoplayer2.analytics.a, d.a {
    private boolean A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f21300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f21301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PlaybackSession f21302c;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f21308i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private PlaybackMetrics.Builder f21309j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f21310k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private PlaybackException f21313n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private b f21314o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private b f21315p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private b f21316q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Format f21317r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Format f21318s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Format f21319t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f21320u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f21321v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f21322w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f21323x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f21324y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f21325z;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final s3.d f21304e = new s3.d();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final s3.b f21305f = new s3.b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HashMap f21307h = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HashMap f21306g = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f21303d = SystemClock.elapsedRealtime();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f21311l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f21312m = 0;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f21326a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f21327b;

        public a(int i10, int i11) {
            this.f21326a = i10;
            this.f21327b = i11;
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Format f21328a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f21329b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f21330c;

        public b(Format format, int i10, String str) {
            this.f21328a = format;
            this.f21329b = i10;
            this.f21330c = str;
        }
    }

    private MediaMetricsListener(Context context, PlaybackSession playbackSession) {
        this.f21300a = context.getApplicationContext();
        this.f21302c = playbackSession;
        c cVar = new c();
        this.f21301b = cVar;
        cVar.setListener(this);
    }

    private boolean a(b bVar) {
        return bVar != null && bVar.f21330c.equals(this.f21301b.getActiveSessionId());
    }

    private void b() {
        PlaybackMetrics.Builder builder = this.f21309j;
        if (builder != null && this.A) {
            builder.setAudioUnderrunCount(this.f21325z);
            this.f21309j.setVideoFramesDropped(this.f21323x);
            this.f21309j.setVideoFramesPlayed(this.f21324y);
            Long l10 = (Long) this.f21306g.get(this.f21308i);
            this.f21309j.setNetworkTransferDurationMillis(l10 == null ? 0L : l10.longValue());
            Long l11 = (Long) this.f21307h.get(this.f21308i);
            this.f21309j.setNetworkBytesRead(l11 == null ? 0L : l11.longValue());
            this.f21309j.setStreamSource((l11 == null || l11.longValue() <= 0) ? 0 : 1);
            this.f21302c.reportPlaybackMetrics(this.f21309j.build());
        }
        this.f21309j = null;
        this.f21308i = null;
        this.f21325z = 0;
        this.f21323x = 0;
        this.f21324y = 0;
        this.f21317r = null;
        this.f21318s = null;
        this.f21319t = null;
        this.A = false;
    }

    private static int c(int i10) {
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

    @Nullable
    public static MediaMetricsListener create(Context context) {
        MediaMetricsManager mediaMetricsManagerA = s2.a(context.getSystemService("media_metrics"));
        if (mediaMetricsManagerA == null) {
            return null;
        }
        return new MediaMetricsListener(context, mediaMetricsManagerA.createPlaybackSession());
    }

    private static DrmInitData d(ImmutableList immutableList) {
        DrmInitData drmInitData;
        z5 it = immutableList.iterator();
        while (it.hasNext()) {
            x3.a aVar = (x3.a) it.next();
            for (int i10 = 0; i10 < aVar.f25639a; i10++) {
                if (aVar.isTrackSelected(i10) && (drmInitData = aVar.getTrackFormat(i10).f21101p) != null) {
                    return drmInitData;
                }
            }
        }
        return null;
    }

    private static int e(DrmInitData drmInitData) {
        for (int i10 = 0; i10 < drmInitData.f21860e; i10++) {
            UUID uuid = drmInitData.get(i10).f21862b;
            if (uuid.equals(C.f21025d)) {
                return 3;
            }
            if (uuid.equals(C.f21026e)) {
                return 2;
            }
            if (uuid.equals(C.f21024c)) {
                return 6;
            }
        }
        return 1;
    }

    private static a f(PlaybackException playbackException, Context context, boolean z10) {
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
                return new a(14, Util.getErrorCodeFromPlatformDiagnosticsInfo(((MediaCodecDecoderException) th).diagnosticInfo));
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
            if (Util.f25287a < 16 || !(th instanceof MediaCodec.CryptoException)) {
                return new a(22, 0);
            }
            int errorCode = ((MediaCodec.CryptoException) th).getErrorCode();
            return new a(c(errorCode), errorCode);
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
        if (!(th instanceof DrmSession.DrmSessionException)) {
            if (!(th instanceof FileDataSource.FileDataSourceException) || !(th.getCause() instanceof FileNotFoundException)) {
                return new a(9, 0);
            }
            Throwable cause2 = ((Throwable) Assertions.checkNotNull(th.getCause())).getCause();
            return (Util.f25287a >= 21 && (cause2 instanceof ErrnoException) && ((ErrnoException) cause2).errno == OsConstants.EACCES) ? new a(32, 0) : new a(31, 0);
        }
        Throwable th2 = (Throwable) Assertions.checkNotNull(th.getCause());
        int i11 = Util.f25287a;
        if (i11 < 21 || !(th2 instanceof MediaDrm.MediaDrmStateException)) {
            return (i11 < 23 || !(th2 instanceof MediaDrmResetException)) ? (i11 < 18 || !(th2 instanceof NotProvisionedException)) ? (i11 < 18 || !(th2 instanceof DeniedByServerException)) ? th2 instanceof UnsupportedDrmException ? new a(23, 0) : th2 instanceof DefaultDrmSessionManager.MissingSchemeDataException ? new a(28, 0) : new a(30, 0) : new a(29, 0) : new a(24, 0) : new a(27, 0);
        }
        int errorCodeFromPlatformDiagnosticsInfo = Util.getErrorCodeFromPlatformDiagnosticsInfo(((MediaDrm.MediaDrmStateException) th2).getDiagnosticInfo());
        return new a(c(errorCodeFromPlatformDiagnosticsInfo), errorCodeFromPlatformDiagnosticsInfo);
    }

    private static Pair g(String str) {
        String[] strArrSplit = Util.split(str, "-");
        return Pair.create(strArrSplit[0], strArrSplit.length >= 2 ? strArrSplit[1] : null);
    }

    private static int h(Context context) {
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

    private static int i(MediaItem mediaItem) {
        MediaItem.h hVar = mediaItem.f21141b;
        if (hVar == null) {
            return 0;
        }
        int iInferContentTypeForUriAndMimeType = Util.inferContentTypeForUriAndMimeType(hVar.f21209a, hVar.f21210b);
        if (iInferContentTypeForUriAndMimeType == 0) {
            return 3;
        }
        if (iInferContentTypeForUriAndMimeType != 1) {
            return iInferContentTypeForUriAndMimeType != 2 ? 1 : 4;
        }
        return 5;
    }

    private static int j(int i10) {
        if (i10 == 1) {
            return 2;
        }
        if (i10 != 2) {
            return i10 != 3 ? 1 : 4;
        }
        return 3;
    }

    private void k(a.b bVar) {
        for (int i10 = 0; i10 < bVar.size(); i10++) {
            int i11 = bVar.get(i10);
            a.C0302a eventTime = bVar.getEventTime(i11);
            if (i11 == 0) {
                this.f21301b.updateSessionsWithTimelineChange(eventTime);
            } else if (i11 == 11) {
                this.f21301b.updateSessionsWithDiscontinuity(eventTime, this.f21310k);
            } else {
                this.f21301b.updateSessions(eventTime);
            }
        }
    }

    private void l(long j10) {
        int iH = h(this.f21300a);
        if (iH != this.f21312m) {
            this.f21312m = iH;
            this.f21302c.reportNetworkEvent(j3.a().setNetworkType(iH).setTimeSinceCreatedMillis(j10 - this.f21303d).build());
        }
    }

    private void m(long j10) {
        PlaybackException playbackException = this.f21313n;
        if (playbackException == null) {
            return;
        }
        a aVarF = f(playbackException, this.f21300a, this.f21321v == 4);
        this.f21302c.reportPlaybackErrorEvent(m3.a().setTimeSinceCreatedMillis(j10 - this.f21303d).setErrorCode(aVarF.f21326a).setSubErrorCode(aVarF.f21327b).setException(playbackException).build());
        this.A = true;
        this.f21313n = null;
    }

    private void n(a3 a3Var, a.b bVar, long j10) {
        if (a3Var.getPlaybackState() != 2) {
            this.f21320u = false;
        }
        if (a3Var.getPlayerError() == null) {
            this.f21322w = false;
        } else if (bVar.contains(10)) {
            this.f21322w = true;
        }
        int iV = v(a3Var);
        if (this.f21311l != iV) {
            this.f21311l = iV;
            this.A = true;
            this.f21302c.reportPlaybackStateEvent(n3.a().setState(this.f21311l).setTimeSinceCreatedMillis(j10 - this.f21303d).build());
        }
    }

    private void o(a3 a3Var, a.b bVar, long j10) {
        if (bVar.contains(2)) {
            x3 currentTracks = a3Var.getCurrentTracks();
            boolean zIsTypeSelected = currentTracks.isTypeSelected(2);
            boolean zIsTypeSelected2 = currentTracks.isTypeSelected(1);
            boolean zIsTypeSelected3 = currentTracks.isTypeSelected(3);
            if (zIsTypeSelected || zIsTypeSelected2 || zIsTypeSelected3) {
                if (!zIsTypeSelected) {
                    t(j10, null, 0);
                }
                if (!zIsTypeSelected2) {
                    p(j10, null, 0);
                }
                if (!zIsTypeSelected3) {
                    r(j10, null, 0);
                }
            }
        }
        if (a(this.f21314o)) {
            b bVar2 = this.f21314o;
            Format format = bVar2.f21328a;
            if (format.f21104s != -1) {
                t(j10, format, bVar2.f21329b);
                this.f21314o = null;
            }
        }
        if (a(this.f21315p)) {
            b bVar3 = this.f21315p;
            p(j10, bVar3.f21328a, bVar3.f21329b);
            this.f21315p = null;
        }
        if (a(this.f21316q)) {
            b bVar4 = this.f21316q;
            r(j10, bVar4.f21328a, bVar4.f21329b);
            this.f21316q = null;
        }
    }

    private void p(long j10, Format format, int i10) {
        if (Util.areEqual(this.f21318s, format)) {
            return;
        }
        if (this.f21318s == null && i10 == 0) {
            i10 = 1;
        }
        this.f21318s = format;
        u(0, j10, format, i10);
    }

    private void q(a3 a3Var, a.b bVar) {
        DrmInitData drmInitDataD;
        if (bVar.contains(0)) {
            a.C0302a eventTime = bVar.getEventTime(0);
            if (this.f21309j != null) {
                s(eventTime.f21360b, eventTime.f21362d);
            }
        }
        if (bVar.contains(2) && this.f21309j != null && (drmInitDataD = d(a3Var.getCurrentTracks().getGroups())) != null) {
            h2.a(Util.castNonNull(this.f21309j)).setDrmType(e(drmInitDataD));
        }
        if (bVar.contains(1011)) {
            this.f21325z++;
        }
    }

    private void r(long j10, Format format, int i10) {
        if (Util.areEqual(this.f21319t, format)) {
            return;
        }
        if (this.f21319t == null && i10 == 0) {
            i10 = 1;
        }
        this.f21319t = format;
        u(2, j10, format, i10);
    }

    private void s(s3 s3Var, w.b bVar) {
        int indexOfPeriod;
        PlaybackMetrics.Builder builder = this.f21309j;
        if (bVar == null || (indexOfPeriod = s3Var.getIndexOfPeriod(bVar.f23924a)) == -1) {
            return;
        }
        s3Var.getPeriod(indexOfPeriod, this.f21305f);
        s3Var.getWindow(this.f21305f.f23549c, this.f21304e);
        builder.setStreamType(i(this.f21304e.f23564c));
        s3.d dVar = this.f21304e;
        if (dVar.f23575o != -9223372036854775807L && !dVar.f23573m && !dVar.f23570j && !dVar.isLive()) {
            builder.setMediaDurationMillis(this.f21304e.getDurationMs());
        }
        builder.setPlaybackType(this.f21304e.isLive() ? 2 : 1);
        this.A = true;
    }

    private void t(long j10, Format format, int i10) {
        if (Util.areEqual(this.f21317r, format)) {
            return;
        }
        if (this.f21317r == null && i10 == 0) {
            i10 = 1;
        }
        this.f21317r = format;
        u(1, j10, format, i10);
    }

    private void u(int i10, long j10, Format format, int i11) {
        TrackChangeEvent.Builder timeSinceCreatedMillis = i3.a(i10).setTimeSinceCreatedMillis(j10 - this.f21303d);
        if (format != null) {
            timeSinceCreatedMillis.setTrackState(1);
            timeSinceCreatedMillis.setTrackChangeReason(j(i11));
            String str = format.f21097l;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = format.f21098m;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = format.f21095j;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i12 = format.f21094i;
            if (i12 != -1) {
                timeSinceCreatedMillis.setBitrate(i12);
            }
            int i13 = format.f21103r;
            if (i13 != -1) {
                timeSinceCreatedMillis.setWidth(i13);
            }
            int i14 = format.f21104s;
            if (i14 != -1) {
                timeSinceCreatedMillis.setHeight(i14);
            }
            int i15 = format.f21111z;
            if (i15 != -1) {
                timeSinceCreatedMillis.setChannelCount(i15);
            }
            int i16 = format.A;
            if (i16 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i16);
            }
            String str4 = format.f21089c;
            if (str4 != null) {
                Pair pairG = g(str4);
                timeSinceCreatedMillis.setLanguage((String) pairG.first);
                Object obj = pairG.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f10 = format.f21105t;
            if (f10 != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f10);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.A = true;
        this.f21302c.reportTrackChangeEvent(timeSinceCreatedMillis.build());
    }

    private int v(a3 a3Var) {
        int playbackState = a3Var.getPlaybackState();
        if (this.f21320u) {
            return 5;
        }
        if (this.f21322w) {
            return 13;
        }
        if (playbackState == 4) {
            return 11;
        }
        if (playbackState == 2) {
            int i10 = this.f21311l;
            if (i10 == 0 || i10 == 2) {
                return 2;
            }
            if (a3Var.getPlayWhenReady()) {
                return a3Var.getPlaybackSuppressionReason() != 0 ? 10 : 6;
            }
            return 7;
        }
        if (playbackState == 3) {
            if (a3Var.getPlayWhenReady()) {
                return a3Var.getPlaybackSuppressionReason() != 0 ? 9 : 3;
            }
            return 4;
        }
        if (playbackState != 1 || this.f21311l == 0) {
            return this.f21311l;
        }
        return 12;
    }

    public LogSessionId getLogSessionId() {
        return this.f21302c.getSessionId();
    }

    @Override // com.google.android.exoplayer2.analytics.d.a
    public void onAdPlaybackStarted(a.C0302a c0302a, String str, String str2) {
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onAudioAttributesChanged(a.C0302a c0302a, AudioAttributes audioAttributes) {
        super.onAudioAttributesChanged(c0302a, audioAttributes);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onAudioCodecError(a.C0302a c0302a, Exception exc) {
        super.onAudioCodecError(c0302a, exc);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    @Deprecated
    public /* bridge */ /* synthetic */ void onAudioDecoderInitialized(a.C0302a c0302a, String str, long j10) {
        super.onAudioDecoderInitialized(c0302a, str, j10);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onAudioDecoderReleased(a.C0302a c0302a, String str) {
        super.onAudioDecoderReleased(c0302a, str);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onAudioDisabled(a.C0302a c0302a, e eVar) {
        super.onAudioDisabled(c0302a, eVar);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onAudioEnabled(a.C0302a c0302a, e eVar) {
        super.onAudioEnabled(c0302a, eVar);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    @Deprecated
    public /* bridge */ /* synthetic */ void onAudioInputFormatChanged(a.C0302a c0302a, Format format) {
        super.onAudioInputFormatChanged(c0302a, format);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onAudioPositionAdvancing(a.C0302a c0302a, long j10) {
        super.onAudioPositionAdvancing(c0302a, j10);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onAudioSessionIdChanged(a.C0302a c0302a, int i10) {
        super.onAudioSessionIdChanged(c0302a, i10);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onAudioSinkError(a.C0302a c0302a, Exception exc) {
        super.onAudioSinkError(c0302a, exc);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onAudioUnderrun(a.C0302a c0302a, int i10, long j10, long j11) {
        super.onAudioUnderrun(c0302a, i10, j10, j11);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onAvailableCommandsChanged(a.C0302a c0302a, a3.b bVar) {
        super.onAvailableCommandsChanged(c0302a, bVar);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public void onBandwidthEstimate(a.C0302a c0302a, int i10, long j10, long j11) {
        w.b bVar = c0302a.f21362d;
        if (bVar != null) {
            String sessionForMediaPeriodId = this.f21301b.getSessionForMediaPeriodId(c0302a.f21360b, (w.b) Assertions.checkNotNull(bVar));
            Long l10 = (Long) this.f21307h.get(sessionForMediaPeriodId);
            Long l11 = (Long) this.f21306g.get(sessionForMediaPeriodId);
            this.f21307h.put(sessionForMediaPeriodId, Long.valueOf((l10 == null ? 0L : l10.longValue()) + j10));
            this.f21306g.put(sessionForMediaPeriodId, Long.valueOf((l11 != null ? l11.longValue() : 0L) + ((long) i10)));
        }
    }

    @Override // com.google.android.exoplayer2.analytics.a
    @Deprecated
    public /* bridge */ /* synthetic */ void onCues(a.C0302a c0302a, List list) {
        super.onCues(c0302a, (List<z2.b>) list);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    @Deprecated
    public /* bridge */ /* synthetic */ void onDecoderDisabled(a.C0302a c0302a, int i10, e eVar) {
        super.onDecoderDisabled(c0302a, i10, eVar);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    @Deprecated
    public /* bridge */ /* synthetic */ void onDecoderEnabled(a.C0302a c0302a, int i10, e eVar) {
        super.onDecoderEnabled(c0302a, i10, eVar);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    @Deprecated
    public /* bridge */ /* synthetic */ void onDecoderInitialized(a.C0302a c0302a, int i10, String str, long j10) {
        super.onDecoderInitialized(c0302a, i10, str, j10);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    @Deprecated
    public /* bridge */ /* synthetic */ void onDecoderInputFormatChanged(a.C0302a c0302a, int i10, Format format) {
        super.onDecoderInputFormatChanged(c0302a, i10, format);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onDeviceInfoChanged(a.C0302a c0302a, m mVar) {
        super.onDeviceInfoChanged(c0302a, mVar);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onDeviceVolumeChanged(a.C0302a c0302a, int i10, boolean z10) {
        super.onDeviceVolumeChanged(c0302a, i10, z10);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public void onDownstreamFormatChanged(a.C0302a c0302a, t tVar) {
        if (c0302a.f21362d == null) {
            return;
        }
        b bVar = new b((Format) Assertions.checkNotNull(tVar.f23883c), tVar.f23884d, this.f21301b.getSessionForMediaPeriodId(c0302a.f21360b, (w.b) Assertions.checkNotNull(c0302a.f21362d)));
        int i10 = tVar.f23882b;
        if (i10 != 0) {
            if (i10 == 1) {
                this.f21315p = bVar;
                return;
            } else if (i10 != 2) {
                if (i10 != 3) {
                    return;
                }
                this.f21316q = bVar;
                return;
            }
        }
        this.f21314o = bVar;
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onDrmKeysLoaded(a.C0302a c0302a) {
        super.onDrmKeysLoaded(c0302a);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onDrmKeysRemoved(a.C0302a c0302a) {
        super.onDrmKeysRemoved(c0302a);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onDrmKeysRestored(a.C0302a c0302a) {
        super.onDrmKeysRestored(c0302a);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    @Deprecated
    public /* bridge */ /* synthetic */ void onDrmSessionAcquired(a.C0302a c0302a) {
        super.onDrmSessionAcquired(c0302a);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onDrmSessionManagerError(a.C0302a c0302a, Exception exc) {
        super.onDrmSessionManagerError(c0302a, exc);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onDrmSessionReleased(a.C0302a c0302a) {
        super.onDrmSessionReleased(c0302a);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onDroppedVideoFrames(a.C0302a c0302a, int i10, long j10) {
        super.onDroppedVideoFrames(c0302a, i10, j10);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public void onEvents(a3 a3Var, a.b bVar) {
        if (bVar.size() == 0) {
            return;
        }
        k(bVar);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        q(a3Var, bVar);
        m(jElapsedRealtime);
        o(a3Var, bVar, jElapsedRealtime);
        l(jElapsedRealtime);
        n(a3Var, bVar, jElapsedRealtime);
        if (bVar.contains(1028)) {
            this.f21301b.finishAllSessions(bVar.getEventTime(1028));
        }
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onIsLoadingChanged(a.C0302a c0302a, boolean z10) {
        super.onIsLoadingChanged(c0302a, z10);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onIsPlayingChanged(a.C0302a c0302a, boolean z10) {
        super.onIsPlayingChanged(c0302a, z10);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onLoadCanceled(a.C0302a c0302a, LoadEventInfo loadEventInfo, t tVar) {
        super.onLoadCanceled(c0302a, loadEventInfo, tVar);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onLoadCompleted(a.C0302a c0302a, LoadEventInfo loadEventInfo, t tVar) {
        super.onLoadCompleted(c0302a, loadEventInfo, tVar);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public void onLoadError(a.C0302a c0302a, LoadEventInfo loadEventInfo, t tVar, IOException iOException, boolean z10) {
        this.f21321v = tVar.f23881a;
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onLoadStarted(a.C0302a c0302a, LoadEventInfo loadEventInfo, t tVar) {
        super.onLoadStarted(c0302a, loadEventInfo, tVar);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    @Deprecated
    public /* bridge */ /* synthetic */ void onLoadingChanged(a.C0302a c0302a, boolean z10) {
        super.onLoadingChanged(c0302a, z10);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onMaxSeekToPreviousPositionChanged(a.C0302a c0302a, long j10) {
        super.onMaxSeekToPreviousPositionChanged(c0302a, j10);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onMediaItemTransition(a.C0302a c0302a, @Nullable MediaItem mediaItem, int i10) {
        super.onMediaItemTransition(c0302a, mediaItem, i10);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onMediaMetadataChanged(a.C0302a c0302a, n2 n2Var) {
        super.onMediaMetadataChanged(c0302a, n2Var);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onMetadata(a.C0302a c0302a, Metadata metadata) {
        super.onMetadata(c0302a, metadata);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(a.C0302a c0302a, boolean z10, int i10) {
        super.onPlayWhenReadyChanged(c0302a, z10, i10);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(a.C0302a c0302a, z2 z2Var) {
        super.onPlaybackParametersChanged(c0302a, z2Var);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onPlaybackStateChanged(a.C0302a c0302a, int i10) {
        super.onPlaybackStateChanged(c0302a, i10);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(a.C0302a c0302a, int i10) {
        super.onPlaybackSuppressionReasonChanged(c0302a, i10);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public void onPlayerError(a.C0302a c0302a, PlaybackException playbackException) {
        this.f21313n = playbackException;
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onPlayerErrorChanged(a.C0302a c0302a, @Nullable PlaybackException playbackException) {
        super.onPlayerErrorChanged(c0302a, playbackException);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onPlayerReleased(a.C0302a c0302a) {
        super.onPlayerReleased(c0302a);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    @Deprecated
    public /* bridge */ /* synthetic */ void onPlayerStateChanged(a.C0302a c0302a, boolean z10, int i10) {
        super.onPlayerStateChanged(c0302a, z10, i10);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onPlaylistMetadataChanged(a.C0302a c0302a, n2 n2Var) {
        super.onPlaylistMetadataChanged(c0302a, n2Var);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    @Deprecated
    public /* bridge */ /* synthetic */ void onPositionDiscontinuity(a.C0302a c0302a, int i10) {
        super.onPositionDiscontinuity(c0302a, i10);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onRenderedFirstFrame(a.C0302a c0302a, Object obj, long j10) {
        super.onRenderedFirstFrame(c0302a, obj, j10);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onRepeatModeChanged(a.C0302a c0302a, int i10) {
        super.onRepeatModeChanged(c0302a, i10);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onSeekBackIncrementChanged(a.C0302a c0302a, long j10) {
        super.onSeekBackIncrementChanged(c0302a, j10);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onSeekForwardIncrementChanged(a.C0302a c0302a, long j10) {
        super.onSeekForwardIncrementChanged(c0302a, j10);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    @Deprecated
    public /* bridge */ /* synthetic */ void onSeekProcessed(a.C0302a c0302a) {
        super.onSeekProcessed(c0302a);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    @Deprecated
    public /* bridge */ /* synthetic */ void onSeekStarted(a.C0302a c0302a) {
        super.onSeekStarted(c0302a);
    }

    @Override // com.google.android.exoplayer2.analytics.d.a
    public void onSessionActive(a.C0302a c0302a, String str) {
        w.b bVar = c0302a.f21362d;
        if (bVar == null || !bVar.isAd()) {
            b();
            this.f21308i = str;
            this.f21309j = l3.a().setPlayerName("ExoPlayerLib").setPlayerVersion("2.18.2");
            s(c0302a.f21360b, c0302a.f21362d);
        }
    }

    @Override // com.google.android.exoplayer2.analytics.d.a
    public void onSessionCreated(a.C0302a c0302a, String str) {
    }

    @Override // com.google.android.exoplayer2.analytics.d.a
    public void onSessionFinished(a.C0302a c0302a, String str, boolean z10) {
        w.b bVar = c0302a.f21362d;
        if ((bVar == null || !bVar.isAd()) && str.equals(this.f21308i)) {
            b();
        }
        this.f21306g.remove(str);
        this.f21307h.remove(str);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onShuffleModeChanged(a.C0302a c0302a, boolean z10) {
        super.onShuffleModeChanged(c0302a, z10);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(a.C0302a c0302a, boolean z10) {
        super.onSkipSilenceEnabledChanged(c0302a, z10);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onSurfaceSizeChanged(a.C0302a c0302a, int i10, int i11) {
        super.onSurfaceSizeChanged(c0302a, i10, i11);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onTimelineChanged(a.C0302a c0302a, int i10) {
        super.onTimelineChanged(c0302a, i10);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(a.C0302a c0302a, TrackSelectionParameters trackSelectionParameters) {
        super.onTrackSelectionParametersChanged(c0302a, trackSelectionParameters);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onTracksChanged(a.C0302a c0302a, x3 x3Var) {
        super.onTracksChanged(c0302a, x3Var);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onUpstreamDiscarded(a.C0302a c0302a, t tVar) {
        super.onUpstreamDiscarded(c0302a, tVar);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onVideoCodecError(a.C0302a c0302a, Exception exc) {
        super.onVideoCodecError(c0302a, exc);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    @Deprecated
    public /* bridge */ /* synthetic */ void onVideoDecoderInitialized(a.C0302a c0302a, String str, long j10) {
        super.onVideoDecoderInitialized(c0302a, str, j10);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onVideoDecoderReleased(a.C0302a c0302a, String str) {
        super.onVideoDecoderReleased(c0302a, str);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public void onVideoDisabled(a.C0302a c0302a, e eVar) {
        this.f21323x += eVar.f77382g;
        this.f21324y += eVar.f77380e;
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onVideoEnabled(a.C0302a c0302a, e eVar) {
        super.onVideoEnabled(c0302a, eVar);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onVideoFrameProcessingOffset(a.C0302a c0302a, long j10, int i10) {
        super.onVideoFrameProcessingOffset(c0302a, j10, i10);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    @Deprecated
    public /* bridge */ /* synthetic */ void onVideoInputFormatChanged(a.C0302a c0302a, Format format) {
        super.onVideoInputFormatChanged(c0302a, format);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    @Deprecated
    public /* bridge */ /* synthetic */ void onVideoSizeChanged(a.C0302a c0302a, int i10, int i11, int i12, float f10) {
        super.onVideoSizeChanged(c0302a, i10, i11, i12, f10);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onVolumeChanged(a.C0302a c0302a, float f10) {
        super.onVolumeChanged(c0302a, f10);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onAudioDecoderInitialized(a.C0302a c0302a, String str, long j10, long j11) {
        super.onAudioDecoderInitialized(c0302a, str, j10, j11);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onAudioInputFormatChanged(a.C0302a c0302a, Format format, @Nullable g gVar) {
        super.onAudioInputFormatChanged(c0302a, format, gVar);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onCues(a.C0302a c0302a, f fVar) {
        super.onCues(c0302a, fVar);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onDrmSessionAcquired(a.C0302a c0302a, int i10) {
        super.onDrmSessionAcquired(c0302a, i10);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public void onPositionDiscontinuity(a.C0302a c0302a, a3.e eVar, a3.e eVar2, int i10) {
        if (i10 == 1) {
            this.f21320u = true;
        }
        this.f21310k = i10;
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onVideoDecoderInitialized(a.C0302a c0302a, String str, long j10, long j11) {
        super.onVideoDecoderInitialized(c0302a, str, j10, j11);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public /* bridge */ /* synthetic */ void onVideoInputFormatChanged(a.C0302a c0302a, Format format, @Nullable g gVar) {
        super.onVideoInputFormatChanged(c0302a, format, gVar);
    }

    @Override // com.google.android.exoplayer2.analytics.a
    public void onVideoSizeChanged(a.C0302a c0302a, r rVar) {
        b bVar = this.f21314o;
        if (bVar != null) {
            Format format = bVar.f21328a;
            if (format.f21104s == -1) {
                this.f21314o = new b(format.buildUpon().setWidth(rVar.f25533a).setHeight(rVar.f25534b).build(), bVar.f21329b, bVar.f21330c);
            }
        }
    }
}
