package okio;

import com.mbridge.msdk.foundation.tools.SameMD5;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class HashingSource extends j implements z {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f81101e = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MessageDigest f81102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Mac f81103c;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final HashingSource hmacSha1(@NotNull z source, @NotNull ByteString key) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(key, "key");
            return new HashingSource(source, key, "HmacSHA1");
        }

        @NotNull
        public final HashingSource hmacSha256(@NotNull z source, @NotNull ByteString key) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(key, "key");
            return new HashingSource(source, key, "HmacSHA256");
        }

        @NotNull
        public final HashingSource hmacSha512(@NotNull z source, @NotNull ByteString key) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(key, "key");
            return new HashingSource(source, key, "HmacSHA512");
        }

        @NotNull
        public final HashingSource md5(@NotNull z source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new HashingSource(source, SameMD5.TAG);
        }

        @NotNull
        public final HashingSource sha1(@NotNull z source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new HashingSource(source, AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1);
        }

        @NotNull
        public final HashingSource sha256(@NotNull z source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new HashingSource(source, "SHA-256");
        }

        @NotNull
        public final HashingSource sha512(@NotNull z source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new HashingSource(source, "SHA-512");
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HashingSource(@NotNull z source, @NotNull MessageDigest digest) {
        super(source);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(digest, "digest");
        this.f81102b = digest;
        this.f81103c = null;
    }

    @NotNull
    public static final HashingSource hmacSha1(@NotNull z zVar, @NotNull ByteString byteString) {
        return f81101e.hmacSha1(zVar, byteString);
    }

    @NotNull
    public static final HashingSource hmacSha256(@NotNull z zVar, @NotNull ByteString byteString) {
        return f81101e.hmacSha256(zVar, byteString);
    }

    @NotNull
    public static final HashingSource hmacSha512(@NotNull z zVar, @NotNull ByteString byteString) {
        return f81101e.hmacSha512(zVar, byteString);
    }

    @NotNull
    public static final HashingSource md5(@NotNull z zVar) {
        return f81101e.md5(zVar);
    }

    @NotNull
    public static final HashingSource sha1(@NotNull z zVar) {
        return f81101e.sha1(zVar);
    }

    @NotNull
    public static final HashingSource sha256(@NotNull z zVar) {
        return f81101e.sha256(zVar);
    }

    @NotNull
    public static final HashingSource sha512(@NotNull z zVar) {
        return f81101e.sha512(zVar);
    }

    @NotNull
    /* JADX INFO: renamed from: -deprecated_hash, reason: not valid java name */
    public final ByteString m9065deprecated_hash() {
        return hash();
    }

    @NotNull
    public final ByteString hash() {
        byte[] bArrDoFinal;
        MessageDigest messageDigest = this.f81102b;
        if (messageDigest != null) {
            bArrDoFinal = messageDigest.digest();
        } else {
            Mac mac = this.f81103c;
            Intrinsics.checkNotNull(mac);
            bArrDoFinal = mac.doFinal();
        }
        Intrinsics.checkNotNull(bArrDoFinal);
        return new ByteString(bArrDoFinal);
    }

    @Override // okio.j, okio.z
    public long read(@NotNull Buffer sink, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        long j11 = super.read(sink, j10);
        if (j11 != -1) {
            long size = sink.size() - j11;
            long size2 = sink.size();
            w wVar = sink.f81060a;
            Intrinsics.checkNotNull(wVar);
            while (size2 > size) {
                wVar = wVar.f81238g;
                Intrinsics.checkNotNull(wVar);
                size2 -= (long) (wVar.f81234c - wVar.f81233b);
            }
            while (size2 < sink.size()) {
                int i10 = (int) ((((long) wVar.f81233b) + size) - size2);
                MessageDigest messageDigest = this.f81102b;
                if (messageDigest != null) {
                    messageDigest.update(wVar.f81232a, i10, wVar.f81234c - i10);
                } else {
                    Mac mac = this.f81103c;
                    Intrinsics.checkNotNull(mac);
                    mac.update(wVar.f81232a, i10, wVar.f81234c - i10);
                }
                size2 += (long) (wVar.f81234c - wVar.f81233b);
                wVar = wVar.f81237f;
                Intrinsics.checkNotNull(wVar);
                size = size2;
            }
        }
        return j11;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HashingSource(@NotNull z source, @NotNull String algorithm) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        Intrinsics.checkNotNullExpressionValue(messageDigest, "getInstance(...)");
        this(source, messageDigest);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HashingSource(@NotNull z source, @NotNull Mac mac) {
        super(source);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(mac, "mac");
        this.f81103c = mac;
        this.f81102b = null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HashingSource(@NotNull z source, @NotNull ByteString key, @NotNull String algorithm) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        try {
            Mac mac = Mac.getInstance(algorithm);
            mac.init(new SecretKeySpec(key.toByteArray(), algorithm));
            kotlin.m mVar = kotlin.m.f77947a;
            Intrinsics.checkNotNull(mac);
            this(source, mac);
        } catch (InvalidKeyException e10) {
            throw new IllegalArgumentException(e10);
        }
    }
}
