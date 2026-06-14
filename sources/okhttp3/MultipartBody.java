package okhttp3;

import androidx.browser.trusted.sharing.ShareTarget;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class MultipartBody extends RequestBody {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f80328h = new b(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final MediaType f80329i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final MediaType f80330j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final MediaType f80331k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final MediaType f80332l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final MediaType f80333m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final byte[] f80334n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final byte[] f80335o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final byte[] f80336p;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ByteString f80337c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final MediaType f80338d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f80339e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final MediaType f80340f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f80341g;

    public static final class Part {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f80342c = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Headers f80343a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final RequestBody f80344b;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            @NotNull
            public final Part create(@NotNull RequestBody body) {
                Intrinsics.checkNotNullParameter(body, "body");
                return create(null, body);
            }

            @NotNull
            public final Part createFormData(@NotNull String name, @NotNull String value) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(value, "value");
                return createFormData(name, null, RequestBody.Companion.create$default(RequestBody.Companion, value, (MediaType) null, 1, (Object) null));
            }

            private a() {
            }

            @NotNull
            public final Part create(@Nullable Headers headers, @NotNull RequestBody body) {
                Intrinsics.checkNotNullParameter(body, "body");
                kotlin.jvm.internal.l lVar = null;
                if ((headers == null ? null : headers.get("Content-Type")) != null) {
                    throw new IllegalArgumentException("Unexpected header: Content-Type");
                }
                if ((headers == null ? null : headers.get("Content-Length")) == null) {
                    return new Part(headers, body, lVar);
                }
                throw new IllegalArgumentException("Unexpected header: Content-Length");
            }

            @NotNull
            public final Part createFormData(@NotNull String name, @Nullable String str, @NotNull RequestBody body) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(body, "body");
                StringBuilder sb2 = new StringBuilder();
                sb2.append("form-data; name=");
                b bVar = MultipartBody.f80328h;
                bVar.appendQuotedString$okhttp(sb2, name);
                if (str != null) {
                    sb2.append("; filename=");
                    bVar.appendQuotedString$okhttp(sb2, str);
                }
                String string = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
                return create(new Headers.a().addUnsafeNonAscii("Content-Disposition", string).build(), body);
            }
        }

        public /* synthetic */ Part(Headers headers, RequestBody requestBody, kotlin.jvm.internal.l lVar) {
            this(headers, requestBody);
        }

        @NotNull
        public static final Part create(@Nullable Headers headers, @NotNull RequestBody requestBody) {
            return f80342c.create(headers, requestBody);
        }

        @NotNull
        public static final Part createFormData(@NotNull String str, @NotNull String str2) {
            return f80342c.createFormData(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: -deprecated_body, reason: not valid java name */
        public final RequestBody m8979deprecated_body() {
            return this.f80344b;
        }

        @Nullable
        /* JADX INFO: renamed from: -deprecated_headers, reason: not valid java name */
        public final Headers m8980deprecated_headers() {
            return this.f80343a;
        }

        @NotNull
        public final RequestBody body() {
            return this.f80344b;
        }

        @Nullable
        public final Headers headers() {
            return this.f80343a;
        }

        private Part(Headers headers, RequestBody requestBody) {
            this.f80343a = headers;
            this.f80344b = requestBody;
        }

        @NotNull
        public static final Part create(@NotNull RequestBody requestBody) {
            return f80342c.create(requestBody);
        }

        @NotNull
        public static final Part createFormData(@NotNull String str, @Nullable String str2, @NotNull RequestBody requestBody) {
            return f80342c.createFormData(str, str2, requestBody);
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteString f80345a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private MediaType f80346b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f80347c;

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @NotNull
        public final a addFormDataPart(@NotNull String name, @NotNull String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            addPart(Part.f80342c.createFormData(name, value));
            return this;
        }

        @NotNull
        public final a addPart(@NotNull RequestBody body) {
            Intrinsics.checkNotNullParameter(body, "body");
            addPart(Part.f80342c.create(body));
            return this;
        }

        @NotNull
        public final MultipartBody build() {
            if (this.f80347c.isEmpty()) {
                throw new IllegalStateException("Multipart body must have at least one part.");
            }
            return new MultipartBody(this.f80345a, this.f80346b, Util.toImmutableList(this.f80347c));
        }

        @NotNull
        public final a setType(@NotNull MediaType type) {
            Intrinsics.checkNotNullParameter(type, "type");
            if (!Intrinsics.areEqual(type.type(), "multipart")) {
                throw new IllegalArgumentException(Intrinsics.stringPlus("multipart != ", type).toString());
            }
            this.f80346b = type;
            return this;
        }

        public a(@NotNull String boundary) {
            Intrinsics.checkNotNullParameter(boundary, "boundary");
            this.f80345a = ByteString.f81071c.encodeUtf8(boundary);
            this.f80346b = MultipartBody.f80329i;
            this.f80347c = new ArrayList();
        }

        @NotNull
        public final a addFormDataPart(@NotNull String name, @Nullable String str, @NotNull RequestBody body) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(body, "body");
            addPart(Part.f80342c.createFormData(name, str, body));
            return this;
        }

        @NotNull
        public final a addPart(@Nullable Headers headers, @NotNull RequestBody body) {
            Intrinsics.checkNotNullParameter(body, "body");
            addPart(Part.f80342c.create(headers, body));
            return this;
        }

        @NotNull
        public final a addPart(@NotNull Part part) {
            Intrinsics.checkNotNullParameter(part, "part");
            this.f80347c.add(part);
            return this;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ a(String str, int i10, kotlin.jvm.internal.l lVar) {
            if ((i10 & 1) != 0) {
                str = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(str, "randomUUID().toString()");
            }
            this(str);
        }
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
            this();
        }

        public final void appendQuotedString$okhttp(@NotNull StringBuilder sb2, @NotNull String key) {
            Intrinsics.checkNotNullParameter(sb2, "<this>");
            Intrinsics.checkNotNullParameter(key, "key");
            sb2.append('\"');
            int length = key.length();
            int i10 = 0;
            while (i10 < length) {
                int i11 = i10 + 1;
                char cCharAt = key.charAt(i10);
                if (cCharAt == '\n') {
                    sb2.append("%0A");
                } else if (cCharAt == '\r') {
                    sb2.append("%0D");
                } else if (cCharAt == '\"') {
                    sb2.append("%22");
                } else {
                    sb2.append(cCharAt);
                }
                i10 = i11;
            }
            sb2.append('\"');
        }

        private b() {
        }
    }

    static {
        MediaType.a aVar = MediaType.f80321e;
        f80329i = aVar.get("multipart/mixed");
        f80330j = aVar.get("multipart/alternative");
        f80331k = aVar.get("multipart/digest");
        f80332l = aVar.get("multipart/parallel");
        f80333m = aVar.get(ShareTarget.ENCODING_TYPE_MULTIPART);
        f80334n = new byte[]{58, 32};
        f80335o = new byte[]{13, 10};
        f80336p = new byte[]{45, 45};
    }

    public MultipartBody(@NotNull ByteString boundaryByteString, @NotNull MediaType type, @NotNull List<Part> parts) {
        Intrinsics.checkNotNullParameter(boundaryByteString, "boundaryByteString");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(parts, "parts");
        this.f80337c = boundaryByteString;
        this.f80338d = type;
        this.f80339e = parts;
        this.f80340f = MediaType.f80321e.get(type + "; boundary=" + boundary());
        this.f80341g = -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final long a(okio.d dVar, boolean z10) throws IOException {
        Buffer buffer;
        if (z10) {
            dVar = new Buffer();
            buffer = dVar;
        } else {
            buffer = 0;
        }
        int size = this.f80339e.size();
        long j10 = 0;
        int i10 = 0;
        while (i10 < size) {
            int i11 = i10 + 1;
            Part part = (Part) this.f80339e.get(i10);
            Headers headers = part.headers();
            RequestBody requestBodyBody = part.body();
            Intrinsics.checkNotNull(dVar);
            dVar.write(f80336p);
            dVar.write(this.f80337c);
            dVar.write(f80335o);
            if (headers != null) {
                int size2 = headers.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    dVar.writeUtf8(headers.name(i12)).write(f80334n).writeUtf8(headers.value(i12)).write(f80335o);
                }
            }
            MediaType mediaTypeContentType = requestBodyBody.contentType();
            if (mediaTypeContentType != null) {
                dVar.writeUtf8("Content-Type: ").writeUtf8(mediaTypeContentType.toString()).write(f80335o);
            }
            long jContentLength = requestBodyBody.contentLength();
            if (jContentLength != -1) {
                dVar.writeUtf8("Content-Length: ").writeDecimalLong(jContentLength).write(f80335o);
            } else if (z10) {
                Intrinsics.checkNotNull(buffer);
                buffer.clear();
                return -1L;
            }
            byte[] bArr = f80335o;
            dVar.write(bArr);
            if (z10) {
                j10 += jContentLength;
            } else {
                requestBodyBody.writeTo(dVar);
            }
            dVar.write(bArr);
            i10 = i11;
        }
        Intrinsics.checkNotNull(dVar);
        byte[] bArr2 = f80336p;
        dVar.write(bArr2);
        dVar.write(this.f80337c);
        dVar.write(bArr2);
        dVar.write(f80335o);
        if (!z10) {
            return j10;
        }
        Intrinsics.checkNotNull(buffer);
        long size3 = j10 + buffer.size();
        buffer.clear();
        return size3;
    }

    @NotNull
    /* JADX INFO: renamed from: -deprecated_boundary, reason: not valid java name */
    public final String m8975deprecated_boundary() {
        return boundary();
    }

    @NotNull
    /* JADX INFO: renamed from: -deprecated_parts, reason: not valid java name */
    public final List<Part> m8976deprecated_parts() {
        return this.f80339e;
    }

    /* JADX INFO: renamed from: -deprecated_size, reason: not valid java name */
    public final int m8977deprecated_size() {
        return size();
    }

    @NotNull
    /* JADX INFO: renamed from: -deprecated_type, reason: not valid java name */
    public final MediaType m8978deprecated_type() {
        return this.f80338d;
    }

    @NotNull
    public final String boundary() {
        return this.f80337c.utf8();
    }

    @Override // okhttp3.RequestBody
    public long contentLength() throws IOException {
        long j10 = this.f80341g;
        if (j10 != -1) {
            return j10;
        }
        long jA = a(null, true);
        this.f80341g = jA;
        return jA;
    }

    @Override // okhttp3.RequestBody
    @NotNull
    public MediaType contentType() {
        return this.f80340f;
    }

    @NotNull
    public final Part part(int i10) {
        return (Part) this.f80339e.get(i10);
    }

    @NotNull
    public final List<Part> parts() {
        return this.f80339e;
    }

    public final int size() {
        return this.f80339e.size();
    }

    @NotNull
    public final MediaType type() {
        return this.f80338d;
    }

    @Override // okhttp3.RequestBody
    public void writeTo(@NotNull okio.d sink) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        a(sink, false);
    }
}
