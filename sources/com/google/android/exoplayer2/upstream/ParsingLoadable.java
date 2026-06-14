package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import f3.p;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class ParsingLoadable<T> implements Loader.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f25008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DataSpec f25009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f25010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p f25011d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Object f25012e;

    public interface a {
    }

    public ParsingLoadable(c cVar, Uri uri, int i10, a aVar) {
        this(cVar, new DataSpec.b().setUri(uri).setFlags(1).build(), i10, aVar);
    }

    public static <T> T load(c cVar, a aVar, Uri uri, int i10) throws IOException {
        ParsingLoadable parsingLoadable = new ParsingLoadable(cVar, uri, i10, aVar);
        parsingLoadable.load();
        return (T) Assertions.checkNotNull(parsingLoadable.getResult());
    }

    public long bytesLoaded() {
        return this.f25011d.getBytesRead();
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public final void cancelLoad() {
    }

    public Map<String, List<String>> getResponseHeaders() {
        return this.f25011d.getLastResponseHeaders();
    }

    @Nullable
    public final T getResult() {
        return (T) this.f25012e;
    }

    public Uri getUri() {
        return this.f25011d.getLastOpenedUri();
    }

    public ParsingLoadable(c cVar, DataSpec dataSpec, int i10, a aVar) {
        this.f25011d = new p(cVar);
        this.f25009b = dataSpec;
        this.f25010c = i10;
        this.f25008a = LoadEventInfo.getNewId();
    }

    public static <T> T load(c cVar, a aVar, DataSpec dataSpec, int i10) throws IOException {
        ParsingLoadable parsingLoadable = new ParsingLoadable(cVar, dataSpec, i10, aVar);
        parsingLoadable.load();
        return (T) Assertions.checkNotNull(parsingLoadable.getResult());
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public final void load() throws IOException {
        this.f25011d.resetBytesRead();
        f3.g gVar = new f3.g(this.f25011d, this.f25009b);
        try {
            gVar.open();
            throw null;
        } catch (Throwable th) {
            Util.closeQuietly(gVar);
            throw th;
        }
    }
}
