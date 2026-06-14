package coil.network;

import coil.util.Utils;
import java.io.IOException;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import okhttp3.CacheControl;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.Response;
import okio.d;
import okio.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class CacheResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f5614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f5615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f5616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f5617d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f5618e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Headers f5619f;

    public CacheResponse(@NotNull e eVar) {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.f77506c;
        this.f5614a = g.lazy(lazyThreadSafetyMode, new oc.a() { // from class: coil.network.CacheResponse$cacheControl$2
            {
                super(0);
            }

            @Override // oc.a
            @NotNull
            public final CacheControl invoke() {
                return CacheControl.f80159n.parse(this.this$0.getResponseHeaders());
            }
        });
        this.f5615b = g.lazy(lazyThreadSafetyMode, new oc.a() { // from class: coil.network.CacheResponse$contentType$2
            {
                super(0);
            }

            @Override // oc.a
            @Nullable
            public final MediaType invoke() {
                String str = this.this$0.getResponseHeaders().get("Content-Type");
                if (str != null) {
                    return MediaType.f80321e.parse(str);
                }
                return null;
            }
        });
        this.f5616c = Long.parseLong(eVar.readUtf8LineStrict());
        this.f5617d = Long.parseLong(eVar.readUtf8LineStrict());
        this.f5618e = Integer.parseInt(eVar.readUtf8LineStrict()) > 0;
        int i10 = Integer.parseInt(eVar.readUtf8LineStrict());
        Headers.a aVar = new Headers.a();
        for (int i11 = 0; i11 < i10; i11++) {
            Utils.addUnsafeNonAscii(aVar, eVar.readUtf8LineStrict());
        }
        this.f5619f = aVar.build();
    }

    @NotNull
    public final CacheControl getCacheControl() {
        return (CacheControl) this.f5614a.getValue();
    }

    @Nullable
    public final MediaType getContentType() {
        return (MediaType) this.f5615b.getValue();
    }

    public final long getReceivedResponseAtMillis() {
        return this.f5617d;
    }

    @NotNull
    public final Headers getResponseHeaders() {
        return this.f5619f;
    }

    public final long getSentRequestAtMillis() {
        return this.f5616c;
    }

    public final boolean isTls() {
        return this.f5618e;
    }

    public final void writeTo(@NotNull d dVar) throws IOException {
        dVar.writeDecimalLong(this.f5616c).writeByte(10);
        dVar.writeDecimalLong(this.f5617d).writeByte(10);
        dVar.writeDecimalLong(this.f5618e ? 1L : 0L).writeByte(10);
        dVar.writeDecimalLong(this.f5619f.size()).writeByte(10);
        int size = this.f5619f.size();
        for (int i10 = 0; i10 < size; i10++) {
            dVar.writeUtf8(this.f5619f.name(i10)).writeUtf8(": ").writeUtf8(this.f5619f.value(i10)).writeByte(10);
        }
    }

    public CacheResponse(@NotNull Response response) {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.f77506c;
        this.f5614a = g.lazy(lazyThreadSafetyMode, new oc.a() { // from class: coil.network.CacheResponse$cacheControl$2
            {
                super(0);
            }

            @Override // oc.a
            @NotNull
            public final CacheControl invoke() {
                return CacheControl.f80159n.parse(this.this$0.getResponseHeaders());
            }
        });
        this.f5615b = g.lazy(lazyThreadSafetyMode, new oc.a() { // from class: coil.network.CacheResponse$contentType$2
            {
                super(0);
            }

            @Override // oc.a
            @Nullable
            public final MediaType invoke() {
                String str = this.this$0.getResponseHeaders().get("Content-Type");
                if (str != null) {
                    return MediaType.f80321e.parse(str);
                }
                return null;
            }
        });
        this.f5616c = response.sentRequestAtMillis();
        this.f5617d = response.receivedResponseAtMillis();
        this.f5618e = response.handshake() != null;
        this.f5619f = response.headers();
    }
}
