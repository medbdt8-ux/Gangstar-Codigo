package gadsme.support.utils;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.util.Log;
import com.vungle.ads.internal.protos.Sdk;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes8.dex */
public class DetectARGBByteOrder {
    static ARGBByteOrder sDetectedARGBByteOrder;

    public static ARGBByteOrder detectARGBByteOrder() {
        ARGBByteOrder aRGBByteOrder = sDetectedARGBByteOrder;
        if (aRGBByteOrder != null) {
            return aRGBByteOrder;
        }
        int iArgb = Color.argb(255, 0, 68, Sdk.SDKError.Reason.PRIVACY_URL_ERROR_VALUE);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.setPixel(0, 0, iArgb);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        bitmapCreateBitmap.copyPixelsToBuffer(byteBufferAllocate);
        byte[] bArrArray = byteBufferAllocate.array();
        int[] iArr = new int[4];
        for (int i10 = 0; i10 < 4; i10++) {
            iArr[i10] = bArrArray[i10] & 255;
        }
        Log.e("GADSME", "ARGB8888 = PIXELS " + iArr[0] + " " + iArr[1] + " " + iArr[2] + " " + iArr[3]);
        int i11 = iArr[0];
        if (i11 == 255 && iArr[1] == 0 && iArr[2] == 68 && iArr[3] == 136) {
            Log.e("GADSME", "ARGB8888 = ARGB");
            sDetectedARGBByteOrder = ARGBByteOrder.ARGB;
        } else if (i11 == 0 && iArr[1] == 68 && iArr[2] == 136 && iArr[3] == 255) {
            Log.e("GADSME", "ARGB8888 = RGBA");
            sDetectedARGBByteOrder = ARGBByteOrder.RGBA;
        } else if (i11 == 136 && iArr[1] == 68 && iArr[2] == 0 && iArr[3] == 255) {
            Log.e("GADSME", "ARGB8888 = BGRA");
            sDetectedARGBByteOrder = ARGBByteOrder.BGRA;
        } else if (i11 == 255 && iArr[1] == 136 && iArr[2] == 68 && iArr[3] == 0) {
            Log.e("GADSME", "ARGB8888 = ABGR");
            sDetectedARGBByteOrder = ARGBByteOrder.ABGR;
        } else {
            Log.e("GADSME", "ARGB8888 = ?");
            sDetectedARGBByteOrder = ARGBByteOrder.ARGB;
        }
        return sDetectedARGBByteOrder;
    }
}
