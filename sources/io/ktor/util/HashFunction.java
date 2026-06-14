package io.ktor.util;

/* JADX INFO: loaded from: classes10.dex */
public interface HashFunction {

    public static final class DefaultImpls {
        public static /* synthetic */ void update$default(HashFunction hashFunction, byte[] bArr, int i10, int i11, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: update");
            }
            if ((i12 & 2) != 0) {
                i10 = 0;
            }
            if ((i12 & 4) != 0) {
                i11 = bArr.length;
            }
            hashFunction.b(bArr, i10, i11);
        }
    }

    byte[] a();

    void b(byte[] bArr, int i10, int i11);
}
