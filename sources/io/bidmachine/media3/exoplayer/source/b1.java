package io.bidmachine.media3.exoplayer.source;

import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.media3.common.MimeTypes;
import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableList;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.datasource.DataSpec;
import io.bidmachine.media3.datasource.a;
import io.bidmachine.media3.exoplayer.source.b1;
import io.bidmachine.media3.exoplayer.source.h0;
import io.bidmachine.media3.exoplayer.source.z;
import io.bidmachine.media3.exoplayer.util.ReleasableExecutor;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes9.dex */
public final class b1 extends io.bidmachine.media3.exoplayer.source.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final DataSpec f60550h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final a.InterfaceC0832a f60551i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Format f60552j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f60553k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final io.bidmachine.media3.exoplayer.upstream.d f60554l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f60555m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Timeline f60556n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final MediaItem f60557o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final com.google.common.base.k f60558p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private p7.i f60559q;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a.InterfaceC0832a f60560a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private io.bidmachine.media3.exoplayer.upstream.d f60561b = new io.bidmachine.media3.exoplayer.upstream.c();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f60562c = true;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Object f60563d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f60564e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private com.google.common.base.k f60565f;

        public b(a.InterfaceC0832a interfaceC0832a) {
            this.f60560a = (a.InterfaceC0832a) Assertions.checkNotNull(interfaceC0832a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ ReleasableExecutor b(com.google.common.base.k kVar, io.bidmachine.media3.common.util.h hVar) {
            return ReleasableExecutor.from((Executor) kVar.get(), hVar);
        }

        public b1 createMediaSource(MediaItem.SubtitleConfiguration subtitleConfiguration, long j10) {
            return new b1(this.f60564e, subtitleConfiguration, this.f60560a, j10, this.f60561b, this.f60562c, this.f60563d, this.f60565f);
        }

        public <T extends Executor> b setDownloadExecutor(final com.google.common.base.k kVar, final io.bidmachine.media3.common.util.h hVar) {
            this.f60565f = new com.google.common.base.k() { // from class: io.bidmachine.media3.exoplayer.source.c1
                @Override // com.google.common.base.k
                public final Object get() {
                    return b1.b.b(kVar, hVar);
                }
            };
            return this;
        }

        public b setLoadErrorHandlingPolicy(@Nullable io.bidmachine.media3.exoplayer.upstream.d dVar) {
            if (dVar == null) {
                dVar = new io.bidmachine.media3.exoplayer.upstream.c();
            }
            this.f60561b = dVar;
            return this;
        }

        public b setTag(@Nullable Object obj) {
            this.f60563d = obj;
            return this;
        }

        @Deprecated
        public b setTrackId(@Nullable String str) {
            this.f60564e = str;
            return this;
        }

        public b setTreatLoadErrorsAsEndOfStream(boolean z10) {
            this.f60562c = z10;
            return this;
        }
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public /* bridge */ /* synthetic */ boolean canUpdateMediaItem(MediaItem mediaItem) {
        return super.canUpdateMediaItem(mediaItem);
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public y createPeriod(z.b bVar, c8.b bVar2, long j10) {
        DataSpec dataSpec = this.f60550h;
        a.InterfaceC0832a interfaceC0832a = this.f60551i;
        p7.i iVar = this.f60559q;
        Format format = this.f60552j;
        long j11 = this.f60553k;
        io.bidmachine.media3.exoplayer.upstream.d dVar = this.f60554l;
        h0.a aVarD = d(bVar);
        boolean z10 = this.f60555m;
        com.google.common.base.k kVar = this.f60558p;
        return new a1(dataSpec, interfaceC0832a, iVar, format, j11, dVar, aVarD, z10, kVar != null ? (ReleasableExecutor) kVar.get() : null);
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    @Nullable
    public /* bridge */ /* synthetic */ Timeline getInitialTimeline() {
        return super.getInitialTimeline();
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public MediaItem getMediaItem() {
        return this.f60557o;
    }

    @Override // io.bidmachine.media3.exoplayer.source.a
    protected void i(p7.i iVar) {
        this.f60559q = iVar;
        j(this.f60556n);
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public /* bridge */ /* synthetic */ boolean isSingleWindow() {
        return super.isSingleWindow();
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public void maybeThrowSourceInfoRefreshError() {
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public void releasePeriod(y yVar) {
        ((a1) yVar).release();
    }

    @Override // io.bidmachine.media3.exoplayer.source.a
    protected void releaseSourceInternal() {
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public /* bridge */ /* synthetic */ void updateMediaItem(MediaItem mediaItem) {
        super.updateMediaItem(mediaItem);
    }

    private b1(String str, MediaItem.SubtitleConfiguration subtitleConfiguration, a.InterfaceC0832a interfaceC0832a, long j10, io.bidmachine.media3.exoplayer.upstream.d dVar, boolean z10, Object obj, com.google.common.base.k kVar) {
        this.f60551i = interfaceC0832a;
        this.f60553k = j10;
        this.f60554l = dVar;
        this.f60555m = z10;
        MediaItem mediaItemBuild = new MediaItem.b().setUri(Uri.EMPTY).setMediaId(subtitleConfiguration.f57473a.toString()).setSubtitleConfigurations(ImmutableList.of(subtitleConfiguration)).setTag(obj).build();
        this.f60557o = mediaItemBuild;
        Format.b label = new Format.b().setSampleMimeType((String) MoreObjects.firstNonNull(subtitleConfiguration.f57474b, MimeTypes.TEXT_UNKNOWN)).setLanguage(subtitleConfiguration.f57475c).setSelectionFlags(subtitleConfiguration.f57476d).setRoleFlags(subtitleConfiguration.f57477e).setLabel(subtitleConfiguration.f57478f);
        String str2 = subtitleConfiguration.f57479g;
        this.f60552j = label.setId(str2 == null ? str : str2).build();
        this.f60550h = new DataSpec.b().setUri(subtitleConfiguration.f57473a).setFlags(1).build();
        this.f60556n = new z0(j10, true, false, false, (Object) null, mediaItemBuild);
        this.f60558p = kVar;
    }
}
