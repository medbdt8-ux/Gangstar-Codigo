package com.google.android.exoplayer2.video;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Display;
import android.view.Surface;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.compose.material.MenuKt;
import androidx.media3.common.MimeTypes;
import androidx.work.WorkRequest;
import com.applovin.shadow.okio.Utf8;
import com.fyber.inneractive.sdk.bidder.TokenParametersOuterClass$TokenParameters;
import com.gameloft.adsmanager.JavaUtils;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.RendererCapabilities;
import com.google.android.exoplayer2.d2;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.mediacodec.MediaCodecAdapter;
import com.google.android.exoplayer2.mediacodec.MediaCodecDecoderException;
import com.google.android.exoplayer2.mediacodec.MediaCodecInfo;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MediaFormatUtil;
import com.google.android.exoplayer2.util.TraceUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.p;
import com.google.android.gms.common.Scopes;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.core.di.ServiceProvider;
import io.bidmachine.protobuf.predictor.Predictor;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class MediaCodecVideoRenderer extends MediaCodecRenderer {

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    private static final int[] f25411q1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    private static boolean f25412r1;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private static boolean f25413s1;
    private final Context H0;
    private final VideoFrameReleaseHelper I0;
    private final p.a J0;
    private final long K0;
    private final int L0;
    private final boolean M0;
    private a N0;
    private boolean O0;
    private boolean P0;
    private Surface Q0;
    private PlaceholderSurface R0;
    private boolean S0;
    private int T0;
    private boolean U0;
    private boolean V0;
    private boolean W0;
    private long X0;
    private long Y0;
    private long Z0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private int f25414a1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private int f25415b1;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private int f25416c1;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private long f25417d1;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    private long f25418e1;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    private long f25419f1;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    private int f25420g1;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    private int f25421h1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private int f25422i1;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    private int f25423j1;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    private float f25424k1;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    private r f25425l1;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    private boolean f25426m1;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    private int f25427n1;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    b f25428o1;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private d f25429p1;

    @RequiresApi(26)
    private static final class Api26 {
        @DoNotInline
        public static boolean doesDisplaySupportDolbyVision(Context context) {
            DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
            Display display = displayManager != null ? displayManager.getDisplay(0) : null;
            if (display == null || !display.isHdr()) {
                return false;
            }
            for (int i10 : display.getHdrCapabilities().getSupportedHdrTypes()) {
                if (i10 == 1) {
                    return true;
                }
            }
            return false;
        }
    }

    protected static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f25430a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f25431b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f25432c;

        public a(int i10, int i11, int i12) {
            this.f25430a = i10;
            this.f25431b = i11;
            this.f25432c = i12;
        }
    }

    private final class b implements MediaCodecAdapter.b, Handler.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f25433a;

        public b(MediaCodecAdapter mediaCodecAdapter) {
            Handler handlerCreateHandlerForCurrentLooper = Util.createHandlerForCurrentLooper(this);
            this.f25433a = handlerCreateHandlerForCurrentLooper;
            mediaCodecAdapter.setOnFrameRenderedListener(this, handlerCreateHandlerForCurrentLooper);
        }

        private void a(long j10) {
            MediaCodecVideoRenderer mediaCodecVideoRenderer = MediaCodecVideoRenderer.this;
            if (this != mediaCodecVideoRenderer.f25428o1) {
                return;
            }
            if (j10 == Long.MAX_VALUE) {
                mediaCodecVideoRenderer.s1();
                return;
            }
            try {
                mediaCodecVideoRenderer.r1(j10);
            } catch (ExoPlaybackException e10) {
                MediaCodecVideoRenderer.this.H0(e10);
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            a(Util.toLong(message.arg1, message.arg2));
            return true;
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter.b
        public void onFrameRendered(MediaCodecAdapter mediaCodecAdapter, long j10, long j11) {
            if (Util.f25287a >= 30) {
                a(j10);
            } else {
                this.f25433a.sendMessageAtFrontOfQueue(Message.obtain(this.f25433a, 0, (int) (j10 >> 32), (int) j10));
            }
        }
    }

    public MediaCodecVideoRenderer(Context context, com.google.android.exoplayer2.mediacodec.m mVar) {
        this(context, mVar, 0L);
    }

    private boolean D1(MediaCodecInfo mediaCodecInfo) {
        return Util.f25287a >= 23 && !this.f25426m1 && !W0(mediaCodecInfo.f23007a) && (!mediaCodecInfo.f23013g || PlaceholderSurface.isSecureSupported(this.H0));
    }

    private void U0() {
        MediaCodecAdapter mediaCodecAdapterQ;
        this.U0 = false;
        if (Util.f25287a < 23 || !this.f25426m1 || (mediaCodecAdapterQ = Q()) == null) {
            return;
        }
        this.f25428o1 = new b(mediaCodecAdapterQ);
    }

    private void V0() {
        this.f25425l1 = null;
    }

    private static void X0(MediaFormat mediaFormat, int i10) {
        mediaFormat.setFeatureEnabled("tunneled-playback", true);
        mediaFormat.setInteger("audio-session-id", i10);
    }

    private static boolean Y0() {
        return "NVIDIA".equals(Util.f25289c);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static boolean a1() {
        String str;
        byte b10 = 26;
        int i10 = Util.f25287a;
        if (i10 <= 28) {
            String str2 = Util.f25288b;
            str2.hashCode();
            switch (str2) {
            }
            return true;
        }
        if (i10 <= 27 && "HWEML".equals(Util.f25288b)) {
            return true;
        }
        str = Util.f25290d;
        str.hashCode();
        switch (str) {
            case "AFTJMST12":
            case "AFTKMST12":
            case "AFTA":
            case "AFTN":
            case "AFTR":
            case "AFTEU011":
            case "AFTEU014":
            case "AFTSO001":
            case "AFTEUFF014":
                break;
            default:
                if (i10 <= 26) {
                    String str3 = Util.f25288b;
                    str3.hashCode();
                    switch (str3.hashCode()) {
                        case -2144781245:
                            b10 = !str3.equals("GIONEE_SWW1609") ? (byte) -1 : (byte) 0;
                            break;
                        case -2144781185:
                            b10 = !str3.equals("GIONEE_SWW1627") ? (byte) -1 : (byte) 1;
                            break;
                        case -2144781160:
                            b10 = !str3.equals("GIONEE_SWW1631") ? (byte) -1 : (byte) 2;
                            break;
                        case -2097309513:
                            b10 = !str3.equals("K50a40") ? (byte) -1 : (byte) 3;
                            break;
                        case -2022874474:
                            b10 = !str3.equals("CP8676_I02") ? (byte) -1 : (byte) 4;
                            break;
                        case -1978993182:
                            b10 = !str3.equals("NX541J") ? (byte) -1 : (byte) 5;
                            break;
                        case -1978990237:
                            b10 = !str3.equals("NX573J") ? (byte) -1 : (byte) 6;
                            break;
                        case -1936688988:
                            b10 = !str3.equals("PGN528") ? (byte) -1 : (byte) 7;
                            break;
                        case -1936688066:
                            b10 = !str3.equals("PGN610") ? (byte) -1 : (byte) 8;
                            break;
                        case -1936688065:
                            b10 = !str3.equals("PGN611") ? (byte) -1 : (byte) 9;
                            break;
                        case -1931988508:
                            b10 = !str3.equals("AquaPowerM") ? (byte) -1 : (byte) 10;
                            break;
                        case -1885099851:
                            b10 = !str3.equals("RAIJIN") ? (byte) -1 : (byte) 11;
                            break;
                        case -1696512866:
                            b10 = !str3.equals("XT1663") ? (byte) -1 : (byte) 12;
                            break;
                        case -1680025915:
                            b10 = !str3.equals("ComioS1") ? (byte) -1 : (byte) 13;
                            break;
                        case -1615810839:
                            b10 = !str3.equals("Phantom6") ? (byte) -1 : (byte) 14;
                            break;
                        case -1600724499:
                            b10 = !str3.equals("pacificrim") ? (byte) -1 : (byte) 15;
                            break;
                        case -1554255044:
                            b10 = !str3.equals("vernee_M5") ? (byte) -1 : (byte) 16;
                            break;
                        case -1481772737:
                            b10 = !str3.equals("panell_dl") ? (byte) -1 : (byte) 17;
                            break;
                        case -1481772730:
                            b10 = !str3.equals("panell_ds") ? (byte) -1 : (byte) 18;
                            break;
                        case -1481772729:
                            b10 = !str3.equals("panell_dt") ? (byte) -1 : (byte) 19;
                            break;
                        case -1320080169:
                            b10 = !str3.equals("GiONEE_GBL7319") ? (byte) -1 : (byte) 20;
                            break;
                        case -1217592143:
                            b10 = !str3.equals("BRAVIA_ATV2") ? (byte) -1 : (byte) 21;
                            break;
                        case -1180384755:
                            b10 = !str3.equals("iris60") ? (byte) -1 : (byte) 22;
                            break;
                        case -1139198265:
                            b10 = !str3.equals("Slate_Pro") ? (byte) -1 : (byte) 23;
                            break;
                        case -1052835013:
                            b10 = !str3.equals("namath") ? (byte) -1 : (byte) 24;
                            break;
                        case -993250464:
                            b10 = !str3.equals("A10-70F") ? (byte) -1 : (byte) 25;
                            break;
                        case -993250458:
                            if (!str3.equals("A10-70L")) {
                                b10 = -1;
                            }
                            break;
                        case -965403638:
                            b10 = !str3.equals("s905x018") ? (byte) -1 : (byte) 27;
                            break;
                        case -958336948:
                            b10 = !str3.equals("ELUGA_Ray_X") ? (byte) -1 : (byte) 28;
                            break;
                        case -879245230:
                            b10 = !str3.equals("tcl_eu") ? (byte) -1 : (byte) 29;
                            break;
                        case -842500323:
                            b10 = !str3.equals("nicklaus_f") ? (byte) -1 : (byte) 30;
                            break;
                        case -821392978:
                            b10 = !str3.equals("A7000-a") ? (byte) -1 : (byte) 31;
                            break;
                        case -797483286:
                            b10 = !str3.equals("SVP-DTV15") ? (byte) -1 : (byte) 32;
                            break;
                        case -794946968:
                            b10 = !str3.equals("watson") ? (byte) -1 : (byte) 33;
                            break;
                        case -788334647:
                            b10 = !str3.equals("whyred") ? (byte) -1 : (byte) 34;
                            break;
                        case -782144577:
                            b10 = !str3.equals("OnePlus5T") ? (byte) -1 : (byte) 35;
                            break;
                        case -575125681:
                            b10 = !str3.equals("GiONEE_CBL7513") ? (byte) -1 : (byte) 36;
                            break;
                        case -521118391:
                            b10 = !str3.equals("GIONEE_GBL7360") ? (byte) -1 : (byte) 37;
                            break;
                        case -430914369:
                            b10 = !str3.equals("Pixi4-7_3G") ? (byte) -1 : (byte) 38;
                            break;
                        case -290434366:
                            b10 = !str3.equals("taido_row") ? (byte) -1 : (byte) 39;
                            break;
                        case -282781963:
                            b10 = !str3.equals("BLACK-1X") ? (byte) -1 : (byte) 40;
                            break;
                        case -277133239:
                            b10 = !str3.equals("Z12_PRO") ? (byte) -1 : (byte) 41;
                            break;
                        case -173639913:
                            b10 = !str3.equals("ELUGA_A3_Pro") ? (byte) -1 : (byte) 42;
                            break;
                        case -56598463:
                            b10 = !str3.equals("woods_fn") ? (byte) -1 : (byte) 43;
                            break;
                        case 2126:
                            b10 = !str3.equals("C1") ? (byte) -1 : (byte) 44;
                            break;
                        case 2564:
                            b10 = !str3.equals("Q5") ? (byte) -1 : (byte) 45;
                            break;
                        case 2715:
                            b10 = !str3.equals("V1") ? (byte) -1 : (byte) 46;
                            break;
                        case 2719:
                            b10 = !str3.equals("V5") ? (byte) -1 : (byte) 47;
                            break;
                        case 3091:
                            b10 = !str3.equals("b5") ? (byte) -1 : (byte) 48;
                            break;
                        case 3483:
                            b10 = !str3.equals("mh") ? (byte) -1 : (byte) 49;
                            break;
                        case 73405:
                            b10 = !str3.equals("JGZ") ? (byte) -1 : (byte) 50;
                            break;
                        case 75537:
                            b10 = !str3.equals("M04") ? (byte) -1 : (byte) 51;
                            break;
                        case 75739:
                            b10 = !str3.equals("M5c") ? (byte) -1 : (byte) 52;
                            break;
                        case 76779:
                            b10 = !str3.equals("MX6") ? (byte) -1 : (byte) 53;
                            break;
                        case 78669:
                            b10 = !str3.equals("P85") ? (byte) -1 : (byte) 54;
                            break;
                        case 79305:
                            b10 = !str3.equals("PLE") ? (byte) -1 : (byte) 55;
                            break;
                        case 80618:
                            b10 = !str3.equals("QX1") ? (byte) -1 : (byte) 56;
                            break;
                        case 88274:
                            b10 = !str3.equals("Z80") ? (byte) -1 : (byte) 57;
                            break;
                        case 98846:
                            b10 = !str3.equals("cv1") ? (byte) -1 : (byte) 58;
                            break;
                        case 98848:
                            b10 = !str3.equals("cv3") ? (byte) -1 : (byte) 59;
                            break;
                        case 99329:
                            b10 = !str3.equals("deb") ? (byte) -1 : (byte) 60;
                            break;
                        case 101481:
                            b10 = !str3.equals("flo") ? (byte) -1 : (byte) 61;
                            break;
                        case 1513190:
                            b10 = !str3.equals("1601") ? (byte) -1 : (byte) 62;
                            break;
                        case 1514184:
                            b10 = !str3.equals("1713") ? (byte) -1 : Utf8.REPLACEMENT_BYTE;
                            break;
                        case 1514185:
                            b10 = !str3.equals("1714") ? (byte) -1 : (byte) 64;
                            break;
                        case 2133089:
                            b10 = !str3.equals("F01H") ? (byte) -1 : (byte) 65;
                            break;
                        case 2133091:
                            b10 = !str3.equals("F01J") ? (byte) -1 : (byte) 66;
                            break;
                        case 2133120:
                            b10 = !str3.equals("F02H") ? (byte) -1 : (byte) 67;
                            break;
                        case 2133151:
                            b10 = !str3.equals("F03H") ? (byte) -1 : (byte) 68;
                            break;
                        case 2133182:
                            b10 = !str3.equals("F04H") ? (byte) -1 : (byte) 69;
                            break;
                        case 2133184:
                            b10 = !str3.equals("F04J") ? (byte) -1 : (byte) 70;
                            break;
                        case 2436959:
                            b10 = !str3.equals("P681") ? (byte) -1 : (byte) 71;
                            break;
                        case 2463773:
                            b10 = !str3.equals("Q350") ? (byte) -1 : (byte) 72;
                            break;
                        case 2464648:
                            b10 = !str3.equals("Q427") ? (byte) -1 : (byte) 73;
                            break;
                        case 2689555:
                            b10 = !str3.equals("XE2X") ? (byte) -1 : (byte) 74;
                            break;
                        case 3154429:
                            b10 = !str3.equals("fugu") ? (byte) -1 : (byte) 75;
                            break;
                        case 3284551:
                            b10 = !str3.equals("kate") ? (byte) -1 : (byte) 76;
                            break;
                        case 3351335:
                            b10 = !str3.equals("mido") ? (byte) -1 : (byte) 77;
                            break;
                        case 3386211:
                            b10 = !str3.equals("p212") ? (byte) -1 : (byte) 78;
                            break;
                        case 41325051:
                            b10 = !str3.equals("MEIZU_M5") ? (byte) -1 : (byte) 79;
                            break;
                        case 51349633:
                            b10 = !str3.equals("601LV") ? (byte) -1 : (byte) 80;
                            break;
                        case 51350594:
                            b10 = !str3.equals("602LV") ? (byte) -1 : (byte) 81;
                            break;
                        case 55178625:
                            b10 = !str3.equals("Aura_Note_2") ? (byte) -1 : (byte) 82;
                            break;
                        case 61542055:
                            b10 = !str3.equals("A1601") ? (byte) -1 : (byte) 83;
                            break;
                        case 65355429:
                            b10 = !str3.equals("E5643") ? (byte) -1 : (byte) 84;
                            break;
                        case 66214468:
                            b10 = !str3.equals("F3111") ? (byte) -1 : (byte) 85;
                            break;
                        case 66214470:
                            b10 = !str3.equals("F3113") ? (byte) -1 : (byte) 86;
                            break;
                        case 66214473:
                            b10 = !str3.equals("F3116") ? (byte) -1 : (byte) 87;
                            break;
                        case 66215429:
                            b10 = !str3.equals("F3211") ? (byte) -1 : (byte) 88;
                            break;
                        case 66215431:
                            b10 = !str3.equals("F3213") ? (byte) -1 : (byte) 89;
                            break;
                        case 66215433:
                            b10 = !str3.equals("F3215") ? (byte) -1 : (byte) 90;
                            break;
                        case 66216390:
                            b10 = !str3.equals("F3311") ? (byte) -1 : (byte) 91;
                            break;
                        case 76402249:
                            b10 = !str3.equals("PRO7S") ? (byte) -1 : (byte) 92;
                            break;
                        case 76404105:
                            b10 = !str3.equals("Q4260") ? (byte) -1 : (byte) 93;
                            break;
                        case 76404911:
                            b10 = !str3.equals("Q4310") ? (byte) -1 : (byte) 94;
                            break;
                        case 80963634:
                            b10 = !str3.equals("V23GB") ? (byte) -1 : (byte) 95;
                            break;
                        case 82882791:
                            b10 = !str3.equals("X3_HK") ? (byte) -1 : (byte) 96;
                            break;
                        case 98715550:
                            b10 = !str3.equals("i9031") ? (byte) -1 : (byte) 97;
                            break;
                        case 101370885:
                            b10 = !str3.equals("l5460") ? (byte) -1 : (byte) 98;
                            break;
                        case 102844228:
                            b10 = !str3.equals("le_x6") ? (byte) -1 : (byte) 99;
                            break;
                        case 165221241:
                            b10 = !str3.equals("A2016a40") ? (byte) -1 : (byte) 100;
                            break;
                        case 182191441:
                            b10 = !str3.equals("CPY83_I00") ? (byte) -1 : (byte) 101;
                            break;
                        case 245388979:
                            b10 = !str3.equals("marino_f") ? (byte) -1 : (byte) 102;
                            break;
                        case 287431619:
                            b10 = !str3.equals("griffin") ? (byte) -1 : (byte) 103;
                            break;
                        case 307593612:
                            b10 = !str3.equals("A7010a48") ? (byte) -1 : (byte) 104;
                            break;
                        case 308517133:
                            b10 = !str3.equals("A7020a48") ? (byte) -1 : (byte) 105;
                            break;
                        case 316215098:
                            b10 = !str3.equals("TB3-730F") ? (byte) -1 : (byte) 106;
                            break;
                        case 316215116:
                            b10 = !str3.equals("TB3-730X") ? (byte) -1 : (byte) 107;
                            break;
                        case 316246811:
                            b10 = !str3.equals("TB3-850F") ? (byte) -1 : (byte) 108;
                            break;
                        case 316246818:
                            b10 = !str3.equals("TB3-850M") ? (byte) -1 : (byte) 109;
                            break;
                        case 407160593:
                            b10 = !str3.equals("Pixi5-10_4G") ? (byte) -1 : (byte) 110;
                            break;
                        case 507412548:
                            b10 = !str3.equals("QM16XE_U") ? (byte) -1 : (byte) 111;
                            break;
                        case 793982701:
                            b10 = !str3.equals("GIONEE_WBL5708") ? (byte) -1 : (byte) 112;
                            break;
                        case 794038622:
                            b10 = !str3.equals("GIONEE_WBL7365") ? (byte) -1 : (byte) 113;
                            break;
                        case 794040393:
                            b10 = !str3.equals("GIONEE_WBL7519") ? (byte) -1 : (byte) 114;
                            break;
                        case 835649806:
                            b10 = !str3.equals("manning") ? (byte) -1 : (byte) 115;
                            break;
                        case 917340916:
                            b10 = !str3.equals("A7000plus") ? (byte) -1 : (byte) 116;
                            break;
                        case 958008161:
                            b10 = !str3.equals("j2xlteins") ? (byte) -1 : (byte) 117;
                            break;
                        case 1060579533:
                            b10 = !str3.equals("panell_d") ? (byte) -1 : (byte) 118;
                            break;
                        case 1150207623:
                            b10 = !str3.equals("LS-5017") ? (byte) -1 : (byte) 119;
                            break;
                        case 1176899427:
                            b10 = !str3.equals("itel_S41") ? (byte) -1 : (byte) 120;
                            break;
                        case 1280332038:
                            b10 = !str3.equals("hwALE-H") ? (byte) -1 : (byte) 121;
                            break;
                        case 1306947716:
                            b10 = !str3.equals("EverStar_S") ? (byte) -1 : (byte) 122;
                            break;
                        case 1349174697:
                            b10 = !str3.equals("htc_e56ml_dtul") ? (byte) -1 : (byte) 123;
                            break;
                        case 1522194893:
                            b10 = !str3.equals("woods_f") ? (byte) -1 : (byte) 124;
                            break;
                        case 1691543273:
                            b10 = !str3.equals("CPH1609") ? (byte) -1 : (byte) 125;
                            break;
                        case 1691544261:
                            b10 = !str3.equals("CPH1715") ? (byte) -1 : (byte) 126;
                            break;
                        case 1709443163:
                            b10 = !str3.equals("iball8735_9806") ? (byte) -1 : (byte) 127;
                            break;
                        case 1865889110:
                            b10 = !str3.equals("santoni") ? (byte) -1 : (byte) 128;
                            break;
                        case 1906253259:
                            b10 = !str3.equals("PB2-670M") ? (byte) -1 : (byte) 129;
                            break;
                        case 1977196784:
                            b10 = !str3.equals("Infinix-X572") ? (byte) -1 : (byte) 130;
                            break;
                        case 2006372676:
                            b10 = !str3.equals("BRAVIA_ATV3_4K") ? (byte) -1 : (byte) 131;
                            break;
                        case 2019281702:
                            b10 = !str3.equals("DM-01K") ? (byte) -1 : (byte) 132;
                            break;
                        case 2029784656:
                            b10 = !str3.equals("HWBLN-H") ? (byte) -1 : (byte) 133;
                            break;
                        case 2030379515:
                            b10 = !str3.equals("HWCAM-H") ? (byte) -1 : (byte) 134;
                            break;
                        case 2033393791:
                            b10 = !str3.equals("ASUS_X00AD_2") ? (byte) -1 : (byte) 135;
                            break;
                        case 2047190025:
                            b10 = !str3.equals("ELUGA_Note") ? (byte) -1 : (byte) 136;
                            break;
                        case 2047252157:
                            b10 = !str3.equals("ELUGA_Prim") ? (byte) -1 : (byte) 137;
                            break;
                        case 2048319463:
                            b10 = !str3.equals("HWVNS-H") ? (byte) -1 : (byte) 138;
                            break;
                        case 2048855701:
                            b10 = !str3.equals("HWWAS-H") ? (byte) -1 : (byte) 139;
                            break;
                        default:
                            b10 = -1;
                            break;
                    }
                    switch (b10) {
                        default:
                            str.hashCode();
                            if (!str.equals("JSN-L21")) {
                            }
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                        case 49:
                        case 50:
                        case 51:
                        case 52:
                        case 53:
                        case 54:
                        case 55:
                        case 56:
                        case 57:
                        case 58:
                        case 59:
                        case 60:
                        case 61:
                        case 62:
                        case 63:
                        case 64:
                        case 65:
                        case 66:
                        case 67:
                        case TokenParametersOuterClass$TokenParameters.IGNITEPACKAGENAME_FIELD_NUMBER /* 68 */:
                        case TokenParametersOuterClass$TokenParameters.CHILDMODE_FIELD_NUMBER /* 69 */:
                        case TokenParametersOuterClass$TokenParameters.COPPAAPPLIES_FIELD_NUMBER /* 70 */:
                        case 71:
                        case TokenParametersOuterClass$TokenParameters.MEDIAMUTED_FIELD_NUMBER /* 72 */:
                        case TokenParametersOuterClass$TokenParameters.APPSETID_FIELD_NUMBER /* 73 */:
                        case TokenParametersOuterClass$TokenParameters.ENCRYPTEDTOPICS_FIELD_NUMBER /* 74 */:
                        case 75:
                        case TokenParametersOuterClass$TokenParameters.ADSERVICESVERSION_FIELD_NUMBER /* 76 */:
                        case 77:
                        case 78:
                        case 79:
                        case 80:
                        case 81:
                        case 82:
                        case 83:
                        case 84:
                        case 85:
                        case 86:
                        case 87:
                        case 88:
                        case 89:
                        case JavaUtils.Constants.TABLET_HEIGHT_DP /* 90 */:
                        case 91:
                        case 92:
                        case 93:
                        case MBSupportMuteAdType.REWARD_VIDEO /* 94 */:
                        case 95:
                        case 96:
                        case 97:
                        case Predictor.GetBidMachineWinRateRequest.BID_PRICE_FIELD_NUMBER /* 98 */:
                        case Predictor.GetBidMachineWinRateRequest.WINRATE_MODEL_NAME_FIELD_NUMBER /* 99 */:
                        case 100:
                        case 101:
                        case 102:
                        case 103:
                        case 104:
                        case 105:
                        case 106:
                        case ERROR_REASON_WAS_EXPIRED_VALUE:
                        case 108:
                        case 109:
                        case 110:
                        case 111:
                        case 112:
                        case ASSET_RESPONSE_DATA_ERROR_VALUE:
                        case ASSET_WRITE_ERROR_VALUE:
                        case INVALID_INDEX_URL_VALUE:
                        case 116:
                        case ASSET_FAILED_STATUS_CODE_VALUE:
                        case PROTOBUF_SERIALIZATION_ERROR_VALUE:
                        case JSON_ENCODE_ERROR_VALUE:
                        case MenuKt.InTransitionDuration /* 120 */:
                        case TPAT_ERROR_VALUE:
                        case INVALID_ADS_ENDPOINT_VALUE:
                        case INVALID_RI_ENDPOINT_VALUE:
                        case 124:
                        case INVALID_METRICS_ENDPOINT_VALUE:
                        case 126:
                        case 127:
                        case 128:
                        case 129:
                        case 130:
                        case MRAID_JS_WRITE_FAILED_VALUE:
                        case OMSDK_DOWNLOAD_JS_ERROR_VALUE:
                        case OMSDK_JS_WRITE_FAILED_VALUE:
                        case 134:
                        case 135:
                        case PRIVACY_URL_ERROR_VALUE:
                        case TPAT_RETRY_FAILED_VALUE:
                        case 138:
                        case 139:
                            return true;
                    }
                }
                break;
        }
        return true;
    }

    private static Point b1(MediaCodecInfo mediaCodecInfo, Format format) {
        int i10 = format.f21104s;
        int i11 = format.f21103r;
        boolean z10 = i10 > i11;
        int i12 = z10 ? i10 : i11;
        if (z10) {
            i10 = i11;
        }
        float f10 = i10 / i12;
        for (int i13 : f25411q1) {
            int i14 = (int) (i13 * f10);
            if (i13 <= i12 || i14 <= i10) {
                break;
            }
            if (Util.f25287a >= 21) {
                int i15 = z10 ? i14 : i13;
                if (!z10) {
                    i13 = i14;
                }
                Point pointAlignVideoSizeV21 = mediaCodecInfo.alignVideoSizeV21(i15, i13);
                if (mediaCodecInfo.isVideoSizeAndRateSupportedV21(pointAlignVideoSizeV21.x, pointAlignVideoSizeV21.y, format.f21105t)) {
                    return pointAlignVideoSizeV21;
                }
            } else {
                try {
                    int iCeilDivide = Util.ceilDivide(i13, 16) * 16;
                    int iCeilDivide2 = Util.ceilDivide(i14, 16) * 16;
                    if (iCeilDivide * iCeilDivide2 <= MediaCodecUtil.maxH264DecodableFrameSize()) {
                        int i16 = z10 ? iCeilDivide2 : iCeilDivide;
                        if (!z10) {
                            iCeilDivide = iCeilDivide2;
                        }
                        return new Point(i16, iCeilDivide);
                    }
                } catch (MediaCodecUtil.DecoderQueryException unused) {
                }
            }
        }
        return null;
    }

    private static List d1(Context context, com.google.android.exoplayer2.mediacodec.m mVar, Format format, boolean z10, boolean z11) throws MediaCodecUtil.DecoderQueryException {
        String str = format.f21098m;
        if (str == null) {
            return ImmutableList.of();
        }
        List<MediaCodecInfo> decoderInfos = mVar.getDecoderInfos(str, z10, z11);
        String alternativeCodecMimeType = MediaCodecUtil.getAlternativeCodecMimeType(format);
        if (alternativeCodecMimeType == null) {
            return ImmutableList.copyOf((Collection) decoderInfos);
        }
        List<MediaCodecInfo> decoderInfos2 = mVar.getDecoderInfos(alternativeCodecMimeType, z10, z11);
        return (Util.f25287a < 26 || !MimeTypes.VIDEO_DOLBY_VISION.equals(format.f21098m) || decoderInfos2.isEmpty() || Api26.doesDisplaySupportDolbyVision(context)) ? ImmutableList.builder().addAll((Iterable<Object>) decoderInfos).addAll((Iterable<Object>) decoderInfos2).build() : ImmutableList.copyOf((Collection) decoderInfos2);
    }

    protected static int e1(MediaCodecInfo mediaCodecInfo, Format format) {
        if (format.f21099n == -1) {
            return getCodecMaxInputSize(mediaCodecInfo, format);
        }
        int size = format.f21100o.size();
        int length = 0;
        for (int i10 = 0; i10 < size; i10++) {
            length += ((byte[]) format.f21100o.get(i10)).length;
        }
        return format.f21099n + length;
    }

    private static int f1(int i10, int i11) {
        return (i10 * 3) / (i11 * 2);
    }

    public static int getCodecMaxInputSize(MediaCodecInfo mediaCodecInfo, Format format) {
        int iIntValue;
        int i10 = format.f21103r;
        int i11 = format.f21104s;
        if (i10 == -1 || i11 == -1) {
            return -1;
        }
        String str = format.f21098m;
        if (MimeTypes.VIDEO_DOLBY_VISION.equals(str)) {
            Pair<Integer, Integer> codecProfileAndLevel = MediaCodecUtil.getCodecProfileAndLevel(format);
            str = (codecProfileAndLevel == null || !((iIntValue = ((Integer) codecProfileAndLevel.first).intValue()) == 512 || iIntValue == 1 || iIntValue == 2)) ? "video/hevc" : "video/avc";
        }
        str.hashCode();
        switch (str) {
            case "video/3gpp":
            case "video/av01":
            case "video/mp4v-es":
            case "video/x-vnd.on2.vp8":
                return f1(i10 * i11, 2);
            case "video/hevc":
                return Math.max(2097152, f1(i10 * i11, 2));
            case "video/avc":
                String str2 = Util.f25290d;
                if ("BRAVIA 4K 2015".equals(str2) || ("Amazon".equals(Util.f25289c) && ("KFSOWI".equals(str2) || ("AFTS".equals(str2) && mediaCodecInfo.f23013g)))) {
                    return -1;
                }
                return f1(Util.ceilDivide(i10, 16) * Util.ceilDivide(i11, 16) * 256, 2);
            case "video/x-vnd.on2.vp9":
                return f1(i10 * i11, 4);
            default:
                return -1;
        }
    }

    private static boolean h1(long j10) {
        return j10 < -30000;
    }

    private static boolean i1(long j10) {
        return j10 < -500000;
    }

    private void k1() {
        if (this.f25414a1 > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.J0.droppedFrames(this.f25414a1, jElapsedRealtime - this.Z0);
            this.f25414a1 = 0;
            this.Z0 = jElapsedRealtime;
        }
    }

    private void m1() {
        int i10 = this.f25420g1;
        if (i10 != 0) {
            this.J0.reportVideoFrameProcessingOffset(this.f25419f1, i10);
            this.f25419f1 = 0L;
            this.f25420g1 = 0;
        }
    }

    private void n1() {
        int i10 = this.f25421h1;
        if (i10 == -1 && this.f25422i1 == -1) {
            return;
        }
        r rVar = this.f25425l1;
        if (rVar != null && rVar.f25533a == i10 && rVar.f25534b == this.f25422i1 && rVar.f25535c == this.f25423j1 && rVar.f25536e == this.f25424k1) {
            return;
        }
        r rVar2 = new r(this.f25421h1, this.f25422i1, this.f25423j1, this.f25424k1);
        this.f25425l1 = rVar2;
        this.J0.videoSizeChanged(rVar2);
    }

    private void o1() {
        if (this.S0) {
            this.J0.renderedFirstFrame(this.Q0);
        }
    }

    private void p1() {
        r rVar = this.f25425l1;
        if (rVar != null) {
            this.J0.videoSizeChanged(rVar);
        }
    }

    private void q1(long j10, long j11, Format format) {
        d dVar = this.f25429p1;
        if (dVar != null) {
            dVar.onVideoFrameAboutToBeRendered(j10, j11, format, U());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s1() {
        G0();
    }

    private void t1() {
        Surface surface = this.Q0;
        PlaceholderSurface placeholderSurface = this.R0;
        if (surface == placeholderSurface) {
            this.Q0 = null;
        }
        placeholderSurface.release();
        this.R0 = null;
    }

    private static void w1(MediaCodecAdapter mediaCodecAdapter, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("hdr10-plus-info", bArr);
        mediaCodecAdapter.setParameters(bundle);
    }

    private void x1() {
        this.Y0 = this.K0 > 0 ? SystemClock.elapsedRealtime() + this.K0 : -9223372036854775807L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.google.android.exoplayer2.video.VideoFrameReleaseHelper] */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.google.android.exoplayer2.f, com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.video.MediaCodecVideoRenderer] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [android.view.Surface] */
    /* JADX WARN: Type inference failed for: r5v6, types: [com.google.android.exoplayer2.video.PlaceholderSurface] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void y1(Object obj) throws ExoPlaybackException {
        ?? NewInstanceV17 = obj instanceof Surface ? (Surface) obj : 0;
        if (NewInstanceV17 == 0) {
            PlaceholderSurface placeholderSurface = this.R0;
            if (placeholderSurface != null) {
                NewInstanceV17 = placeholderSurface;
            } else {
                MediaCodecInfo mediaCodecInfoR = R();
                if (mediaCodecInfoR != null && D1(mediaCodecInfoR)) {
                    NewInstanceV17 = PlaceholderSurface.newInstanceV17(this.H0, mediaCodecInfoR.f23013g);
                    this.R0 = NewInstanceV17;
                }
            }
        }
        if (this.Q0 == NewInstanceV17) {
            if (NewInstanceV17 == 0 || NewInstanceV17 == this.R0) {
                return;
            }
            p1();
            o1();
            return;
        }
        this.Q0 = NewInstanceV17;
        this.I0.onSurfaceChanged(NewInstanceV17);
        this.S0 = false;
        int state = getState();
        MediaCodecAdapter mediaCodecAdapterQ = Q();
        if (mediaCodecAdapterQ != null) {
            if (Util.f25287a < 23 || NewInstanceV17 == 0 || this.O0) {
                y0();
                i0();
            } else {
                z1(mediaCodecAdapterQ, NewInstanceV17);
            }
        }
        if (NewInstanceV17 == 0 || NewInstanceV17 == this.R0) {
            V0();
            U0();
            return;
        }
        p1();
        U0();
        if (state == 2) {
            x1();
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void A0() {
        super.A0();
        this.f25416c1 = 0;
    }

    protected boolean A1(long j10, long j11, boolean z10) {
        return i1(j10) && !z10;
    }

    protected boolean B1(long j10, long j11, boolean z10) {
        return h1(j10) && !z10;
    }

    protected boolean C1(long j10, long j11) {
        return h1(j10) && j11 > 100000;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected MediaCodecDecoderException E(Throwable th, MediaCodecInfo mediaCodecInfo) {
        return new MediaCodecVideoDecoderException(th, mediaCodecInfo, this.Q0);
    }

    protected void E1(MediaCodecAdapter mediaCodecAdapter, int i10, long j10) {
        TraceUtil.beginSection("skipVideoBuffer");
        mediaCodecAdapter.releaseOutputBuffer(i10, false);
        TraceUtil.endSection();
        this.C0.f77381f++;
    }

    protected void F1(int i10, int i11) {
        k2.e eVar = this.C0;
        eVar.f77383h += i10;
        int i12 = i10 + i11;
        eVar.f77382g += i12;
        this.f25414a1 += i12;
        int i13 = this.f25415b1 + i12;
        this.f25415b1 = i13;
        eVar.f77384i = Math.max(i13, eVar.f77384i);
        int i14 = this.L0;
        if (i14 <= 0 || this.f25414a1 < i14) {
            return;
        }
        k1();
    }

    protected void G1(long j10) {
        this.C0.addVideoFrameProcessingOffset(j10);
        this.f25419f1 += j10;
        this.f25420g1++;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected boolean K0(MediaCodecInfo mediaCodecInfo) {
        return this.Q0 != null || D1(mediaCodecInfo);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected int N0(com.google.android.exoplayer2.mediacodec.m mVar, Format format) throws MediaCodecUtil.DecoderQueryException {
        boolean z10;
        int i10 = 0;
        if (!com.google.android.exoplayer2.util.MimeTypes.isVideo(format.f21098m)) {
            return RendererCapabilities.create(0);
        }
        boolean z11 = format.f21101p != null;
        List listD1 = d1(this.H0, mVar, format, z11, false);
        if (z11 && listD1.isEmpty()) {
            listD1 = d1(this.H0, mVar, format, false, false);
        }
        if (listD1.isEmpty()) {
            return RendererCapabilities.create(1);
        }
        if (!MediaCodecRenderer.O0(format)) {
            return RendererCapabilities.create(2);
        }
        MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) listD1.get(0);
        boolean zIsFormatSupported = mediaCodecInfo.isFormatSupported(format);
        if (zIsFormatSupported) {
            z10 = true;
        } else {
            for (int i11 = 1; i11 < listD1.size(); i11++) {
                MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) listD1.get(i11);
                if (mediaCodecInfo2.isFormatSupported(format)) {
                    z10 = false;
                    zIsFormatSupported = true;
                    mediaCodecInfo = mediaCodecInfo2;
                    break;
                }
            }
            z10 = true;
        }
        int i12 = zIsFormatSupported ? 4 : 3;
        int i13 = mediaCodecInfo.isSeamlessAdaptationSupported(format) ? 16 : 8;
        int i14 = mediaCodecInfo.f23014h ? 64 : 0;
        int i15 = z10 ? 128 : 0;
        if (Util.f25287a >= 26 && MimeTypes.VIDEO_DOLBY_VISION.equals(format.f21098m) && !Api26.doesDisplaySupportDolbyVision(this.H0)) {
            i15 = 256;
        }
        if (zIsFormatSupported) {
            List listD12 = d1(this.H0, mVar, format, z11, true);
            if (!listD12.isEmpty()) {
                MediaCodecInfo mediaCodecInfo3 = MediaCodecUtil.getDecoderInfosSortedByFormatSupport(listD12, format).get(0);
                if (mediaCodecInfo3.isFormatSupported(format) && mediaCodecInfo3.isSeamlessAdaptationSupported(format)) {
                    i10 = 32;
                }
            }
        }
        return RendererCapabilities.create(i12, i13, i10, i14, i15);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected boolean S() {
        return this.f25426m1 && Util.f25287a < 23;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected float T(float f10, Format format, Format[] formatArr) {
        float fMax = -1.0f;
        for (Format format2 : formatArr) {
            float f11 = format2.f21105t;
            if (f11 != -1.0f) {
                fMax = Math.max(fMax, f11);
            }
        }
        if (fMax == -1.0f) {
            return -1.0f;
        }
        return fMax * f10;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected List V(com.google.android.exoplayer2.mediacodec.m mVar, Format format, boolean z10) {
        return MediaCodecUtil.getDecoderInfosSortedByFormatSupport(d1(this.H0, mVar, format, z10, this.f25426m1), format);
    }

    protected boolean W0(String str) {
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (MediaCodecVideoRenderer.class) {
            try {
                if (!f25412r1) {
                    f25413s1 = a1();
                    f25412r1 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f25413s1;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected MediaCodecAdapter.Configuration X(MediaCodecInfo mediaCodecInfo, Format format, MediaCrypto mediaCrypto, float f10) {
        PlaceholderSurface placeholderSurface = this.R0;
        if (placeholderSurface != null && placeholderSurface.f25437a != mediaCodecInfo.f23013g) {
            t1();
        }
        String str = mediaCodecInfo.f23009c;
        a aVarC1 = c1(mediaCodecInfo, format, g());
        this.N0 = aVarC1;
        MediaFormat mediaFormatG1 = g1(format, str, aVarC1, f10, this.M0, this.f25426m1 ? this.f25427n1 : 0);
        if (this.Q0 == null) {
            if (!D1(mediaCodecInfo)) {
                throw new IllegalStateException();
            }
            if (this.R0 == null) {
                this.R0 = PlaceholderSurface.newInstanceV17(this.H0, mediaCodecInfo.f23013g);
            }
            this.Q0 = this.R0;
        }
        return MediaCodecAdapter.Configuration.createForVideoDecoding(mediaCodecInfo, mediaFormatG1, format, this.Q0, mediaCrypto);
    }

    protected void Z0(MediaCodecAdapter mediaCodecAdapter, int i10, long j10) {
        TraceUtil.beginSection("dropVideoBuffer");
        mediaCodecAdapter.releaseOutputBuffer(i10, false);
        TraceUtil.endSection();
        F1(0, 1);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void a0(DecoderInputBuffer decoderInputBuffer) {
        if (this.P0) {
            ByteBuffer byteBuffer = (ByteBuffer) Assertions.checkNotNull(decoderInputBuffer.f21781g);
            if (byteBuffer.remaining() >= 7) {
                byte b10 = byteBuffer.get();
                short s10 = byteBuffer.getShort();
                short s11 = byteBuffer.getShort();
                byte b11 = byteBuffer.get();
                byte b12 = byteBuffer.get();
                byteBuffer.position(0);
                if (b10 == -75 && s10 == 60 && s11 == 1 && b11 == 4) {
                    if (b12 == 0 || b12 == 1) {
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr);
                        byteBuffer.position(0);
                        w1(Q(), bArr);
                    }
                }
            }
        }
    }

    protected a c1(MediaCodecInfo mediaCodecInfo, Format format, Format[] formatArr) {
        int codecMaxInputSize;
        int iMax = format.f21103r;
        int iMax2 = format.f21104s;
        int iE1 = e1(mediaCodecInfo, format);
        if (formatArr.length == 1) {
            if (iE1 != -1 && (codecMaxInputSize = getCodecMaxInputSize(mediaCodecInfo, format)) != -1) {
                iE1 = Math.min((int) (iE1 * 1.5f), codecMaxInputSize);
            }
            return new a(iMax, iMax2, iE1);
        }
        int length = formatArr.length;
        boolean z10 = false;
        for (int i10 = 0; i10 < length; i10++) {
            Format formatBuild = formatArr[i10];
            if (format.f21110y != null && formatBuild.f21110y == null) {
                formatBuild = formatBuild.buildUpon().setColorInfo(format.f21110y).build();
            }
            if (mediaCodecInfo.canReuseCodec(format, formatBuild).f77393d != 0) {
                int i11 = formatBuild.f21103r;
                z10 |= i11 == -1 || formatBuild.f21104s == -1;
                iMax = Math.max(iMax, i11);
                iMax2 = Math.max(iMax2, formatBuild.f21104s);
                iE1 = Math.max(iE1, e1(mediaCodecInfo, formatBuild));
            }
        }
        if (z10) {
            Log.w("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + iMax + "x" + iMax2);
            Point pointB1 = b1(mediaCodecInfo, format);
            if (pointB1 != null) {
                iMax = Math.max(iMax, pointB1.x);
                iMax2 = Math.max(iMax2, pointB1.y);
                iE1 = Math.max(iE1, getCodecMaxInputSize(mediaCodecInfo, format.buildUpon().setWidth(iMax).setHeight(iMax2).build()));
                Log.w("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + iMax + "x" + iMax2);
            }
        }
        return new a(iMax, iMax2, iE1);
    }

    protected MediaFormat g1(Format format, String str, a aVar, float f10, boolean z10, int i10) {
        Pair<Integer, Integer> codecProfileAndLevel;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", format.f21103r);
        mediaFormat.setInteger("height", format.f21104s);
        MediaFormatUtil.setCsdBuffers(mediaFormat, format.f21100o);
        MediaFormatUtil.maybeSetFloat(mediaFormat, "frame-rate", format.f21105t);
        MediaFormatUtil.maybeSetInteger(mediaFormat, "rotation-degrees", format.f21106u);
        MediaFormatUtil.maybeSetColorInfo(mediaFormat, format.f21110y);
        if (MimeTypes.VIDEO_DOLBY_VISION.equals(format.f21098m) && (codecProfileAndLevel = MediaCodecUtil.getCodecProfileAndLevel(format)) != null) {
            MediaFormatUtil.maybeSetInteger(mediaFormat, Scopes.PROFILE, ((Integer) codecProfileAndLevel.first).intValue());
        }
        mediaFormat.setInteger("max-width", aVar.f25430a);
        mediaFormat.setInteger("max-height", aVar.f25431b);
        MediaFormatUtil.maybeSetInteger(mediaFormat, "max-input-size", aVar.f25432c);
        if (Util.f25287a >= 23) {
            mediaFormat.setInteger(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, 0);
            if (f10 != -1.0f) {
                mediaFormat.setFloat("operating-rate", f10);
            }
        }
        if (z10) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i10 != 0) {
            X0(mediaFormat, i10);
        }
        return mediaFormat;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.f, com.google.android.exoplayer2.h3, com.google.android.exoplayer2.RendererCapabilities
    public String getName() {
        return "MediaCodecVideoRenderer";
    }

    @Override // com.google.android.exoplayer2.f, com.google.android.exoplayer2.h3, com.google.android.exoplayer2.d3.b
    public void handleMessage(int i10, @Nullable Object obj) throws ExoPlaybackException {
        if (i10 == 1) {
            y1(obj);
            return;
        }
        if (i10 == 7) {
            this.f25429p1 = (d) obj;
            return;
        }
        if (i10 == 10) {
            int iIntValue = ((Integer) obj).intValue();
            if (this.f25427n1 != iIntValue) {
                this.f25427n1 = iIntValue;
                if (this.f25426m1) {
                    y0();
                    return;
                }
                return;
            }
            return;
        }
        if (i10 != 4) {
            if (i10 != 5) {
                super.handleMessage(i10, obj);
                return;
            } else {
                this.I0.setChangeFrameRateStrategy(((Integer) obj).intValue());
                return;
            }
        }
        this.T0 = ((Integer) obj).intValue();
        MediaCodecAdapter mediaCodecAdapterQ = Q();
        if (mediaCodecAdapterQ != null) {
            mediaCodecAdapterQ.setVideoScalingMode(this.T0);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.f
    protected void i() {
        V0();
        U0();
        this.S0 = false;
        this.f25428o1 = null;
        try {
            super.i();
        } finally {
            this.J0.disabled(this.C0);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.f, com.google.android.exoplayer2.h3
    public boolean isReady() {
        PlaceholderSurface placeholderSurface;
        if (super.isReady() && (this.U0 || (((placeholderSurface = this.R0) != null && this.Q0 == placeholderSurface) || Q() == null || this.f25426m1))) {
            this.Y0 = -9223372036854775807L;
            return true;
        }
        if (this.Y0 == -9223372036854775807L) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.Y0) {
            return true;
        }
        this.Y0 = -9223372036854775807L;
        return false;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.f
    protected void j(boolean z10, boolean z11) {
        super.j(z10, z11);
        boolean z12 = c().f22959a;
        Assertions.checkState((z12 && this.f25427n1 == 0) ? false : true);
        if (this.f25426m1 != z12) {
            this.f25426m1 = z12;
            y0();
        }
        this.J0.enabled(this.C0);
        this.V0 = z11;
        this.W0 = false;
    }

    protected boolean j1(long j10, boolean z10) throws ExoPlaybackException {
        int iR = r(j10);
        if (iR == 0) {
            return false;
        }
        if (z10) {
            k2.e eVar = this.C0;
            eVar.f77379d += iR;
            eVar.f77381f += this.f25416c1;
        } else {
            this.C0.f77385j++;
            F1(iR, this.f25416c1);
        }
        N();
        return true;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.f
    protected void k(long j10, boolean z10) throws ExoPlaybackException {
        super.k(j10, z10);
        U0();
        this.I0.onPositionReset();
        this.f25417d1 = -9223372036854775807L;
        this.X0 = -9223372036854775807L;
        this.f25415b1 = 0;
        if (z10) {
            x1();
        } else {
            this.Y0 = -9223372036854775807L;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void k0(Exception exc) {
        Log.e("MediaCodecVideoRenderer", "Video codec error", exc);
        this.J0.videoCodecError(exc);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.f
    protected void l() {
        try {
            super.l();
        } finally {
            if (this.R0 != null) {
                t1();
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void l0(String str, MediaCodecAdapter.Configuration configuration, long j10, long j11) {
        this.J0.decoderInitialized(str, j10, j11);
        this.O0 = W0(str);
        this.P0 = ((MediaCodecInfo) Assertions.checkNotNull(R())).isHdr10PlusOutOfBandMetadataSupported();
        if (Util.f25287a < 23 || !this.f25426m1) {
            return;
        }
        this.f25428o1 = new b((MediaCodecAdapter) Assertions.checkNotNull(Q()));
    }

    void l1() {
        this.W0 = true;
        if (this.U0) {
            return;
        }
        this.U0 = true;
        this.J0.renderedFirstFrame(this.Q0);
        this.S0 = true;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.f
    protected void m() {
        super.m();
        this.f25414a1 = 0;
        this.Z0 = SystemClock.elapsedRealtime();
        this.f25418e1 = SystemClock.elapsedRealtime() * 1000;
        this.f25419f1 = 0L;
        this.f25420g1 = 0;
        this.I0.onStarted();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void m0(String str) {
        this.J0.decoderReleased(str);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.f
    protected void n() {
        this.Y0 = -9223372036854775807L;
        k1();
        m1();
        this.I0.onStopped();
        super.n();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected k2.g n0(d2 d2Var) throws ExoPlaybackException {
        k2.g gVarN0 = super.n0(d2Var);
        this.J0.inputFormatChanged(d2Var.f21762b, gVarN0);
        return gVarN0;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void o0(Format format, MediaFormat mediaFormat) {
        MediaCodecAdapter mediaCodecAdapterQ = Q();
        if (mediaCodecAdapterQ != null) {
            mediaCodecAdapterQ.setVideoScalingMode(this.T0);
        }
        if (this.f25426m1) {
            this.f25421h1 = format.f21103r;
            this.f25422i1 = format.f21104s;
        } else {
            Assertions.checkNotNull(mediaFormat);
            boolean z10 = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            this.f25421h1 = z10 ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
            this.f25422i1 = z10 ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
        }
        float f10 = format.f21107v;
        this.f25424k1 = f10;
        if (Util.f25287a >= 21) {
            int i10 = format.f21106u;
            if (i10 == 90 || i10 == 270) {
                int i11 = this.f25421h1;
                this.f25421h1 = this.f25422i1;
                this.f25422i1 = i11;
                this.f25424k1 = 1.0f / f10;
            }
        } else {
            this.f25423j1 = format.f21106u;
        }
        this.I0.onFormatChanged(format.f21105t);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void q0(long j10) {
        super.q0(j10);
        if (this.f25426m1) {
            return;
        }
        this.f25416c1--;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void r0() {
        super.r0();
        U0();
    }

    protected void r1(long j10) {
        R0(j10);
        n1();
        this.C0.f77380e++;
        l1();
        q0(j10);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void s0(DecoderInputBuffer decoderInputBuffer) {
        boolean z10 = this.f25426m1;
        if (!z10) {
            this.f25416c1++;
        }
        if (Util.f25287a >= 23 || !z10) {
            return;
        }
        r1(decoderInputBuffer.f21780f);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.f, com.google.android.exoplayer2.h3
    public void setPlaybackSpeed(float f10, float f11) throws ExoPlaybackException {
        super.setPlaybackSpeed(f10, f11);
        this.I0.onPlaybackSpeed(f10);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected k2.g u(MediaCodecInfo mediaCodecInfo, Format format, Format format2) {
        k2.g gVarCanReuseCodec = mediaCodecInfo.canReuseCodec(format, format2);
        int i10 = gVarCanReuseCodec.f77394e;
        int i11 = format2.f21103r;
        a aVar = this.N0;
        if (i11 > aVar.f25430a || format2.f21104s > aVar.f25431b) {
            i10 |= 256;
        }
        if (e1(mediaCodecInfo, format2) > this.N0.f25432c) {
            i10 |= 64;
        }
        int i12 = i10;
        return new k2.g(mediaCodecInfo.f23007a, format, format2, i12 != 0 ? 0 : gVarCanReuseCodec.f77393d, i12);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected boolean u0(long j10, long j11, MediaCodecAdapter mediaCodecAdapter, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, Format format) {
        boolean z12;
        long j13;
        Assertions.checkNotNull(mediaCodecAdapter);
        if (this.X0 == -9223372036854775807L) {
            this.X0 = j10;
        }
        if (j12 != this.f25417d1) {
            this.I0.onNextFrame(j12);
            this.f25417d1 = j12;
        }
        long jY = Y();
        long j14 = j12 - jY;
        if (z10 && !z11) {
            E1(mediaCodecAdapter, i10, j14);
            return true;
        }
        double dZ = Z();
        boolean z13 = getState() == 2;
        long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
        long j15 = (long) ((j12 - j10) / dZ);
        if (z13) {
            j15 -= jElapsedRealtime - j11;
        }
        if (this.Q0 == this.R0) {
            if (!h1(j15)) {
                return false;
            }
            E1(mediaCodecAdapter, i10, j14);
            G1(j15);
            return true;
        }
        long j16 = jElapsedRealtime - this.f25418e1;
        if (this.W0 ? this.U0 : !(z13 || this.V0)) {
            j13 = j16;
            z12 = false;
        } else {
            z12 = true;
            j13 = j16;
        }
        if (this.Y0 == -9223372036854775807L && j10 >= jY && (z12 || (z13 && C1(j15, j13)))) {
            long jNanoTime = System.nanoTime();
            q1(j14, jNanoTime, format);
            if (Util.f25287a >= 21) {
                v1(mediaCodecAdapter, i10, j14, jNanoTime);
            } else {
                u1(mediaCodecAdapter, i10, j14);
            }
            G1(j15);
            return true;
        }
        if (z13 && j10 != this.X0) {
            long jNanoTime2 = System.nanoTime();
            long jAdjustReleaseTime = this.I0.adjustReleaseTime((j15 * 1000) + jNanoTime2);
            long j17 = (jAdjustReleaseTime - jNanoTime2) / 1000;
            boolean z14 = this.Y0 != -9223372036854775807L;
            if (A1(j17, j11, z11) && j1(j10, z14)) {
                return false;
            }
            if (B1(j17, j11, z11)) {
                if (z14) {
                    E1(mediaCodecAdapter, i10, j14);
                } else {
                    Z0(mediaCodecAdapter, i10, j14);
                }
                G1(j17);
                return true;
            }
            if (Util.f25287a >= 21) {
                if (j17 < ServiceProvider.SCAR_SIGNALS_FETCH_TIMEOUT) {
                    q1(j14, jAdjustReleaseTime, format);
                    v1(mediaCodecAdapter, i10, j14, jAdjustReleaseTime);
                    G1(j17);
                    return true;
                }
            } else if (j17 < WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS) {
                if (j17 > 11000) {
                    try {
                        Thread.sleep((j17 - WorkRequest.MIN_BACKOFF_MILLIS) / 1000);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        return false;
                    }
                }
                q1(j14, jAdjustReleaseTime, format);
                u1(mediaCodecAdapter, i10, j14);
                G1(j17);
                return true;
            }
        }
        return false;
    }

    protected void u1(MediaCodecAdapter mediaCodecAdapter, int i10, long j10) {
        n1();
        TraceUtil.beginSection("releaseOutputBuffer");
        mediaCodecAdapter.releaseOutputBuffer(i10, true);
        TraceUtil.endSection();
        this.f25418e1 = SystemClock.elapsedRealtime() * 1000;
        this.C0.f77380e++;
        this.f25415b1 = 0;
        l1();
    }

    protected void v1(MediaCodecAdapter mediaCodecAdapter, int i10, long j10, long j11) {
        n1();
        TraceUtil.beginSection("releaseOutputBuffer");
        mediaCodecAdapter.releaseOutputBuffer(i10, j11);
        TraceUtil.endSection();
        this.f25418e1 = SystemClock.elapsedRealtime() * 1000;
        this.C0.f77380e++;
        this.f25415b1 = 0;
        l1();
    }

    protected void z1(MediaCodecAdapter mediaCodecAdapter, Surface surface) {
        mediaCodecAdapter.setOutputSurface(surface);
    }

    public MediaCodecVideoRenderer(Context context, com.google.android.exoplayer2.mediacodec.m mVar, long j10) {
        this(context, mVar, j10, null, null, 0);
    }

    public MediaCodecVideoRenderer(Context context, com.google.android.exoplayer2.mediacodec.m mVar, long j10, @Nullable Handler handler, @Nullable p pVar, int i10) {
        this(context, MediaCodecAdapter.a.f23006a, mVar, j10, false, handler, pVar, i10, 30.0f);
    }

    public MediaCodecVideoRenderer(Context context, com.google.android.exoplayer2.mediacodec.m mVar, long j10, boolean z10, @Nullable Handler handler, @Nullable p pVar, int i10) {
        this(context, MediaCodecAdapter.a.f23006a, mVar, j10, z10, handler, pVar, i10, 30.0f);
    }

    public MediaCodecVideoRenderer(Context context, MediaCodecAdapter.a aVar, com.google.android.exoplayer2.mediacodec.m mVar, long j10, boolean z10, @Nullable Handler handler, @Nullable p pVar, int i10) {
        this(context, aVar, mVar, j10, z10, handler, pVar, i10, 30.0f);
    }

    public MediaCodecVideoRenderer(Context context, MediaCodecAdapter.a aVar, com.google.android.exoplayer2.mediacodec.m mVar, long j10, boolean z10, @Nullable Handler handler, @Nullable p pVar, int i10, float f10) {
        super(2, aVar, mVar, z10, f10);
        this.K0 = j10;
        this.L0 = i10;
        Context applicationContext = context.getApplicationContext();
        this.H0 = applicationContext;
        this.I0 = new VideoFrameReleaseHelper(applicationContext);
        this.J0 = new p.a(handler, pVar);
        this.M0 = Y0();
        this.Y0 = -9223372036854775807L;
        this.f25421h1 = -1;
        this.f25422i1 = -1;
        this.f25424k1 = -1.0f;
        this.T0 = 1;
        this.f25427n1 = 0;
        V0();
    }
}
