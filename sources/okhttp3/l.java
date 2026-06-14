package okhttp3;

import androidx.browser.trusted.sharing.ShareTarget;
import java.io.EOFException;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import okhttp3.internal.Util;
import okio.Buffer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class l extends RequestBody {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f81026e = new b(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final MediaType f81027f = MediaType.f80321e.get(ShareTarget.ENCODING_TYPE_URL_ENCODED);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f81028c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f81029d;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Charset f81030a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f81031b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f81032c;

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @NotNull
        public final a add(@NotNull String name, @NotNull String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            List list = this.f81031b;
            HttpUrl.Companion companion = HttpUrl.f80300k;
            list.add(HttpUrl.Companion.canonicalize$okhttp$default(companion, name, 0, 0, com.applovin.shadow.okhttp3.HttpUrl.FORM_ENCODE_SET, false, false, true, false, this.f81030a, 91, null));
            this.f81032c.add(HttpUrl.Companion.canonicalize$okhttp$default(companion, value, 0, 0, com.applovin.shadow.okhttp3.HttpUrl.FORM_ENCODE_SET, false, false, true, false, this.f81030a, 91, null));
            return this;
        }

        @NotNull
        public final a addEncoded(@NotNull String name, @NotNull String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            List list = this.f81031b;
            HttpUrl.Companion companion = HttpUrl.f80300k;
            list.add(HttpUrl.Companion.canonicalize$okhttp$default(companion, name, 0, 0, com.applovin.shadow.okhttp3.HttpUrl.FORM_ENCODE_SET, true, false, true, false, this.f81030a, 83, null));
            this.f81032c.add(HttpUrl.Companion.canonicalize$okhttp$default(companion, value, 0, 0, com.applovin.shadow.okhttp3.HttpUrl.FORM_ENCODE_SET, true, false, true, false, this.f81030a, 83, null));
            return this;
        }

        @NotNull
        public final l build() {
            return new l(this.f81031b, this.f81032c);
        }

        public a(@Nullable Charset charset) {
            this.f81030a = charset;
            this.f81031b = new ArrayList();
            this.f81032c = new ArrayList();
        }

        public /* synthetic */ a(Charset charset, int i10, kotlin.jvm.internal.l lVar) {
            this((i10 & 1) != 0 ? null : charset);
        }
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
            this();
        }

        private b() {
        }
    }

    public l(@NotNull List<String> encodedNames, @NotNull List<String> encodedValues) {
        Intrinsics.checkNotNullParameter(encodedNames, "encodedNames");
        Intrinsics.checkNotNullParameter(encodedValues, "encodedValues");
        this.f81028c = Util.toImmutableList(encodedNames);
        this.f81029d = Util.toImmutableList(encodedValues);
    }

    private final long a(okio.d dVar, boolean z10) throws EOFException {
        Buffer buffer;
        if (z10) {
            buffer = new Buffer();
        } else {
            Intrinsics.checkNotNull(dVar);
            buffer = dVar.getBuffer();
        }
        int size = this.f81028c.size();
        int i10 = 0;
        while (i10 < size) {
            int i11 = i10 + 1;
            if (i10 > 0) {
                buffer.writeByte(38);
            }
            buffer.writeUtf8((String) this.f81028c.get(i10));
            buffer.writeByte(61);
            buffer.writeUtf8((String) this.f81029d.get(i10));
            i10 = i11;
        }
        if (!z10) {
            return 0L;
        }
        long size2 = buffer.size();
        buffer.clear();
        return size2;
    }

    /* JADX INFO: renamed from: -deprecated_size, reason: not valid java name */
    public final int m9045deprecated_size() {
        return size();
    }

    @Override // okhttp3.RequestBody
    public long contentLength() {
        return a(null, true);
    }

    @Override // okhttp3.RequestBody
    @NotNull
    public MediaType contentType() {
        return f81027f;
    }

    @NotNull
    public final String encodedName(int i10) {
        return (String) this.f81028c.get(i10);
    }

    @NotNull
    public final String encodedValue(int i10) {
        return (String) this.f81029d.get(i10);
    }

    @NotNull
    public final String name(int i10) {
        return HttpUrl.Companion.percentDecode$okhttp$default(HttpUrl.f80300k, encodedName(i10), 0, 0, true, 3, null);
    }

    public final int size() {
        return this.f81028c.size();
    }

    @NotNull
    public final String value(int i10) {
        return HttpUrl.Companion.percentDecode$okhttp$default(HttpUrl.f80300k, encodedValue(i10), 0, 0, true, 3, null);
    }

    @Override // okhttp3.RequestBody
    public void writeTo(@NotNull okio.d sink) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        a(sink, false);
    }
}
