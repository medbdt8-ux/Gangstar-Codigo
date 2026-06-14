package io.odeeo.internal.q2;

import java.io.EOFException;
import java.io.IOException;
import java.util.regex.Pattern;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.l;
import okio.Buffer;

/* JADX INFO: loaded from: classes10.dex */
public final class p {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final char[] f74153l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Pattern f74154m = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f74155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HttpUrl f74156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f74157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HttpUrl.Builder f74158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Request.Builder f74159e = new Request.Builder();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Headers.a f74160f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public MediaType f74161g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f74162h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public MultipartBody.a f74163i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public l.a f74164j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public RequestBody f74165k;

    public static class a extends RequestBody {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final RequestBody f74166a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final MediaType f74167b;

        public a(RequestBody requestBody, MediaType mediaType) {
            this.f74166a = requestBody;
            this.f74167b = mediaType;
        }

        @Override // okhttp3.RequestBody
        public long contentLength() throws IOException {
            return this.f74166a.contentLength();
        }

        @Override // okhttp3.RequestBody
        public MediaType contentType() {
            return this.f74167b;
        }

        @Override // okhttp3.RequestBody
        public void writeTo(okio.d dVar) throws IOException {
            this.f74166a.writeTo(dVar);
        }
    }

    public p(String str, HttpUrl httpUrl, String str2, Headers headers, MediaType mediaType, boolean z10, boolean z11, boolean z12) {
        this.f74155a = str;
        this.f74156b = httpUrl;
        this.f74157c = str2;
        this.f74161g = mediaType;
        this.f74162h = z10;
        if (headers != null) {
            this.f74160f = headers.newBuilder();
        } else {
            this.f74160f = new Headers.a();
        }
        if (z11) {
            this.f74164j = new l.a();
        } else if (z12) {
            MultipartBody.a aVar = new MultipartBody.a();
            this.f74163i = aVar;
            aVar.setType(MultipartBody.f80333m);
        }
    }

    public void a(Object obj) {
        this.f74157c = obj.toString();
    }

    public void b(String str, String str2, boolean z10) throws EOFException {
        if (this.f74157c == null) {
            throw new AssertionError();
        }
        String strA = a(str2, z10);
        String strReplace = this.f74157c.replace("{" + str + "}", strA);
        if (!f74154m.matcher(strReplace).matches()) {
            this.f74157c = strReplace;
            return;
        }
        throw new IllegalArgumentException("@Path parameters shouldn't perform path traversal ('.' or '..'): " + str2);
    }

    public void c(String str, String str2, boolean z10) {
        String str3 = this.f74157c;
        if (str3 != null) {
            HttpUrl.Builder builderNewBuilder = this.f74156b.newBuilder(str3);
            this.f74158d = builderNewBuilder;
            if (builderNewBuilder == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.f74156b + ", Relative: " + this.f74157c);
            }
            this.f74157c = null;
        }
        if (z10) {
            this.f74158d.addEncodedQueryParameter(str, str2);
        } else {
            this.f74158d.addQueryParameter(str, str2);
        }
    }

    public void a(String str, String str2) {
        if (!"Content-Type".equalsIgnoreCase(str)) {
            this.f74160f.add(str, str2);
            return;
        }
        try {
            this.f74161g = MediaType.get(str2);
        } catch (IllegalArgumentException e10) {
            throw new IllegalArgumentException("Malformed content type: " + str2, e10);
        }
    }

    public void a(Headers headers) {
        this.f74160f.addAll(headers);
    }

    public static String a(String str, boolean z10) throws EOFException {
        int length = str.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt >= 32 && iCodePointAt < 127 && " \"<>^`{}|\\?#".indexOf(iCodePointAt) == -1 && (z10 || (iCodePointAt != 47 && iCodePointAt != 37))) {
                iCharCount += Character.charCount(iCodePointAt);
            } else {
                Buffer buffer = new Buffer();
                buffer.writeUtf8(str, 0, iCharCount);
                a(buffer, str, iCharCount, length, z10);
                return buffer.readUtf8();
            }
        }
        return str;
    }

    public static void a(Buffer buffer, String str, int i10, int i11, boolean z10) throws EOFException {
        Buffer buffer2 = null;
        while (i10 < i11) {
            int iCodePointAt = str.codePointAt(i10);
            if (!z10 || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt >= 32 && iCodePointAt < 127 && " \"<>^`{}|\\?#".indexOf(iCodePointAt) == -1 && (z10 || (iCodePointAt != 47 && iCodePointAt != 37))) {
                    buffer.writeUtf8CodePoint(iCodePointAt);
                } else {
                    if (buffer2 == null) {
                        buffer2 = new Buffer();
                    }
                    buffer2.writeUtf8CodePoint(iCodePointAt);
                    while (!buffer2.exhausted()) {
                        byte b10 = buffer2.readByte();
                        buffer.writeByte(37);
                        char[] cArr = f74153l;
                        buffer.writeByte((int) cArr[((b10 & 255) >> 4) & 15]);
                        buffer.writeByte((int) cArr[b10 & 15]);
                    }
                }
            }
            i10 += Character.charCount(iCodePointAt);
        }
    }

    public void a(String str, String str2, boolean z10) {
        if (z10) {
            this.f74164j.addEncoded(str, str2);
        } else {
            this.f74164j.add(str, str2);
        }
    }

    public void a(Headers headers, RequestBody requestBody) {
        this.f74163i.addPart(headers, requestBody);
    }

    public void a(MultipartBody.Part part) {
        this.f74163i.addPart(part);
    }

    public void a(RequestBody requestBody) {
        this.f74165k = requestBody;
    }

    public <T> void a(Class<T> cls, T t10) {
        this.f74159e.tag(cls, t10);
    }

    public Request.Builder a() {
        HttpUrl httpUrlResolve;
        HttpUrl.Builder builder = this.f74158d;
        if (builder != null) {
            httpUrlResolve = builder.build();
        } else {
            httpUrlResolve = this.f74156b.resolve(this.f74157c);
            if (httpUrlResolve == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.f74156b + ", Relative: " + this.f74157c);
            }
        }
        RequestBody aVar = this.f74165k;
        if (aVar == null) {
            l.a aVar2 = this.f74164j;
            if (aVar2 != null) {
                aVar = aVar2.build();
            } else {
                MultipartBody.a aVar3 = this.f74163i;
                if (aVar3 != null) {
                    aVar = aVar3.build();
                } else if (this.f74162h) {
                    aVar = RequestBody.create((MediaType) null, new byte[0]);
                }
            }
        }
        MediaType mediaType = this.f74161g;
        if (mediaType != null) {
            if (aVar != null) {
                aVar = new a(aVar, mediaType);
            } else {
                this.f74160f.add("Content-Type", mediaType.toString());
            }
        }
        return this.f74159e.url(httpUrlResolve).headers(this.f74160f.build()).method(this.f74155a, aVar);
    }
}
