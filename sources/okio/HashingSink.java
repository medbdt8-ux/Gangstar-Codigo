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
public final class HashingSink extends i implements x {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f81098e = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MessageDigest f81099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Mac f81100c;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final HashingSink hmacSha1(@NotNull x sink, @NotNull ByteString key) {
            Intrinsics.checkNotNullParameter(sink, "sink");
            Intrinsics.checkNotNullParameter(key, "key");
            return new HashingSink(sink, key, "HmacSHA1");
        }

        @NotNull
        public final HashingSink hmacSha256(@NotNull x sink, @NotNull ByteString key) {
            Intrinsics.checkNotNullParameter(sink, "sink");
            Intrinsics.checkNotNullParameter(key, "key");
            return new HashingSink(sink, key, "HmacSHA256");
        }

        @NotNull
        public final HashingSink hmacSha512(@NotNull x sink, @NotNull ByteString key) {
            Intrinsics.checkNotNullParameter(sink, "sink");
            Intrinsics.checkNotNullParameter(key, "key");
            return new HashingSink(sink, key, "HmacSHA512");
        }

        @NotNull
        public final HashingSink md5(@NotNull x sink) {
            Intrinsics.checkNotNullParameter(sink, "sink");
            return new HashingSink(sink, SameMD5.TAG);
        }

        @NotNull
        public final HashingSink sha1(@NotNull x sink) {
            Intrinsics.checkNotNullParameter(sink, "sink");
            return new HashingSink(sink, AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1);
        }

        @NotNull
        public final HashingSink sha256(@NotNull x sink) {
            Intrinsics.checkNotNullParameter(sink, "sink");
            return new HashingSink(sink, "SHA-256");
        }

        @NotNull
        public final HashingSink sha512(@NotNull x sink) {
            Intrinsics.checkNotNullParameter(sink, "sink");
            return new HashingSink(sink, "SHA-512");
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HashingSink(@NotNull x sink, @NotNull MessageDigest digest) {
        super(sink);
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(digest, "digest");
        this.f81099b = digest;
        this.f81100c = null;
    }

    @NotNull
    public static final HashingSink hmacSha1(@NotNull x xVar, @NotNull ByteString byteString) {
        return f81098e.hmacSha1(xVar, byteString);
    }

    @NotNull
    public static final HashingSink hmacSha256(@NotNull x xVar, @NotNull ByteString byteString) {
        return f81098e.hmacSha256(xVar, byteString);
    }

    @NotNull
    public static final HashingSink hmacSha512(@NotNull x xVar, @NotNull ByteString byteString) {
        return f81098e.hmacSha512(xVar, byteString);
    }

    @NotNull
    public static final HashingSink md5(@NotNull x xVar) {
        return f81098e.md5(xVar);
    }

    @NotNull
    public static final HashingSink sha1(@NotNull x xVar) {
        return f81098e.sha1(xVar);
    }

    @NotNull
    public static final HashingSink sha256(@NotNull x xVar) {
        return f81098e.sha256(xVar);
    }

    @NotNull
    public static final HashingSink sha512(@NotNull x xVar) {
        return f81098e.sha512(xVar);
    }

    @NotNull
    /* JADX INFO: renamed from: -deprecated_hash, reason: not valid java name */
    public final ByteString m9064deprecated_hash() {
        return hash();
    }

    @NotNull
    public final ByteString hash() {
        byte[] bArrDoFinal;
        MessageDigest messageDigest = this.f81099b;
        if (messageDigest != null) {
            bArrDoFinal = messageDigest.digest();
        } else {
            Mac mac = this.f81100c;
            Intrinsics.checkNotNull(mac);
            bArrDoFinal = mac.doFinal();
        }
        Intrinsics.checkNotNull(bArrDoFinal);
        return new ByteString(bArrDoFinal);
    }

    @Override // okio.i, okio.x
    public void write(@NotNull Buffer source, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        SegmentedByteString.checkOffsetAndCount(source.size(), 0L, j10);
        w wVar = source.f81060a;
        Intrinsics.checkNotNull(wVar);
        long j11 = 0;
        while (j11 < j10) {
            int iMin = (int) Math.min(j10 - j11, wVar.f81234c - wVar.f81233b);
            MessageDigest messageDigest = this.f81099b;
            if (messageDigest != null) {
                messageDigest.update(wVar.f81232a, wVar.f81233b, iMin);
            } else {
                Mac mac = this.f81100c;
                Intrinsics.checkNotNull(mac);
                mac.update(wVar.f81232a, wVar.f81233b, iMin);
            }
            j11 += (long) iMin;
            wVar = wVar.f81237f;
            Intrinsics.checkNotNull(wVar);
        }
        super.write(source, j10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HashingSink(@NotNull x sink, @NotNull String algorithm) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        Intrinsics.checkNotNullExpressionValue(messageDigest, "getInstance(...)");
        this(sink, messageDigest);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HashingSink(@NotNull x sink, @NotNull Mac mac) {
        super(sink);
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(mac, "mac");
        this.f81100c = mac;
        this.f81099b = null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HashingSink(@NotNull x sink, @NotNull ByteString key, @NotNull String algorithm) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        try {
            Mac mac = Mac.getInstance(algorithm);
            mac.init(new SecretKeySpec(key.toByteArray(), algorithm));
            kotlin.m mVar = kotlin.m.f77947a;
            Intrinsics.checkNotNull(mac);
            this(sink, mac);
        } catch (InvalidKeyException e10) {
            throw new IllegalArgumentException(e10);
        }
    }
}
