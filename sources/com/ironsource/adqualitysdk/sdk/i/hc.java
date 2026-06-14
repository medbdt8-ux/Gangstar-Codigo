package com.ironsource.adqualitysdk.sdk.i;

import android.media.MediaPlayer;
import android.os.Process;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes7.dex */
public final class hc extends gx<MediaPlayer.OnCompletionListener> implements MediaPlayer.OnCompletionListener {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char f2277 = 5;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f2278 = 1;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f2279;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char[] f2280 = {'O', 'n', 'C', 'o', 'm', 'p', 'l', 'e', 't', 'i', 'L', 's', 'r', 'D', 'c', 'a', 'E', ' ', 'T', 'b', 'P', 'Q', 'R', 'S', 'U'};

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private c f2281;

    public interface c {
        /* JADX INFO: renamed from: ﻛ */
        void mo6424(hc hcVar, MediaPlayer mediaPlayer);
    }

    public hc(MediaPlayer.OnCompletionListener onCompletionListener, c cVar) {
        super(onCompletionListener);
        this.f2281 = cVar;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m6833(String str, int i10, byte b10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (g.f2124) {
            try {
                char[] cArr2 = f2280;
                char c10 = f2277;
                char[] cArr3 = new char[i10];
                if (i10 % 2 != 0) {
                    i10--;
                    cArr3[i10] = (char) (cArr[i10] - b10);
                }
                if (i10 > 1) {
                    g.f2130 = 0;
                    while (true) {
                        int i11 = g.f2130;
                        if (i11 >= i10) {
                            break;
                        }
                        g.f2127 = cArr[i11];
                        g.f2128 = cArr[g.f2130 + 1];
                        if (g.f2127 == g.f2128) {
                            cArr3[g.f2130] = (char) (g.f2127 - b10);
                            cArr3[g.f2130 + 1] = (char) (g.f2128 - b10);
                        } else {
                            g.f2129 = g.f2127 / c10;
                            g.f2125 = g.f2127 % c10;
                            g.f2131 = g.f2128 / c10;
                            g.f2126 = g.f2128 % c10;
                            if (g.f2125 == g.f2126) {
                                g.f2129 = ((g.f2129 + c10) - 1) % c10;
                                g.f2131 = ((g.f2131 + c10) - 1) % c10;
                                int i12 = (g.f2129 * c10) + g.f2125;
                                int i13 = (g.f2131 * c10) + g.f2126;
                                int i14 = g.f2130;
                                cArr3[i14] = cArr2[i12];
                                cArr3[i14 + 1] = cArr2[i13];
                            } else if (g.f2129 == g.f2131) {
                                g.f2125 = ((g.f2125 + c10) - 1) % c10;
                                g.f2126 = ((g.f2126 + c10) - 1) % c10;
                                int i15 = (g.f2129 * c10) + g.f2125;
                                int i16 = (g.f2131 * c10) + g.f2126;
                                int i17 = g.f2130;
                                cArr3[i17] = cArr2[i15];
                                cArr3[i17 + 1] = cArr2[i16];
                            } else {
                                int i18 = (g.f2129 * c10) + g.f2126;
                                int i19 = (g.f2131 * c10) + g.f2125;
                                int i20 = g.f2130;
                                cArr3[i20] = cArr2[i18];
                                cArr3[i20 + 1] = cArr2[i19];
                            }
                        }
                        g.f2130 += 2;
                    }
                }
                str2 = new String(cArr3);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        int i10 = f2278 + 71;
        f2279 = i10 % 128;
        try {
            if (i10 % 2 != 0) {
                this.f2281.mo6424(this, mediaPlayer);
                int i11 = 73 / 0;
            } else {
                this.f2281.mo6424(this, mediaPlayer);
            }
        } catch (Throwable th) {
            jz.m7384(m6833("\u0001\u0002\u0003\u0004\u0000\t\u0007\b\t\u0005\u0004\u0002\u000e\u0005\r\u0006\u0006\u0002\f\u0011\f\b\r\u0004\n\u0011\r\bÄ", (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 28, (byte) (82 - (Process.myPid() >> 22))).intern(), m6833("\u0011\u000b\r\u0002\u0011\u0016\u0006\u0004\u0013\u0002\u0013\u000f\u000e\u0005\r\u0006\u0006\u0002\f\u0011\u0012\u0002\u0002\u0003\u0004\u0000\u0006\u0007\b\t\b\u0004é", (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 33, (byte) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE)).intern(), th, false);
        }
        if (mo5358() != null) {
            f2279 = (f2278 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
            mo5358().onCompletion(mediaPlayer);
            f2279 = (f2278 + 91) % 128;
        }
    }
}
