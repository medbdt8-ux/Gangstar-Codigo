package com.google.android.gms.common.util;

import androidx.annotation.NonNull;
import androidx.collection.ScatterMapKt;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: classes5.dex */
@KeepForSdk
public class MurmurHash3 {
    private MurmurHash3() {
    }

    @KeepForSdk
    public static int murmurhash3_x86_32(@NonNull byte[] bArr, int i10, int i11, int i12) {
        int i13;
        int i14 = i10;
        while (true) {
            i13 = (i11 & (-4)) + i10;
            if (i14 >= i13) {
                break;
            }
            int i15 = ((bArr[i14] & 255) | ((bArr[i14 + 1] & 255) << 8) | ((bArr[i14 + 2] & 255) << 16) | (bArr[i14 + 3] << 24)) * ScatterMapKt.MurmurHashC1;
            int i16 = i12 ^ (((i15 >>> 17) | (i15 << 15)) * 461845907);
            i12 = (((i16 >>> 19) | (i16 << 13)) * 5) - 430675100;
            i14 += 4;
        }
        int i17 = i11 & 3;
        if (i17 == 1) {
            int i18 = ((bArr[i13] & 255) | i) * ScatterMapKt.MurmurHashC1;
            i12 ^= ((i18 >>> 17) | (i18 << 15)) * 461845907;
        } else {
            if (i17 != 2) {
                i = i17 == 3 ? (bArr[i13 + 2] & 255) << 16 : 0;
            }
            i |= (bArr[i13 + 1] & 255) << 8;
            int i182 = ((bArr[i13] & 255) | i) * ScatterMapKt.MurmurHashC1;
            i12 ^= ((i182 >>> 17) | (i182 << 15)) * 461845907;
        }
        int i19 = i12 ^ i11;
        int i20 = (i19 ^ (i19 >>> 16)) * (-2048144789);
        int i21 = (i20 ^ (i20 >>> 13)) * (-1028477387);
        return i21 ^ (i21 >>> 16);
    }
}
