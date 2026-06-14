package com.ironsource.adqualitysdk.sdk.i;

import android.media.MediaPlayer;
import android.text.TextUtils;
import android.view.KeyEvent;

/* JADX INFO: loaded from: classes7.dex */
public final class hj extends gx<MediaPlayer.OnSeekCompleteListener> implements MediaPlayer.OnSeekCompleteListener {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f2319 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f2320 = 1;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int[] f2321 = {1602559263, 47866134, 914101784, 497986288, 1693381683, -395513440, -1144975283, 1164131132, 1668944063, 297756141, 574245235, -935509010, 1951660176, 819084310, 839447695, -19735751, 1111418918, -27599893};

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private c f2322;

    public interface c {
        /* JADX INFO: renamed from: ｋ */
        void mo6423(hj hjVar, MediaPlayer mediaPlayer);
    }

    public hj(MediaPlayer.OnSeekCompleteListener onSeekCompleteListener, c cVar) {
        super(onSeekCompleteListener);
        this.f2322 = cVar;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6844(int[] iArr, int i10) {
        String str;
        synchronized (e.f1914) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f2321.clone();
                e.f1913 = 0;
                while (true) {
                    int i11 = e.f1913;
                    if (i11 < iArr.length) {
                        int i12 = iArr[i11];
                        char c10 = (char) (i12 >> 16);
                        cArr[0] = c10;
                        char c11 = (char) i12;
                        cArr[1] = c11;
                        char c12 = (char) (iArr[i11 + 1] >> 16);
                        cArr[2] = c12;
                        char c13 = (char) iArr[i11 + 1];
                        cArr[3] = c13;
                        e.f1915 = (c10 << 16) + c11;
                        e.f1912 = (c12 << 16) + c13;
                        e.m6722(iArr2);
                        for (int i13 = 0; i13 < 16; i13++) {
                            int i14 = e.f1915 ^ iArr2[i13];
                            e.f1915 = i14;
                            e.f1912 = e.m6723(i14) ^ e.f1912;
                            int i15 = e.f1915;
                            e.f1915 = e.f1912;
                            e.f1912 = i15;
                        }
                        int i16 = e.f1915;
                        e.f1915 = e.f1912;
                        e.f1912 = i16;
                        e.f1912 = i16 ^ iArr2[16];
                        e.f1915 ^= iArr2[17];
                        int i17 = e.f1913;
                        int i18 = e.f1915;
                        cArr[0] = (char) (i18 >>> 16);
                        cArr[1] = (char) i18;
                        int i19 = e.f1912;
                        cArr[2] = (char) (i19 >>> 16);
                        cArr[3] = (char) i19;
                        e.m6722(iArr2);
                        int i20 = e.f1913;
                        cArr2[i20 << 1] = cArr[0];
                        cArr2[(i20 << 1) + 1] = cArr[1];
                        cArr2[(i20 << 1) + 2] = cArr[2];
                        cArr2[(i20 << 1) + 3] = cArr[3];
                        e.f1913 = i20 + 2;
                    } else {
                        str = new String(cArr2, 0, i10);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    @Override // android.media.MediaPlayer.OnSeekCompleteListener
    public final void onSeekComplete(MediaPlayer mediaPlayer) {
        f2319 = (f2320 + 75) % 128;
        try {
            this.f2322.mo6423(this, mediaPlayer);
        } catch (Throwable th) {
            jz.m7384(m6844(new int[]{-642861211, -944163988, 1975426228, 134569444, 1376488296, -1312067558, 951743047, 103751199, 1229054249, -1341255091, 812687548, 1035121509, 431648301, 1860462159, -955312777, 1945866141}, 30 - TextUtils.lastIndexOf("", '0', 0, 0)).intern(), m6844(new int[]{1532205841, -1725968467, -983866181, 205645331, 141314313, 2015888839, -746871197, -1743692594, -1109541684, 1696885167, -450495562, -1872531532, -1136298697, 1748420756, 205427130, 721205449, -2050981414, -2126578061}, KeyEvent.keyCodeFromString("") + 35).intern(), th, false);
        }
        if (mo5358() != null) {
            f2320 = (f2319 + 77) % 128;
            mo5358().onSeekComplete(mediaPlayer);
            f2319 = (f2320 + 41) % 128;
        }
    }
}
