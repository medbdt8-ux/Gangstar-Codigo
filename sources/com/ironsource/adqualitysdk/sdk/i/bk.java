package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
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
import androidx.core.view.ViewCompat;
import androidx.media3.extractor.ts.TsExtractor;
import com.chartboost.sdk.Chartboost;
import com.chartboost.sdk.ChartboostDelegate;
import com.chartboost.sdk.InPlay.CBInPlay;
import com.chartboost.sdk.Model.CBError;
import com.explorestack.protobuf.openrtb.LossReason;
import com.ironsource.adqualitysdk.sdk.i.bg;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class bk extends bg {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f821 = 0;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f825 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f826 = 94;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f827 = -1148853431;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f828 = -94115487;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static short[] f830;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static byte[] f829 = {-76, 64, 78, -74, 72, -80, 84, 103, -120, 68, 65, 69, 72, -85, 71, 84, -68, 96, -84, -117, -114, -118, -121, 100, -120, -101, 115, -81, -86, -91, 72, -95, 95, -104, -70, 66, -68, -44, -38, 34, -36, 36, -64, -13, 25, -57, -45, 43, -45, -56, 15, 46, -41, 39, -47, -33, 34, -45, -46, -11, -42, 46, -48, 46, 32, -40, 38, -34, 58, 9, -8, -44, 45, -35, 43, 37, -40, 41, 40, 15, 44, -44, 62, -98, 61, 41, -47, 41, -46, 21, -24, 44, -38, 110, -111, 42, 47, 43, 38, -59, 41, 58, -46, 46, 30, -22, -43, 39, -82, -107, 102, 107, -107, 107, -97, -97, -109, 111, -104, -69, -86, 121, -121, 116, -105, 108, -108, -107, -70, -97, -111, 105, -105, 111, -117, -72, 80, -120, 102, -119, 114, 101, -100, 108, -102, -108, 105, -104, -103, -66, -99, 101, -81, 125, -97, 118, -114, 117, -117, -83, 110, -126, 108, -125, 126, -73, -114, 108, -123, 125, -122, 120, 94, -81, 126, 123, 127, 114, -111, 125, 110, -122, 90, -80, 112, -127, -68, 95, -67, 84, -84, 87, -87, -113, 126, -81, -86, -82, -93, 64, -84, -65, 87, -117, -81, 64, 65, 95, -67, 82, 93, -95, -73, -36, 62, -41, 47, -44, 42, 12, -3, 44, 41, 45, 32, -61, 47, 60, -44, 8, -30, 34, -33, -78, 84, 82, -95, -86, 88, -126, 101, -71, 87, -72, 95, 86, -91, 79, -95, -83, -100, 101, -106, 112, -99, -105, 64, -69, 108, -99, -82, 41, -53, 34, -38, 33, -33, -7, 58, -42, 57, -46};

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static long f824 = 0;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f823 = 0;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static char f822 = 28605;

    class a extends ChartboostDelegate implements hf<ChartboostDelegate> {

        /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
        private static int f840 = 1;

        /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
        private static int f841;

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static long f842;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static char[] f843;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private ChartboostDelegate f844;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private ch f846;

        static {
            char[] cArr = new char[1261];
            ByteBuffer.wrap("8O¬Y\u0010\u0017\u0084Éh\u008cÝ_A\r5È\u0099\u0097\u000e]ò*föÊ¼¿p#=\u0097þ{¨àdTh8ø¬ \u0011b\u0085Gi\u001bÝÐA«6[\u009a\u0012\u000eÕò\u0080gYË\u001b¿å#¿\u0088b|>àêT®9v\u00ad.\u0011ð\u0085 joÞ_®\u001a:\f\u0086B\u0012\u009cþÙK\n×X£\u009d\u000fÂ\u0098\bd\u007fð£\\é)%µh\u0001«íýv1Â=®\u00ad:õ\u00877\u0013\u0012ÿNK\u0085×è \u0002\fE\u0098\u0085dÜñ\u001e]C)°µê\u001e7êkv¿Âû¯#;{\u0087¥\u0013õü:H\n\u0000C\u0094U(\u001b¼ÅP\u0080åSy\u0001\rÄ¡\u009b6QÊ&^úò°\u0087|\u001b1¯òC¤Øhld\u0000ã\u0094\u00ad)e½}Q\u001aåÛy\u009d\u000eW¢&6ÂÊ\u009d_Có\u0011\u0087Ó\u001b©°sD#Øýl°\u0001b\u009ca\bw´9 çÌ¢yqå#\u0091æ=¹ªsV\u0004ÂØn\u0092\u001b^\u0087\u00133Ðß\u0086DJðF\u009cÁ\b\u008fµG!ZÍ8yóå»\u0092D>\"ªÂV¤Ãeo%\u001bË\u0087\u0091,LØ\u0010DÄð\u0080\u009dX\t\u0000µÞ!\u008eÎAzqb\u009aö\u008cJÂÞ\u001c2Y\u0087\u008a\u001bØo\u001dÃBT\u0088¨ÿ<#\u0090iå¥yèÍ+!}º±\u000e½b:ötK¼ß£3Ë\u0087\u0012\u001bAl\u0082ÀÅT\u0006¨y=\u0091\u0091Îå\u001cyvÒ°&úº$\u000e|c¾÷óK=Å¤Q²íüy\"\u0095g ´¼æÈ#d|ó¶\u000fÁ\u009b\u001d7WB\u009bÞÖj\u0015\u0086C\u001d\u008f©\u0083Å\u0004QJì\u0082x\u009a\u0094ð 0¼aË°gÁó%\u000fz\u009a¤6öB4ÞNu\u0094\u0081Ä\u001d\u001a©WÄ\u0085\u0000C\u0094U(\u001b¼ÅP\u0080åSy\u0001\rÄ¡\u009b6QÊ&^úò°\u0087|\u001b1¯òC¤Øhld\u0000ã\u0094\u00ad)e½}Q\u0017åÑy\u0096\u000eY¢&6ÂÊ\u009d_Có\u0011\u0087Ó\u001b©°sD#Øýl°\u0001b\u0000C\u0094U(\u001b¼ÅP\u0080åSy\u0001\rÄ¡\u009b6QÊ&^úò°\u0087|\u001b1¯òC¤Øhld\u0000ã\u0094\u00ad)e½zQ\u0012åËy\u0085\u000e^¢\u000e6ÕÊ _Hó\u0017\u0087Å\u001b¯°iD#Øýl¥\u0001g\u0095*)äÆÜRÊî\u0084zZ\u0096\u001f#Ì¿\u009eË[g\u0004ðÎ\f¹\u0098e4/AãÝ®im\u0085;\u001e÷ªûÆ|R2ïú{â\u0097\u008b#J¿\u001aÈÁd\u0095ðG\f\u0013\u0099ð5\u0092AKÝ'v÷\u0082»\u001e\u007fª'ÇåS½ïv{6\u0000C\u0094U(\u001b¼ÅP\u0080åSy\u0001\rÄ¡\u009b6QÊ&^úò°\u0087|\u001b1¯òC¤Øhld\u0000ô\u0094¬)n½KQ\u0017åÜy§\u000eW¢\u001e6ÙÊ\u008c_Uó\u0017\u0087í\u001b²°hD2ØÕl¡\u0001~\u009589à\u00adö\u0011¸\u0085fi#Üð@¢4g\u00988\u000fòó\u0085gYË\u0013¾ß\"\u0092\u0096Qz\u0007áËUÇ9@\u00ad\u000e\u0010Æ\u0084Þh¹Üx@>7ô\u009b\u0081\u000f`ó8fàÊ\u0081¾s\"\u000e\u0089Êþ\u009bj\u008dÖÃB\u001d®X\u001b\u008b\u0087Ùó\u001c_CÈ\u00894þ \"\fhy¤åéQ*½|&°\u0092¼þ,jt×¶C\u0093¯Ï\u001b\u0004\u0087ið\u0083\\ÄÈ\u00044]¡\u009f\rÂy5åjN°ºê&\r\u0092yÿ¦kàqÄåÒY\u009cÍB!\u0007\u0094Ô\b\u0086|CÐ\u001cGÖ»¡/}\u00837öûj¶Þu2#©ï\u001dãqdå*XâÌÿ \u009d\u0094V\b\u001e\u007fáÓ\u0087Gg»\u0001.À\u0082\u0080öjj5Áï5µ©R\u001d&pùä¿\u0000C\u0094U(\u001b¼ÅP\u0080åSy\u0001\rÄ¡\u009b6QÊ&^úò°\u0087|\u001b1¯òC¤Øhld\u0000ã\u0094\u00ad)e½zQ\u0012åËy\u0098\u000e[¢\u001c6ßÊ¤_Ió\u0011\u0087Å\u001b\u009c°jD'ØçßXKN÷\u0000cÞ\u008f\u009b:H¦\u001aÒß~\u0080éJ\u0015=\u0081á-«XgÄ*pé\u009c¿\u0007s³\u007fßøK¶ö~bf\u008e\f:Ì¦\u009dÑL}9éØ\u0015\u0080\u0080X,9XËÄ¶or)²½¤\u0001ê\u00954yqÌ¢Pð$5\u0088j\u001f ã×w\u000bÛA®\u008d2À\u0086\u0003jUñ\u0099E\u0095)\u0012½\\\u0000\u0094\u0094\u008cxæÌ Pg'¨\u008bÓ\u001f2ãjv²ÚÓ®!2\\\u0099\u0098\r\u0003\u0099\u0015%[±\u0085]Àè\u0013tA\u0000\u0084¬Û;\u0011ÇfSºÿð\u008a<\u0016q¢²NäÕ(a$\r£\u0099í$%°:\\Rè\u008btÅ\u0003\u001e¯N;\u0095ÇäR\tþQ\u008a\u0085\u0016Ü½*IgÕ§\u0000C\u0094U(\u001b¼ÅP\u0080åSy\u0001\rÄ¡\u009b6QÊ&^úò°\u0087|\u001b1¯òC¤Øhld\u0000ã\u0094\u00ad)e½xQ\u001aåÑy\u0099\u000ef¢\u00006þÊ\u008c_Eó\f\u0087Ò\u001b¹°YD;Øýl²\u0001e\u008cz\u0018l¤\"0üÜ¹ijõ8\u0081ý-¢ºhF\u001fÒÃ~\u0089\u000bE\u0097\b#ËÏ\u009dTQà]\u008cÚ\u0018\u0094¥\\1WÝ#iôõ¿\u0082n.\u0015ºùF¹Ó|\u007f1\u000bß\u0097\u008b<QÈ-TÂà\u0086\u008dQ\u0019\u001b¥Ã1\u0091ÞZjrö,\u0082ï.¡\u0000d\u0094T(\u001e¼çP\u0095åDy\u001d\rÎ¡«6IÊ\u000b^üò·\u0087_\u001b9¯áC\u0093Øbl$\u0000á\u0094\u00ad)s½SQ\u001aåÌy\u009c\u000e]¢\u0001JæÞðb¾ö`\u001a%¯ö3¤Gaë>|ô\u0080\u0083\u0014_¸\u0015ÍÙQ\u0094åW\t\u0001\u0092Í&ÁJQÞ\tcË÷î\u001b²¯y3\u0014Dþè¹|y\u0080 \u0015â¹¿ÍWQ\u001dúÈ\u000e\u0093\u0092C&\u0010KÎß\u008ac{÷\t\u0018Ã¬ÿ0¶\u0000C\u0094U(\u001b¼ÅP\u0080åSy\u0001\rÄ¡\u009b6QÊ&^úò°\u0087|\u001b1¯òC¤Øhld\u0000ã\u0094\u00ad)e½}Q\u001aåÛy\u009d\u000eW¢=6ÉÊ\u009e_Gó\u0011\u0087Ä\u001b¸°~D\u0001Øýlµ\u0001k\u0095$Ø0L&ðhd¶\u0088ó= ¡rÕ·yèî\"\u0012U\u0086\u0089*Ã_\u000fÃBw\u0081\u009b×\u0000\u001b´\u0017Ø\u0090LÞñ\u0016e\u000b\u0089i=¢¡êÖ\u0015zsî\u0093\u0012õ\u00874+t_\u0081ÃËh\u001e\u009cE\u0000\u0095´ÆÙ\u0018M\\ñ\u00adeß\u008a\u0015>)¢`\u0000C\u0094U(\u001b¼ÅP\u0080åSy\u0001\rÄ¡\u009b6QÊ&^úò°\u0087|\u001b1¯òC¤Øhld\u0000ã\u0094\u00ad)e½zQ\u0012åËy\u0098\u000e[¢\u001c6ßÊ»_Có\u0014\u0087Á\u001b¯°~D2Øðl\u0087\u0001g\u0095/)í½ªãEwSË\u001d_Ã³\u0086\u0006U\u009a\u0007îÂB\u009dÕW) ½ü\u0011¶dzø7Lô ¢;n\u008fbãåw«Êc^{²\u0011\u0006Ñ\u009a\u0080íQA;ÕÏ)\u0098¼A\u0010\u0017dÂø¾Sx§\u0007;û\u008f³âmv\"SÝÇË{\u0085ï[\u0003\u001e¶Í*\u009f^Zò\u0005eÏ\u0099¸\rd¡.ÔâH¯ül\u0010:\u008bö?úS}Ç3zûîã\u0002\u0089¶O*\b]Çñ£eW\u0099\u0000\fÙ \u008fÔZH&ãà\u0017\u009f\u008bc?+RõÆº\u0000C\u0094U(\u001b¼ÅP\u0080åSy\u0001\rÄ¡\u009b6QÊ&^úò°\u0087|\u001b1¯òC¤Øhld\u0000ã\u0094\u00ad)e½}Q\u0014åÕy\u0085\u000e^¢\n6ØÊ\u008c_tó\u0006\u0087×\u001b¼°hD3Øñlµ\u0001X\u0095\")ì½ Rm\u0018O\u008cY0\u0017¤ÉH\u008cý_a\r\u0015È¹\u0097.]Ò*Föê¼\u009fp\u0003=·þ[¨Àdth\u0018ï\u008c¡1i¥vI\u001eýÇa\u0089\u0016Rº\u0002.ÙÒ·GOë\u0018\u009fÍ\u0003£¨r\\>Àüt\u008b\u0019k\u008d#1á¥¦\u0000C\u0094U(\u001b¼ÅP\u0080åSy\u0001\rÄ¡\u009b6QÊ&^úò°\u0087|\u001b1¯òC¤Øhld\u0000ð\u0094\u00ad)m½RQ?åÑy\u0086\u000eB¢\u00036ÍÊ\u0090_pó\n\u0087Ä\u001b¸°uJ¦Þ°bþö \u001ae¯¶3äG!ë~|´\u0080Ã\u0014\u001f¸UÍ\u0099QÔå\u0017\tA\u0092\u008d&\u0081J\u0006ÞHc\u0080÷\u0098\u001bÿ¯>3xD²èÃ|'\u0080\\\u0015¯¹çÍ<¦\u00112\u0007\u008eI\u001a\u0097öÒC\u0001ßS«\u0096\u0007É\u0090\u0003ltø¨Tâ!.½c\t åö~:Ê6¦±2ÿ\u008f7\u001b*÷HC\u0083ßË¨4\u0004R\u0090²lÔù\u0015UU!»½á\u0016\u0018âi~§Êú\u0004\u008b\u0090\u009d,Ó¸\rTHá\u009b}É\t\f¥S2\u0099ÎîZ2öx\u0083´\u001fù«:GlÜ h¬\u0004+\u0090e-\u00ad¹¿UÝá\u0019}I\n\u0093¦Æ2\bÎH[\u0094÷Î".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 1261);
            f843 = cArr;
            f842 = 1789644728707159101L;
        }

        a(ChartboostDelegate chartboostDelegate, ch chVar) {
            this.f844 = chartboostDelegate;
            this.f846 = chVar;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static String m5492(int i10, char c10, int i11) {
            String str;
            synchronized (d.f1646) {
                try {
                    char[] cArr = new char[i11];
                    d.f1647 = 0;
                    while (true) {
                        int i12 = d.f1647;
                        if (i12 < i11) {
                            cArr[i12] = (char) ((((long) f843[i10 + i12]) ^ (((long) i12) * f842)) ^ ((long) c10));
                            d.f1647 = i12 + 1;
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

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private ChartboostDelegate m5493() {
            int i10 = f841;
            ChartboostDelegate chartboostDelegate = this.f844;
            f840 = (i10 + 3) % 128;
            return chartboostDelegate;
        }

        public void didCacheInPlay(String str) {
            bk.this.m5409(this, this.f846, m5492((ViewConfiguration.getEdgeSlop() >> 16) + 1158, (char) (19173 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)), TextUtils.lastIndexOf("", '0', 0, 0) + 34).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f844;
            if (chartboostDelegate != null) {
                f840 = (f841 + 69) % 128;
                chartboostDelegate.didCacheInPlay(str);
            }
            f841 = (f840 + 47) % 128;
        }

        public void didCacheInterstitial(String str) {
            f841 = (f840 + 71) % 128;
            bk.this.m5409(this, this.f846, m5492(87 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1), ImageFormat.getBitsPerPixel(0) + 40).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f844;
            if (chartboostDelegate != null) {
                chartboostDelegate.didCacheInterstitial(str);
            }
            int i10 = f841 + 21;
            f840 = i10 % 128;
            if (i10 % 2 == 0) {
                throw null;
            }
        }

        public void didCacheMoreApps(String str) {
            f841 = (f840 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) % 128;
            bk.this.m5409(this, this.f846, m5492((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 412, (char) (TextUtils.getOffsetAfter("", 0) + 14755), View.MeasureSpec.getSize(0) + 35).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f844;
            if (chartboostDelegate != null) {
                int i10 = f840 + 33;
                f841 = i10 % 128;
                int i11 = i10 % 2;
                chartboostDelegate.didCacheMoreApps(str);
                if (i11 != 0) {
                    int i12 = 62 / 0;
                }
            }
            f841 = (f840 + 41) % 128;
        }

        public void didCacheRewardedVideo(String str) {
            bk.this.m5409(this, this.f846, m5492(Color.alpha(0) + 831, (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1), (Process.myPid() >> 22) + 40).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f844;
            if (chartboostDelegate != null) {
                f841 = (f840 + 103) % 128;
                chartboostDelegate.didCacheRewardedVideo(str);
                f841 = (f840 + 87) % 128;
            }
        }

        public void didClickInterstitial(String str) {
            f840 = (f841 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
            bk.this.m5409(this, this.f846, m5492(250 - Process.getGidForName(""), (char) ExpandableListView.getPackedPositionGroup(0L), KeyEvent.getDeadChar(0, 0) + 39).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f844;
            if (chartboostDelegate != null) {
                chartboostDelegate.didClickInterstitial(str);
            }
            int i10 = f841 + 27;
            f840 = i10 % 128;
            if (i10 % 2 == 0) {
                throw null;
            }
        }

        public void didClickMoreApps(String str) {
            f841 = (f840 + 93) % 128;
            bk.this.m5409(this, this.f846, m5492((ViewConfiguration.getScrollDefaultDelay() >> 16) + 600, (char) (10737 - (ViewConfiguration.getPressedStateDuration() >> 16)), TextUtils.indexOf("", "") + 35).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f844;
            if (chartboostDelegate != null) {
                chartboostDelegate.didClickMoreApps(str);
                f841 = (f840 + 9) % 128;
            }
            int i10 = f840 + 91;
            f841 = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 28 / 0;
            }
        }

        public void didClickRewardedVideo(String str) {
            bk.this.m5409(this, this.f846, m5492(998 - (ViewConfiguration.getLongPressTimeout() >> 16), (char) (21406 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), Color.alpha(0) + 40).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f844;
            if (chartboostDelegate != null) {
                int i10 = f840 + 109;
                f841 = i10 % 128;
                int i11 = i10 % 2;
                chartboostDelegate.didClickRewardedVideo(str);
                if (i11 != 0) {
                    throw null;
                }
                f841 = (f840 + 71) % 128;
            }
        }

        public void didCloseInterstitial(String str) {
            f841 = (f840 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) % 128;
            bk.this.m5409(this, this.f846, m5492((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + LossReason.LOSS_REASON_CREATIVE_FILTERED_ANIMATION_TOO_LONG_VALUE, (char) (Color.blue(0) + 50663), 40 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f844;
            if (chartboostDelegate != null) {
                chartboostDelegate.didCloseInterstitial(str);
                f841 = (f840 + 5) % 128;
            }
        }

        public void didCloseMoreApps(String str) {
            f840 = (f841 + 61) % 128;
            bk.this.m5409(this, this.f846, m5492(565 - Drawable.resolveOpacity(0, 0), (char) (TextUtils.getOffsetBefore("", 0) + 57115), View.MeasureSpec.makeMeasureSpec(0, 0) + 35).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f844;
            if (chartboostDelegate != null) {
                f840 = (f841 + 31) % 128;
                chartboostDelegate.didCloseMoreApps(str);
            }
        }

        public void didCloseRewardedVideo(String str) {
            f841 = (f840 + 13) % 128;
            bk.this.m5409(this, this.f846, m5492(958 - (Process.myPid() >> 22), (char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 58117), Color.green(0) + 40).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f844;
            if (chartboostDelegate != null) {
                chartboostDelegate.didCloseRewardedVideo(str);
                f840 = (f841 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
            }
        }

        public void didCompleteInterstitial(String str) {
            f840 = (f841 + 33) % 128;
            bk.this.m5409(this, this.f846, m5492(330 - TextUtils.indexOf((CharSequence) "", '0'), (char) (50847 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))), ((Process.getThreadPriority(0) + 20) >> 6) + 42).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f844;
            if (chartboostDelegate != null) {
                f841 = (f840 + 3) % 128;
                chartboostDelegate.didCompleteInterstitial(str);
            }
            f840 = (f841 + 29) % 128;
        }

        public void didCompleteRewardedVideo(String str, int i10) {
            bk.this.m5409(this, this.f846, m5492(1038 - TextUtils.indexOf("", ""), (char) ((-1) - TextUtils.lastIndexOf("", '0', 0)), TextUtils.lastIndexOf("", '0', 0) + 44).intern(), str, Integer.valueOf(i10));
            ChartboostDelegate chartboostDelegate = this.f844;
            if (chartboostDelegate != null) {
                f841 = (f840 + 27) % 128;
                chartboostDelegate.didCompleteRewardedVideo(str, i10);
            }
            f840 = (f841 + 35) % 128;
        }

        public void didDismissInterstitial(String str) {
            f841 = (f840 + 65) % 128;
            bk.this.m5409(this, this.f846, m5492(TextUtils.lastIndexOf("", '0', 0) + TsExtractor.TS_STREAM_TYPE_AC4, (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 25306), 41 - (ViewConfiguration.getTapTimeout() >> 16)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f844;
            if (chartboostDelegate != null) {
                f841 = (f840 + 21) % 128;
                chartboostDelegate.didDismissInterstitial(str);
            }
        }

        public void didDismissMoreApps(String str) {
            f840 = (f841 + 3) % 128;
            bk.this.m5409(this, this.f846, m5492(AndroidCharacter.getMirror('0') + 480, (char) KeyEvent.normalizeMetaState(0), 37 - View.MeasureSpec.makeMeasureSpec(0, 0)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f844;
            if (chartboostDelegate != null) {
                int i10 = f841 + 39;
                f840 = i10 % 128;
                int i11 = i10 % 2;
                chartboostDelegate.didDismissMoreApps(str);
                if (i11 == 0) {
                    throw null;
                }
            }
        }

        public void didDismissRewardedVideo(String str) {
            f841 = (f840 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
            bk.this.m5409(this, this.f846, m5492((ViewConfiguration.getJumpTapTimeout() >> 16) + 916, (char) View.resolveSizeAndState(0, 0, 0), 41 - TextUtils.lastIndexOf("", '0')).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f844;
            if (chartboostDelegate != null) {
                int i10 = f840 + 15;
                f841 = i10 % 128;
                int i11 = i10 % 2;
                chartboostDelegate.didDismissRewardedVideo(str);
                if (i11 != 0) {
                    throw null;
                }
            }
        }

        public void didDisplayInterstitial(String str) {
            f841 = (f840 + 29) % 128;
            bk.this.m5409(this, this.f846, m5492(290 - (ViewConfiguration.getScrollBarSize() >> 8), (char) (ViewCompat.MEASURED_STATE_MASK - Color.rgb(0, 0, 0)), 41 - (ViewConfiguration.getPressedStateDuration() >> 16)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f844;
            if (chartboostDelegate != null) {
                int i10 = f841 + 31;
                f840 = i10 % 128;
                int i11 = i10 % 2;
                chartboostDelegate.didDisplayInterstitial(str);
                if (i11 == 0) {
                    int i12 = 43 / 0;
                }
            }
        }

        public void didDisplayMoreApps(String str) {
            f841 = (f840 + 71) % 128;
            bk.this.m5409(this, this.f846, m5492(635 - KeyEvent.getDeadChar(0, 0), (char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 3392), 38 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f844;
            if (chartboostDelegate != null) {
                chartboostDelegate.didDisplayMoreApps(str);
            }
            f840 = (f841 + 5) % 128;
        }

        public void didDisplayRewardedVideo(String str) {
            bk.this.m5409(this, this.f846, m5492((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 1080, (char) (6155 - TextUtils.indexOf((CharSequence) "", '0', 0)), 42 - (ViewConfiguration.getLongPressTimeout() >> 16)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f844;
            if (chartboostDelegate != null) {
                f841 = (f840 + 45) % 128;
                chartboostDelegate.didDisplayRewardedVideo(str);
            }
            f840 = (f841 + 101) % 128;
        }

        public void didFailToLoadInPlay(String str, CBError.CBImpressionError cBImpressionError) {
            f840 = (f841 + 101) % 128;
            bk.this.m5409(this, this.f846, m5492(ExpandableListView.getPackedPositionChild(0L) + 1192, (char) (TextUtils.indexOf("", "") + 42578), View.MeasureSpec.getMode(0) + 38).intern(), str, cBImpressionError);
            ChartboostDelegate chartboostDelegate = this.f844;
            if (chartboostDelegate != null) {
                chartboostDelegate.didFailToLoadInPlay(str, cBImpressionError);
                f841 = (f840 + 97) % 128;
            }
        }

        public void didFailToLoadInterstitial(String str, CBError.CBImpressionError cBImpressionError) {
            bk.this.m5409(this, this.f846, m5492((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 127, (char) (ExpandableListView.getPackedPositionType(0L) + 39970), 44 - (Process.myTid() >> 22)).intern(), str, cBImpressionError);
            ChartboostDelegate chartboostDelegate = this.f844;
            if (chartboostDelegate != null) {
                f841 = (f840 + 23) % 128;
                chartboostDelegate.didFailToLoadInterstitial(str, cBImpressionError);
                f841 = (f840 + 67) % 128;
            }
        }

        public void didFailToLoadMoreApps(String str, CBError.CBImpressionError cBImpressionError) {
            f840 = (f841 + 71) % 128;
            bk.this.m5409(this, this.f846, m5492(488 - View.resolveSizeAndState(0, 0, 0), (char) (29063 - (ViewConfiguration.getTapTimeout() >> 16)), 39 - ImageFormat.getBitsPerPixel(0)).intern(), str, cBImpressionError);
            ChartboostDelegate chartboostDelegate = this.f844;
            if (chartboostDelegate != null) {
                f840 = (f841 + 73) % 128;
                chartboostDelegate.didFailToLoadMoreApps(str, cBImpressionError);
            }
        }

        public void didFailToLoadRewardedVideo(String str, CBError.CBImpressionError cBImpressionError) {
            f841 = (f840 + 99) % 128;
            bk.this.m5409(this, this.f846, m5492(871 - TextUtils.indexOf("", "", 0), (char) (TextUtils.indexOf((CharSequence) "", '0') + 55412), MotionEvent.axisFromString("") + 46).intern(), str, cBImpressionError);
            ChartboostDelegate chartboostDelegate = this.f844;
            if (chartboostDelegate != null) {
                chartboostDelegate.didFailToLoadRewardedVideo(str, cBImpressionError);
            }
            int i10 = f841 + 25;
            f840 = i10 % 128;
            if (i10 % 2 == 0) {
                throw null;
            }
        }

        public void didFailToRecordClick(String str, CBError.CBClickError cBClickError) {
            bk.this.m5409(this, this.f846, m5492(672 - Color.argb(0, 0, 0, 0), (char) ((-1) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), 39 - TextUtils.getOffsetBefore("", 0)).intern(), str, cBClickError);
            ChartboostDelegate chartboostDelegate = this.f844;
            if (chartboostDelegate != null) {
                int i10 = f840 + 37;
                f841 = i10 % 128;
                int i11 = i10 % 2;
                chartboostDelegate.didFailToRecordClick(str, cBClickError);
                if (i11 != 0) {
                    int i12 = 49 / 0;
                }
            }
            f840 = (f841 + 9) % 128;
        }

        public void didInitialize() {
            f840 = (f841 + 63) % 128;
            bk.this.m5409(this, this.f846, m5492((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 1228, (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 1223), ExpandableListView.getPackedPositionChild(0L) + 33).intern(), new Object[0]);
            ChartboostDelegate chartboostDelegate = this.f844;
            if (chartboostDelegate != null) {
                f841 = (f840 + 15) % 128;
                chartboostDelegate.didInitialize();
            }
        }

        public void didPauseClickForConfirmation(Activity activity) {
            bk.this.m5409(this, this.f846, m5492((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 710, (char) (35897 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)), ExpandableListView.getPackedPositionChild(0L) + 48).intern(), activity);
            ChartboostDelegate chartboostDelegate = this.f844;
            if (chartboostDelegate != null) {
                f840 = (f841 + 105) % 128;
                try {
                    chartboostDelegate.getClass().getDeclaredMethod(m5492(758 - (ViewConfiguration.getTapTimeout() >> 16), (char) (TextUtils.lastIndexOf("", '0', 0) + 1), (ViewConfiguration.getScrollBarSize() >> 8) + 28).intern(), Activity.class).invoke(this.f844, activity);
                    return;
                } catch (Throwable unused) {
                }
            }
            int i10 = f841 + 103;
            f840 = i10 % 128;
            if (i10 % 2 == 0) {
                int i11 = 2 / 0;
            }
        }

        public boolean shouldDisplayInterstitial(String str) {
            bk.this.m5409(this, this.f846, m5492(44 - ((Process.getThreadPriority(0) + 20) >> 6), (char) (44634 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))), 44 - (Process.myTid() >> 22)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f844;
            if (chartboostDelegate != null) {
                f841 = (f840 + 65) % 128;
                return chartboostDelegate.shouldDisplayInterstitial(str);
            }
            int i10 = f840 + 15;
            f841 = i10 % 128;
            if (i10 % 2 == 0) {
                return false;
            }
            throw null;
        }

        public boolean shouldDisplayMoreApps(String str) {
            f841 = (f840 + 75) % 128;
            bk.this.m5409(this, this.f846, m5492(KeyEvent.getDeadChar(0, 0) + 448, (char) (Gravity.getAbsoluteGravity(0, 0) + 65240), 40 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f844;
            if (chartboostDelegate == null) {
                f841 = (f840 + 25) % 128;
                return false;
            }
            int i10 = f840 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
            f841 = i10 % 128;
            if (i10 % 2 == 0) {
                return chartboostDelegate.shouldDisplayMoreApps(str);
            }
            chartboostDelegate.shouldDisplayMoreApps(str);
            throw null;
        }

        public boolean shouldDisplayRewardedVideo(String str) {
            f841 = (f840 + 5) % 128;
            bk.this.m5409(this, this.f846, m5492((KeyEvent.getMaxKeyCode() >> 16) + 786, (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 19110), 45 - KeyEvent.keyCodeFromString("")).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f844;
            if (chartboostDelegate == null) {
                return false;
            }
            int i10 = f841 + 13;
            f840 = i10 % 128;
            if (i10 % 2 != 0) {
                return chartboostDelegate.shouldDisplayRewardedVideo(str);
            }
            boolean zShouldDisplayRewardedVideo = chartboostDelegate.shouldDisplayRewardedVideo(str);
            int i11 = 49 / 0;
            return zShouldDisplayRewardedVideo;
        }

        public boolean shouldRequestInterstitial(String str) {
            f841 = (f840 + 55) % 128;
            bk.this.m5409(this, this.f846, m5492(ViewConfiguration.getEdgeSlop() >> 16, (char) (14347 - Process.getGidForName("")), 44 - ((Process.getThreadPriority(0) + 20) >> 6)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f844;
            if (chartboostDelegate != null) {
                return chartboostDelegate.shouldRequestInterstitial(str);
            }
            f840 = (f841 + 99) % 128;
            return false;
        }

        public boolean shouldRequestMoreApps(String str) {
            f840 = (f841 + 57) % 128;
            bk.this.m5409(this, this.f846, m5492(373 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (char) View.combineMeasuredStates(0, 0), TextUtils.indexOf("", "") + 40).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f844;
            if (chartboostDelegate == null) {
                f840 = (f841 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
                return false;
            }
            int i10 = f840 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
            f841 = i10 % 128;
            if (i10 % 2 == 0) {
                return chartboostDelegate.shouldRequestMoreApps(str);
            }
            chartboostDelegate.shouldRequestMoreApps(str);
            throw null;
        }

        public void willDisplayVideo(String str) {
            f840 = (f841 + 75) % 128;
            bk.this.m5409(this, this.f846, m5492((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1123, (char) View.resolveSizeAndState(0, 0, 0), 35 - TextUtils.getOffsetBefore("", 0)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f844;
            if (chartboostDelegate != null) {
                chartboostDelegate.willDisplayVideo(str);
                f840 = (f841 + 95) % 128;
            }
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.hf
        /* JADX INFO: renamed from: ﾒ */
        public final /* synthetic */ ChartboostDelegate mo5358() {
            f841 = (f840 + 101) % 128;
            ChartboostDelegate chartboostDelegateM5493 = m5493();
            f841 = (f840 + 69) % 128;
            return chartboostDelegateM5493;
        }
    }

    public bk(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private static Object m5472() {
        int i10 = f821 + 79;
        f825 = i10 % 128;
        if (i10 % 2 != 0) {
            return Chartboost.getDelegate();
        }
        Chartboost.getDelegate();
        throw null;
    }

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private static boolean m5473() {
        f825 = (f821 + 31) % 128;
        boolean z10 = m5472() instanceof a;
        f821 = (f825 + 83) % 128;
        return z10;
    }

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private static boolean m5474() {
        f821 = (f825 + 93) % 128;
        boolean zIsWebViewEnabled = Chartboost.isWebViewEnabled();
        int i10 = f825 + 45;
        f821 = i10 % 128;
        if (i10 % 2 == 0) {
            return zIsWebViewEnabled;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private static Object m5475() {
        f825 = (f821 + 5) % 128;
        com.chartboost.sdk.impl.a aVar = com.chartboost.sdk.g.d;
        int i10 = f821 + 99;
        f825 = i10 % 128;
        if (i10 % 2 != 0) {
            return aVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    static /* synthetic */ boolean m5476() {
        int i10 = f821 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f825 = i10 % 128;
        if (i10 % 2 != 0) {
            return m5474();
        }
        int i11 = 88 / 0;
        return m5474();
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    static /* synthetic */ Object m5477() {
        int i10 = f821 + 31;
        f825 = i10 % 128;
        if (i10 % 2 == 0) {
            m5472();
            throw null;
        }
        Object objM5472 = m5472();
        int i11 = f825 + 9;
        f821 = i11 % 128;
        if (i11 % 2 == 0) {
            return objM5472;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    static /* synthetic */ Object m5478() {
        int i10 = f825 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE;
        f821 = i10 % 128;
        if (i10 % 2 == 0) {
            return m5475();
        }
        m5475();
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m5479(CBInPlay cBInPlay) {
        int i10 = f825 + 103;
        f821 = i10 % 128;
        if (i10 % 2 != 0) {
            cBInPlay.getLocation();
            throw null;
        }
        String location = cBInPlay.getLocation();
        int i11 = f825 + 57;
        f821 = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 47 / 0;
        }
        return location;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ a m5480(bk bkVar, ChartboostDelegate chartboostDelegate, ch chVar) {
        int i10 = f825 + 61;
        f821 = i10 % 128;
        if (i10 % 2 != 0) {
            bkVar.m5485(chartboostDelegate, chVar);
            throw null;
        }
        a aVarM5485 = bkVar.m5485(chartboostDelegate, chVar);
        f825 = (f821 + 45) % 128;
        return aVarM5485;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ String m5484(CBInPlay cBInPlay) {
        f825 = (f821 + 101) % 128;
        String strM5490 = m5490(cBInPlay);
        int i10 = f821 + 23;
        f825 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 51 / 0;
        }
        return strM5490;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ void m5488(bk bkVar, ch chVar) {
        int i10 = f821 + 55;
        f825 = i10 % 128;
        int i11 = i10 % 2;
        bkVar.m5483(chVar);
        if (i11 == 0) {
            int i12 = 40 / 0;
        }
        f825 = (f821 + 83) % 128;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ void m5491(ChartboostDelegate chartboostDelegate) {
        int i10 = f825 + 3;
        f821 = i10 % 128;
        int i11 = i10 % 2;
        m5487(chartboostDelegate);
        if (i11 != 0) {
            int i12 = 74 / 0;
        }
        f825 = (f821 + 73) % 128;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ String m5481(CBInPlay cBInPlay) {
        f821 = (f825 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE) % 128;
        String strM5479 = m5479(cBInPlay);
        f825 = (f821 + 17) % 128;
        return strM5479;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ boolean m5489(bk bkVar) {
        f821 = (f825 + 1) % 128;
        boolean zM5473 = m5473();
        f821 = (f825 + 17) % 128;
        return zM5473;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m5490(CBInPlay cBInPlay) {
        f821 = (f825 + 5) % 128;
        String appName = cBInPlay.getAppName();
        int i10 = f821 + 45;
        f825 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 69 / 0;
        }
        return appName;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0126 A[PHI: r5
      0x0126: PHI (r5v20 char) = (r5v1 char), (r5v0 char) binds: [B:70:0x03a6, B:23:0x0120] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final java.lang.Class mo5351(java.lang.String r17) {
        /*
            Method dump skipped, instruction units count: 1136
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bk.mo5351(java.lang.String):java.lang.Class");
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m5483(ch chVar) {
        int i10 = f821 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE;
        f825 = i10 % 128;
        if (i10 % 2 == 0) {
            m5487(m5485((ChartboostDelegate) m5472(), chVar));
            int i11 = 34 / 0;
        } else {
            m5487(m5485((ChartboostDelegate) m5472(), chVar));
        }
        f821 = (f825 + 97) % 128;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﾇ */
    final Map<String, bg.e> mo5353() {
        HashMap map = new HashMap();
        map.put(m5486((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1148853583, (short) KeyEvent.getDeadChar(0, 0), Color.rgb(0, 0, 0) + 110892818, (byte) ((-117) - TextUtils.lastIndexOf("", '0', 0, 0)), (ViewConfiguration.getJumpTapTimeout() >> 16) - 95).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bk.3
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                bk.m5488(bk.this, chVar);
                return null;
            }
        });
        map.put(m5486(Color.alpha(0) + 1148853596, (short) View.resolveSizeAndState(0, 0, 0), 94115590 - (ViewConfiguration.getEdgeSlop() >> 16), (byte) ((ViewConfiguration.getTouchSlop() >> 8) + 127), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) - 95).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bk.4
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bk.m5477();
            }
        });
        map.put(m5482("ፁᏪ뻽뚪\u0d0dꖢ埖\u2453⬣랪ꤐꫴ▩\udc2d⚰湾\uf002\u12b6斛ꓵꬮ㎲鑀肋柴펉ࠐ", (char) (13005 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))), "\u0000\u0000\u0000\u0000", (-2048712145) - TextUtils.getOffsetAfter("", 0), "⿹\ue322춅켲").intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bk.5
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bk.m5478();
            }
        });
        map.put(m5486(1148853617 - (ViewConfiguration.getTapTimeout() >> 16), (short) (ViewConfiguration.getScrollBarSize() >> 8), ExpandableListView.getPackedPositionChild(0L) + 94115587, (byte) (View.combineMeasuredStates(0, 0) - 82), (Process.myPid() >> 22) - 95).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bk.1
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bk.m5480(bk.this, (ChartboostDelegate) list.get(0), chVar);
            }
        });
        map.put(m5486(View.resolveSizeAndState(0, 0, 0) + 1148853643, (short) (Process.myTid() >> 22), 94115602 - (ViewConfiguration.getJumpTapTimeout() >> 16), (byte) (45 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))), (-95) - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bk.2
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                bk.m5491((ChartboostDelegate) list.get(0));
                return null;
            }
        });
        map.put(m5486(1148853665 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (short) View.MeasureSpec.getMode(0), TextUtils.indexOf((CharSequence) "", '0') + 94115593, (byte) ((-85) - TextUtils.indexOf("", "", 0, 0)), (-95) - KeyEvent.normalizeMetaState(0)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bk.10
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return Boolean.valueOf(bk.m5476());
            }
        });
        map.put(m5486(7648 - AndroidCharacter.getMirror('0'), (short) KeyEvent.getDeadChar(0, 0), 94115590 - TextUtils.indexOf("", ""), (byte) (99 - View.MeasureSpec.makeMeasureSpec(0, 0)), (-95) - View.combineMeasuredStates(0, 0)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bk.6
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bk.m5481((CBInPlay) list.get(0));
            }
        });
        map.put(m5482("\ud9c3阄⣵\uf8d6\uaad8\ufb0cⷱ\ue806柙\uf12c", (char) KeyEvent.keyCodeFromString(""), "\u0000\u0000\u0000\u0000", Process.myPid() >> 22, "ᄂ骃⪱듥").intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bk.7
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bk.m5484((CBInPlay) list.get(0));
            }
        });
        map.put(m5486((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 1148853691, (short) (TextUtils.indexOf((CharSequence) "", '0') + 1), 94115592 - View.combineMeasuredStates(0, 0), (byte) ((-39) - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), Color.blue(0) - 95).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bk.9
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return Boolean.valueOf(bk.m5489(bk.this));
            }
        });
        int i10 = f821 + 21;
        f825 = i10 % 128;
        if (i10 % 2 != 0) {
            return map;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m5482(String str, char c10, String str2, int i10, String str3) {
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
                        cArr6[i15] = (char) (((((long) (c12 ^ cArr3[i15])) ^ f824) ^ ((long) f823)) ^ ((long) f822));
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

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private a m5485(ChartboostDelegate chartboostDelegate, ch chVar) {
        a aVar = new a(chartboostDelegate, chVar);
        int i10 = f825 + 61;
        f821 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 78 / 0;
        }
        return aVar;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static void m5487(ChartboostDelegate chartboostDelegate) {
        int i10 = f825 + 105;
        f821 = i10 % 128;
        int i11 = i10 % 2;
        Chartboost.setDelegate(chartboostDelegate);
        if (i11 != 0) {
            int i12 = 85 / 0;
        }
        int i13 = f821 + 103;
        f825 = i13 % 128;
        if (i13 % 2 == 0) {
            int i14 = 19 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m5486(int i10, short s10, int i11, byte b10, int i12) {
        String string;
        synchronized (o.f2973) {
            try {
                StringBuilder sb2 = new StringBuilder();
                int i13 = f826;
                int i14 = i12 + i13;
                int i15 = i14 == -1 ? 1 : 0;
                if (i15 != 0) {
                    byte[] bArr = f829;
                    if (bArr != null) {
                        i14 = (byte) (bArr[f827 + i10] + i13);
                    } else {
                        i14 = (short) (f830[f827 + i10] + i13);
                    }
                }
                if (i14 > 0) {
                    o.f2975 = ((i10 + i14) - 2) + f827 + i15;
                    o.f2977 = b10;
                    char c10 = (char) (i11 + f828);
                    o.f2976 = c10;
                    sb2.append(c10);
                    o.f2978 = o.f2976;
                    o.f2974 = 1;
                    while (o.f2974 < i14) {
                        byte[] bArr2 = f829;
                        if (bArr2 != null) {
                            int i16 = o.f2975;
                            o.f2975 = i16 - 1;
                            o.f2976 = (char) (o.f2978 + (((byte) (bArr2[i16] + s10)) ^ o.f2977));
                        } else {
                            short[] sArr = f830;
                            int i17 = o.f2975;
                            o.f2975 = i17 - 1;
                            o.f2976 = (char) (o.f2978 + (((short) (sArr[i17] + s10)) ^ o.f2977));
                        }
                        sb2.append(o.f2976);
                        o.f2978 = o.f2976;
                        o.f2974++;
                    }
                }
                string = sb2.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
        return string;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    public final String mo5352() {
        f821 = (f825 + 21) % 128;
        try {
            String sDKVersion = Chartboost.getSDKVersion();
            f821 = (f825 + 27) % 128;
            return sDKVersion;
        } catch (Error unused) {
            return m5482("鑿뇦\uee93☃괯", (char) (View.combineMeasuredStates(0, 0) + 57485), "\u0000\u0000\u0000\u0000", View.resolveSize(0, 0) + 285401200, "烍ˠ贑\ud9e0").intern();
        }
    }
}
