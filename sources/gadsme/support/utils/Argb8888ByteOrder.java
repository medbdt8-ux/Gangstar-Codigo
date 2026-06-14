package gadsme.support.utils;

import android.graphics.Bitmap;
import android.graphics.Color;
import com.vungle.ads.internal.protos.Sdk;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes8.dex */
public class Argb8888ByteOrder {
    static int sByteOrder = -1;

    public static int getByteOrder() {
        int i10 = sByteOrder;
        if (i10 != -1) {
            return i10;
        }
        int iArgb = Color.argb(255, 0, 68, Sdk.SDKError.Reason.PRIVACY_URL_ERROR_VALUE);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.setPixel(0, 0, iArgb);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        bitmapCreateBitmap.copyPixelsToBuffer(byteBufferAllocate);
        byte[] bArrArray = byteBufferAllocate.array();
        int[] iArr = new int[4];
        for (int i11 = 0; i11 < 4; i11++) {
            iArr[i11] = bArrArray[i11] & 255;
        }
        int i12 = iArr[0];
        if (i12 == 255 && iArr[1] == 0 && iArr[2] == 68 && iArr[3] == 136) {
            sByteOrder = 4;
        } else if (i12 == 0 && iArr[1] == 68 && iArr[2] == 136 && iArr[3] == 255) {
            sByteOrder = 2;
        } else if (i12 == 136 && iArr[1] == 68 && iArr[2] == 0 && iArr[3] == 255) {
            sByteOrder = 3;
        } else if (i12 == 255 && iArr[1] == 136 && iArr[2] == 68 && iArr[3] == 0) {
            sByteOrder = 5;
        } else {
            sByteOrder = 4;
        }
        return sByteOrder;
    }
}
