package com.ironsource.adqualitysdk.sdk.i;

import android.media.MediaPlayer;
import android.os.Process;
import android.view.MotionEvent;

/* JADX INFO: loaded from: classes7.dex */
public final class hd extends gx<MediaPlayer.OnPreparedListener> implements MediaPlayer.OnPreparedListener {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f2282 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static long f2283 = 229812463241666428L;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f2284;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private c f2285;

    public interface c {
        /* JADX INFO: renamed from: ﻛ */
        void mo6419(hd hdVar, MediaPlayer mediaPlayer);
    }

    public hd(MediaPlayer.OnPreparedListener onPreparedListener, c cVar) {
        super(onPreparedListener);
        this.f2285 = cVar;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m6834(String str, int i10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (h.f2260) {
            try {
                char[] cArrM6828 = h.m6828(f2283, cArr, i10);
                h.f2262 = 4;
                while (true) {
                    int i11 = h.f2262;
                    if (i11 < cArrM6828.length) {
                        h.f2261 = i11 - 4;
                        cArrM6828[h.f2262] = (char) (((long) (cArrM6828[r1] ^ cArrM6828[r1 % 4])) ^ (((long) h.f2261) * f2283));
                        h.f2262++;
                    } else {
                        str2 = new String(cArrM6828, 4, cArrM6828.length - 4);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        try {
            this.f2285.mo6419(this, mediaPlayer);
            f2282 = (f2284 + 85) % 128;
        } catch (Throwable th) {
            jz.m7384(m6834("뢁ὅ룎W籿ᨤ씔䋗艙﹞頴䌄ѽ䐢硃ḟ섢虽喙鰈伤ࠋ琫ታ쵒訆\uf60d遧䭕శ瀽", Process.myTid() >> 22).intern(), m6834("숵쥁쉰홏藐%뾷뭚名ߛ舴㧵퉰帾臖Ј뮩偤ϡ蘎㖐\ude13趇ࡸ랥専ྜ詊\u31e7\uda38覲ో돗堨ஶ", MotionEvent.axisFromString("") + 1).intern(), th, false);
        }
        if (mo5358() != null) {
            int i10 = f2282 + 101;
            f2284 = i10 % 128;
            if (i10 % 2 == 0) {
                mo5358().onPrepared(mediaPlayer);
            } else {
                mo5358().onPrepared(mediaPlayer);
                throw null;
            }
        }
    }
}
