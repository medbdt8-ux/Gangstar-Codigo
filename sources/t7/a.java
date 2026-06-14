package t7;

import com.google.common.collect.ImmutableMap;
import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.w;
import io.bidmachine.media3.datasource.cache.a;
import io.bidmachine.media3.exoplayer.dash.BaseUrlExclusionList;
import io.bidmachine.media3.exoplayer.dash.DashUtil;
import io.bidmachine.media3.exoplayer.dash.f;
import io.bidmachine.media3.exoplayer.dash.g;
import io.bidmachine.media3.exoplayer.dash.manifest.DashManifestParser;
import io.bidmachine.media3.exoplayer.dash.manifest.Representation;
import io.bidmachine.media3.exoplayer.offline.y;
import io.bidmachine.media3.exoplayer.upstream.ParsingLoadable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import s7.c;
import s7.h;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends y {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final BaseUrlExclusionList f82624l;

    /* JADX INFO: renamed from: t7.a$a, reason: collision with other inner class name */
    class C1118a extends w {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ io.bidmachine.media3.datasource.a f82625i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ int f82626j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ Representation f82627k;

        C1118a(io.bidmachine.media3.datasource.a aVar, int i10, Representation representation) {
            this.f82625i = aVar;
            this.f82626j = i10;
            this.f82627k = representation;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.bidmachine.media3.common.util.w
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public io.bidmachine.media3.extractor.a b() {
            return DashUtil.loadChunkIndex(this.f82625i, this.f82626j, this.f82627k);
        }
    }

    public a(MediaItem mediaItem, a.c cVar) {
        this(mediaItem, cVar, new androidx.media3.exoplayer.offline.a());
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00bc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b8 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void k(io.bidmachine.media3.datasource.a r27, s7.a r28, long r29, long r31, boolean r33, java.util.ArrayList r34) throws java.io.IOException {
        /*
            r26 = this;
            r7 = r26
            r8 = r28
            r9 = r33
            r10 = r34
            r0 = 0
            r11 = r0
        La:
            java.util.List r0 = r8.f82445c
            int r0 = r0.size()
            if (r11 >= r0) goto Lbd
            java.util.List r0 = r8.f82445c
            java.lang.Object r0 = r0.get(r11)
            io.bidmachine.media3.exoplayer.dash.manifest.Representation r0 = (io.bidmachine.media3.exoplayer.dash.manifest.Representation) r0
            int r1 = r8.f82444b     // Catch: java.io.IOException -> Lb2
            r12 = r27
            io.bidmachine.media3.exoplayer.dash.f r13 = r7.m(r12, r1, r0, r9)     // Catch: java.io.IOException -> Lae
            if (r13 == 0) goto La2
            r14 = r31
            long r16 = r13.getSegmentCount(r14)
            r1 = -1
            int r1 = (r16 > r1 ? 1 : (r16 == r1 ? 0 : -1))
            if (r1 == 0) goto L9a
            io.bidmachine.media3.exoplayer.dash.BaseUrlExclusionList r1 = r7.f82624l
            com.google.common.collect.ImmutableList r2 = r0.f59151c
            s7.b r1 = r1.selectBaseUrl(r2)
            java.lang.Object r1 = io.bidmachine.media3.common.util.Util.castNonNull(r1)
            s7.b r1 = (s7.b) r1
            java.lang.String r6 = r1.f82449a
            s7.h r18 = r0.getInitializationUri()
            if (r18 == 0) goto L58
            r1 = r26
            r2 = r0
            r3 = r6
            r4 = r29
            r19 = r6
            r6 = r18
            io.bidmachine.media3.exoplayer.offline.y$c r1 = r1.l(r2, r3, r4, r6)
            r10.add(r1)
            goto L5a
        L58:
            r19 = r6
        L5a:
            s7.h r6 = r0.getIndexUri()
            if (r6 == 0) goto L6e
            r1 = r26
            r2 = r0
            r3 = r19
            r4 = r29
            io.bidmachine.media3.exoplayer.offline.y$c r1 = r1.l(r2, r3, r4, r6)
            r10.add(r1)
        L6e:
            long r1 = r13.getFirstSegmentNum()
            long r16 = r1 + r16
            r20 = 1
            long r16 = r16 - r20
            r4 = r1
        L79:
            int r1 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            if (r1 > 0) goto Lb8
            long r1 = r13.getTimeUs(r4)
            long r22 = r29 + r1
            s7.h r6 = r13.getSegmentUrl(r4)
            r1 = r26
            r2 = r0
            r3 = r19
            r24 = r4
            r4 = r22
            io.bidmachine.media3.exoplayer.offline.y$c r1 = r1.l(r2, r3, r4, r6)
            r10.add(r1)
            long r4 = r24 + r20
            goto L79
        L9a:
            io.bidmachine.media3.exoplayer.offline.DownloadException r0 = new io.bidmachine.media3.exoplayer.offline.DownloadException
            java.lang.String r1 = "Unbounded segment index"
            r0.<init>(r1)
            throw r0
        La2:
            r14 = r31
            io.bidmachine.media3.exoplayer.offline.DownloadException r0 = new io.bidmachine.media3.exoplayer.offline.DownloadException     // Catch: java.io.IOException -> Lac
            java.lang.String r1 = "Missing segment index"
            r0.<init>(r1)     // Catch: java.io.IOException -> Lac
            throw r0     // Catch: java.io.IOException -> Lac
        Lac:
            r0 = move-exception
            goto Lb6
        Lae:
            r0 = move-exception
        Laf:
            r14 = r31
            goto Lb6
        Lb2:
            r0 = move-exception
            r12 = r27
            goto Laf
        Lb6:
            if (r9 == 0) goto Lbc
        Lb8:
            int r11 = r11 + 1
            goto La
        Lbc:
            throw r0
        Lbd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: t7.a.k(io.bidmachine.media3.datasource.a, s7.a, long, long, boolean, java.util.ArrayList):void");
    }

    private y.c l(Representation representation, String str, long j10, h hVar) {
        return new y.c(j10, DashUtil.buildDataSpec(representation, str, hVar, 0, ImmutableMap.of()));
    }

    private f m(io.bidmachine.media3.datasource.a aVar, int i10, Representation representation, boolean z10) {
        f index = representation.getIndex();
        if (index != null) {
            return index;
        }
        io.bidmachine.media3.extractor.a aVar2 = (io.bidmachine.media3.extractor.a) d(new C1118a(aVar, i10, representation), z10);
        if (aVar2 == null) {
            return null;
        }
        return new g(aVar2, representation.f59152d);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.bidmachine.media3.exoplayer.offline.y
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public List g(io.bidmachine.media3.datasource.a aVar, c cVar, boolean z10) throws IOException {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < cVar.getPeriodCount(); i10++) {
            s7.f period = cVar.getPeriod(i10);
            long jMsToUs = Util.msToUs(period.f82475b);
            long periodDurationUs = cVar.getPeriodDurationUs(i10);
            int i11 = 0;
            for (List list = period.f82476c; i11 < list.size(); list = list) {
                k(aVar, (s7.a) list.get(i11), jMsToUs, periodDurationUs, z10, arrayList);
                i11++;
            }
        }
        return arrayList;
    }

    public a(MediaItem mediaItem, a.c cVar, Executor executor) {
        this(mediaItem, new DashManifestParser(), cVar, executor, 20000L);
    }

    @Deprecated
    public a(MediaItem mediaItem, ParsingLoadable.a aVar, a.c cVar, Executor executor) {
        this(mediaItem, aVar, cVar, executor, 20000L);
    }

    public a(MediaItem mediaItem, ParsingLoadable.a aVar, a.c cVar, Executor executor, long j10) {
        super(mediaItem, aVar, cVar, executor, j10);
        this.f82624l = new BaseUrlExclusionList();
    }
}
