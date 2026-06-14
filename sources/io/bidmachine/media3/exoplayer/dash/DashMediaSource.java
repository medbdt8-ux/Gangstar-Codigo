package io.bidmachine.media3.exoplayer.dash;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import androidx.work.WorkRequest;
import c8.c;
import c8.d;
import c8.h;
import com.google.common.math.LongMath;
import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.common.MediaLibraryInfo;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.datasource.DataSpec;
import io.bidmachine.media3.datasource.a;
import io.bidmachine.media3.exoplayer.dash.b;
import io.bidmachine.media3.exoplayer.dash.h;
import io.bidmachine.media3.exoplayer.dash.j;
import io.bidmachine.media3.exoplayer.dash.manifest.DashManifestParser;
import io.bidmachine.media3.exoplayer.dash.manifest.Representation;
import io.bidmachine.media3.exoplayer.drm.q;
import io.bidmachine.media3.exoplayer.drm.s;
import io.bidmachine.media3.exoplayer.offline.v;
import io.bidmachine.media3.exoplayer.source.LoadEventInfo;
import io.bidmachine.media3.exoplayer.source.h0;
import io.bidmachine.media3.exoplayer.source.i0;
import io.bidmachine.media3.exoplayer.source.x;
import io.bidmachine.media3.exoplayer.source.y;
import io.bidmachine.media3.exoplayer.source.z;
import io.bidmachine.media3.exoplayer.upstream.Loader;
import io.bidmachine.media3.exoplayer.upstream.ParsingLoadable;
import io.bidmachine.media3.exoplayer.upstream.d;
import io.bidmachine.media3.exoplayer.util.SntpClient;
import io.bidmachine.media3.extractor.text.SubtitleParser;
import j$.util.DesugarTimeZone;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes9.dex */
public final class DashMediaSource extends io.bidmachine.media3.exoplayer.source.a {
    private io.bidmachine.media3.datasource.a A;
    private Loader B;
    private p7.i C;
    private IOException D;
    private Handler E;
    private MediaItem.LiveConfiguration F;
    private Uri G;
    private Uri H;
    private s7.c I;
    private boolean J;
    private long K;
    private long L;
    private long M;
    private int N;
    private long O;
    private int P;
    private MediaItem Q;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f59028h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final a.InterfaceC0832a f59029i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final b.a f59030j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final io.bidmachine.media3.exoplayer.source.h f59031k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final c8.c f59032l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final q f59033m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final io.bidmachine.media3.exoplayer.upstream.d f59034n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final BaseUrlExclusionList f59035o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final long f59036p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final long f59037q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final h0.a f59038r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final ParsingLoadable.a f59039s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final e f59040t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Object f59041u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final SparseArray f59042v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Runnable f59043w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Runnable f59044x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final j.b f59045y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final c8.h f59046z;

    public static final class Factory implements i0 {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final /* synthetic */ int f59047k = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final b.a f59048c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final a.InterfaceC0832a f59049d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private s f59050e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private io.bidmachine.media3.exoplayer.source.h f59051f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private io.bidmachine.media3.exoplayer.upstream.d f59052g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f59053h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f59054i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private ParsingLoadable.a f59055j;

        public Factory(a.InterfaceC0832a interfaceC0832a) {
            this(new h.a(interfaceC0832a), interfaceC0832a);
        }

        @Override // io.bidmachine.media3.exoplayer.source.i0, io.bidmachine.media3.exoplayer.source.z.a
        public int[] getSupportedTypes() {
            return new int[]{0};
        }

        public Factory setCompositeSequenceableLoaderFactory(io.bidmachine.media3.exoplayer.source.h hVar) {
            this.f59051f = (io.bidmachine.media3.exoplayer.source.h) Assertions.checkNotNull(hVar, "DashMediaSource.Factory#setCompositeSequenceableLoaderFactory no longer handles null by instantiating a new DefaultCompositeSequenceableLoaderFactory. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        public Factory setFallbackTargetLiveOffsetMs(long j10) {
            this.f59053h = j10;
            return this;
        }

        public Factory setManifestParser(@Nullable ParsingLoadable.a aVar) {
            this.f59055j = aVar;
            return this;
        }

        public Factory setMinLiveStartPositionUs(long j10) {
            this.f59054i = j10;
            return this;
        }

        public Factory(b.a aVar, @Nullable a.InterfaceC0832a interfaceC0832a) {
            this.f59048c = (b.a) Assertions.checkNotNull(aVar);
            this.f59049d = interfaceC0832a;
            this.f59050e = new io.bidmachine.media3.exoplayer.drm.i();
            this.f59052g = new io.bidmachine.media3.exoplayer.upstream.c();
            this.f59053h = WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS;
            this.f59054i = 5000000L;
            this.f59051f = new io.bidmachine.media3.exoplayer.source.i();
            experimentalParseSubtitlesDuringExtraction(true);
        }

        public DashMediaSource createMediaSource(s7.c cVar) {
            return createMediaSource(cVar, new MediaItem.b().setUri(Uri.EMPTY).setMediaId("DashMediaSource").setMimeType("application/dash+xml").build());
        }

        @Override // io.bidmachine.media3.exoplayer.source.i0, io.bidmachine.media3.exoplayer.source.z.a
        @Deprecated
        public Factory experimentalParseSubtitlesDuringExtraction(boolean z10) {
            this.f59048c.experimentalParseSubtitlesDuringExtraction(z10);
            return this;
        }

        @Override // io.bidmachine.media3.exoplayer.source.i0, io.bidmachine.media3.exoplayer.source.z.a
        public Factory experimentalSetCodecsToParseWithinGopSampleDependencies(int i10) {
            this.f59048c.experimentalSetCodecsToParseWithinGopSampleDependencies(i10);
            return this;
        }

        @Override // io.bidmachine.media3.exoplayer.source.i0, io.bidmachine.media3.exoplayer.source.z.a
        public Factory setCmcdConfigurationFactory(c.a aVar) {
            coil.intercept.a.a(Assertions.checkNotNull(aVar));
            return this;
        }

        @Override // io.bidmachine.media3.exoplayer.source.i0, io.bidmachine.media3.exoplayer.source.z.a
        public Factory setDrmSessionManagerProvider(s sVar) {
            this.f59050e = (s) Assertions.checkNotNull(sVar, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // io.bidmachine.media3.exoplayer.source.i0, io.bidmachine.media3.exoplayer.source.z.a
        public Factory setLoadErrorHandlingPolicy(io.bidmachine.media3.exoplayer.upstream.d dVar) {
            this.f59052g = (io.bidmachine.media3.exoplayer.upstream.d) Assertions.checkNotNull(dVar, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // io.bidmachine.media3.exoplayer.source.i0, io.bidmachine.media3.exoplayer.source.z.a
        public Factory setSubtitleParserFactory(SubtitleParser.a aVar) {
            this.f59048c.setSubtitleParserFactory((SubtitleParser.a) Assertions.checkNotNull(aVar));
            return this;
        }

        public DashMediaSource createMediaSource(s7.c cVar, MediaItem mediaItem) {
            Assertions.checkArgument(!cVar.f82456d);
            MediaItem.b mimeType = mediaItem.buildUpon().setMimeType("application/dash+xml");
            if (mediaItem.f57363b == null) {
                mimeType.setUri(Uri.EMPTY);
            }
            MediaItem mediaItemBuild = mimeType.build();
            return new DashMediaSource(mediaItemBuild, cVar, null, null, this.f59048c, this.f59051f, null, this.f59050e.get(mediaItemBuild), this.f59052g, this.f59053h, this.f59054i, null);
        }

        @Override // io.bidmachine.media3.exoplayer.source.i0, io.bidmachine.media3.exoplayer.source.z.a
        public DashMediaSource createMediaSource(MediaItem mediaItem) {
            Assertions.checkNotNull(mediaItem.f57363b);
            ParsingLoadable.a dashManifestParser = this.f59055j;
            if (dashManifestParser == null) {
                dashManifestParser = new DashManifestParser();
            }
            List list = mediaItem.f57363b.f57450e;
            return new DashMediaSource(mediaItem, null, this.f59049d, !list.isEmpty() ? new v(dashManifestParser, list) : dashManifestParser, this.f59048c, this.f59051f, null, this.f59050e.get(mediaItem), this.f59052g, this.f59053h, this.f59054i, null);
        }
    }

    class a implements SntpClient.b {
        a() {
        }

        @Override // io.bidmachine.media3.exoplayer.util.SntpClient.b
        public void onInitializationFailed(IOException iOException) {
            DashMediaSource.this.G(iOException);
        }

        @Override // io.bidmachine.media3.exoplayer.util.SntpClient.b
        public void onInitialized() {
            DashMediaSource.this.H(SntpClient.getElapsedRealtimeOffsetMs());
        }
    }

    private static final class b extends Timeline {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final long f59057e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f59058f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long f59059g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int f59060h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final long f59061i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final long f59062j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final long f59063k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final s7.c f59064l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final MediaItem f59065m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final MediaItem.LiveConfiguration f59066n;

        public b(long j10, long j11, long j12, int i10, long j13, long j14, long j15, s7.c cVar, MediaItem mediaItem, @Nullable MediaItem.LiveConfiguration liveConfiguration) {
            Assertions.checkState(cVar.f82456d == (liveConfiguration != null));
            this.f59057e = j10;
            this.f59058f = j11;
            this.f59059g = j12;
            this.f59060h = i10;
            this.f59061i = j13;
            this.f59062j = j14;
            this.f59063k = j15;
            this.f59064l = cVar;
            this.f59065m = mediaItem;
            this.f59066n = liveConfiguration;
        }

        private long c(long j10) {
            io.bidmachine.media3.exoplayer.dash.f index;
            long j11 = this.f59063k;
            if (!d(this.f59064l)) {
                return j11;
            }
            if (j10 > 0) {
                j11 += j10;
                if (j11 > this.f59062j) {
                    return -9223372036854775807L;
                }
            }
            long j12 = this.f59061i + j11;
            long periodDurationUs = this.f59064l.getPeriodDurationUs(0);
            int i10 = 0;
            while (i10 < this.f59064l.getPeriodCount() - 1 && j12 >= periodDurationUs) {
                j12 -= periodDurationUs;
                i10++;
                periodDurationUs = this.f59064l.getPeriodDurationUs(i10);
            }
            s7.f period = this.f59064l.getPeriod(i10);
            int adaptationSetIndex = period.getAdaptationSetIndex(2);
            return (adaptationSetIndex == -1 || (index = ((Representation) ((s7.a) period.f82476c.get(adaptationSetIndex)).f82445c.get(0)).getIndex()) == null || index.getSegmentCount(periodDurationUs) == 0) ? j11 : (j11 + index.getTimeUs(index.getSegmentNum(j12, periodDurationUs))) - j12;
        }

        private static boolean d(s7.c cVar) {
            return cVar.f82456d && cVar.f82457e != -9223372036854775807L && cVar.f82454b == -9223372036854775807L;
        }

        @Override // io.bidmachine.media3.common.Timeline
        public int getIndexOfPeriod(Object obj) {
            int iIntValue;
            if ((obj instanceof Integer) && (iIntValue = ((Integer) obj).intValue() - this.f59060h) >= 0 && iIntValue < getPeriodCount()) {
                return iIntValue;
            }
            return -1;
        }

        @Override // io.bidmachine.media3.common.Timeline
        public Timeline.Period getPeriod(int i10, Timeline.Period period, boolean z10) {
            Assertions.checkIndex(i10, 0, getPeriodCount());
            return period.set(z10 ? this.f59064l.getPeriod(i10).f82474a : null, z10 ? Integer.valueOf(this.f59060h + i10) : null, 0, this.f59064l.getPeriodDurationUs(i10), Util.msToUs(this.f59064l.getPeriod(i10).f82475b - this.f59064l.getPeriod(0).f82475b) - this.f59061i);
        }

        @Override // io.bidmachine.media3.common.Timeline
        public int getPeriodCount() {
            return this.f59064l.getPeriodCount();
        }

        @Override // io.bidmachine.media3.common.Timeline
        public Object getUidOfPeriod(int i10) {
            Assertions.checkIndex(i10, 0, getPeriodCount());
            return Integer.valueOf(this.f59060h + i10);
        }

        @Override // io.bidmachine.media3.common.Timeline
        public Timeline.Window getWindow(int i10, Timeline.Window window, long j10) {
            Assertions.checkIndex(i10, 0, 1);
            long jC = c(j10);
            Object obj = Timeline.Window.f57655q;
            MediaItem mediaItem = this.f59065m;
            s7.c cVar = this.f59064l;
            return window.set(obj, mediaItem, cVar, this.f59057e, this.f59058f, this.f59059g, true, d(cVar), this.f59066n, jC, this.f59062j, 0, getPeriodCount() - 1, this.f59061i);
        }

        @Override // io.bidmachine.media3.common.Timeline
        public int getWindowCount() {
            return 1;
        }
    }

    private final class c implements j.b {
        private c() {
        }

        @Override // io.bidmachine.media3.exoplayer.dash.j.b
        public void onDashManifestPublishTimeExpired(long j10) {
            DashMediaSource.this.y(j10);
        }

        @Override // io.bidmachine.media3.exoplayer.dash.j.b
        public void onDashManifestRefreshRequested() {
            DashMediaSource.this.z();
        }

        /* synthetic */ c(DashMediaSource dashMediaSource, a aVar) {
            this();
        }
    }

    static final class d implements ParsingLoadable.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Pattern f59068a = Pattern.compile("(.+?)(Z|((\\+|-|−)(\\d\\d)(:?(\\d\\d))?))");

        d() {
        }

        @Override // io.bidmachine.media3.exoplayer.upstream.ParsingLoadable.a
        public Long parse(Uri uri, InputStream inputStream) throws IOException {
            String line = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8)).readLine();
            try {
                Matcher matcher = f59068a.matcher(line);
                if (!matcher.matches()) {
                    throw ParserException.createForMalformedManifest("Couldn't parse timestamp: " + line, null);
                }
                String strGroup = matcher.group(1);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);
                simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
                long time = simpleDateFormat.parse(strGroup).getTime();
                if (!"Z".equals(matcher.group(2))) {
                    long j10 = "+".equals(matcher.group(4)) ? 1L : -1L;
                    long j11 = Long.parseLong(matcher.group(5));
                    String strGroup2 = matcher.group(7);
                    time -= j10 * (((j11 * 60) + (TextUtils.isEmpty(strGroup2) ? 0L : Long.parseLong(strGroup2))) * 60000);
                }
                return Long.valueOf(time);
            } catch (ParseException e10) {
                throw ParserException.createForMalformedManifest(null, e10);
            }
        }
    }

    private final class e implements Loader.b {
        private e() {
        }

        /* synthetic */ e(DashMediaSource dashMediaSource, a aVar) {
            this();
        }

        @Override // io.bidmachine.media3.exoplayer.upstream.Loader.b
        public void onLoadCanceled(ParsingLoadable<s7.c> parsingLoadable, long j10, long j11, boolean z10) {
            DashMediaSource.this.A(parsingLoadable, j10, j11);
        }

        @Override // io.bidmachine.media3.exoplayer.upstream.Loader.b
        public void onLoadCompleted(ParsingLoadable<s7.c> parsingLoadable, long j10, long j11) {
            DashMediaSource.this.B(parsingLoadable, j10, j11);
        }

        @Override // io.bidmachine.media3.exoplayer.upstream.Loader.b
        public Loader.c onLoadError(ParsingLoadable<s7.c> parsingLoadable, long j10, long j11, IOException iOException, int i10) {
            return DashMediaSource.this.C(parsingLoadable, j10, j11, iOException, i10);
        }

        @Override // io.bidmachine.media3.exoplayer.upstream.Loader.b
        public void onLoadStarted(ParsingLoadable<s7.c> parsingLoadable, long j10, long j11, int i10) {
            DashMediaSource.this.D(parsingLoadable, j10, j11, i10);
        }
    }

    private final class g implements Loader.b {
        private g() {
        }

        @Override // io.bidmachine.media3.exoplayer.upstream.Loader.b
        public /* bridge */ /* synthetic */ void onLoadStarted(Loader.e eVar, long j10, long j11, int i10) {
            super.onLoadStarted(eVar, j10, j11, i10);
        }

        /* synthetic */ g(DashMediaSource dashMediaSource, a aVar) {
            this();
        }

        @Override // io.bidmachine.media3.exoplayer.upstream.Loader.b
        public void onLoadCanceled(ParsingLoadable<Long> parsingLoadable, long j10, long j11, boolean z10) {
            DashMediaSource.this.A(parsingLoadable, j10, j11);
        }

        @Override // io.bidmachine.media3.exoplayer.upstream.Loader.b
        public void onLoadCompleted(ParsingLoadable<Long> parsingLoadable, long j10, long j11) {
            DashMediaSource.this.E(parsingLoadable, j10, j11);
        }

        @Override // io.bidmachine.media3.exoplayer.upstream.Loader.b
        public Loader.c onLoadError(ParsingLoadable<Long> parsingLoadable, long j10, long j11, IOException iOException, int i10) {
            return DashMediaSource.this.F(parsingLoadable, j10, j11, iOException);
        }
    }

    private static final class h implements ParsingLoadable.a {
        private h() {
        }

        /* synthetic */ h(a aVar) {
            this();
        }

        @Override // io.bidmachine.media3.exoplayer.upstream.ParsingLoadable.a
        public Long parse(Uri uri, InputStream inputStream) throws IOException {
            return Long.valueOf(Util.parseXsDateTime(new BufferedReader(new InputStreamReader(inputStream)).readLine()));
        }
    }

    static {
        MediaLibraryInfo.registerModule("media3.exoplayer.dash");
    }

    /* synthetic */ DashMediaSource(MediaItem mediaItem, s7.c cVar, a.InterfaceC0832a interfaceC0832a, ParsingLoadable.a aVar, b.a aVar2, io.bidmachine.media3.exoplayer.source.h hVar, c8.c cVar2, q qVar, io.bidmachine.media3.exoplayer.upstream.d dVar, long j10, long j11, a aVar3) {
        this(mediaItem, cVar, interfaceC0832a, aVar, aVar2, hVar, cVar2, qVar, dVar, j10, j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G(IOException iOException) {
        Log.e("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.M = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        I(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H(long j10) {
        this.M = j10;
        I(true);
    }

    private void I(boolean z10) {
        s7.f fVar;
        long j10;
        long j11;
        for (int i10 = 0; i10 < this.f59042v.size(); i10++) {
            int iKeyAt = this.f59042v.keyAt(i10);
            if (iKeyAt >= this.P) {
                ((DashMediaPeriod) this.f59042v.valueAt(i10)).updateManifest(this.I, iKeyAt - this.P);
            }
        }
        s7.f period = this.I.getPeriod(0);
        int periodCount = this.I.getPeriodCount() - 1;
        s7.f period2 = this.I.getPeriod(periodCount);
        long periodDurationUs = this.I.getPeriodDurationUs(periodCount);
        long jMsToUs = Util.msToUs(Util.getNowUnixTimeMs(this.M));
        long jR = r(period, this.I.getPeriodDurationUs(0), jMsToUs);
        long jQ = q(period2, periodDurationUs, jMsToUs);
        boolean z11 = this.I.f82456d && !v(period2);
        if (z11) {
            long j12 = this.I.f82458f;
            if (j12 != -9223372036854775807L) {
                jR = Math.max(jR, jQ - Util.msToUs(j12));
            }
        }
        long j13 = jQ - jR;
        s7.c cVar = this.I;
        if (cVar.f82456d) {
            Assertions.checkState(cVar.f82453a != -9223372036854775807L);
            long jMsToUs2 = (jMsToUs - Util.msToUs(this.I.f82453a)) - jR;
            P(jMsToUs2, j13);
            long jUsToMs = this.I.f82453a + Util.usToMs(jR);
            long jMsToUs3 = jMsToUs2 - Util.msToUs(this.F.f57428a);
            long jMin = Math.min(this.f59037q, j13 / 2);
            j10 = jUsToMs;
            j11 = jMsToUs3 < jMin ? jMin : jMsToUs3;
            fVar = period;
        } else {
            fVar = period;
            j10 = -9223372036854775807L;
            j11 = 0;
        }
        long jMsToUs4 = jR - Util.msToUs(fVar.f82475b);
        s7.c cVar2 = this.I;
        j(new b(cVar2.f82453a, j10, this.M, this.P, jMsToUs4, j13, j11, cVar2, getMediaItem(), this.I.f82456d ? this.F : null));
        if (this.f59028h) {
            return;
        }
        this.E.removeCallbacks(this.f59044x);
        if (z11) {
            this.E.postDelayed(this.f59044x, s(this.I, Util.getNowUnixTimeMs(this.M)));
        }
        if (this.J) {
            O();
            return;
        }
        if (z10) {
            s7.c cVar3 = this.I;
            if (cVar3.f82456d) {
                long j14 = cVar3.f82457e;
                if (j14 != -9223372036854775807L) {
                    if (j14 == 0) {
                        j14 = 5000;
                    }
                    M(Math.max(0L, (this.K + j14) - SystemClock.elapsedRealtime()));
                }
            }
        }
    }

    private void J(s7.j jVar) {
        String str = jVar.f82493a;
        if (Objects.equals(str, "urn:mpeg:dash:utc:direct:2014") || Objects.equals(str, "urn:mpeg:dash:utc:direct:2012")) {
            K(jVar);
            return;
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2012")) {
            L(jVar, new d());
            return;
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
            L(jVar, new h(null));
        } else if (Objects.equals(str, "urn:mpeg:dash:utc:ntp:2014") || Objects.equals(str, "urn:mpeg:dash:utc:ntp:2012")) {
            x();
        } else {
            G(new IOException("Unsupported UTC timing scheme"));
        }
    }

    private void K(s7.j jVar) {
        try {
            H(Util.parseXsDateTime(jVar.f82494b) - this.L);
        } catch (ParserException e10) {
            G(e10);
        }
    }

    private void L(s7.j jVar, ParsingLoadable.a aVar) {
        N(new ParsingLoadable(this.A, Uri.parse(jVar.f82494b), 5, aVar), new g(this, null), 1);
    }

    private void M(long j10) {
        this.E.postDelayed(this.f59043w, j10);
    }

    private void N(ParsingLoadable parsingLoadable, Loader.b bVar, int i10) {
        this.B.startLoading(parsingLoadable, bVar, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O() {
        Uri uri;
        this.E.removeCallbacks(this.f59043w);
        if (this.B.hasFatalError()) {
            return;
        }
        if (this.B.isLoading()) {
            this.J = true;
            return;
        }
        synchronized (this.f59041u) {
            uri = this.G;
        }
        this.J = false;
        DataSpec dataSpecBuild = new DataSpec.b().setUri(uri).setFlags(1).build();
        if (this.f59032l != null) {
            d.a objectType = new d.a(this.f59032l, "d").setObjectType("m");
            s7.c cVar = this.I;
            if (cVar != null) {
                objectType.setIsLive(cVar.f82456d);
            }
            dataSpecBuild = objectType.createCmcdData().a(dataSpecBuild);
        }
        N(new ParsingLoadable(this.A, dataSpecBuild, 4, this.f59039s), this.f59040t, this.f59034n.getMinimumLoadableRetryCount(4));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void P(long r19, long r21) {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.exoplayer.dash.DashMediaSource.P(long, long):void");
    }

    private static long q(s7.f fVar, long j10, long j11) {
        long jMsToUs = Util.msToUs(fVar.f82475b);
        boolean zU = u(fVar);
        long jMin = Long.MAX_VALUE;
        for (int i10 = 0; i10 < fVar.f82476c.size(); i10++) {
            s7.a aVar = (s7.a) fVar.f82476c.get(i10);
            List list = aVar.f82445c;
            int i11 = aVar.f82444b;
            boolean z10 = (i11 == 1 || i11 == 2) ? false : true;
            if ((!zU || !z10) && !list.isEmpty()) {
                io.bidmachine.media3.exoplayer.dash.f index = ((Representation) list.get(0)).getIndex();
                if (index == null) {
                    return jMsToUs + j10;
                }
                long availableSegmentCount = index.getAvailableSegmentCount(j10, j11);
                if (availableSegmentCount == 0) {
                    return jMsToUs;
                }
                long firstAvailableSegmentNum = (index.getFirstAvailableSegmentNum(j10, j11) + availableSegmentCount) - 1;
                jMin = Math.min(jMin, index.getDurationUs(firstAvailableSegmentNum, j10) + index.getTimeUs(firstAvailableSegmentNum) + jMsToUs);
            }
        }
        return jMin;
    }

    private static long r(s7.f fVar, long j10, long j11) {
        long jMsToUs = Util.msToUs(fVar.f82475b);
        boolean zU = u(fVar);
        long jMax = jMsToUs;
        for (int i10 = 0; i10 < fVar.f82476c.size(); i10++) {
            s7.a aVar = (s7.a) fVar.f82476c.get(i10);
            List list = aVar.f82445c;
            int i11 = aVar.f82444b;
            boolean z10 = (i11 == 1 || i11 == 2) ? false : true;
            if ((!zU || !z10) && !list.isEmpty()) {
                io.bidmachine.media3.exoplayer.dash.f index = ((Representation) list.get(0)).getIndex();
                if (index == null) {
                    return jMsToUs;
                }
                if (index.getAvailableSegmentCount(j10, j11) == 0) {
                    return jMsToUs;
                }
                jMax = Math.max(jMax, index.getTimeUs(index.getFirstAvailableSegmentNum(j10, j11)) + jMsToUs);
            }
        }
        return jMax;
    }

    private static long s(s7.c cVar, long j10) {
        io.bidmachine.media3.exoplayer.dash.f index;
        int periodCount = cVar.getPeriodCount() - 1;
        s7.f period = cVar.getPeriod(periodCount);
        long jMsToUs = Util.msToUs(period.f82475b);
        long periodDurationUs = cVar.getPeriodDurationUs(periodCount);
        long jMsToUs2 = Util.msToUs(j10);
        long jMsToUs3 = Util.msToUs(cVar.f82453a);
        long jMsToUs4 = Util.msToUs(cVar.f82457e);
        if (jMsToUs4 == -9223372036854775807L || jMsToUs4 >= 5000000) {
            jMsToUs4 = 5000000;
        }
        for (int i10 = 0; i10 < period.f82476c.size(); i10++) {
            List list = ((s7.a) period.f82476c.get(i10)).f82445c;
            if (!list.isEmpty() && (index = ((Representation) list.get(0)).getIndex()) != null) {
                long nextSegmentAvailableTimeUs = ((jMsToUs3 + jMsToUs) + index.getNextSegmentAvailableTimeUs(periodDurationUs, jMsToUs2)) - jMsToUs2;
                if (nextSegmentAvailableTimeUs > 0 && (nextSegmentAvailableTimeUs < jMsToUs4 - 100000 || (nextSegmentAvailableTimeUs > jMsToUs4 && nextSegmentAvailableTimeUs < jMsToUs4 + 100000))) {
                    jMsToUs4 = nextSegmentAvailableTimeUs;
                }
            }
        }
        return LongMath.divide(jMsToUs4, 1000L, RoundingMode.CEILING);
    }

    private long t() {
        return Math.min((this.N - 1) * 1000, 5000);
    }

    private static boolean u(s7.f fVar) {
        for (int i10 = 0; i10 < fVar.f82476c.size(); i10++) {
            int i11 = ((s7.a) fVar.f82476c.get(i10)).f82444b;
            if (i11 == 1 || i11 == 2) {
                return true;
            }
        }
        return false;
    }

    private static boolean v(s7.f fVar) {
        for (int i10 = 0; i10 < fVar.f82476c.size(); i10++) {
            io.bidmachine.media3.exoplayer.dash.f index = ((Representation) ((s7.a) fVar.f82476c.get(i10)).f82445c.get(0)).getIndex();
            if (index == null || index.isExplicit()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w() {
        I(false);
    }

    private void x() {
        SntpClient.initialize(this.B, new a());
    }

    void A(ParsingLoadable parsingLoadable, long j10, long j11) {
        LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.f61048a, parsingLoadable.f61049b, parsingLoadable.getUri(), parsingLoadable.getResponseHeaders(), j10, j11, parsingLoadable.bytesLoaded());
        this.f59034n.onLoadTaskConcluded(parsingLoadable.f61048a);
        this.f59038r.loadCanceled(loadEventInfo, parsingLoadable.f61050c);
    }

    void B(ParsingLoadable parsingLoadable, long j10, long j11) {
        LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.f61048a, parsingLoadable.f61049b, parsingLoadable.getUri(), parsingLoadable.getResponseHeaders(), j10, j11, parsingLoadable.bytesLoaded());
        this.f59034n.onLoadTaskConcluded(parsingLoadable.f61048a);
        this.f59038r.loadCompleted(loadEventInfo, parsingLoadable.f61050c);
        s7.c cVar = (s7.c) parsingLoadable.getResult();
        s7.c cVar2 = this.I;
        int periodCount = cVar2 == null ? 0 : cVar2.getPeriodCount();
        long j12 = cVar.getPeriod(0).f82475b;
        int i10 = 0;
        while (i10 < periodCount && this.I.getPeriod(i10).f82475b < j12) {
            i10++;
        }
        if (cVar.f82456d) {
            if (periodCount - i10 > cVar.getPeriodCount()) {
                Log.w("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j13 = this.O;
                if (j13 == -9223372036854775807L || cVar.f82460h * 1000 > j13) {
                    this.N = 0;
                } else {
                    Log.w("DashMediaSource", "Loaded stale dynamic manifest: " + cVar.f82460h + ", " + this.O);
                }
            }
            int i11 = this.N;
            this.N = i11 + 1;
            if (i11 < this.f59034n.getMinimumLoadableRetryCount(parsingLoadable.f61050c)) {
                M(t());
                return;
            } else {
                this.D = new DashManifestStaleException();
                return;
            }
        }
        this.I = cVar;
        this.J = cVar.f82456d & this.J;
        this.K = j10 - j11;
        this.L = j10;
        this.P += i10;
        synchronized (this.f59041u) {
            try {
                if (parsingLoadable.f61049b.f58256a == this.G) {
                    Uri uri = this.I.f82463k;
                    if (uri == null) {
                        uri = parsingLoadable.getUri();
                    }
                    this.G = uri;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        s7.c cVar3 = this.I;
        if (!cVar3.f82456d || this.M != -9223372036854775807L) {
            I(true);
            return;
        }
        s7.j jVar = cVar3.f82461i;
        if (jVar != null) {
            J(jVar);
        } else {
            x();
        }
    }

    Loader.c C(ParsingLoadable parsingLoadable, long j10, long j11, IOException iOException, int i10) {
        LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.f61048a, parsingLoadable.f61049b, parsingLoadable.getUri(), parsingLoadable.getResponseHeaders(), j10, j11, parsingLoadable.bytesLoaded());
        long retryDelayMsFor = this.f59034n.getRetryDelayMsFor(new d.c(loadEventInfo, new x(parsingLoadable.f61050c), iOException, i10));
        Loader.c cVarCreateRetryAction = retryDelayMsFor == -9223372036854775807L ? Loader.f61031g : Loader.createRetryAction(false, retryDelayMsFor);
        boolean zIsRetry = cVarCreateRetryAction.isRetry();
        this.f59038r.loadError(loadEventInfo, parsingLoadable.f61050c, iOException, !zIsRetry);
        if (!zIsRetry) {
            this.f59034n.onLoadTaskConcluded(parsingLoadable.f61048a);
        }
        return cVarCreateRetryAction;
    }

    void D(ParsingLoadable parsingLoadable, long j10, long j11, int i10) {
        this.f59038r.loadStarted(i10 == 0 ? new LoadEventInfo(parsingLoadable.f61048a, parsingLoadable.f61049b, j10) : new LoadEventInfo(parsingLoadable.f61048a, parsingLoadable.f61049b, parsingLoadable.getUri(), parsingLoadable.getResponseHeaders(), j10, j11, parsingLoadable.bytesLoaded()), parsingLoadable.f61050c, i10);
    }

    void E(ParsingLoadable parsingLoadable, long j10, long j11) {
        LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.f61048a, parsingLoadable.f61049b, parsingLoadable.getUri(), parsingLoadable.getResponseHeaders(), j10, j11, parsingLoadable.bytesLoaded());
        this.f59034n.onLoadTaskConcluded(parsingLoadable.f61048a);
        this.f59038r.loadCompleted(loadEventInfo, parsingLoadable.f61050c);
        H(((Long) parsingLoadable.getResult()).longValue() - j10);
    }

    Loader.c F(ParsingLoadable parsingLoadable, long j10, long j11, IOException iOException) {
        this.f59038r.loadError(new LoadEventInfo(parsingLoadable.f61048a, parsingLoadable.f61049b, parsingLoadable.getUri(), parsingLoadable.getResponseHeaders(), j10, j11, parsingLoadable.bytesLoaded()), parsingLoadable.f61050c, iOException, true);
        this.f59034n.onLoadTaskConcluded(parsingLoadable.f61048a);
        G(iOException);
        return Loader.f61030f;
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public boolean canUpdateMediaItem(MediaItem mediaItem) {
        MediaItem mediaItem2 = getMediaItem();
        MediaItem.LocalConfiguration localConfiguration = (MediaItem.LocalConfiguration) Assertions.checkNotNull(mediaItem2.f57363b);
        MediaItem.LocalConfiguration localConfiguration2 = mediaItem.f57363b;
        return localConfiguration2 != null && localConfiguration2.f57446a.equals(localConfiguration.f57446a) && localConfiguration2.f57450e.equals(localConfiguration.f57450e) && Objects.equals(localConfiguration2.f57448c, localConfiguration.f57448c) && mediaItem2.f57365d.equals(mediaItem.f57365d);
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public y createPeriod(z.b bVar, c8.b bVar2, long j10) {
        int iIntValue = ((Integer) bVar.f60800a).intValue() - this.P;
        h0.a aVarD = d(bVar);
        DashMediaPeriod dashMediaPeriod = new DashMediaPeriod(iIntValue + this.P, this.I, this.f59035o, iIntValue, this.f59030j, this.C, this.f59032l, this.f59033m, b(bVar), this.f59034n, aVarD, this.M, this.f59046z, bVar2, this.f59031k, this.f59045y, g());
        this.f59042v.put(dashMediaPeriod.f58995a, dashMediaPeriod);
        return dashMediaPeriod;
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    @Nullable
    public /* bridge */ /* synthetic */ Timeline getInitialTimeline() {
        return super.getInitialTimeline();
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public synchronized MediaItem getMediaItem() {
        return this.Q;
    }

    @Override // io.bidmachine.media3.exoplayer.source.a
    protected void i(p7.i iVar) {
        this.C = iVar;
        this.f59033m.setPlayer(Looper.myLooper(), g());
        this.f59033m.prepare();
        if (this.f59028h) {
            I(false);
            return;
        }
        this.A = this.f59029i.createDataSource();
        this.B = new Loader("DashMediaSource");
        this.E = Util.createHandlerForCurrentLooper();
        O();
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public /* bridge */ /* synthetic */ boolean isSingleWindow() {
        return super.isSingleWindow();
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public void maybeThrowSourceInfoRefreshError() throws IOException {
        this.f59046z.maybeThrowError();
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public void releasePeriod(y yVar) {
        DashMediaPeriod dashMediaPeriod = (DashMediaPeriod) yVar;
        dashMediaPeriod.release();
        this.f59042v.remove(dashMediaPeriod.f58995a);
    }

    @Override // io.bidmachine.media3.exoplayer.source.a
    protected void releaseSourceInternal() {
        this.J = false;
        this.A = null;
        Loader loader = this.B;
        if (loader != null) {
            loader.release();
            this.B = null;
        }
        this.K = 0L;
        this.L = 0L;
        this.G = this.H;
        this.D = null;
        Handler handler = this.E;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.E = null;
        }
        this.M = -9223372036854775807L;
        this.N = 0;
        this.O = -9223372036854775807L;
        this.f59042v.clear();
        this.f59035o.reset();
        this.f59033m.release();
    }

    public void replaceManifestUri(Uri uri) {
        synchronized (this.f59041u) {
            this.G = uri;
            this.H = uri;
        }
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public synchronized void updateMediaItem(MediaItem mediaItem) {
        this.Q = mediaItem;
    }

    void y(long j10) {
        long j11 = this.O;
        if (j11 == -9223372036854775807L || j11 < j10) {
            this.O = j10;
        }
    }

    void z() {
        this.E.removeCallbacks(this.f59044x);
        O();
    }

    final class f implements c8.h {
        f() {
        }

        private void a() throws IOException {
            if (DashMediaSource.this.D != null) {
                throw DashMediaSource.this.D;
            }
        }

        @Override // c8.h
        public void maybeThrowError() throws IOException {
            DashMediaSource.this.B.maybeThrowError();
            a();
        }

        @Override // c8.h
        public void maybeThrowError(int i10) throws IOException {
            DashMediaSource.this.B.maybeThrowError(i10);
            a();
        }
    }

    private DashMediaSource(MediaItem mediaItem, s7.c cVar, a.InterfaceC0832a interfaceC0832a, ParsingLoadable.a aVar, b.a aVar2, io.bidmachine.media3.exoplayer.source.h hVar, c8.c cVar2, q qVar, io.bidmachine.media3.exoplayer.upstream.d dVar, long j10, long j11) {
        this.Q = mediaItem;
        this.F = mediaItem.f57365d;
        this.G = ((MediaItem.LocalConfiguration) Assertions.checkNotNull(mediaItem.f57363b)).f57446a;
        this.H = mediaItem.f57363b.f57446a;
        this.I = cVar;
        this.f59029i = interfaceC0832a;
        this.f59039s = aVar;
        this.f59030j = aVar2;
        this.f59032l = cVar2;
        this.f59033m = qVar;
        this.f59034n = dVar;
        this.f59036p = j10;
        this.f59037q = j11;
        this.f59031k = hVar;
        this.f59035o = new BaseUrlExclusionList();
        boolean z10 = cVar != null;
        this.f59028h = z10;
        a aVar3 = null;
        this.f59038r = d(null);
        this.f59041u = new Object();
        this.f59042v = new SparseArray();
        this.f59045y = new c(this, aVar3);
        this.O = -9223372036854775807L;
        this.M = -9223372036854775807L;
        if (!z10) {
            this.f59040t = new e(this, aVar3);
            this.f59046z = new f();
            this.f59043w = new Runnable() { // from class: io.bidmachine.media3.exoplayer.dash.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f59078a.O();
                }
            };
            this.f59044x = new Runnable() { // from class: io.bidmachine.media3.exoplayer.dash.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f59079a.w();
                }
            };
            return;
        }
        Assertions.checkState(true ^ cVar.f82456d);
        this.f59040t = null;
        this.f59043w = null;
        this.f59044x = null;
        this.f59046z = new h.a();
    }
}
