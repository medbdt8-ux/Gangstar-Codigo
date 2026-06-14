package io.bidmachine.media3.extractor;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.ParserException;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public final class ExtractorUtil {
    public static void checkContainerInput(boolean z10, @Nullable String str) throws ParserException {
        if (!z10) {
            throw ParserException.createForMalformedContainer(str, null);
        }
    }

    public static boolean peekFullyQuietly(e8.f fVar, byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        try {
            return fVar.peekFully(bArr, i10, i11, z10);
        } catch (EOFException e10) {
            if (z10) {
                return false;
            }
            throw e10;
        }
    }

    public static int peekToLength(e8.f fVar, byte[] bArr, int i10, int i11) throws IOException {
        int i12 = 0;
        while (i12 < i11) {
            int iPeek = fVar.peek(bArr, i10 + i12, i11 - i12);
            if (iPeek == -1) {
                break;
            }
            i12 += iPeek;
        }
        return i12;
    }

    public static boolean readFullyQuietly(e8.f fVar, byte[] bArr, int i10, int i11) throws IOException {
        try {
            fVar.readFully(bArr, i10, i11);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public static boolean skipFullyQuietly(e8.f fVar, int i10) throws IOException {
        try {
            fVar.skipFully(i10);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
