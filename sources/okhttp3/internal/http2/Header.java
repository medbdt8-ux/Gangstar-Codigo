package okhttp3.internal.http2;

import com.facebook.internal.security.CertificateUtil;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class Header {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f80788d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ByteString f80789e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ByteString f80790f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ByteString f80791g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ByteString f80792h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ByteString f80793i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ByteString f80794j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteString f80795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ByteString f80796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f80797c;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private a() {
        }
    }

    static {
        ByteString.Companion companion = ByteString.f81071c;
        f80789e = companion.encodeUtf8(CertificateUtil.DELIMITER);
        f80790f = companion.encodeUtf8(com.applovin.shadow.okhttp3.internal.http2.Header.RESPONSE_STATUS_UTF8);
        f80791g = companion.encodeUtf8(com.applovin.shadow.okhttp3.internal.http2.Header.TARGET_METHOD_UTF8);
        f80792h = companion.encodeUtf8(com.applovin.shadow.okhttp3.internal.http2.Header.TARGET_PATH_UTF8);
        f80793i = companion.encodeUtf8(com.applovin.shadow.okhttp3.internal.http2.Header.TARGET_SCHEME_UTF8);
        f80794j = companion.encodeUtf8(com.applovin.shadow.okhttp3.internal.http2.Header.TARGET_AUTHORITY_UTF8);
    }

    public Header(@NotNull ByteString name, @NotNull ByteString value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f80795a = name;
        this.f80796b = value;
        this.f80797c = name.size() + 32 + value.size();
    }

    public static /* synthetic */ Header copy$default(Header header, ByteString byteString, ByteString byteString2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            byteString = header.f80795a;
        }
        if ((i10 & 2) != 0) {
            byteString2 = header.f80796b;
        }
        return header.copy(byteString, byteString2);
    }

    @NotNull
    public final ByteString component1() {
        return this.f80795a;
    }

    @NotNull
    public final ByteString component2() {
        return this.f80796b;
    }

    @NotNull
    public final Header copy(@NotNull ByteString name, @NotNull ByteString value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        return new Header(name, value);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Header)) {
            return false;
        }
        Header header = (Header) obj;
        return Intrinsics.areEqual(this.f80795a, header.f80795a) && Intrinsics.areEqual(this.f80796b, header.f80796b);
    }

    public int hashCode() {
        return (this.f80795a.hashCode() * 31) + this.f80796b.hashCode();
    }

    @NotNull
    public String toString() {
        return this.f80795a.utf8() + ": " + this.f80796b.utf8();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Header(@NotNull String name, @NotNull String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        ByteString.Companion companion = ByteString.f81071c;
        this(companion.encodeUtf8(name), companion.encodeUtf8(value));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Header(@NotNull ByteString name, @NotNull String value) {
        this(name, ByteString.f81071c.encodeUtf8(value));
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
    }
}
