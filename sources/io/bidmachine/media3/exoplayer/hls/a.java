package io.bidmachine.media3.exoplayer.hls;

import android.net.Uri;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.datasource.DataSpec;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes9.dex */
class a implements io.bidmachine.media3.datasource.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final io.bidmachine.media3.datasource.a f59552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f59553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f59554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CipherInputStream f59555d;

    public a(io.bidmachine.media3.datasource.a aVar, byte[] bArr, byte[] bArr2) {
        this.f59552a = aVar;
        this.f59553b = bArr;
        this.f59554c = bArr2;
    }

    protected Cipher a() {
        return Cipher.getInstance("AES/CBC/PKCS7Padding");
    }

    @Override // io.bidmachine.media3.datasource.a
    public final void addTransferListener(p7.i iVar) {
        Assertions.checkNotNull(iVar);
        this.f59552a.addTransferListener(iVar);
    }

    @Override // io.bidmachine.media3.datasource.a
    public void close() throws IOException {
        if (this.f59555d != null) {
            this.f59555d = null;
            this.f59552a.close();
        }
    }

    @Override // io.bidmachine.media3.datasource.a
    public final Map<String, List<String>> getResponseHeaders() {
        return this.f59552a.getResponseHeaders();
    }

    @Override // io.bidmachine.media3.datasource.a
    @Nullable
    public final Uri getUri() {
        return this.f59552a.getUri();
    }

    @Override // io.bidmachine.media3.datasource.a
    public final long open(DataSpec dataSpec) throws IOException {
        try {
            Cipher cipherA = a();
            try {
                cipherA.init(2, new SecretKeySpec(this.f59553b, "AES"), new IvParameterSpec(this.f59554c));
                p7.d dVar = new p7.d(this.f59552a, dataSpec);
                this.f59555d = new CipherInputStream(dVar, cipherA);
                dVar.open();
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e10) {
                throw new RuntimeException(e10);
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e11) {
            throw new RuntimeException(e11);
        }
    }

    @Override // io.bidmachine.media3.datasource.a, io.bidmachine.media3.common.f
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        Assertions.checkNotNull(this.f59555d);
        int i12 = this.f59555d.read(bArr, i10, i11);
        if (i12 < 0) {
            return -1;
        }
        return i12;
    }
}
