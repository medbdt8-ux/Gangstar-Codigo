package com.google.common.hash;

import com.google.common.base.Preconditions;
import java.nio.ByteBuffer;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;

/* JADX INFO: loaded from: classes6.dex */
final class p extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Mac f27720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Key f27721b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f27722e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f27723f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f27724g;

    private static final class b extends com.google.common.hash.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Mac f27725b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f27726c;

        private void f() {
            Preconditions.checkState(!this.f27726c, "Cannot re-use a Hasher after calling hash() on it");
        }

        @Override // com.google.common.hash.a
        protected void b(byte b10) {
            f();
            this.f27725b.update(b10);
        }

        @Override // com.google.common.hash.a
        protected void c(ByteBuffer byteBuffer) {
            f();
            Preconditions.checkNotNull(byteBuffer);
            this.f27725b.update(byteBuffer);
        }

        @Override // com.google.common.hash.a
        protected void d(byte[] bArr) {
            f();
            this.f27725b.update(bArr);
        }

        @Override // com.google.common.hash.a
        protected void e(byte[] bArr, int i10, int i11) {
            f();
            this.f27725b.update(bArr, i10, i11);
        }

        @Override // com.google.common.hash.a, com.google.common.hash.d, com.google.common.hash.k
        public HashCode hash() {
            f();
            this.f27726c = true;
            return HashCode.c(this.f27725b.doFinal());
        }

        private b(Mac mac) {
            this.f27725b = mac;
        }
    }

    p(String str, Key key, String str2) {
        Mac macA = a(str, key);
        this.f27720a = macA;
        this.f27721b = (Key) Preconditions.checkNotNull(key);
        this.f27722e = (String) Preconditions.checkNotNull(str2);
        this.f27723f = macA.getMacLength() * 8;
        this.f27724g = b(macA);
    }

    private static Mac a(String str, Key key) {
        try {
            Mac mac = Mac.getInstance(str);
            mac.init(key);
            return mac;
        } catch (InvalidKeyException e10) {
            throw new IllegalArgumentException(e10);
        } catch (NoSuchAlgorithmException e11) {
            throw new IllegalStateException(e11);
        }
    }

    private static boolean b(Mac mac) {
        try {
            mac.clone();
            return true;
        } catch (CloneNotSupportedException unused) {
            return false;
        }
    }

    @Override // com.google.common.hash.c, com.google.common.hash.j
    public int bits() {
        return this.f27723f;
    }

    @Override // com.google.common.hash.c, com.google.common.hash.j
    public k newHasher() {
        if (this.f27724g) {
            try {
                return new b((Mac) this.f27720a.clone());
            } catch (CloneNotSupportedException unused) {
            }
        }
        return new b(a(this.f27720a.getAlgorithm(), this.f27721b));
    }

    public String toString() {
        return this.f27722e;
    }
}
