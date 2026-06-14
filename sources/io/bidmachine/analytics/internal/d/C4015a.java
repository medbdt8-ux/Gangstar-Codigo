package io.bidmachine.analytics.internal.d;

import io.bidmachine.analytics.internal.e.b;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.List;
import javax.crypto.KeyAgreement;
import javax.crypto.spec.SecretKeySpec;
import kotlin.collections.b0;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: io.bidmachine.analytics.internal.d.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes9.dex */
public final class C4015a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f55911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f55912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f55913c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f55914d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f55915e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Key f55916f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b f55917g;

    public C4015a(byte[] bArr, String str, byte[] bArr2, boolean z10) {
        this.f55911a = bArr;
        this.f55912b = str;
        this.f55913c = bArr2;
        this.f55914d = z10;
        KeyPair keyPairA = new io.bidmachine.analytics.internal.f.a().a();
        this.f55915e = keyPairA.getPublic().getEncoded();
        this.f55916f = keyPairA.getPrivate();
        this.f55917g = new io.bidmachine.analytics.internal.e.a();
    }

    public final Key a() {
        return a(this.f55916f, this.f55915e, this.f55911a);
    }

    public final byte[] b() {
        return this.f55915e;
    }

    public final Key a(Key key, byte[] bArr, byte[] bArr2) {
        return new SecretKeySpec(this.f55917g.a(a(key, bArr2), this.f55914d ? a(bArr, bArr2) : null, this.f55913c), this.f55912b);
    }

    private final byte[] a(Key key, byte[] bArr) throws InvalidKeySpecException, NoSuchAlgorithmException, InvalidKeyException {
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(bArr));
        KeyAgreement keyAgreement = KeyAgreement.getInstance("ECDH");
        keyAgreement.init(key);
        keyAgreement.doPhase(publicKeyGeneratePublic, true);
        return keyAgreement.generateSecret();
    }

    public /* synthetic */ C4015a(byte[] bArr, String str, byte[] bArr2, boolean z10, int i10, l lVar) {
        this(bArr, str, (i10 & 4) != 0 ? null : bArr2, (i10 & 8) != 0 ? false : z10);
    }

    private final byte[] a(byte[] bArr, byte[] bArr2) throws IOException {
        List listMutableListOf = b0.mutableListOf(ByteBuffer.wrap(bArr), ByteBuffer.wrap(bArr2));
        b0.sort(listMutableListOf);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(((ByteBuffer) listMutableListOf.get(0)).array());
        byteArrayOutputStream.write(((ByteBuffer) listMutableListOf.get(1)).array());
        return byteArrayOutputStream.toByteArray();
    }
}
