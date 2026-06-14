package com.google.common.hash;

import com.google.common.base.Preconditions;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
final class MessageDigestHashFunction extends c implements Serializable {
    private final int bytes;
    private final MessageDigest prototype;
    private final boolean supportsClone;
    private final String toString;

    private static final class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        private final String algorithmName;
        private final int bytes;
        private final String toString;

        private Object readResolve() {
            return new MessageDigestHashFunction(this.algorithmName, this.bytes, this.toString);
        }

        private SerializedForm(String str, int i10, String str2) {
            this.algorithmName = str;
            this.bytes = i10;
            this.toString = str2;
        }
    }

    private static final class b extends com.google.common.hash.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final MessageDigest f27659b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f27660c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f27661d;

        private void f() {
            Preconditions.checkState(!this.f27661d, "Cannot re-use a Hasher after calling hash() on it");
        }

        @Override // com.google.common.hash.a
        protected void b(byte b10) {
            f();
            this.f27659b.update(b10);
        }

        @Override // com.google.common.hash.a
        protected void c(ByteBuffer byteBuffer) {
            f();
            this.f27659b.update(byteBuffer);
        }

        @Override // com.google.common.hash.a
        protected void e(byte[] bArr, int i10, int i11) {
            f();
            this.f27659b.update(bArr, i10, i11);
        }

        @Override // com.google.common.hash.a, com.google.common.hash.d, com.google.common.hash.k
        public HashCode hash() {
            f();
            this.f27661d = true;
            return this.f27660c == this.f27659b.getDigestLength() ? HashCode.c(this.f27659b.digest()) : HashCode.c(Arrays.copyOf(this.f27659b.digest(), this.f27660c));
        }

        private b(MessageDigest messageDigest, int i10) {
            this.f27659b = messageDigest;
            this.f27660c = i10;
        }
    }

    MessageDigestHashFunction(String str, String str2) {
        MessageDigest messageDigestA = a(str);
        this.prototype = messageDigestA;
        this.bytes = messageDigestA.getDigestLength();
        this.toString = (String) Preconditions.checkNotNull(str2);
        this.supportsClone = b(messageDigestA);
    }

    private static MessageDigest a(String str) {
        try {
            return MessageDigest.getInstance(str);
        } catch (NoSuchAlgorithmException e10) {
            throw new AssertionError(e10);
        }
    }

    private static boolean b(MessageDigest messageDigest) {
        try {
            messageDigest.clone();
            return true;
        } catch (CloneNotSupportedException unused) {
            return false;
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // com.google.common.hash.c, com.google.common.hash.j
    public int bits() {
        return this.bytes * 8;
    }

    @Override // com.google.common.hash.c, com.google.common.hash.j
    public k newHasher() {
        if (this.supportsClone) {
            try {
                return new b((MessageDigest) this.prototype.clone(), this.bytes);
            } catch (CloneNotSupportedException unused) {
            }
        }
        return new b(a(this.prototype.getAlgorithm()), this.bytes);
    }

    public String toString() {
        return this.toString;
    }

    Object writeReplace() {
        return new SerializedForm(this.prototype.getAlgorithm(), this.bytes, this.toString);
    }

    MessageDigestHashFunction(String str, int i10, String str2) {
        this.toString = (String) Preconditions.checkNotNull(str2);
        MessageDigest messageDigestA = a(str);
        this.prototype = messageDigestA;
        int digestLength = messageDigestA.getDigestLength();
        Preconditions.checkArgument(i10 >= 4 && i10 <= digestLength, "bytes (%s) must be >= 4 and < %s", i10, digestLength);
        this.bytes = i10;
        this.supportsClone = b(messageDigestA);
    }
}
