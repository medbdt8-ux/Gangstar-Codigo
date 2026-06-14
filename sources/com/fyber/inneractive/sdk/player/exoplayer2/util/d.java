package com.fyber.inneractive.sdk.player.exoplayer2.util;

import android.util.Pair;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.OpusUtil;

/* JADX INFO: loaded from: classes5.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f18036a = {0, 0, 0, 1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f18037b = {96000, 88200, 64000, OpusUtil.SAMPLE_RATE, 44100, 32000, 24000, 22050, AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND, 12000, 11025, 8000, 7350};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f18038c = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    public static Pair a(byte[] bArr) {
        int iA;
        int iA2;
        m mVar = new m(bArr);
        int iA3 = mVar.a(5);
        if (iA3 == 31) {
            iA3 = mVar.a(6) + 32;
        }
        int iA4 = mVar.a(4);
        if (iA4 == 15) {
            iA = mVar.a(24);
        } else {
            if (iA4 >= 13) {
                throw new IllegalArgumentException();
            }
            iA = f18037b[iA4];
        }
        int iA5 = mVar.a(4);
        if (iA3 == 5 || iA3 == 29) {
            int iA6 = mVar.a(4);
            if (iA6 == 15) {
                iA2 = mVar.a(24);
            } else {
                if (iA6 >= 13) {
                    throw new IllegalArgumentException();
                }
                iA2 = f18037b[iA6];
            }
            iA = iA2;
            int iA7 = mVar.a(5);
            if (iA7 == 31) {
                iA7 = mVar.a(6) + 32;
            }
            if (iA7 == 22) {
                iA5 = mVar.a(4);
            }
        }
        int i10 = f18038c[iA5];
        if (i10 != -1) {
            return Pair.create(Integer.valueOf(iA), Integer.valueOf(i10));
        }
        throw new IllegalArgumentException();
    }
}
