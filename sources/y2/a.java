package y2;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.util.Assertions;
import f3.p;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements Loader.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f83290a = LoadEventInfo.getNewId();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DataSpec f83291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f83292c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Format f83293d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f83294e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f83295f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f83296g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f83297h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final p f83298i;

    public a(com.google.android.exoplayer2.upstream.c cVar, DataSpec dataSpec, int i10, Format format, int i11, @Nullable Object obj, long j10, long j11) {
        this.f83298i = new p(cVar);
        this.f83291b = (DataSpec) Assertions.checkNotNull(dataSpec);
        this.f83292c = i10;
        this.f83293d = format;
        this.f83294e = i11;
        this.f83295f = obj;
        this.f83296g = j10;
        this.f83297h = j11;
    }

    public final long bytesLoaded() {
        return this.f83298i.getBytesRead();
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public abstract /* synthetic */ void cancelLoad();

    public final long getDurationUs() {
        return this.f83297h - this.f83296g;
    }

    public final Map<String, List<String>> getResponseHeaders() {
        return this.f83298i.getLastResponseHeaders();
    }

    public final Uri getUri() {
        return this.f83298i.getLastOpenedUri();
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public abstract /* synthetic */ void load() throws IOException;
}
