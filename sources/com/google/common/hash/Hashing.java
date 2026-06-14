package com.google.common.hash;

import com.google.common.base.Preconditions;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.security.Key;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.zip.Adler32;
import java.util.zip.CRC32;
import java.util.zip.Checksum;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes6.dex */
public final class Hashing {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f27640a = (int) System.currentTimeMillis();

    enum ChecksumType implements l {
        CRC_32("Hashing.crc32()") { // from class: com.google.common.hash.Hashing.ChecksumType.1
            @Override // com.google.common.hash.Hashing.ChecksumType, com.google.common.hash.l, com.google.common.base.k
            public Checksum get() {
                return new CRC32();
            }
        },
        ADLER_32("Hashing.adler32()") { // from class: com.google.common.hash.Hashing.ChecksumType.2
            @Override // com.google.common.hash.Hashing.ChecksumType, com.google.common.hash.l, com.google.common.base.k
            public Checksum get() {
                return new Adler32();
            }
        };

        public final j hashFunction;

        @Override // com.google.common.hash.l, com.google.common.base.k
        public abstract /* synthetic */ Object get();

        ChecksumType(String str) {
            this.hashFunction = new ChecksumHashFunction(this, 32, str);
        }
    }

    private static final class b extends com.google.common.hash.b {
        @Override // com.google.common.hash.b
        HashCode b(k[] kVarArr) {
            byte[] bArr = new byte[bits() / 8];
            int iWriteBytesTo = 0;
            for (k kVar : kVarArr) {
                HashCode hashCodeHash = kVar.hash();
                iWriteBytesTo += hashCodeHash.writeBytesTo(bArr, iWriteBytesTo, hashCodeHash.bits() / 8);
            }
            return HashCode.c(bArr);
        }

        @Override // com.google.common.hash.b, com.google.common.hash.c, com.google.common.hash.j
        public int bits() {
            int iBits = 0;
            for (j jVar : this.f27701a) {
                iBits += jVar.bits();
            }
            return iBits;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return Arrays.equals(this.f27701a, ((b) obj).f27701a);
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(this.f27701a);
        }

        private b(j... jVarArr) {
            super(jVarArr);
            for (j jVar : jVarArr) {
                Preconditions.checkArgument(jVar.bits() % 8 == 0, "the number of bits (%s) in hashFunction (%s) must be divisible by 8", jVar.bits(), (Object) jVar);
            }
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f27644a;

        public c(long j10) {
            this.f27644a = j10;
        }

        public double nextDouble() {
            long j10 = (this.f27644a * 2862933555777941757L) + 1;
            this.f27644a = j10;
            return ((double) (((int) (j10 >>> 33)) + 1)) / 2.147483648E9d;
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final j f27645a = new MessageDigestHashFunction(SameMD5.TAG, "Hashing.md5()");
    }

    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final j f27646a = new MessageDigestHashFunction(AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1, "Hashing.sha1()");
    }

    private static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final j f27647a = new MessageDigestHashFunction("SHA-256", "Hashing.sha256()");
    }

    private static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final j f27648a = new MessageDigestHashFunction("SHA-384", "Hashing.sha384()");
    }

    private static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final j f27649a = new MessageDigestHashFunction("SHA-512", "Hashing.sha512()");
    }

    static int a(int i10) {
        Preconditions.checkArgument(i10 > 0, "Number of bits must be positive");
        return (i10 + 31) & (-32);
    }

    public static j adler32() {
        return ChecksumType.ADLER_32.hashFunction;
    }

    private static String b(String str, Key key) {
        return "Hashing." + str + "(Key[algorithm=" + key.getAlgorithm() + ", format=" + key.getFormat() + "])";
    }

    public static HashCode combineOrdered(Iterable<HashCode> iterable) {
        Iterator<HashCode> it = iterable.iterator();
        Preconditions.checkArgument(it.hasNext(), "Must be at least 1 hash code to combine.");
        int iBits = it.next().bits() / 8;
        byte[] bArr = new byte[iBits];
        Iterator<HashCode> it2 = iterable.iterator();
        while (it2.hasNext()) {
            byte[] bArrAsBytes = it2.next().asBytes();
            Preconditions.checkArgument(bArrAsBytes.length == iBits, "All hashcodes must have the same bit length.");
            for (int i10 = 0; i10 < bArrAsBytes.length; i10++) {
                bArr[i10] = (byte) ((bArr[i10] * 37) ^ bArrAsBytes[i10]);
            }
        }
        return HashCode.c(bArr);
    }

    public static HashCode combineUnordered(Iterable<HashCode> iterable) {
        Iterator<HashCode> it = iterable.iterator();
        Preconditions.checkArgument(it.hasNext(), "Must be at least 1 hash code to combine.");
        int iBits = it.next().bits() / 8;
        byte[] bArr = new byte[iBits];
        Iterator<HashCode> it2 = iterable.iterator();
        while (it2.hasNext()) {
            byte[] bArrAsBytes = it2.next().asBytes();
            Preconditions.checkArgument(bArrAsBytes.length == iBits, "All hashcodes must have the same bit length.");
            for (int i10 = 0; i10 < bArrAsBytes.length; i10++) {
                bArr[i10] = (byte) (bArr[i10] + bArrAsBytes[i10]);
            }
        }
        return HashCode.c(bArr);
    }

    public static j concatenating(j jVar, j jVar2, j... jVarArr) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(jVar);
        arrayList.add(jVar2);
        Collections.addAll(arrayList, jVarArr);
        return new b((j[]) arrayList.toArray(new j[0]));
    }

    public static int consistentHash(HashCode hashCode, int i10) {
        return consistentHash(hashCode.padToLong(), i10);
    }

    public static j crc32() {
        return ChecksumType.CRC_32.hashFunction;
    }

    public static j crc32c() {
        return com.google.common.hash.g.f27709a;
    }

    public static j farmHashFingerprint64() {
        return com.google.common.hash.h.f27718a;
    }

    public static j fingerprint2011() {
        return i.f27719a;
    }

    public static j goodFastHash(int i10) {
        int iA = a(i10);
        if (iA == 32) {
            return Murmur3_32HashFunction.f27669e;
        }
        if (iA <= 128) {
            return Murmur3_128HashFunction.f27663b;
        }
        int i11 = (iA + 127) / 128;
        j[] jVarArr = new j[i11];
        jVarArr[0] = Murmur3_128HashFunction.f27663b;
        int i12 = f27640a;
        for (int i13 = 1; i13 < i11; i13++) {
            i12 += 1500450271;
            jVarArr[i13] = murmur3_128(i12);
        }
        return new b(jVarArr);
    }

    public static j hmacMd5(Key key) {
        return new p("HmacMD5", key, b("hmacMd5", key));
    }

    public static j hmacSha1(Key key) {
        return new p("HmacSHA1", key, b("hmacSha1", key));
    }

    public static j hmacSha256(Key key) {
        return new p("HmacSHA256", key, b("hmacSha256", key));
    }

    public static j hmacSha512(Key key) {
        return new p("HmacSHA512", key, b("hmacSha512", key));
    }

    @Deprecated
    public static j md5() {
        return d.f27645a;
    }

    public static j murmur3_128(int i10) {
        return new Murmur3_128HashFunction(i10);
    }

    @Deprecated
    public static j murmur3_32(int i10) {
        return new Murmur3_32HashFunction(i10, false);
    }

    public static j murmur3_32_fixed(int i10) {
        return new Murmur3_32HashFunction(i10, true);
    }

    @Deprecated
    public static j sha1() {
        return e.f27646a;
    }

    public static j sha256() {
        return f.f27647a;
    }

    public static j sha384() {
        return g.f27648a;
    }

    public static j sha512() {
        return h.f27649a;
    }

    public static j sipHash24() {
        return SipHashFunction.f27675a;
    }

    public static int consistentHash(long j10, int i10) {
        int i11 = 0;
        Preconditions.checkArgument(i10 > 0, "buckets must be positive: %s", i10);
        c cVar = new c(j10);
        while (true) {
            int iNextDouble = (int) (((double) (i11 + 1)) / cVar.nextDouble());
            if (iNextDouble < 0 || iNextDouble >= i10) {
                break;
            }
            i11 = iNextDouble;
        }
        return i11;
    }

    public static j hmacMd5(byte[] bArr) {
        return hmacMd5(new SecretKeySpec((byte[]) Preconditions.checkNotNull(bArr), "HmacMD5"));
    }

    public static j hmacSha1(byte[] bArr) {
        return hmacSha1(new SecretKeySpec((byte[]) Preconditions.checkNotNull(bArr), "HmacSHA1"));
    }

    public static j hmacSha256(byte[] bArr) {
        return hmacSha256(new SecretKeySpec((byte[]) Preconditions.checkNotNull(bArr), "HmacSHA256"));
    }

    public static j hmacSha512(byte[] bArr) {
        return hmacSha512(new SecretKeySpec((byte[]) Preconditions.checkNotNull(bArr), "HmacSHA512"));
    }

    public static j murmur3_128() {
        return Murmur3_128HashFunction.f27662a;
    }

    @Deprecated
    public static j murmur3_32() {
        return Murmur3_32HashFunction.f27667a;
    }

    public static j murmur3_32_fixed() {
        return Murmur3_32HashFunction.f27668b;
    }

    public static j sipHash24(long j10, long j11) {
        return new SipHashFunction(2, 4, j10, j11);
    }

    public static j concatenating(Iterable<j> iterable) {
        Preconditions.checkNotNull(iterable);
        ArrayList arrayList = new ArrayList();
        Iterator<j> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        Preconditions.checkArgument(!arrayList.isEmpty(), "number of hash functions (%s) must be > 0", arrayList.size());
        return new b((j[]) arrayList.toArray(new j[0]));
    }
}
