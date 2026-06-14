package io.bidmachine.media3.exoplayer.upstream;

import android.net.Uri;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.datasource.DataSpec;
import io.bidmachine.media3.exoplayer.source.LoadEventInfo;
import io.bidmachine.media3.exoplayer.upstream.Loader;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import p7.g;

/* JADX INFO: loaded from: classes9.dex */
public final class ParsingLoadable<T> implements Loader.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f61048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DataSpec f61049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f61050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g f61051d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f61052e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile Object f61053f;

    public interface a {
        Object parse(Uri uri, InputStream inputStream) throws IOException;
    }

    public ParsingLoadable(io.bidmachine.media3.datasource.a aVar, Uri uri, int i10, a aVar2) {
        this(aVar, new DataSpec.b().setUri(uri).setFlags(1).build(), i10, aVar2);
    }

    public static <T> T load(io.bidmachine.media3.datasource.a aVar, a aVar2, Uri uri, int i10) throws IOException {
        ParsingLoadable parsingLoadable = new ParsingLoadable(aVar, uri, i10, aVar2);
        parsingLoadable.load();
        return (T) Assertions.checkNotNull(parsingLoadable.getResult());
    }

    public long bytesLoaded() {
        return this.f61051d.getBytesRead();
    }

    @Override // io.bidmachine.media3.exoplayer.upstream.Loader.e
    public final void cancelLoad() {
    }

    public Map<String, List<String>> getResponseHeaders() {
        return this.f61051d.getLastResponseHeaders();
    }

    @Nullable
    public final T getResult() {
        return (T) this.f61053f;
    }

    public Uri getUri() {
        return this.f61051d.getLastOpenedUri();
    }

    public ParsingLoadable(io.bidmachine.media3.datasource.a aVar, DataSpec dataSpec, int i10, a aVar2) {
        this.f61051d = new g(aVar);
        this.f61049b = dataSpec;
        this.f61050c = i10;
        this.f61052e = aVar2;
        this.f61048a = LoadEventInfo.getNewId();
    }

    public static <T> T load(io.bidmachine.media3.datasource.a aVar, a aVar2, DataSpec dataSpec, int i10) throws IOException {
        ParsingLoadable parsingLoadable = new ParsingLoadable(aVar, dataSpec, i10, aVar2);
        parsingLoadable.load();
        return (T) Assertions.checkNotNull(parsingLoadable.getResult());
    }

    @Override // io.bidmachine.media3.exoplayer.upstream.Loader.e
    public final void load() throws IOException {
        this.f61051d.resetBytesRead();
        p7.d dVar = new p7.d(this.f61051d, this.f61049b);
        try {
            dVar.open();
            this.f61053f = this.f61052e.parse((Uri) Assertions.checkNotNull(this.f61051d.getUri()), dVar);
        } finally {
            Util.closeQuietly(dVar);
        }
    }
}
