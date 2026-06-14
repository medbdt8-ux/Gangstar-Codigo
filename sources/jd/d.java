package jd;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class d extends ResponseBody {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f77348e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f77349f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final okio.e f77350g;

    public d(@Nullable String str, long j10, @NotNull okio.e source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.f77348e = str;
        this.f77349f = j10;
        this.f77350g = source;
    }

    @Override // okhttp3.ResponseBody
    public long contentLength() {
        return this.f77349f;
    }

    @Override // okhttp3.ResponseBody
    @Nullable
    public MediaType contentType() {
        String str = this.f77348e;
        if (str == null) {
            return null;
        }
        return MediaType.f80321e.parse(str);
    }

    @Override // okhttp3.ResponseBody
    @NotNull
    public okio.e source() {
        return this.f77350g;
    }
}
