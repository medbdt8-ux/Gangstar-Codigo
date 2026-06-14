package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.media.MediaPlayer;
import android.os.Process;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes7.dex */
public final class hg extends gx<MediaPlayer.OnInfoListener> implements MediaPlayer.OnInfoListener {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f2293 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f2294 = 0;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char f2295 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static long f2296 = 243225167963450046L;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f2297;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private a f2298;

    public interface a {
        /* JADX INFO: renamed from: ﾒ */
        boolean mo6422(hg hgVar, MediaPlayer mediaPlayer, int i10, int i11);
    }

    public hg(MediaPlayer.OnInfoListener onInfoListener, a aVar) {
        super(onInfoListener);
        this.f2298 = aVar;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m6836(String str, char c10, String str2, int i10, String str3) {
        String str4;
        Object charArray = str3;
        if (str3 != null) {
            charArray = str3.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        Object charArray2 = str2;
        if (str2 != null) {
            charArray2 = str2.toCharArray();
        }
        char[] cArr2 = (char[]) charArray2;
        Object charArray3 = str;
        if (str != null) {
            charArray3 = str.toCharArray();
        }
        char[] cArr3 = (char[]) charArray3;
        synchronized (j.f2655) {
            try {
                char[] cArr4 = (char[]) cArr.clone();
                char[] cArr5 = (char[]) cArr2.clone();
                cArr4[0] = (char) (c10 ^ cArr4[0]);
                cArr5[2] = (char) (cArr5[2] + ((char) i10));
                int length = cArr3.length;
                char[] cArr6 = new char[length];
                j.f2657 = 0;
                while (true) {
                    int i11 = j.f2657;
                    if (i11 < length) {
                        int i12 = (i11 + 2) % 4;
                        int i13 = (i11 + 3) % 4;
                        int i14 = cArr4[i11 % 4] * 32718;
                        char c11 = cArr5[i12];
                        char c12 = (char) ((i14 + c11) % 65535);
                        j.f2656 = c12;
                        cArr5[i13] = (char) (((cArr4[i13] * 32718) + c11) / 65535);
                        cArr4[i13] = c12;
                        int i15 = j.f2657;
                        cArr6[i15] = (char) (((((long) (c12 ^ cArr3[i15])) ^ f2296) ^ ((long) f2294)) ^ ((long) f2295));
                        j.f2657 = i15 + 1;
                    } else {
                        str4 = new String(cArr6);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str4;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public final boolean onInfo(MediaPlayer mediaPlayer, int i10, int i11) {
        try {
            this.f2298.mo6422(this, mediaPlayer, i10, i11);
            f2297 = (f2293 + 101) % 128;
        } catch (Throwable th) {
            jz.m7384(m6836("賦摤\uf11f皱\uf056➴恢ƕ\ufdd9⢅ΐꐚ解֛丙⿊㔈ꕕ㙳恷梇ꨆ㋐", (char) (Color.rgb(0, 0, 0) + 16777216), "檾棥ᰀ͠", View.combineMeasuredStates(0, 0) + 389289168, "큠㐔\ue517䅑").intern(), m6836("欂뛇睅҄仓ꁦ\uf282\uf869鵧瞨\uec98돫缀ᙰ\ue4a6渚룕毹㫙쏰≧骺ⶉ\ue14a㵎뉲頱", (char) ((ViewConfiguration.getDoubleTapTimeout() >> 16) + 5984), "檾棥ᰀ͠", (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 106941013, "겪ꀵ惹괗").intern(), th, false);
        }
        if (mo5358() == null) {
            return false;
        }
        f2297 = (f2293 + 83) % 128;
        return mo5358().onInfo(mediaPlayer, i10, i11);
    }
}
