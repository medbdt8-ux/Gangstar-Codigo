package a8;

import android.net.Uri;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.datasource.DataSpec;
import io.bidmachine.media3.exoplayer.source.LoadEventInfo;
import io.bidmachine.media3.exoplayer.upstream.Loader;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public abstract class e implements Loader.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3355a = LoadEventInfo.getNewId();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DataSpec f3356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Format f3358d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3359e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f3360f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f3361g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f3362h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final p7.g f3363i;

    public e(io.bidmachine.media3.datasource.a aVar, DataSpec dataSpec, int i10, Format format, int i11, @Nullable Object obj, long j10, long j11) {
        this.f3363i = new p7.g(aVar);
        this.f3356b = (DataSpec) Assertions.checkNotNull(dataSpec);
        this.f3357c = i10;
        this.f3358d = format;
        this.f3359e = i11;
        this.f3360f = obj;
        this.f3361g = j10;
        this.f3362h = j11;
    }

    public final long bytesLoaded() {
        return this.f3363i.getBytesRead();
    }

    @Override // io.bidmachine.media3.exoplayer.upstream.Loader.e
    public abstract /* synthetic */ void cancelLoad();

    public final long getDurationUs() {
        return this.f3362h - this.f3361g;
    }

    public final Map<String, List<String>> getResponseHeaders() {
        return this.f3363i.getLastResponseHeaders();
    }

    public final Uri getUri() {
        return this.f3363i.getLastOpenedUri();
    }

    @Override // io.bidmachine.media3.exoplayer.upstream.Loader.e
    public abstract /* synthetic */ void load() throws IOException;
}
