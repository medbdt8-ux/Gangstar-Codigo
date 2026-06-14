package io.bidmachine.util;

import androidx.media3.common.MimeTypes;
import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import java.io.FileInputStream;
import java.util.Arrays;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f64940a = new k();

    private k() {
    }

    private static final boolean a(byte[] bArr, int i10, int... iArr) {
        if (i10 < 0 || bArr.length < iArr.length + i10) {
            return false;
        }
        int length = iArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if ((bArr[i10 + i11] & 255) != iArr[i11]) {
                return false;
            }
        }
        return true;
    }

    private static final boolean b(byte[] bArr, int... iArr) {
        if (bArr.length < iArr.length) {
            return false;
        }
        int length = iArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if ((bArr[i10] & 255) != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    private final String c(String str) {
        int iIndexOf$default;
        if (str == null || (iIndexOf$default = kotlin.text.j.indexOf$default((CharSequence) str, '/', 0, false, 6, (Object) null)) == -1) {
            return null;
        }
        String strSubstring = str.substring(0, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    @NotNull
    public final String getMimeTypeFromContent(@NotNull File file) {
        int i10;
        Intrinsics.checkNotNullParameter(file, "file");
        byte[] bArrCopyOf = new byte[16];
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                i10 = fileInputStream.read(bArrCopyOf);
                CloseableKt.closeFinally(fileInputStream, null);
            } finally {
            }
        } catch (Exception unused) {
            i10 = -1;
        }
        if (i10 < 4) {
            return "application/octet-stream";
        }
        if (i10 < 16) {
            bArrCopyOf = Arrays.copyOf(bArrCopyOf, i10);
            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(this, newSize)");
        }
        return b(bArrCopyOf, 255, Sdk.SDKError.Reason.AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE, 255) ? MimeTypes.IMAGE_JPEG : b(bArrCopyOf, Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE, 80, 78, 71) ? MimeTypes.IMAGE_PNG : b(bArrCopyOf, 71, 73, 70) ? "image/gif" : (b(bArrCopyOf, 82, 73, 70, 70) && a(bArrCopyOf, 8, 87, 69, 66, 80)) ? MimeTypes.IMAGE_WEBP : (b(bArrCopyOf, 0, 0, 0, 24, 102, 116, Sdk.SDKError.Reason.TPAT_ERROR_VALUE, 112, 109, 112, 52) || b(bArrCopyOf, 0, 0, 0, 32, 102, 116, Sdk.SDKError.Reason.TPAT_ERROR_VALUE, 112, 109, 112, 52)) ? "video/mp4" : b(bArrCopyOf, 26, 69, Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, 163) ? "video/webm" : (b(bArrCopyOf, 82, 73, 70, 70) && a(bArrCopyOf, 8, 65, 86, 73, 32)) ? "video/avi" : (b(bArrCopyOf, 73, 68, 51) || b(bArrCopyOf, 255, 251) || b(bArrCopyOf, 255, 243)) ? "audio/mpeg" : b(bArrCopyOf, 37, 80, 68, 70) ? "application/pdf" : (b(bArrCopyOf, 80, 75, 3, 4) || b(bArrCopyOf, 80, 75, 5, 6) || b(bArrCopyOf, 80, 75, 7, 8)) ? "application/zip" : "application/octet-stream";
    }

    public final boolean isApplication(@NotNull String mimeType) {
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        return Intrinsics.areEqual("application", c(mimeType));
    }

    public final boolean isAudio(@Nullable String str) {
        return Intrinsics.areEqual("audio", c(str));
    }

    public final boolean isImage(@Nullable String str) {
        return Intrinsics.areEqual("image", c(str));
    }

    public final boolean isVideo(@Nullable String str) {
        return Intrinsics.areEqual("video", c(str));
    }

    public final boolean isVisual(@Nullable String str) {
        return isVideo(str) || isImage(str);
    }
}
