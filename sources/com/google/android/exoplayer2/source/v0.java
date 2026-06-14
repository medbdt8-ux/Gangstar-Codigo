package com.google.android.exoplayer2.source;

import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.media3.common.MimeTypes;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.s3;
import com.google.android.exoplayer2.source.w;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.c;
import com.google.android.exoplayer2.util.Assertions;
import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes5.dex */
public final class v0 extends com.google.android.exoplayer2.source.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final DataSpec f23929h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final c.a f23930i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Format f23931j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f23932k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.i f23933l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f23934m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final s3 f23935n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final MediaItem f23936o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private f3.r f23937p;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c.a f23938a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private com.google.android.exoplayer2.upstream.i f23939b = new com.google.android.exoplayer2.upstream.h();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f23940c = true;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Object f23941d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f23942e;

        public b(c.a aVar) {
            this.f23938a = (c.a) Assertions.checkNotNull(aVar);
        }

        public v0 createMediaSource(MediaItem.l lVar, long j10) {
            return new v0(this.f23942e, lVar, this.f23938a, j10, this.f23939b, this.f23940c, this.f23941d);
        }

        public b setLoadErrorHandlingPolicy(@Nullable com.google.android.exoplayer2.upstream.i iVar) {
            if (iVar == null) {
                iVar = new com.google.android.exoplayer2.upstream.h();
            }
            this.f23939b = iVar;
            return this;
        }

        public b setTag(@Nullable Object obj) {
            this.f23941d = obj;
            return this;
        }

        @Deprecated
        public b setTrackId(@Nullable String str) {
            this.f23942e = str;
            return this;
        }

        public b setTreatLoadErrorsAsEndOfStream(boolean z10) {
            this.f23940c = z10;
            return this;
        }
    }

    @Override // com.google.android.exoplayer2.source.a, com.google.android.exoplayer2.source.w
    public u createPeriod(w.b bVar, f3.b bVar2, long j10) {
        return new u0(this.f23929h, this.f23930i, this.f23937p, this.f23931j, this.f23932k, this.f23933l, d(bVar), this.f23934m);
    }

    @Override // com.google.android.exoplayer2.source.a, com.google.android.exoplayer2.source.w
    @Nullable
    public /* bridge */ /* synthetic */ s3 getInitialTimeline() {
        return super.getInitialTimeline();
    }

    @Override // com.google.android.exoplayer2.source.a, com.google.android.exoplayer2.source.w
    public MediaItem getMediaItem() {
        return this.f23936o;
    }

    @Override // com.google.android.exoplayer2.source.a
    protected void i(f3.r rVar) {
        this.f23937p = rVar;
        j(this.f23935n);
    }

    @Override // com.google.android.exoplayer2.source.a, com.google.android.exoplayer2.source.w
    public /* bridge */ /* synthetic */ boolean isSingleWindow() {
        return super.isSingleWindow();
    }

    @Override // com.google.android.exoplayer2.source.a, com.google.android.exoplayer2.source.w
    public void maybeThrowSourceInfoRefreshError() {
    }

    @Override // com.google.android.exoplayer2.source.a, com.google.android.exoplayer2.source.w
    public void releasePeriod(u uVar) {
        ((u0) uVar).release();
    }

    @Override // com.google.android.exoplayer2.source.a
    protected void releaseSourceInternal() {
    }

    private v0(String str, MediaItem.l lVar, c.a aVar, long j10, com.google.android.exoplayer2.upstream.i iVar, boolean z10, Object obj) {
        this.f23930i = aVar;
        this.f23932k = j10;
        this.f23933l = iVar;
        this.f23934m = z10;
        MediaItem mediaItemBuild = new MediaItem.c().setUri(Uri.EMPTY).setMediaId(lVar.f21226a.toString()).setSubtitleConfigurations(ImmutableList.of(lVar)).setTag(obj).build();
        this.f23936o = mediaItemBuild;
        Format.b label = new Format.b().setSampleMimeType((String) MoreObjects.firstNonNull(lVar.f21227b, MimeTypes.TEXT_UNKNOWN)).setLanguage(lVar.f21228c).setSelectionFlags(lVar.f21229d).setRoleFlags(lVar.f21230e).setLabel(lVar.f21231f);
        String str2 = lVar.f21232g;
        this.f23931j = label.setId(str2 == null ? str : str2).build();
        this.f23929h = new DataSpec.b().setUri(lVar.f21226a).setFlags(1).build();
        this.f23935n = new t0(j10, true, false, false, (Object) null, mediaItemBuild);
    }
}
