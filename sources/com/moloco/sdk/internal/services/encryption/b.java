package com.moloco.sdk.internal.services.encryption;

import android.util.Base64;
import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.BuildConfig;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class b implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlin.f f49301b = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.internal.services.encryption.c
        @Override // oc.a
        public final Object invoke() {
            return b.f();
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlin.f f49302c = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.internal.services.encryption.d
        @Override // oc.a
        public final Object invoke() {
            return b.e();
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlin.f f49303d = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.internal.services.encryption.e
        @Override // oc.a
        public final Object invoke() {
            return b.d();
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlin.f f49304e = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.internal.services.encryption.f
        @Override // oc.a
        public final Object invoke() {
            return b.c();
        }
    });

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SecretKeySpec f49305f = h();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final kotlin.f f49306g = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.internal.services.encryption.g
        @Override // oc.a
        public final Object invoke() {
            return b.g();
        }
    });

    public static final String c() {
        byte[] bArrDecode = Base64.decode(new byte[]{81, 85, 86, 84, 76, 48, 100, 68, 84, 83, 57, 79, 98, 49, 66, 104, 90, 71, 82, 112, 98, 109, 99, 61}, 0);
        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
        return j.decodeToString(bArrDecode);
    }

    public static final String d() {
        return j.decodeToString(new byte[]{65, 69, 83});
    }

    public static final String e() {
        return j.decodeToString(new byte[]{82, 83, 65, 47, 69, 67, 66, 47, 79, 65, 69, 80, 87, 105, 116, 104, 83, 72, 65, 45, 50, 53, 54, 65, 110, 100, 77, 71, 70, 49, 80, 97, 100, 100, 105, 110, 103});
    }

    public static final String f() {
        byte[] bArrDecode = Base64.decode(new byte[]{85, 108, 78, 66}, 0);
        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
        return j.decodeToString(bArrDecode);
    }

    public static final IvParameterSpec g() {
        return new IvParameterSpec(Base64.decode(BuildConfig.MOLOCO_SDK_BIDTOKEN_SALT, 0));
    }

    @Override // com.moloco.sdk.internal.services.encryption.a
    @NotNull
    public IvParameterSpec a() {
        return (IvParameterSpec) this.f49306g.getValue();
    }

    @Override // com.moloco.sdk.internal.services.encryption.a
    @NotNull
    public SecretKeySpec b() {
        return this.f49305f;
    }

    public final SecretKeySpec h() throws NoSuchAlgorithmException {
        KeyGenerator keyGenerator = KeyGenerator.getInstance(i());
        keyGenerator.init(256);
        return new SecretKeySpec(keyGenerator.generateKey().getEncoded(), i());
    }

    public final String i() {
        return (String) this.f49303d.getValue();
    }

    public final String j() {
        return (String) this.f49304e.getValue();
    }

    public final String k() {
        return (String) this.f49301b.getValue();
    }

    public final String l() {
        return (String) this.f49302c.getValue();
    }

    @Override // com.moloco.sdk.internal.services.encryption.a
    @NotNull
    public byte[] a(@NotNull byte[] data) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(data, "data");
        Cipher cipher = Cipher.getInstance(j());
        cipher.init(1, b(), a());
        byte[] bArrDoFinal = cipher.doFinal(data);
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        return bArrDoFinal;
    }

    @Override // com.moloco.sdk.internal.services.encryption.a
    @NotNull
    public String b(@NotNull byte[] data) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(data, "data");
        Cipher cipher = Cipher.getInstance(j());
        cipher.init(2, b(), a());
        byte[] bArrDoFinal = cipher.doFinal(data);
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        return j.decodeToString(bArrDoFinal);
    }

    public final PublicKey c(String str) throws InvalidKeySpecException {
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(k()).generatePublic(new X509EncodedKeySpec(Base64.decode(str, 0)));
        Intrinsics.checkNotNullExpressionValue(publicKeyGeneratePublic, "generatePublic(...)");
        return publicKeyGeneratePublic;
    }

    @Override // com.moloco.sdk.internal.services.encryption.a
    @NotNull
    public String a(@NotNull byte[] data, @NotNull byte[] secret) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(secret, "secret");
        Cipher cipher = Cipher.getInstance(j());
        cipher.init(2, new SecretKeySpec(secret, i()), a());
        byte[] bArrDoFinal = cipher.doFinal(data);
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        return j.decodeToString(bArrDoFinal);
    }

    @Override // com.moloco.sdk.internal.services.encryption.a
    @NotNull
    public byte[] b(@NotNull byte[] input, @NotNull String publicKey) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        Cipher cipher = Cipher.getInstance(l());
        cipher.init(1, c(publicKey));
        byte[] bArrDoFinal = cipher.doFinal(b().getEncoded());
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        return bArrDoFinal;
    }

    public final PrivateKey b(String str) throws InvalidKeySpecException {
        PrivateKey privateKeyGeneratePrivate = KeyFactory.getInstance(k()).generatePrivate(new PKCS8EncodedKeySpec(Base64.decode(str, 0)));
        Intrinsics.checkNotNullExpressionValue(privateKeyGeneratePrivate, "generatePrivate(...)");
        return privateKeyGeneratePrivate;
    }

    @Override // com.moloco.sdk.internal.services.encryption.a
    @NotNull
    public byte[] a(@NotNull String rsaPublicKey) {
        Intrinsics.checkNotNullParameter(rsaPublicKey, "rsaPublicKey");
        byte[] encoded = b().getEncoded();
        Intrinsics.checkNotNullExpressionValue(encoded, "getEncoded(...)");
        return b(encoded, rsaPublicKey);
    }

    @Override // com.moloco.sdk.internal.services.encryption.a
    @NotNull
    public byte[] a(@NotNull byte[] input, @NotNull String privateKey) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(privateKey, "privateKey");
        Cipher cipher = Cipher.getInstance(l());
        cipher.init(2, b(privateKey));
        byte[] bArrDoFinal = cipher.doFinal(input);
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        return bArrDoFinal;
    }
}
