package io.odeeo.internal.i;

import androidx.annotation.Nullable;
import io.odeeo.internal.d.g0;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public final class k {
    public static void checkContainerInput(boolean z10, @Nullable String str) throws g0 {
        if (!z10) {
            throw g0.createForMalformedContainer(str, null);
        }
    }

    public static boolean peekFullyQuietly(i iVar, byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        try {
            return iVar.peekFully(bArr, i10, i11, z10);
        } catch (EOFException e10) {
            if (z10) {
                return false;
            }
            throw e10;
        }
    }

    public static int peekToLength(i iVar, byte[] bArr, int i10, int i11) throws IOException {
        int i12 = 0;
        while (i12 < i11) {
            int iPeek = iVar.peek(bArr, i10 + i12, i11 - i12);
            if (iPeek == -1) {
                break;
            }
            i12 += iPeek;
        }
        return i12;
    }

    public static boolean readFullyQuietly(i iVar, byte[] bArr, int i10, int i11) throws IOException {
        try {
            iVar.readFully(bArr, i10, i11);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public static boolean skipFullyQuietly(i iVar, int i10) throws IOException {
        try {
            iVar.skipFully(i10);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
