package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.extractor.ts.TsExtractor;
import com.amazon.aps.ads.Aps;
import com.amazon.aps.ads.ApsAd;
import com.amazon.aps.ads.ApsAdController;
import com.amazon.aps.ads.ApsAdRequest;
import com.amazon.aps.ads.ApsAdView;
import com.amazon.aps.ads.activity.ApsAdActivity;
import com.amazon.aps.ads.activity.ApsInterstitialActivity;
import com.amazon.aps.ads.listeners.ApsAdListener;
import com.amazon.aps.ads.listeners.ApsAdRequestListener;
import com.amazon.aps.ads.model.ApsAdFormat;
import com.amazon.aps.ads.model.ApsAdType;
import com.amazon.device.ads.AdRegistration;
import com.amazon.device.ads.AdType;
import com.amazon.device.ads.DTBActivity;
import com.amazon.device.ads.DTBAdActivity;
import com.amazon.device.ads.DTBAdBannerListener;
import com.amazon.device.ads.DTBAdBaseBannerListener;
import com.amazon.device.ads.DTBAdBaseInterstitialListener;
import com.amazon.device.ads.DTBAdCallback;
import com.amazon.device.ads.DTBAdExpandedListener;
import com.amazon.device.ads.DTBAdInterstitial;
import com.amazon.device.ads.DTBAdInterstitialListener;
import com.amazon.device.ads.DTBAdListener;
import com.amazon.device.ads.DTBAdLoader;
import com.amazon.device.ads.DTBAdRequest;
import com.amazon.device.ads.DTBAdResponse;
import com.amazon.device.ads.DTBAdSize;
import com.amazon.device.ads.DTBAdView;
import com.amazon.device.ads.DTBAdViewSupportClient;
import com.amazon.device.ads.DTBFetchFactory;
import com.amazon.device.ads.DTBFetchManager;
import com.amazon.device.ads.DTBInterstitialActivity;
import com.amazon.device.ads.DTBRenderer;
import com.ironsource.adqualitysdk.sdk.i.bg;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class bl extends bg {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f847 = 0;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static long f848 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f849 = 1;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char[] f850;

    class d extends ThreadPoolExecutor implements hf<ThreadPoolExecutor> {

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static int f882 = 26;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static int f883 = 0;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static int f884 = 1;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private ch f886;

        /* JADX WARN: Illegal instructions before constructor call */
        public d(ThreadPoolExecutor threadPoolExecutor, ch chVar) {
            int corePoolSize = threadPoolExecutor.getCorePoolSize();
            int maximumPoolSize = threadPoolExecutor.getMaximumPoolSize();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            super(corePoolSize, maximumPoolSize, threadPoolExecutor.getKeepAliveTime(timeUnit), timeUnit, threadPoolExecutor.getQueue());
            this.f886 = chVar;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private ThreadPoolExecutor m5544() {
            int i10 = f884 + 27;
            f883 = i10 % 128;
            if (i10 % 2 == 0) {
                return this;
            }
            throw null;
        }

        @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            f884 = (f883 + 75) % 128;
            bl.this.m5409(this, this.f886, m5545("\u0001\u0014￡\uffde\ufff0\u0001\u0010\u0011\uffff\u0001\u0014\u0001ￊ\u0001\uffff\u0005\u0012\u000e\u0001\uffef\u000e\u000b\u0010\u0011\uffff", TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 26, true, 5 - (ViewConfiguration.getEdgeSlop() >> 16), 126 - Color.red(0)).intern(), runnable);
            super.execute(runnable);
            f883 = (f884 + 85) % 128;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.hf
        /* JADX INFO: renamed from: ﾒ */
        public final /* synthetic */ ThreadPoolExecutor mo5358() {
            int i10 = f884 + 35;
            f883 = i10 % 128;
            if (i10 % 2 != 0) {
                m5544();
                throw null;
            }
            ThreadPoolExecutor threadPoolExecutorM5544 = m5544();
            f883 = (f884 + 51) % 128;
            return threadPoolExecutorM5544;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static String m5545(String str, int i10, boolean z10, int i11, int i12) {
            String str2;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (b.f640) {
                try {
                    char[] cArr2 = new char[i10];
                    b.f641 = 0;
                    while (true) {
                        int i13 = b.f641;
                        if (i13 >= i10) {
                            break;
                        }
                        b.f643 = cArr[i13];
                        cArr2[b.f641] = (char) (b.f643 + i12);
                        int i14 = b.f641;
                        cArr2[i14] = (char) (cArr2[i14] - f882);
                        b.f641 = i14 + 1;
                    }
                    if (i11 > 0) {
                        b.f642 = i11;
                        char[] cArr3 = new char[i10];
                        System.arraycopy(cArr2, 0, cArr3, 0, i10);
                        int i15 = b.f642;
                        System.arraycopy(cArr3, 0, cArr2, i10 - i15, i15);
                        int i16 = b.f642;
                        System.arraycopy(cArr3, i16, cArr2, 0, i10 - i16);
                    }
                    if (z10) {
                        char[] cArr4 = new char[i10];
                        b.f641 = 0;
                        while (true) {
                            int i17 = b.f641;
                            if (i17 >= i10) {
                                break;
                            }
                            cArr4[i17] = cArr2[(i10 - i17) - 1];
                            b.f641 = i17 + 1;
                        }
                        cArr2 = cArr4;
                    }
                    str2 = new String(cArr2);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return str2;
        }
    }

    static {
        char[] cArr = new char[1191];
        ByteBuffer.wrap("\u0000.2²e\u001d\u0097àÊ;ü¤/ôb\u0006\u0094\u009dÇsùÙ,¦_\n\u0000A2üeb\u0097\u00adÊ\u0007ü\u0091/ãb\\\u0094²Ç9ù\u0084,á_O\u0091Ö\u0000D2Ìer\u0097\u0089Ê\u0003ü\u008c/ùb^\u0094©Ç,ù\u0089»H\u0089ÜÞv,Íq*G¾\u0094ÚÙy/\u0084|\u001dBõ\u0097Çän*å\u007f\u0012M \u0092Îç\u001d5úz\u0007H¸\u009d}â\u007f0×\u0005)K²\u00988íW3â\u0000eV\u0092\u009b7èR\u0000D2Ìer\u0097\u0081Ê\u000eü\u008c/õbZ\u0094³Ç,ù\u0099,ü_I\u0091ÙÄ<ö©)ã\\l\u008eÙÁ>ó\u0089&\fYiKõya.ËÜp\u0081\u0097·\u0003dg)Äß9\u008c ²Hgz\u0014ÓÚX\u008f¯½\u001dbs\u0017 ÅG\u008aº¸\u0005mÀ\u0012ÂÀjõ\u0094»\u0007h\u0088\u001dêÃSðÜ¦5k\u008a\u0018ÿÎzóÏ¡?V\u009a\u0004/ÉeþÊ¬?Q¸\u0007\u000f4jùÏ\u0000D2Ìer\u0097\u0089Ê\u0004ü¹/ób\\\u0094©Ç.ù\u0099,ü_Y\u0000c2÷e]\u0097æÊ\u0001ü\u0095/ñbR\u0094¯Ç6ùÞ,ì_E\u0091ÎÄ9ö\u008b)å\\6\u008eÑÁ,ó\u0093&VYT\u008bü¾\u0002ð\u0099#\u0014VI\u0088Ã»Lí¹ \u001eSi\u0085ì¸I\u0000D2Ìer\u0097\u0089Ê\u0004ü±/þb\\\u0094¥Ç*ù\u0083,ü_I\u0091ÌÄ9ö\u0089)ì\u0000D2Ìer\u0097\u0089Ê\u0004ü´/ÿbI\u0094¤Ç=ù\u0082\u0000D2Ìer\u0097\u0089Ê\u0004üª/õbY\u0094µÇ=ù\u0083,ü¿/\u008d§Ú\u0019(âuoCÁ\u0090\u009eÝ0+Ûx\\Fõ\u0093\u0090à.Û^éÖ¾hL\u0093\u0011\u001e'´ôã¹WO\u00ad\u0002ä0pgÚ\u0095aÈ\u0086þ\u0012-v`Õ\u0096(Å±ûY.k]Â\u0093IÆ¾ô\f+b^±\u008cVÃ«ñ\u0014$Ñ[Ó\u0089{¼\u0085ò\u001e!\u0093TÙ\u008aN¹Úï \u0000D2Ìer\u0097\u0089Ê\u0004ü«/ùbR\u0094¥\u0000D2Ìer\u0097\u0089Ê\u0004ü®/ùbM\u0094·Ç\u000bù\u0085,ø_P\u0091×Ä\"ö\u009c)Ã\\t\u008eÙÁ-ó\u008e&\f\u0000D2Ìer\u0097\u008eÊ\u0005ü\u008c/ób@\u0094\u0086Ç9ù\u0093,ü_O\u0091ÊÄ)Ä\"öª¡\u0014Sè\u000ec8êë\u0095¦&Pë\u0003_=øè\u008f\u009b!U»\u0000D\u0000D2Ìer\u0097\u009aÊ\u0005ü\u0096/ôbM\u0094²Ç=ù\u0082<Í\u000eEYû«\u0000ö\u008dÀ3\u0013x^Ï¨'û´Å\u000b\u0010McÀ\u00adBø\u00adÊ\u0004\u0015g`ô²K\u0011t#ütB\u0086¹Û4í\u008a>Ásk\u0085\u0095Ö*è¡=ÖN~\u0080íÕ\u0012ç\u00948ÙM[\u009fôÐ\u001dâ¾7-HR\u0000Ó2[eå\u0097\u001eÊ\u0093ü-/fbÌ\u00942Ç\u0086ù\t,k_Ò\u0091]Ä´ö\u000b)~\\û\u008eNÁ¾ó\u001b&£Yî\u008bL¾£ð*#\u0089Vú\u0088E\u0000D2Ìer\u0097\u0089Ê\u0004ü»/ñbD\u0094¬Ç:ù\u0091,ë_K Ú\u0012REì·\u0017ê\u009aÜ#\u000fvBÆ´?ç¨Ù\n\fs\u007fÚ±jä§Ö\u0005\tj|ã®@á³Ó\f\u0000D2Ìer\u0097\u0089Ê\u0004ü±/þb\\\u0094¥Ç*ù\u0083,ü_I\u0091ÌÄ9ö\u0089)ì\\T\u008eÙÁ;ó\u0094&\u001dY~\u008bÍ¾2+\u0007\u0019\u008fN1¼ÊáG×÷\u0004ºI\u0018¿÷ì~ÒÝ\u0007®t\u0011\u0000T2Úe}\u0097©Ê\u000eü\u0099/÷bM\u0094²Ç\u0010ù\u0091,û_H\u0091õÄ1ö\u0098\u0000T2Úeu\u0097°Ê\u0005ü\u009b/åb\\\u0094¯Ç*ù£,í_R\u0091ÎÄ9ö\u008b)å\u0000A2èeC\u0097\u0081Ê\u000eü\u008c/õbZ\u0094³Ç,ù\u0099,ü_I\u0091ÙÄ<ö©)ã\\l\u008eÙÁ>ó\u0089&\fYi\u0000c2÷e]\u0097æÊ\u0001ü\u0095/ñbR\u0094¯Ç6ùÞ,é_P\u0091ËÄ~ö\u0089)ä\\k\u008e\u009eÁ)ó\u0083&\fYy\u008bÞ¾)ð¬#\tV&\u0088á»Hí£ !Sn\u0085ì¸Uêº\u001d\u0013O\u008c\u0082ùµ\\ç©\u001a9L\u009c\u007fÉ²CäÌ\u00179I\u009e|é¯láÉ{8I\u0091\u001e:ìð±}\u0087ÀT\u008a\u0019%ïÐ¼W\u0082àW\u0085$ \u0000c2÷e]\u0097æÊ\u0001ü\u0095/ñbR\u0094¯Ç6ùÞ,é_P\u0091ËÄ~ö\u0089)ä\\k\u008e\u009eÁ)ó\u0083&\fYy\u008bÞ¾)ð¬#\tV&\u0088á»Hí£ )Sd\u0085Ù¸Sê¼\u001d\tO\u008e\u0082ùµ\\ç¹\u0016ñ$Xsó\u00819Ü´ê\u001e9Itý\u0082\u0007¡³\u0093\u001aÄ±\u0000A2èeC\u0097\u0089Ê\u0004\u0000A2èeC\u0097\u0089Ê\u0004ü»/ÿbF\u0094´Ç*ù\u009f,ä_L\u0091ÝÄ\"\u0000A2èeC\u0097\u0089Ê\u0004ü´/ùb[\u0094´Ç=ù\u009e,í_R\u0000A2èeC\u0097\u0089Ê\u0004üª/õbY\u0094µÇ=ù\u0083,ü_l\u0091ÑÄ#ö\u009c)å\\v\u008eÕÁ:ýíÏD\u0098ïj%7¨\u0001\u0012ÒS\u009föi\u0001:\u0095\u0004(ô-Æ\u0084\u0091/cå>h\bÀÛ\u0085\u00964`É/\u0099\u001d0J\u009b¸QåÜÓr\u0000-M\u0081»mèåÖ[\u0003$\u0000g2ýeD\u0097\u0089Ê\u0010ü\u0088/ÛbM\u0094¹\u0000g2ýeD\u0097\u008eÊ\u0005ü\u008c/ób@\u0094\u0086Ç9ù\u0093,ü_O\u0091ÊÄ)ö¡)î\\k\u008eÄÁ)ó\u008e&\u001bYuÐÅâ_µæG+\u001a¦,\bÿW²ùD\u0012\u0017\u0095)<üY\u008fçAX\u0014\u009b&.ùk\u008cÞ\u0000g2ýeD\u0097\u0089Ê\u0004üª/õb[\u0094°Ç7ù\u009e,û_E\u0091ûÄ\"ö\u008d)á\\l\u008eÙÁ>ó\u0085&1Yt\u0000g2ýeD\u0097\u0089Ê\u0004üª/õb[\u0094°Ç7ù\u009e,û_E\u0091ñÄ=ö\u0098)ò\\}\u008eÃÁ;ó\u0089&\u0017Y~\u008bý¾2ð´\u0000g2ýeD\u0097\u0089Ê\u0004üª/õb[\u0094°Ç7ù\u009e,û_E\u0091êÄ5ö\u0086)ä\\}\u008eÂÁ!ó\u008e&\u001fY]\u008bÉ¾0þÃÌY\u009bài-4 \u0002\u000eÑQ\u009cÿj\u00149\u0093\u0007:Ò_¡áoN:\u0091\b\"×@¢Ùpf?\u0085\r*Ø»§öuy@\u008a\u000e\u0018Ý¸¨Ék¦Y<\u000e\u0085üM¡Ä\u0097_D0\t\u009cÿm¬í\u0092gG 4\u0085ú\u001c¯þ\u009dhB%7ªå#ªì\u0098PMÌ2´à\u001aÕõ\u009bZHÄ=ºã\u0015Ð\u0096\u0086|Kù8 î+Ó\u0090\u0081dvÒ\u009c¢®8ù\u0081\u000bLVÁ`o³0þ\u009e\bu[òe[°>Ã\u0080\r<Xñj^\u0000g2ýeD\u0097\u0089Ê\u0004üª/õb[\u0094°Ç7ù\u009e,û_E\u0091èÄ\"ö\u0081)ã\\}\u008eàÁ'ó\u0089&\u0016Yd\u0000g2ýeD\u0097\u0089Ê\u0004ü«/ùbR\u0094¥Ç\u000bù\u009c,ç_T\u0091íÄ\u0005ö¡)Ä\u0000g2ýeD\u0097\u0089Ê\u0004ü«/ùbR\u0094¥Ç\u0019ù\u0094,Ü_Y\u0091ÈÄ5ó\u0081Á\u001b\u0096¢do9â\u000fMÜ\u001f\u0091´gC4î\ncß\f¬\u0095b;7Â\u0005zÚ\u000f¯\u0090}12Ý\u0000i2ëeq\u0097¬Ê3ü\u0091/êbM\u0094\u0089Ç6ù\u0084,í_R\u0091ËÄ$ö\u0081)ô\\q\u008eÑÁ$ó¡&\u001c\u0000c2êeU\u0097©Ê\u0014ü\u009d/Äbj\u0094\u0086Ç=ù\u0084,ë_H\u0091þÄ1ö\u008b)ô\\w\u008eÂÁ1ó\u00ad&\u0019Y~\u008bÉ¾'ð½#\u0002VE\u0088Á»HïÓÝZ\u008aåx\u0019%¤\u0013-Àt\u008dÚ{5(\u0090\u0016%Ã[°å~|+\u008f\u0019*Æc³Íar.\u008e\u001c9É«¶Å\u0000g2ýeD\u0097\u0089Ê\u0010ü\u008b/ÑbL\u0094\u0092Ç=ù\u0081,ý_E\u0091ËÄ$|èNr\u0019Ëë\u0005¶\u0086\u0080\u0013SV\u001eÉè)»¸)2\u001b¨L\u0011¾ÍãGÕÄ\u0006¦K\u0018½ÅîbÐÌ\u0005³v\u0001\u0000g2ýeD\u0097\u009bÊ\fü\u0097/äb}\u0094µÇ1ù\u0094m¨_2\b\u008búF§ß\u0091DB\u001e\u000f\u0083ùIªø\u0094MA*2\u008eü\u0003\u0000g2ýeD\u0097\u0089Ê\u0004ü´/ÿbI\u0094¤Ç=ù\u0082\u0000g2ýeD\u0097\u0089Ê\u0004ü®/ùbM\u0094·".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 1191);
        f850 = cArr;
        f848 = -7216870558439361896L;
    }

    public bl(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private static HashMap<String, Object> m5494(DTBAdResponse dTBAdResponse) {
        int i10 = f849 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f847 = i10 % 128;
        if (i10 % 2 != 0) {
            dTBAdResponse.getRenderingMap();
            throw null;
        }
        HashMap<String, Object> renderingMap = dTBAdResponse.getRenderingMap();
        int i11 = f847 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE;
        f849 = i11 % 128;
        if (i11 % 2 != 0) {
            return renderingMap;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private static DTBFetchFactory m5497() {
        int i10 = f847 + 1;
        f849 = i10 % 128;
        if (i10 % 2 != 0) {
            return DTBFetchFactory.getInstance();
        }
        DTBFetchFactory.getInstance();
        throw null;
    }

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private static String m5498(ApsAd apsAd) {
        f847 = (f849 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE) % 128;
        String slotUuid = apsAd.getSlotUuid();
        int i10 = f847 + 71;
        f849 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 5 / 0;
        }
        return slotUuid;
    }

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private static String m5500() {
        int i10 = f849 + 101;
        f847 = i10 % 128;
        if (i10 % 2 == 0) {
            return AdRegistration.getAppKey();
        }
        int i11 = 64 / 0;
        return AdRegistration.getAppKey();
    }

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private static List<DTBAdSize> m5503(DTBAdResponse dTBAdResponse) {
        f849 = (f847 + 49) % 128;
        List<DTBAdSize> dTBAds = dTBAdResponse.getDTBAds();
        f849 = (f847 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE) % 128;
        return dTBAds;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static String m5505(DTBAdResponse dTBAdResponse) {
        int i10 = f847 + 109;
        f849 = i10 % 128;
        if (i10 % 2 != 0) {
            return dTBAdResponse.getBidId();
        }
        dTBAdResponse.getBidId();
        throw null;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    static /* synthetic */ ApsAdRequest m5506(ApsAd apsAd) {
        int i10 = f849 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE;
        f847 = i10 % 128;
        if (i10 % 2 != 0) {
            m5496(apsAd);
            throw null;
        }
        ApsAdRequest apsAdRequestM5496 = m5496(apsAd);
        int i11 = f849 + 31;
        f847 = i11 % 128;
        if (i11 % 2 == 0) {
            return apsAdRequestM5496;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    static /* synthetic */ DTBFetchFactory m5508() {
        int i10 = f847 + 53;
        f849 = i10 % 128;
        if (i10 % 2 == 0) {
            m5497();
            throw null;
        }
        DTBFetchFactory dTBFetchFactoryM5497 = m5497();
        f847 = (f849 + 3) % 128;
        return dTBFetchFactoryM5497;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static String m5514(DTBAdResponse dTBAdResponse) {
        int i10 = f847 + 73;
        f849 = i10 % 128;
        int i11 = i10 % 2;
        String crid = dTBAdResponse.getCrid();
        if (i11 == 0) {
            int i12 = 99 / 0;
        }
        int i13 = f849 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE;
        f847 = i13 % 128;
        if (i13 % 2 != 0) {
            int i14 = 94 / 0;
        }
        return crid;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    static /* synthetic */ DTBAdView m5515(ApsAd apsAd) {
        f849 = (f847 + 67) % 128;
        DTBAdView dTBAdViewM5502 = m5502(apsAd);
        int i10 = f847 + 103;
        f849 = i10 % 128;
        if (i10 % 2 != 0) {
            return dTBAdViewM5502;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ String m5519(ApsAd apsAd) {
        int i10 = f847 + 73;
        f849 = i10 % 128;
        if (i10 % 2 != 0) {
            return m5509(apsAd);
        }
        m5509(apsAd);
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ Bundle m5522(DTBAdResponse dTBAdResponse) {
        f849 = (f847 + 43) % 128;
        Bundle bundleM5495 = m5495(dTBAdResponse);
        int i10 = f847 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE;
        f849 = i10 % 128;
        if (i10 % 2 != 0) {
            return bundleM5495;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ ApsAdFormat m5527(ApsAd apsAd) {
        f847 = (f849 + 39) % 128;
        ApsAdFormat apsAdFormatM5499 = m5499(apsAd);
        f849 = (f847 + 17) % 128;
        return apsAdFormatM5499;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ ApsAdRequest m5531(ApsAd apsAd) {
        f847 = (f849 + 105) % 128;
        ApsAdRequest apsAdRequestM5504 = m5504(apsAd);
        f849 = (f847 + 5) % 128;
        return apsAdRequestM5504;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ String m5537(ApsAd apsAd) {
        f847 = (f849 + 3) % 128;
        String strM5498 = m5498(apsAd);
        int i10 = f847 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE;
        f849 = i10 % 128;
        if (i10 % 2 != 0) {
            return strM5498;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private static Bundle m5495(DTBAdResponse dTBAdResponse) {
        f849 = (f847 + 67) % 128;
        Bundle renderingBundle = dTBAdResponse.getRenderingBundle();
        f847 = (f849 + 1) % 128;
        return renderingBundle;
    }

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private static Map<String, String> m5501(DTBAdResponse dTBAdResponse) {
        f847 = (f849 + 105) % 128;
        Map<String, String> defaultVideoAdsRequestCustomParams = dTBAdResponse.getDefaultVideoAdsRequestCustomParams();
        f849 = (f847 + 89) % 128;
        return defaultVideoAdsRequestCustomParams;
    }

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private static DTBAdView m5502(ApsAd apsAd) {
        int i10 = f847 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE;
        f849 = i10 % 128;
        int i11 = i10 % 2;
        DTBAdView adView = apsAd.getAdView();
        if (i11 == 0) {
            int i12 = 22 / 0;
        }
        f847 = (f849 + 31) % 128;
        return adView;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static ApsAdRequest m5504(ApsAd apsAd) {
        f847 = (f849 + 77) % 128;
        ApsAdRequest apsAdRequest = apsAd.getApsAdRequest();
        int i10 = f847 + 1;
        f849 = i10 % 128;
        if (i10 % 2 != 0) {
            return apsAdRequest;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    static /* synthetic */ Map m5507(DTBAdResponse dTBAdResponse) {
        f849 = (f847 + 41) % 128;
        Map<String, String> mapM5501 = m5501(dTBAdResponse);
        int i10 = f849 + 27;
        f847 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 23 / 0;
        }
        return mapM5501;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    static /* synthetic */ List m5510(DTBAdResponse dTBAdResponse) {
        f849 = (f847 + 47) % 128;
        List<DTBAdSize> listM5503 = m5503(dTBAdResponse);
        f849 = (f847 + 3) % 128;
        return listM5503;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static AdType m5512(DTBAdSize dTBAdSize) {
        f847 = (f849 + 105) % 128;
        AdType dTBAdType = dTBAdSize.getDTBAdType();
        int i10 = f847 + 15;
        f849 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 13 / 0;
        }
        return dTBAdType;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    static /* synthetic */ String m5516() {
        int i10 = f849 + 111;
        f847 = i10 % 128;
        if (i10 % 2 != 0) {
            m5500();
            throw null;
        }
        String strM5500 = m5500();
        int i11 = f849 + 41;
        f847 = i11 % 128;
        if (i11 % 2 == 0) {
            return strM5500;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ String m5520(DTBAdResponse dTBAdResponse) {
        f847 = (f849 + 81) % 128;
        String strM5514 = m5514(dTBAdResponse);
        f849 = (f847 + 9) % 128;
        return strM5514;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ a m5523(bl blVar, HashMap map, ch chVar) {
        f847 = (f849 + 47) % 128;
        a aVarM5532 = blVar.m5532(map, chVar);
        f849 = (f847 + 45) % 128;
        return aVarM5532;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ AdType m5528(DTBAdSize dTBAdSize) {
        int i10 = f847 + 13;
        f849 = i10 % 128;
        int i11 = i10 % 2;
        AdType adTypeM5512 = m5512(dTBAdSize);
        if (i11 == 0) {
            int i12 = 35 / 0;
        }
        return adTypeM5512;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ HashMap m5533(DTBAdResponse dTBAdResponse) {
        int i10 = f849 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE;
        f847 = i10 % 128;
        if (i10 % 2 == 0) {
            return m5494(dTBAdResponse);
        }
        m5494(dTBAdResponse);
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ String m5538(DTBAdResponse dTBAdResponse) {
        f847 = (f849 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE) % 128;
        String strM5505 = m5505(dTBAdResponse);
        f849 = (f847 + 43) % 128;
        return strM5505;
    }

    class a extends HashMap<String, DTBFetchManager> implements hf<HashMap<String, DTBFetchManager>> {

        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
        private static boolean f874 = true;

        /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
        private static int f875 = 1;

        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
        private static int f876 = 0;

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static char[] f877 = {'n', '~', 'l', 'p', 143, 158, 141, 146, 'w', 139, 152, 145, 156, 149, 'r', 157, 154, 'X', 159};

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static int f878 = 42;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static boolean f879 = true;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private ch f880;

        public a(HashMap<String, DTBFetchManager> map, ch chVar) {
            super(map);
            this.f880 = chVar;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private DTBFetchManager m5541(String str, DTBFetchManager dTBFetchManager) {
            f875 = (f876 + 81) % 128;
            bl.this.m5409(this, this.f880, m5543(null, 128 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), null, "\u0086\u0093\u0091\u0092\u0091\u008a\u0089\u0088\u0090\u008a\u008f\u008e\u008d\u0085\u008c\u008a\u008b\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern(), str, dTBFetchManager);
            DTBFetchManager dTBFetchManager2 = (DTBFetchManager) super.put(str, dTBFetchManager);
            int i10 = f876 + 91;
            f875 = i10 % 128;
            if (i10 % 2 != 0) {
                return dTBFetchManager2;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static String m5543(String str, int i10, int[] iArr, String str2) throws UnsupportedEncodingException {
            Object bytes = str2;
            if (str2 != null) {
                bytes = str2.getBytes("ISO-8859-1");
            }
            byte[] bArr = (byte[]) bytes;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (m.f2969) {
                try {
                    char[] cArr2 = f877;
                    int i11 = f878;
                    if (f874) {
                        int length = bArr.length;
                        m.f2968 = length;
                        char[] cArr3 = new char[length];
                        m.f2970 = 0;
                        while (m.f2970 < m.f2968) {
                            int i12 = m.f2970;
                            int i13 = m.f2968 - 1;
                            int i14 = m.f2970;
                            cArr3[i12] = (char) (cArr2[bArr[i13 - i14] + i10] - i11);
                            m.f2970 = i14 + 1;
                        }
                        return new String(cArr3);
                    }
                    if (f879) {
                        int length2 = cArr.length;
                        m.f2968 = length2;
                        char[] cArr4 = new char[length2];
                        m.f2970 = 0;
                        while (m.f2970 < m.f2968) {
                            int i15 = m.f2970;
                            int i16 = m.f2968 - 1;
                            int i17 = m.f2970;
                            cArr4[i15] = (char) (cArr2[cArr[i16 - i17] - i10] - i11);
                            m.f2970 = i17 + 1;
                        }
                        return new String(cArr4);
                    }
                    int length3 = iArr.length;
                    m.f2968 = length3;
                    char[] cArr5 = new char[length3];
                    m.f2970 = 0;
                    while (m.f2970 < m.f2968) {
                        int i18 = m.f2970;
                        int i19 = m.f2968 - 1;
                        int i20 = m.f2970;
                        cArr5[i18] = (char) (cArr2[iArr[i19 - i20] - i10] - i11);
                        m.f2970 = i20 + 1;
                    }
                    return new String(cArr5);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public /* synthetic */ Object put(Object obj, Object obj2) {
            int i10 = f875 + 67;
            f876 = i10 % 128;
            String str = (String) obj;
            DTBFetchManager dTBFetchManager = (DTBFetchManager) obj2;
            if (i10 % 2 != 0) {
                m5541(str, dTBFetchManager);
                throw null;
            }
            DTBFetchManager dTBFetchManagerM5541 = m5541(str, dTBFetchManager);
            int i11 = f875 + 25;
            f876 = i11 % 128;
            if (i11 % 2 == 0) {
                return dTBFetchManagerM5541;
            }
            throw null;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.hf
        /* JADX INFO: renamed from: ﾒ */
        public final /* synthetic */ HashMap<String, DTBFetchManager> mo5358() {
            f876 = (f875 + 97) % 128;
            HashMap<String, DTBFetchManager> mapM5542 = m5542();
            int i10 = f876 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
            f875 = i10 % 128;
            if (i10 % 2 != 0) {
                return mapM5542;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private HashMap<String, DTBFetchManager> m5542() {
            int i10 = f875 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE;
            f876 = i10 % 128;
            if (i10 % 2 == 0) {
                return this;
            }
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private static ApsAdRequest m5496(ApsAd apsAd) {
        int i10 = f849 + 9;
        f847 = i10 % 128;
        if (i10 % 2 == 0) {
            return apsAd.getAdLoader();
        }
        apsAd.getAdLoader();
        throw null;
    }

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private static ApsAdFormat m5499(ApsAd apsAd) {
        int i10 = f847 + 47;
        f849 = i10 % 128;
        if (i10 % 2 == 0) {
            apsAd.getApsAdFormat();
            throw null;
        }
        ApsAdFormat apsAdFormat = apsAd.getApsAdFormat();
        int i11 = f847 + 59;
        f849 = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 50 / 0;
        }
        return apsAdFormat;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static boolean m5511(DTBAdSize dTBAdSize) {
        f849 = (f847 + 55) % 128;
        boolean zIsInterstitialAd = dTBAdSize.isInterstitialAd();
        int i10 = f849 + 29;
        f847 = i10 % 128;
        if (i10 % 2 == 0) {
            return zIsInterstitialAd;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static String m5513(ApsAd apsAd) {
        int i10 = f849 + 79;
        f847 = i10 % 128;
        if (i10 % 2 == 0) {
            return apsAd.getBidInfo();
        }
        apsAd.getBidInfo();
        throw null;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static String m5517(DTBAdResponse dTBAdResponse) {
        int i10 = f847 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f849 = i10 % 128;
        int i11 = i10 % 2;
        String impressionUrl = dTBAdResponse.getImpressionUrl();
        if (i11 == 0) {
            int i12 = 27 / 0;
        }
        int i13 = f847 + 81;
        f849 = i13 % 128;
        if (i13 % 2 != 0) {
            return impressionUrl;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m5521(DTBAdSize dTBAdSize) {
        f847 = (f849 + 35) % 128;
        String slotUUID = dTBAdSize.getSlotUUID();
        f847 = (f849 + 69) % 128;
        return slotUUID;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ d m5524(bl blVar, ThreadPoolExecutor threadPoolExecutor, ch chVar) {
        f849 = (f847 + 69) % 128;
        d dVarM5535 = blVar.m5535(threadPoolExecutor, chVar);
        int i10 = f847 + 73;
        f849 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 49 / 0;
        }
        return dVarM5535;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ String m5529(DTBAdResponse dTBAdResponse) {
        f849 = (f847 + 77) % 128;
        String strM5517 = m5517(dTBAdResponse);
        int i10 = f847 + 41;
        f849 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 54 / 0;
        }
        return strM5517;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ JSONObject m5534(DTBAdSize dTBAdSize) {
        int i10 = f847 + 99;
        f849 = i10 % 128;
        if (i10 % 2 != 0) {
            return m5518(dTBAdSize);
        }
        m5518(dTBAdSize);
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ String m5539(DTBAdResponse dTBAdResponse, DTBAdSize dTBAdSize) {
        f847 = (f849 + 39) % 128;
        String strM5530 = m5530(dTBAdResponse, dTBAdSize);
        int i10 = f849 + 63;
        f847 = i10 % 128;
        if (i10 % 2 == 0) {
            return strM5530;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static String m5509(ApsAd apsAd) {
        int i10 = f849 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE;
        f847 = i10 % 128;
        int i11 = i10 % 2;
        String pricePoint = apsAd.getPricePoint();
        if (i11 != 0) {
            int i12 = 72 / 0;
        }
        f847 = (f849 + 57) % 128;
        return pricePoint;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static JSONObject m5518(DTBAdSize dTBAdSize) {
        f847 = (f849 + 33) % 128;
        JSONObject pubSettings = dTBAdSize.getPubSettings();
        int i10 = f849 + 43;
        f847 = i10 % 128;
        if (i10 % 2 == 0) {
            return pubSettings;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ String m5525(ApsAd apsAd) {
        f849 = (f847 + 21) % 128;
        String strM5513 = m5513(apsAd);
        f849 = (f847 + 93) % 128;
        return strM5513;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ String m5540(DTBAdSize dTBAdSize) {
        f849 = (f847 + 19) % 128;
        String strM5521 = m5521(dTBAdSize);
        int i10 = f847 + 91;
        f849 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 49 / 0;
        }
        return strM5521;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    public final String mo5352() {
        Matcher matcher = Pattern.compile(m5536(Color.red(0), (char) View.MeasureSpec.makeMeasureSpec(0, 0), TextUtils.getCapsMode("", 0, 0) + 13).intern()).matcher(mo5406());
        if (!matcher.matches()) {
            return null;
        }
        f849 = (f847 + 105) % 128;
        String strGroup = matcher.group(1);
        int i10 = f847 + 91;
        f849 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 18 / 0;
        }
        return strGroup;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﾇ */
    final Map<String, bg.e> mo5353() {
        HashMap map = new HashMap();
        map.put(m5536(753 - Drawable.resolveOpacity(0, 0), (char) TextUtils.getOffsetBefore("", 0), AndroidCharacter.getMirror('0') - '\'').intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.3
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bl.m5516();
            }
        });
        map.put(m5536((Process.myPid() >> 22) + 762, (char) (Process.getGidForName("") + 1), (ViewConfiguration.getScrollBarSize() >> 8) + 23).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.14
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bl.m5508();
            }
        });
        map.put(m5536(786 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (char) ((-16723806) - Color.rgb(0, 0, 0)), 18 - (KeyEvent.getMaxKeyCode() >> 16)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.17
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bl.m5538((DTBAdResponse) list.get(0));
            }
        });
        map.put(m5536(803 - Color.alpha(0), (char) Color.green(0), ExpandableListView.getPackedPositionType(0L) + 23).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.16
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bl.m5520((DTBAdResponse) list.get(0));
            }
        });
        map.put(m5536(827 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (char) TextUtils.indexOf("", ""), Drawable.resolveOpacity(0, 0) + 26).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.20
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bl.m5529((DTBAdResponse) list.get(0));
            }
        });
        map.put(m5536(ExpandableListView.getPackedPositionType(0L) + 852, (char) Color.argb(0, 0, 0, 0), (ViewConfiguration.getFadingEdgeLength() >> 16) + 25).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.19
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bl.m5533((DTBAdResponse) list.get(0));
            }
        });
        map.put(m5536(877 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (65188 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), MotionEvent.axisFromString("") + 29).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.23
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bl.m5522((DTBAdResponse) list.get(0));
            }
        });
        map.put(m5536(905 - ExpandableListView.getPackedPositionType(0L), (char) (27585 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)), 37 - ((Process.getThreadPriority(0) + 20) >> 6)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.21
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bl.m5507((DTBAdResponse) list.get(0));
            }
        });
        map.put(m5536(942 - (ViewConfiguration.getScrollBarSize() >> 8), (char) (40133 - Color.green(0)), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 16).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.22
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bl.m5510((DTBAdResponse) list.get(0));
            }
        });
        map.put(m5536(View.MeasureSpec.makeMeasureSpec(0, 0) + 958, (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1), 24 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.5
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bl.m5539((DTBAdResponse) list.get(0), (DTBAdSize) list.get(1));
            }
        });
        map.put(m5536(981 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (char) (ViewConfiguration.getKeyRepeatDelay() >> 16), TextUtils.indexOf("", "", 0, 0) + 17).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.4
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bl.m5540((DTBAdSize) list.get(0));
            }
        });
        map.put(m5536(998 - (ViewConfiguration.getFadingEdgeLength() >> 16), (char) TextUtils.getCapsMode("", 0, 0), Process.getGidForName("") + 16).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.1
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bl.m5528((DTBAdSize) list.get(0));
            }
        });
        map.put(m5536(1012 - Process.getGidForName(""), (char) (62438 - (ViewConfiguration.getKeyRepeatDelay() >> 16)), Color.rgb(0, 0, 0) + 16777236).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.2
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bl.m5534((DTBAdSize) list.get(0));
            }
        });
        map.put(m5536(ExpandableListView.getPackedPositionType(0L) + IronSourceError.ERROR_RV_LOAD_FAIL_DUE_TO_INIT, (char) TextUtils.getOffsetBefore("", 0), Gravity.getAbsoluteGravity(0, 0) + 22).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.6
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return Boolean.valueOf(bl.m5526((DTBAdSize) list.get(0)));
            }
        });
        map.put(m5536(ExpandableListView.getPackedPositionType(0L) + 1055, (char) ExpandableListView.getPackedPositionGroup(0L), (ViewConfiguration.getDoubleTapTimeout() >> 16) + 30).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.10
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bl.m5523(bl.this, (HashMap) list.get(0), chVar);
            }
        });
        map.put(m5536((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 1084, (char) (61360 - View.MeasureSpec.getMode(0)), TextUtils.indexOf("", "", 0) + 23).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.7
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bl.m5524(bl.this, (ThreadPoolExecutor) list.get(0), chVar);
            }
        });
        map.put(m5536(1109 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (char) (AndroidCharacter.getMirror('0') - '0'), 15 - Color.green(0)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.9
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bl.m5531((ApsAd) list.get(0));
            }
        });
        map.put(m5536((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1124, (char) (31886 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), 10 - (KeyEvent.getMaxKeyCode() >> 16)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.8
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bl.m5525((ApsAd) list.get(0));
            }
        });
        map.put(m5536((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1133, (char) (10581 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)), TextUtils.indexOf("", "", 0, 0) + 13).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.13
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bl.m5519((ApsAd) list.get(0));
            }
        });
        map.put(m5536(AndroidCharacter.getMirror('0') + 1098, (char) (ViewConfiguration.getLongPressTimeout() >> 16), ExpandableListView.getPackedPositionGroup(0L) + 11).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.15
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bl.m5537((ApsAd) list.get(0));
            }
        });
        map.put(m5536(1157 - TextUtils.indexOf("", "", 0, 0), (char) (28111 - TextUtils.getCapsMode("", 0, 0)), 14 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.12
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bl.m5527((ApsAd) list.get(0));
            }
        });
        map.put(m5536((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 1170, (char) ((-1) - TextUtils.lastIndexOf("", '0', 0, 0)), 11 - (ViewConfiguration.getScrollDefaultDelay() >> 16)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.11
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bl.m5506((ApsAd) list.get(0));
            }
        });
        map.put(m5536(TextUtils.getOffsetBefore("", 0) + 1182, (char) View.getDefaultSize(0, 0), 9 - TextUtils.getOffsetAfter("", 0)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.18
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bl.m5515((ApsAd) list.get(0));
            }
        });
        int i10 = f849 + 81;
        f847 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 82 / 0;
        }
        return map;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ boolean m5526(DTBAdSize dTBAdSize) {
        f849 = (f847 + 43) % 128;
        boolean zM5511 = m5511(dTBAdSize);
        f849 = (f847 + 45) % 128;
        return zM5511;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private d m5535(ThreadPoolExecutor threadPoolExecutor, ch chVar) {
        d dVar = new d(threadPoolExecutor, chVar);
        f847 = (f849 + 101) % 128;
        return dVar;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m5536(int i10, char c10, int i11) {
        String str;
        synchronized (com.ironsource.adqualitysdk.sdk.i.d.f1646) {
            try {
                char[] cArr = new char[i11];
                com.ironsource.adqualitysdk.sdk.i.d.f1647 = 0;
                while (true) {
                    int i12 = com.ironsource.adqualitysdk.sdk.i.d.f1647;
                    if (i12 < i11) {
                        cArr[i12] = (char) ((((long) f850[i10 + i12]) ^ (((long) i12) * f848)) ^ ((long) c10));
                        com.ironsource.adqualitysdk.sdk.i.d.f1647 = i12 + 1;
                    } else {
                        str = new String(cArr);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﻛ */
    public final String mo5406() {
        int i10 = f847 + 69;
        f849 = i10 % 128;
        if (i10 % 2 != 0) {
            return AdRegistration.getVersion();
        }
        AdRegistration.getVersion();
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    final Class mo5351(String str) {
        byte b10 = 6;
        switch (str.hashCode()) {
            case -2137858584:
                if (!str.equals(m5536(204 - TextUtils.getOffsetBefore("", 0), (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1), View.MeasureSpec.getSize(0) + 11).intern())) {
                    b10 = -1;
                } else {
                    f849 = (f847 + 109) % 128;
                    b10 = 8;
                }
                break;
            case -2133119933:
                b10 = !str.equals(m5536(673 - (ViewConfiguration.getEdgeSlop() >> 16), (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 15).intern()) ? (byte) -1 : (byte) 34;
                break;
            case -1987686071:
                b10 = !str.equals(m5536((Process.myTid() >> 22) + 482, (char) (Color.red(0) + 11075), 13 - (ViewConfiguration.getTouchSlop() >> 8)).intern()) ? (byte) -1 : (byte) 24;
                break;
            case -1885106463:
                b10 = !str.equals(m5536(27 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) TextUtils.indexOf("", "", 0, 0), TextUtils.lastIndexOf("", '0', 0) + 12).intern()) ? (byte) -1 : (byte) 1;
                break;
            case -1879113962:
                b10 = !str.equals(m5536((ViewConfiguration.getEdgeSlop() >> 16) + 280, (char) Color.blue(0), 8 - ExpandableListView.getPackedPositionChild(0L)).intern()) ? (byte) -1 : (byte) 13;
                break;
            case -1879025222:
                b10 = !str.equals(m5536(View.MeasureSpec.getSize(0) + 240, (char) (KeyEvent.getDeadChar(0, 0) + 56090), 9 - (Process.myPid() >> 22)).intern()) ? (byte) -1 : (byte) 11;
                break;
            case -1554728876:
                b10 = !str.equals(m5536(94 - KeyEvent.getDeadChar(0, 0), (char) (19349 - TextUtils.indexOf((CharSequence) "", '0')), 45 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)).intern()) ? (byte) -1 : (byte) 4;
                break;
            case -1464660218:
                b10 = !str.equals(m5536(394 - TextUtils.getOffsetAfter("", 0), (char) (ExpandableListView.getPackedPositionGroup(0L) + 151), 30 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))).intern()) ? (byte) -1 : (byte) 20;
                break;
            case -1358954558:
                b10 = !str.equals(m5536(311 - (ViewConfiguration.getScrollBarSize() >> 8), (char) TextUtils.getTrimmedLength(""), (-16777201) - Color.rgb(0, 0, 0)).intern()) ? (byte) -1 : (byte) 15;
                break;
            case -1293925587:
                b10 = !str.equals(m5536(Color.argb(0, 0, 0, 0) + 71, (char) View.getDefaultSize(0, 0), 23 - View.resolveSizeAndState(0, 0, 0)).intern()) ? (byte) -1 : (byte) 3;
                break;
            case -1291566264:
                b10 = !str.equals(m5536(742 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (char) (12247 - ExpandableListView.getPackedPositionChild(0L)), 12 - Color.green(0)).intern()) ? (byte) -1 : (byte) 39;
                break;
            case -1092884085:
                if (!str.equals(m5536(Color.alpha(0) + 152, (char) ((Process.getThreadPriority(0) + 20) >> 6), TextUtils.lastIndexOf("", '0', 0, 0) + 36).intern())) {
                    b10 = -1;
                }
                break;
            case -1090060454:
                b10 = !str.equals(m5536(215 - View.combineMeasuredStates(0, 0), (char) (TextUtils.lastIndexOf("", '0', 0) + 1), (-16777204) - Color.rgb(0, 0, 0)).intern()) ? (byte) -1 : (byte) 9;
                break;
            case -832298225:
                b10 = !str.equals(m5536(543 - AndroidCharacter.getMirror('0'), (char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 1), (ViewConfiguration.getTapTimeout() >> 16) + 16).intern()) ? (byte) -1 : (byte) 25;
                break;
            case -791598050:
                b10 = !str.equals(m5536(721 - (Process.myTid() >> 22), (char) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 64940), 11 - View.combineMeasuredStates(0, 0)).intern()) ? (byte) -1 : (byte) 37;
                break;
            case -723985259:
                b10 = !str.equals(m5536(AndroidCharacter.getMirror('0') + 293, (char) ((-1) - TextUtils.lastIndexOf("", '0', 0)), ExpandableListView.getPackedPositionType(0L) + 11).intern()) ? (byte) -1 : (byte) 17;
                break;
            case -696695160:
                b10 = !str.equals(m5536((ViewConfiguration.getEdgeSlop() >> 16) + 38, (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 47916), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 32).intern()) ? (byte) -1 : (byte) 2;
                break;
            case -694845532:
                b10 = !str.equals(m5536(139 - KeyEvent.keyCodeFromString(""), (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0)), 13 - Color.blue(0)).intern()) ? (byte) -1 : (byte) 5;
                break;
            case -466918522:
                b10 = !str.equals(m5536(View.getDefaultSize(0, 0) + 371, (char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 4399), 23 - (Process.myPid() >> 22)).intern()) ? (byte) -1 : (byte) 19;
                break;
            case -341719851:
                b10 = !str.equals(m5536(352 - TextUtils.indexOf("", "", 0), (char) (15497 - Color.red(0)), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 18).intern()) ? (byte) -1 : (byte) 18;
                break;
            case -300800492:
                b10 = !str.equals(m5536((ViewConfiguration.getScrollDefaultDelay() >> 16) + 511, (char) (ViewConfiguration.getDoubleTapTimeout() >> 16), 16 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern()) ? (byte) -1 : (byte) 26;
                break;
            case -197992833:
                if (!str.equals(m5536(Drawable.resolveOpacity(0, 0) + 528, (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1), (-16777193) - Color.rgb(0, 0, 0)).intern())) {
                    b10 = -1;
                } else {
                    int i10 = f849 + 89;
                    f847 = i10 % 128;
                    b10 = i10 % 2 == 0 ? (byte) 27 : (byte) 71;
                }
                break;
            case -27446238:
                if (!str.equals(m5536(436 - View.MeasureSpec.getSize(0), (char) (8350 - (ViewConfiguration.getTapTimeout() >> 16)), ExpandableListView.getPackedPositionGroup(0L) + 21).intern())) {
                    b10 = -1;
                } else {
                    f847 = (f849 + 45) % 128;
                    b10 = 22;
                }
                break;
            case 66052:
                b10 = !str.equals(m5536((ViewConfiguration.getWindowTouchSlop() >> 8) + 665, (char) (41458 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)), 3 - View.combineMeasuredStates(0, 0)).intern()) ? (byte) -1 : (byte) 32;
                break;
            case 63478087:
                if (!str.equals(m5536(667 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), (char) (Process.myTid() >> 22), 6 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))).intern())) {
                    b10 = -1;
                } else {
                    int i11 = f847 + 39;
                    f849 = i11 % 128;
                    b10 = i11 % 2 != 0 ? (byte) 33 : (byte) 115;
                }
                break;
            case 355568411:
                if (!str.equals(m5536(ExpandableListView.getPackedPositionType(0L) + 688, (char) TextUtils.indexOf("", "", 0), View.MeasureSpec.getSize(0) + 13).intern())) {
                    b10 = -1;
                } else {
                    f847 = (f849 + 111) % 128;
                    b10 = 35;
                }
                break;
            case 568188517:
                if (!str.equals(m5536(326 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (50278 - (ViewConfiguration.getScrollBarSize() >> 8)), View.getDefaultSize(0, 0) + 15).intern())) {
                    b10 = -1;
                } else {
                    int i12 = f849 + 21;
                    f847 = i12 % 128;
                    b10 = i12 % 2 == 0 ? (byte) 16 : (byte) 56;
                }
                break;
            case 620798166:
                b10 = !str.equals(m5536(227 - Color.alpha(0), (char) ((KeyEvent.getMaxKeyCode() >> 16) + 49003), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 13).intern()) ? (byte) -1 : (byte) 10;
                break;
            case 788901082:
                b10 = !str.equals(m5536(MotionEvent.axisFromString("") + TypedValues.CycleType.TYPE_WAVE_OFFSET, (char) TextUtils.getOffsetAfter("", 0), 14 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))).intern()) ? (byte) -1 : (byte) 21;
                break;
            case 1036908700:
                if (!str.equals(m5536(13 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) View.MeasureSpec.getMode(0), 14 - Drawable.resolveOpacity(0, 0)).intern())) {
                    b10 = -1;
                } else {
                    f849 = (f847 + 5) % 128;
                    b10 = 0;
                }
                break;
            case 1251356764:
                b10 = !str.equals(m5536(614 - ExpandableListView.getPackedPositionChild(0L), (char) View.resolveSize(0, 0), (ViewConfiguration.getDoubleTapTimeout() >> 16) + 41).intern()) ? (byte) -1 : (byte) 30;
                break;
            case 1306698049:
                b10 = !str.equals(m5536(ExpandableListView.getPackedPositionChild(0L) + TsExtractor.TS_PACKET_SIZE, (char) ((-1) - ExpandableListView.getPackedPositionChild(0L)), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 18).intern()) ? (byte) -1 : (byte) 7;
                break;
            case 1328085269:
                b10 = !str.equals(m5536(TextUtils.indexOf("", "", 0) + 457, (char) (ViewConfiguration.getTouchSlop() >> 8), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 25).intern()) ? (byte) -1 : (byte) 23;
                break;
            case 1340383521:
                b10 = !str.equals(m5536((ViewConfiguration.getScrollBarSize() >> 8) + 732, (char) (TextUtils.getOffsetBefore("", 0) + 62572), (ViewConfiguration.getPressedStateDuration() >> 16) + 9).intern()) ? (byte) -1 : (byte) 38;
                break;
            case 1340427404:
                b10 = !str.equals(m5536(655 - TextUtils.indexOf((CharSequence) "", '0', 0), (char) (KeyEvent.keyCodeFromString("") + 5808), ImageFormat.getBitsPerPixel(0) + 10).intern()) ? (byte) -1 : (byte) 31;
                break;
            case 1600627740:
                b10 = !str.equals(m5536(View.combineMeasuredStates(0, 0) + 701, (char) ('0' - AndroidCharacter.getMirror('0')), TextUtils.indexOf((CharSequence) "", '0', 0) + 21).intern()) ? (byte) -1 : (byte) 36;
                break;
            case 1648408950:
                b10 = !str.equals(m5536((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 602, (char) (31609 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))), (ViewConfiguration.getTapTimeout() >> 16) + 13).intern()) ? (byte) -1 : (byte) 29;
                break;
            case 1713728997:
                if (!str.equals(m5536(550 - TextUtils.lastIndexOf("", '0', 0), (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16), 51 - TextUtils.indexOf("", "", 0, 0)).intern())) {
                    b10 = -1;
                } else {
                    int i13 = f849 + 21;
                    f847 = i13 % 128;
                    b10 = i13 % 2 == 0 ? (byte) 28 : (byte) 77;
                }
                break;
            case 2019413793:
                b10 = !str.equals(m5536(249 - (ViewConfiguration.getWindowTouchSlop() >> 8), (char) (695 - AndroidCharacter.getMirror('0')), 31 - Color.alpha(0)).intern()) ? (byte) -1 : (byte) 12;
                break;
            case 2144664800:
                b10 = !str.equals(m5536((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 289, (char) View.resolveSize(0, 0), 22 - (KeyEvent.getMaxKeyCode() >> 16)).intern()) ? (byte) -1 : (byte) 14;
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                return AdRegistration.class;
            case 1:
            case 2:
                return DTBActivity.class;
            case 3:
            case 4:
                return DTBInterstitialActivity.class;
            case 5:
            case 6:
                return DTBAdActivity.class;
            case 7:
                return DTBAdInterstitial.class;
            case 8:
                return DTBAdLoader.class;
            case 9:
                return DTBAdRequest.class;
            case 10:
                return DTBAdResponse.class;
            case 11:
            case 12:
                return DTBAdView.class;
            case 13:
                return DTBAdSize.class;
            case 14:
                return DTBAdViewSupportClient.class;
            case 15:
                return DTBFetchFactory.class;
            case 16:
                return DTBFetchManager.class;
            case 17:
                int i14 = f849 + 45;
                f847 = i14 % 128;
                if (i14 % 2 == 0) {
                    return DTBRenderer.class;
                }
                throw null;
            case 18:
                return DTBAdBannerListener.class;
            case 19:
                return DTBAdBaseBannerListener.class;
            case 20:
                return DTBAdBaseInterstitialListener.class;
            case 21:
                return DTBAdCallback.class;
            case 22:
                return DTBAdExpandedListener.class;
            case 23:
                return DTBAdInterstitialListener.class;
            case 24:
                return DTBAdListener.class;
            case 25:
                return a.class;
            case 26:
                return d.class;
            case 27:
            case 28:
                return ApsInterstitialActivity.class;
            case 29:
            case 30:
                return ApsAdActivity.class;
            case 31:
                return ApsAdView.class;
            case 32:
                return Aps.class;
            case 33:
                return ApsAd.class;
            case 34:
                return ApsAdController.class;
            case 35:
                return ApsAdListener.class;
            case 36:
                return ApsAdRequestListener.class;
            case 37:
                return ApsAdFormat.class;
            case 38:
                return ApsAdType.class;
            case 39:
                return ApsAdRequest.class;
            default:
                f849 = (f847 + 1) % 128;
                return null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private a m5532(HashMap<String, DTBFetchManager> map, ch chVar) {
        a aVar = new a(map, chVar);
        f849 = (f847 + 79) % 128;
        return aVar;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m5530(DTBAdResponse dTBAdResponse, DTBAdSize dTBAdSize) {
        f849 = (f847 + 109) % 128;
        String pricePoints = dTBAdResponse.getPricePoints(dTBAdSize);
        f847 = (f849 + 27) % 128;
        return pricePoints;
    }
}
