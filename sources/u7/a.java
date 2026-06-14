package u7;

import android.net.Uri;
import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.common.util.UriUtil;
import io.bidmachine.media3.datasource.DataSpec;
import io.bidmachine.media3.datasource.cache.a;
import io.bidmachine.media3.exoplayer.hls.playlist.HlsMultivariantPlaylist;
import io.bidmachine.media3.exoplayer.hls.playlist.HlsPlaylistParser;
import io.bidmachine.media3.exoplayer.hls.playlist.c;
import io.bidmachine.media3.exoplayer.offline.y;
import io.bidmachine.media3.exoplayer.upstream.ParsingLoadable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import v7.d;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends y {
    public a(MediaItem mediaItem, a.c cVar) {
        this(mediaItem, cVar, new androidx.media3.exoplayer.offline.a());
    }

    private void k(List list, List list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            list2.add(y.e((Uri) list.get(i10)));
        }
    }

    private void l(c cVar, c.f fVar, HashSet hashSet, ArrayList arrayList) {
        String str = cVar.f82865a;
        long j10 = cVar.f59745h + fVar.f59790f;
        String str2 = fVar.f59792h;
        if (str2 != null) {
            Uri uriResolveToUri = UriUtil.resolveToUri(str, str2);
            if (hashSet.add(uriResolveToUri)) {
                arrayList.add(new y.c(j10, y.e(uriResolveToUri)));
            }
        }
        arrayList.add(new y.c(j10, new DataSpec(UriUtil.resolveToUri(str, fVar.f59786a), fVar.f59794j, fVar.f59795k)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.bidmachine.media3.exoplayer.offline.y
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public List g(io.bidmachine.media3.datasource.a aVar, d dVar, boolean z10) throws IOException {
        ArrayList<DataSpec> arrayList = new ArrayList();
        if (dVar instanceof HlsMultivariantPlaylist) {
            k(((HlsMultivariantPlaylist) dVar).f59641d, arrayList);
        } else {
            arrayList.add(y.e(Uri.parse(dVar.f82865a)));
        }
        ArrayList arrayList2 = new ArrayList();
        HashSet hashSet = new HashSet();
        for (DataSpec dataSpec : arrayList) {
            arrayList2.add(new y.c(0L, dataSpec));
            try {
                c cVar = (c) f(aVar, dataSpec, z10);
                List list = cVar.f59755r;
                c.f fVar = null;
                for (int i10 = 0; i10 < list.size(); i10++) {
                    c.f fVar2 = (c.f) list.get(i10);
                    c.f fVar3 = fVar2.f59787b;
                    if (fVar3 != null && fVar3 != fVar) {
                        l(cVar, fVar3, hashSet, arrayList2);
                        fVar = fVar3;
                    }
                    l(cVar, fVar2, hashSet, arrayList2);
                }
            } catch (IOException e10) {
                if (!z10) {
                    throw e10;
                }
            }
        }
        return arrayList2;
    }

    public a(MediaItem mediaItem, a.c cVar, Executor executor) {
        this(mediaItem, new HlsPlaylistParser(), cVar, executor, 20000L);
    }

    @Deprecated
    public a(MediaItem mediaItem, ParsingLoadable.a aVar, a.c cVar, Executor executor) {
        this(mediaItem, aVar, cVar, executor, 20000L);
    }

    public a(MediaItem mediaItem, ParsingLoadable.a aVar, a.c cVar, Executor executor, long j10) {
        super(mediaItem, aVar, cVar, executor, j10);
    }
}
