package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.ExpandableListView;
import com.fyber.inneractive.sdk.R;
import com.fyber.inneractive.sdk.activities.InneractiveFullscreenAdActivity;
import com.fyber.inneractive.sdk.external.ImpressionData;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveAdViewUnitController;
import com.fyber.inneractive.sdk.external.InneractiveContentController;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenVideoContentController;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.external.VideoContentListener;
import com.ironsource.Sd;
import com.ironsource.adqualitysdk.sdk.i.bg;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class bw extends bg {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char[] f1091 = null;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static long f1092 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f1093 = 0;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f1094 = 1;

    static {
        char[] cArr = new char[1352];
        ByteBuffer.wrap("\u0000IÁ\u0096\u0083\u009eE\u008d\u0007\u0092É¹\u008b³M¼\u000f©ÑÎ\u0093ÕUá\u0017ÎÙì\u009bõ]ú\u001fîá\u0019£\u001ce*'\u0012é7«'m;/%ñJ³quK7Tùq»f}a?t\u0000\u0081\u0000cÁ\u0097\u0083\u009dEÆ\u0007\u0086É¡\u008b²M\u00ad\u000f²Ñ\u0096\u0093ÙUÆ\u0017ÎÙý\u009bâ]é\u001fãá\f£\u0019e\u001e'\u0005év«#m,/+ñ\u0016³QuK7Tùq»f}a?t\u0000\u0091Â\u0095\u0084\u009bFÎ\b\u0091Ê¾\u008c¦N¥\u0010ÊÒÑ\u0094ËVÔ\u0018ñÚæ\u009cí^É \u0016â\u0004¤\rf\u0012(6ê1¬$n\u00020Jò_´_vS8}úb¼I~c?\u008c\u0001\u0099Ã\u009e\u0085\u0089G¬\t©\u0000IÁ\u0096\u0083\u009eE\u008d\u0007\u0092É¹\u008b³M¼\u000f©ÑÎ\u0093ÕUî\u0017ÕÙô\u009bü]û\u001fãá\n£\u0015e\r'\u000eé\u0019«4m\t/#ñL³Yu^7Iùl»iô\u00825vw|±'óg=@\u007fS¹LûS%wg8¡'ã/-\u001co\u0003©\bë\u0002\u0015íWø\u0091ÿÓä\u001d\u0097_Â\u0099ÍÛÊ\u0005÷G°\u0081ªÃµ\r\u0090O\u0087\u0089\u0080Ë\u0095ôp6tpz²/üp>_xGºDä+&0`*¢5ì\u0010.\u0007h\fª'Ôì\u0016ýPå\u0092òÜÚ\u001eÃXÌ\u009aÄÄ·\u0006\u0090@\u00ad\u0082\u0080Ì\u009a\u000e\u0085H\u0080\u008a\u0097Ëpõe7p\u0000IÁ\u0096\u0083\u009eE\u008d\u0007\u0092É¹\u008b³M¼\u000f©ÑÎ\u0093ÕUú\u0017ÉÙû\u009bø]Å\u001fåá\u001c£\u0019e\t'6é1«4m-//ñh³\\uI7Yù}»b}I?c\u0000\u008cÂ\u0099\u0084\u009eF\u0089\b¬Ê©\u008c\u008bN¯\u0010ÊÒÕ\u0000cÁ\u0097\u0083\u009dEÆ\u0007\u0086É¡\u008b²M\u00ad\u000f²Ñ\u0096\u0093ÙUÆ\u0017ÎÙý\u009bâ]é\u001fãá\f£\u0019e\u001e'\u0005év«#m,/+ñ\u0016³QuK7Tùq»f}a?t\u0000\u0091Â\u0095\u0084\u009bFÎ\b\u0091Ê¾\u008c¦N¥\u0010ÊÒÑ\u0094ËVÔ\u0018ñÚæ\u009cí^Ò \u0011â\u0013¤\u0000f-(=ê4¬!n!0nòY´LvE8wú@¼d~a?\u0081\u0001\u0095Ã\u009a\u0085¡G»\t¤Ë¡\u008d¶OÑ\u0011ÄÓÑ\u0095ãW÷\u0019âÛíóT2\u008bp\u0083¶\u0090ô\u008f:¤x®¾¡ü´\"Ó`È¦ôäÙ*Öhý®úìé\u001d\u009bÜD\u009eLX_\u001a@Ôk\u0096aPn\u0012{Ì\u001c\u008e\u0007H;\n\u0016Ä\u0018\u0086'@+\u0002'üÏ¾ÑxÎÝÝ\u001c\u0002^\n\u0098\u0019Ú\u0006\u0014-V'\u0090(Ò=\fZNA\u0088}ÊP\u0004^Fa\u0080rÂp<\u0089~\u0096¸\u0099ú\u0086¹±xn:füu¾jpA2KôD¶Qh6*-ì\u001d®=`\u0004\"\u0001ä\u0011¦\fXé\u001açÜþ\u009eÖPÁ\u0012ÅÔÕ\f²ÍB\u008fHI|\u000buÅE\u0087BAT\u0003vÝ\"\u009f%Y2\u001b<Õ\u0006\u0097\u0019\n\u0086ËY\u0089QOB\r]Ãv\u0081|Gs\u0005fÛ\u0001\u0099\u001a_$\u001d\u0000Ó9\u0091+W\"\u0015!ëÃ©üoÈ-Áãã¡ígè%ãû\u009b¹\u009a\u007f\u0095\u0000IÁ\u0096\u0083\u009eE\u008d\u0007\u0092É¹\u008b³M¼\u000f©ÑÎ\u0093ÕUý\u0017ÎÙñ\u009bä]Ë\u001fïá\u0016£\u0004e\u001a'\u000fé4«<m-/2\u0010¾Ña\u0093iUz\u0017eÙN\u009bD]K\u001f^Á9\u0083\"E\u001e\u00073É9\u008b\u000eM\u001a\u000f\u0000ñÚ³éuö7ãùì»È}Ñ?Ãá½£¨e³'»é\u008a«\u0095®Vo\u0095-\u009aë\u009f©§g²% ã»¡¯\u007fÚ=Êûÿ¹Úwë5ö\u0000EÁ\u008e\u0083\u0095E\u0086\u0007\u0094É«\u008b\u009cM¡\u000f³ÑÌ\u0093ÕUÆ\u0017ÅÙê\u0001\"\bdÉ»\u008b³M \u000f¿Á\u0094\u0083\u009eE\u0091\u0007\u0084Ùã\u009bø]Ã\u001føÑÙ\u0093ÑUÖ\u0017Îé'«8m /#á#£\u0014e\u0001'\bùz»^}j?cñA³XuK7Y\b\u0096Ê²\u008c«N¹\u0000\u0087Â\u0092\u0084\u0089F\u0081\u0018ðÚï\u0000IÁ\u0096\u0083\u009eE\u008d\u0007\u0092É¹\u008b³M¼\u000f©ÑÎ\u0093ÕUî\u0017ÕÙô\u009bü]û\u001fãá\n£\u0015e\r'\u000eé\u0019«4m\r/6ñ]³^u\\7SùT»y}{?t\u0000\u009dÂ\u009e\u0084\u008dF\u0092\u0096¥Wb\u0015gÓ~\u0091|_h\u001dLÛU\u0099GG.\u0005-Ã/\u0081\u001fO\u0002\r\u0010Ë\u000f\u0089\u0016wå5æóé\u0000IÁ\u0096\u0083\u0084E\u008d\u0007\u0092É¶\u008b±M¤\u000f\u0082ÑÊ\u0093ßUß\u0017ÓÙý\u009bâ]Ä\u001féá\u000b£\u0004e\r'\u000eé=«\"\u0000TÁ\u0099\u0083\u0080²\u0007sØ1Ð÷ÃµÜ{÷9ýÿò½çc\u0080!\u009bç ¥\u009bkº)²ïµ\u00ad\u00adSD\u0011[×C\u0095@[W\u0019zßC\u009dxC\u0013\u0001\u0010Ç\u0012\u0085\u001dK\u001a\t7Ï5\u008d:²ÓpÐ6ÃôÜº×xú>çüþ¢\u0082`\u009b&\u0094\u0000IÁ\u0096\u0083\u009eE\u008d\u0007\u0092É¹\u008b³M¼\u000f©ÑÎ\u0093ÕUî\u0017ÕÙô\u009bü]û\u001fãá\n£\u0015e\r'\u000eé\r«>m!/4ñ{³_uF7Tùj»\u007f}d?l\u0000\u009dÂ\u0082ªÛk\u0004)\fï\u001f\u00ad\u0000c+!!ç.¥;{\\9Gÿ{½Vs\\1k÷\u007fµeK¼\t\u008bÏ\u009e\u008d\u0097C¥\u0001\u0081Çµ\u0085¼[Þ\u0019ÇßÔ\u009dÆSÉ\u0011í×ô\u0095æª\u0018h\r.\u0016ì\u001e¢/`0\u0000EÁ\u008e\u0083\u0095E\u0086\u0007\u0094É«\u008b\u009cM¡\u000f³ÑÌ\u0093ÕUÆ\u0017ÅÙê\u009bÑ]ì\u001fáá\b£\u0004e\r'\u0012\u0000VÁ\u0091\u0083\u0094E\u008d\u0007\u008fÉ\u009b\u008b¿M¦\u000f´ÑÝ\u0093ÞUÜ\u0017ìÙñ\u009bã]ü\u001fåá\u0016£\u0015e\u001a'!é<«1m8/4ñ]³B\u0000IÁ¹\u0083½E\u009a\u0007\u0081É±\u008b´M\u0083\u000f©ÑÌ\u0000IÁ¹\u0083\u009dE\u009a\u0007\u0081É±\u008b´M\u009f\u000f¥ÑÚ\u0093æUÁ\u0017ÅÙï\u009bÓ]ç\u001fîá\f£\u0002e\u0007'\fé4«5m:\u0000IÁ¹\u0083¦E\u0081\u0007\u0084É½\u008b¿M\u0083\u000f©ÑÌ\u0000IÁ\u0095\u0083\u0080E\u009a\u0007\u0085É«\u008b£M¡\u000f¯ÑÖ\u0093ôUÉ\u0017ÔÙù\u0081\u00ad@]\u0002fÄe\u0086gHT\nyÌI\u008e@P5\u00125Ô\u001a\u0096-X\u0018\u001a\u0011Ü\u0003\u009e2`õ\"ñäûÑY\u0010\u0082R\u0098\u0094\u0096Ö\u00ad\u0018ªZ¯\u009c¶Þ´\u0000õBÂ\u0084ÖÆÌ\bÏJâ\u008càÎï0\u0006r\u0005´\u0016ö\t\u0000IÁ\u0096\u0083\u009eE\u008d\u0007\u0092É¹\u008b³M¼\u000f©ÑÎ\u0093ÕUî\u0017ÕÙô\u009bü]û\u001fãá\n£\u0015e\r'\u000eé\u0019«4m\r/6ñ]³^u\\7SùT»y}{?t\u0000\u009dÂ\u009e\u0084\u008dF\u0092\b\u008fÊ¹\u008c¼N¨\u0010ñÒÝ\u0094ØVÒ\u0018ýÚã\u009cû^é \u0017â\u001e¤,f\u0001(,ê1ÓL\u0012\u0093P\u009b\u0096\u0088Ô\u0097\u001a¼X¶\u009e¹Ü¬\u0002Ë@Ð\u0086ìÄÁ\nËHü\u008eèÌò28p\u0003¶\bô\u000b:)x&¾\u0001ü,\"N`A¦HäK*xhg®ZìlÓ\u0089\u0011\u009dW¤\u0095\u0088Û\u00ad\u0019§_¨\u009d¶ÃÎ\u0001ÜGÂ\u0085ËËÙ\tôOù\u008dä\u0000gÁ\u009d\u0083\u0084E«\u0007\u0095Éª\u008b¢M\u00ad\u000f®ÑÌ\u0093àUÚ\u0017ÏÙû\u009bõ]û\u001fóá\u001d£\u0014e:'\u0005é)«%m-/3ñL\u0000gÁ\u009d\u0083\u0084E»\u0007\u0090É·\u008b¤M\u0081\u000f¤\u0000gÁ\u009d\u0083\u0084E©\u0007\u0084É\u009b\u008b¿M¦\u000f´ÑÝ\u0093ÞUÜ\u0000iÁ\u008b\u0083¶E\u009d\u0007\u008cÉ´\u008b£M«\u000f²ÑÝ\u0093ÕUÆ\u0017áÙü\u0000iÁ\u008b\u0083¦E\u0081\u0007\u0084É½\u008b¿M\u0089\u000f¤\u0000gÁ\u009d\u0083\u0084E«\u0007\u008cÉ±\u008b³M£\u000f\u0094ÑÐ\u0093ÂUÇ\u0017ÕÙÿ\u009bø]Ý\u001fòá\u00142õó\u000f±\u0016w65\u0013û3¹-\u007f/=&\u0000gÁ\u009d\u0083\u0084E»\u0007\u0085É´\u008bµM«\u000f´ÑÝ\u0093ÔUý\u0017ÎÙñ\u009bä]Ë\u001fïá\u0016£\u0004e\u001a'\u000fé4«<m-/2\u0084\u0003Eù\u0007àÁß\u0083áMÐ\u000fÑÉÏ\u008bÐU¹\u0017°Ñ\u008f\u0093«]\u0092\u001f\u0080Ù\u0089\u009b\u008aeh'Wác£jmH/FéC«Hu071ñ>Ý:\u001cÀ^Ù\u0098ðÚË\u0014àVã\u0090áÒî\f©N\u0084\u0088\u0086Ê\u0089\u0004 F£\u0080°Â¯\u0000sÁ\u009d\u0083\u0084E\u00ad\u0007\u0096É½\u008b¾M¼\u000f³Ñô\u0093ÙUÛ\u0017ÔÙý\u009bþ]í\u001fò\u0000gÁ\u009d\u0083\u0084E©\u0007\u0084É\u008b\u008b M§\u000f´Z\u0013\u009béÙð\u001fÉ]ú\u0093ÅÑÐ\u0017øUÝ\u008b¿É´\u000f°Mµ\u0083\u0095Á°\u0007\u0085E\u0084»iùA?r}a³A\fYÍ£\u008fºI\u009b\u000b¬Å\u0087\u0087\u0087A\u0092\u0003¼Ýç\u009fàYø\u001bûÕÔ\u0097øQß\u0013Ûí1¯\u0007i2\u0000gÁ\u009d\u0083\u0084E¡\u0007\u008dÉ¨\u008b¢M\u00ad\u000f³ÑË\u0093ÙUÇ\u0017ÎÙÜ\u009bñ]ü\u001fáá<£\u001fe\u0005'\u0001é1«>\u0000IÁ¶\u0083¤E\u00ad\u0007²É\u008b\u008b\u0084M\u0081\u000f\u0094Ññ\u0093ñUä\u0000LÁ¹\u0083¾E¬\u0007³É\u009b\u008b\u0091M\u0098\u000f\u0085MÖ\u008c1Î.\b0J/k\u0013ªèèï.÷lô¢Û\u0000RÁ½\u0083§E©\u0007²É\u009c\u008b\u0095M\u008c\u007f\u009e¾düh:dx\u007f¶P\u0000VÁ½\u0083¢E¼\u0007©É\u009b\u008b\u0091M\u0084\u0000DÁ½\u0083¶E©\u0007µÉ\u0094\u008b\u0084".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 1352);
        f1091 = cArr;
        f1092 = -4525811615072075272L;
    }

    public bw(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private static InneractiveUnitController m5832(InneractiveAdSpot inneractiveAdSpot) {
        f1093 = (f1094 + 53) % 128;
        InneractiveUnitController selectedUnitController = inneractiveAdSpot.getSelectedUnitController();
        f1094 = (f1093 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) % 128;
        return selectedUnitController;
    }

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private static String m5833(InneractiveAdSpot inneractiveAdSpot) {
        int i10 = f1094 + 85;
        f1093 = i10 % 128;
        int i11 = i10 % 2;
        com.fyber.inneractive.sdk.c.f adContent = inneractiveAdSpot.getAdContent();
        if (i11 != 0) {
            adContent.getClickThroughUrl();
            throw null;
        }
        String clickThroughUrl = adContent.getClickThroughUrl();
        int i12 = f1094 + 3;
        f1093 = i12 % 128;
        if (i12 % 2 == 0) {
            return clickThroughUrl;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static boolean m5834(InneractiveAdSpot inneractiveAdSpot) {
        f1093 = (f1094 + 111) % 128;
        boolean zIsFullscreenAd = inneractiveAdSpot.getAdContent().isFullscreenAd();
        f1094 = (f1093 + 27) % 128;
        return zIsFullscreenAd;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static InneractiveAdRequest m5835(InneractiveAdSpot inneractiveAdSpot) {
        f1094 = (f1093 + 19) % 128;
        InneractiveAdRequest currentProcessedRequest = inneractiveAdSpot.getCurrentProcessedRequest();
        f1093 = (f1094 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE) % 128;
        return currentProcessedRequest;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    static /* synthetic */ int m5836() {
        f1094 = (f1093 + 67) % 128;
        int iM5840 = m5840();
        int i10 = f1093 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE;
        f1094 = i10 % 128;
        if (i10 % 2 != 0) {
            return iM5840;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    static /* synthetic */ InneractiveUnitController m5839(InneractiveAdSpot inneractiveAdSpot) {
        f1094 = (f1093 + 7) % 128;
        InneractiveUnitController inneractiveUnitControllerM5832 = m5832(inneractiveAdSpot);
        f1094 = (f1093 + 13) % 128;
        return inneractiveUnitControllerM5832;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static Object m5841(InneractiveAdSpot inneractiveAdSpot) {
        f1093 = (f1094 + 95) % 128;
        com.fyber.inneractive.sdk.c.f adContent = inneractiveAdSpot.getAdContent();
        int i10 = f1094 + 73;
        f1093 = i10 % 128;
        if (i10 % 2 == 0) {
            return adContent;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ InneractiveAdRequest m5842(InneractiveAdSpot inneractiveAdSpot) {
        f1094 = (f1093 + 59) % 128;
        InneractiveAdRequest inneractiveAdRequestM5835 = m5835(inneractiveAdSpot);
        f1093 = (f1094 + 19) % 128;
        return inneractiveAdRequestM5835;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ InneractiveAdSpot m5844(InneractiveAdViewUnitController inneractiveAdViewUnitController) {
        f1094 = (f1093 + 61) % 128;
        InneractiveAdSpot inneractiveAdSpotM5848 = m5848(inneractiveAdViewUnitController);
        int i10 = f1094 + 41;
        f1093 = i10 % 128;
        if (i10 % 2 == 0) {
            return inneractiveAdSpotM5848;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ Object m5850(InneractiveAdSpot inneractiveAdSpot) {
        int i10 = f1094 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE;
        f1093 = i10 % 128;
        int i11 = i10 % 2;
        Object objM5841 = m5841(inneractiveAdSpot);
        if (i11 != 0) {
            int i12 = 46 / 0;
        }
        f1094 = (f1093 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        return objM5841;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ InneractiveContentController.EventsListener m5852(InneractiveFullscreenVideoContentController inneractiveFullscreenVideoContentController) {
        int i10 = f1093 + 43;
        f1094 = i10 % 128;
        int i11 = i10 % 2;
        InneractiveContentController.EventsListener eventsListenerM5843 = m5843(inneractiveFullscreenVideoContentController);
        if (i11 == 0) {
            int i12 = 92 / 0;
        }
        int i13 = f1093 + 63;
        f1094 = i13 % 128;
        if (i13 % 2 != 0) {
            return eventsListenerM5843;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ Enum m5857(String str) {
        f1093 = (f1094 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE) % 128;
        Enum enumM5837 = m5837(str);
        f1093 = (f1094 + 73) % 128;
        return enumM5837;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static boolean m5838(InneractiveAdSpot inneractiveAdSpot) {
        int i10 = f1094 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f1093 = i10 % 128;
        int i11 = i10 % 2;
        com.fyber.inneractive.sdk.c.f adContent = inneractiveAdSpot.getAdContent();
        if (i11 != 0) {
            adContent.isVideoAd();
            throw null;
        }
        boolean zIsVideoAd = adContent.isVideoAd();
        int i12 = f1093 + 57;
        f1094 = i12 % 128;
        if (i12 % 2 != 0) {
            return zIsVideoAd;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int m5840() {
        int i10 = f1094 + 49;
        f1093 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = R.id.inneractive_webview_mraid;
            throw null;
        }
        int i12 = R.id.inneractive_webview_mraid;
        f1093 = (f1094 + 69) % 128;
        return i12;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static InneractiveContentController.EventsListener m5843(InneractiveFullscreenVideoContentController inneractiveFullscreenVideoContentController) {
        f1093 = (f1094 + 95) % 128;
        InneractiveContentController.EventsListener eventsListener = inneractiveFullscreenVideoContentController.getEventsListener();
        int i10 = f1094 + 13;
        f1093 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 2 / 0;
        }
        return eventsListener;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ String m5846(InneractiveAdRequest inneractiveAdRequest) {
        f1094 = (f1093 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE) % 128;
        String strM5854 = m5854(inneractiveAdRequest);
        f1094 = (f1093 + 31) % 128;
        return strM5854;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ Object m5853(InneractiveUnitController inneractiveUnitController) {
        int i10 = f1093 + 83;
        f1094 = i10 % 128;
        if (i10 % 2 == 0) {
            m5859(inneractiveUnitController);
            throw null;
        }
        Object objM5859 = m5859(inneractiveUnitController);
        f1094 = (f1093 + 65) % 128;
        return objM5859;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ Object m5858(InneractiveFullscreenAdActivity inneractiveFullscreenAdActivity) {
        int i10 = f1094 + 105;
        f1093 = i10 % 128;
        if (i10 % 2 == 0) {
            return m5849(inneractiveFullscreenAdActivity);
        }
        m5849(inneractiveFullscreenAdActivity);
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    public final String mo5352() {
        int i10 = f1094 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
        f1093 = i10 % 128;
        if (i10 % 2 == 0) {
            return InneractiveAdManager.getVersion();
        }
        InneractiveAdManager.getVersion();
        throw null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x003b  */
    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.Enum m5837(java.lang.String r12) {
        /*
            Method dump skipped, instruction units count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bw.m5837(java.lang.String):java.lang.Enum");
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ String m5847(InneractiveAdSpot inneractiveAdSpot) {
        f1094 = (f1093 + 33) % 128;
        String strM5833 = m5833(inneractiveAdSpot);
        int i10 = f1093 + 45;
        f1094 = i10 % 128;
        if (i10 % 2 != 0) {
            return strM5833;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ boolean m5856(InneractiveAdSpot inneractiveAdSpot) {
        f1094 = (f1093 + 71) % 128;
        boolean zM5834 = m5834(inneractiveAdSpot);
        f1094 = (f1093 + 99) % 128;
        return zM5834;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ String m5860(ImpressionData impressionData) {
        int i10 = f1094 + 23;
        f1093 = i10 % 128;
        if (i10 % 2 == 0) {
            return m5845(impressionData);
        }
        m5845(impressionData);
        throw null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:120:0x05d6  */
    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final java.lang.Class mo5351(java.lang.String r20) {
        /*
            Method dump skipped, instruction units count: 1812
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bw.mo5351(java.lang.String):java.lang.Class");
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m5845(ImpressionData impressionData) {
        int i10 = f1093 + 55;
        f1094 = i10 % 128;
        if (i10 % 2 == 0) {
            impressionData.getAdvertiserDomain();
            throw null;
        }
        String advertiserDomain = impressionData.getAdvertiserDomain();
        f1093 = (f1094 + 61) % 128;
        return advertiserDomain;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ void m5861(InneractiveContentController inneractiveContentController, InneractiveContentController.EventsListener eventsListener) {
        int i10 = f1093 + 71;
        f1094 = i10 % 128;
        int i11 = i10 % 2;
        m5855(inneractiveContentController, eventsListener);
        if (i11 == 0) {
            int i12 = 49 / 0;
        }
        f1093 = (f1094 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﾇ */
    final Map<String, bg.e> mo5353() {
        HashMap map = new HashMap();
        map.put(m5851(1033 - View.getDefaultSize(0, 0), (char) Gravity.getAbsoluteGravity(0, 0), 26 - (ViewConfiguration.getTouchSlop() >> 8)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bw.5
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bw.m5842((InneractiveAdSpot) list.get(0));
            }
        });
        map.put(m5851(1059 - View.resolveSizeAndState(0, 0, 0), (char) TextUtils.getCapsMode("", 0, 0), TextUtils.indexOf((CharSequence) "", '0', 0) + 10).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bw.8
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bw.m5846((InneractiveAdRequest) list.get(0));
            }
        });
        map.put(m5851(View.resolveSize(0, 0) + 1068, (char) TextUtils.getCapsMode("", 0, 0), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 12).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bw.6
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bw.m5850((InneractiveAdSpot) list.get(0));
            }
        });
        map.put(m5851(View.combineMeasuredStates(0, 0) + 1080, (char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), '>' - AndroidCharacter.getMirror('0')).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bw.7
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return Boolean.valueOf(bw.m5856((InneractiveAdSpot) list.get(0)));
            }
        });
        map.put(m5851(1095 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (char) TextUtils.indexOf("", "", 0), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 10).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bw.15
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return Boolean.valueOf(bw.m5862((InneractiveAdSpot) list.get(0)));
            }
        });
        map.put(m5851(1103 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), (char) ((-1) - ExpandableListView.getPackedPositionChild(0L)), 18 - Drawable.resolveOpacity(0, 0)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bw.14
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bw.m5847((InneractiveAdSpot) list.get(0));
            }
        });
        map.put(m5851(1169 - AndroidCharacter.getMirror('0'), (char) ((-16764270) - Color.rgb(0, 0, 0)), 9 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bw.13
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bw.m5858((InneractiveFullscreenAdActivity) list.get(0));
            }
        });
        map.put(m5851((-16776086) - Color.rgb(0, 0, 0), (char) View.MeasureSpec.getSize(0), 24 - TextUtils.indexOf((CharSequence) "", '0', 0)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bw.11
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bw.m5839((InneractiveAdSpot) list.get(0));
            }
        });
        map.put(m5851((ViewConfiguration.getFadingEdgeLength() >> 16) + 1155, (char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 33891), Process.getGidForName("") + 29).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bw.12
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bw.m5853((InneractiveUnitController) list.get(0));
            }
        });
        map.put(m5851(1183 - TextUtils.getCapsMode("", 0, 0), (char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 56669), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 18).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bw.4
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bw.m5852((InneractiveFullscreenVideoContentController) list.get(0));
            }
        });
        map.put(m5851((ViewConfiguration.getPressedStateDuration() >> 16) + Sd.c.f35770d, (char) ((-1) - ImageFormat.getBitsPerPixel(0)), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 16).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bw.1
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                bw.m5861((InneractiveContentController) list.get(0), (VideoContentListener) list.get(1));
                return null;
            }
        });
        map.put(m5851((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 1217, (char) (ViewConfiguration.getScrollDefaultDelay() >> 16), 9 - (ViewConfiguration.getEdgeSlop() >> 16)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bw.3
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bw.m5844((InneractiveAdViewUnitController) list.get(0));
            }
        });
        map.put(m5851(1226 - TextUtils.getOffsetAfter("", 0), (char) (23156 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))), 21 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bw.2
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bw.m5857((String) list.get(0));
            }
        });
        map.put(m5851((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 1248, (char) (TextUtils.getTrimmedLength("") + 3134), (ViewConfiguration.getJumpTapTimeout() >> 16) + 20).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bw.10
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return Integer.valueOf(bw.m5836());
            }
        });
        map.put(m5851(TextUtils.lastIndexOf("", '0', 0) + 1269, (char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), TextUtils.indexOf((CharSequence) "", '0', 0) + 24).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bw.9
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bw.m5860((ImpressionData) list.get(0));
            }
        });
        int i10 = f1093 + 71;
        f1094 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 87 / 0;
        }
        return map;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ boolean m5862(InneractiveAdSpot inneractiveAdSpot) {
        int i10 = f1093 + 53;
        f1094 = i10 % 128;
        if (i10 % 2 == 0) {
            m5838(inneractiveAdSpot);
            throw null;
        }
        boolean zM5838 = m5838(inneractiveAdSpot);
        int i11 = f1093 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f1094 = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 15 / 0;
        }
        return zM5838;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static Object m5859(InneractiveUnitController inneractiveUnitController) {
        f1094 = (f1093 + 91) % 128;
        InneractiveContentController selectedContentController = inneractiveUnitController.getSelectedContentController();
        int i10 = f1093 + 7;
        f1094 = i10 % 128;
        if (i10 % 2 != 0) {
            return selectedContentController;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m5854(InneractiveAdRequest inneractiveAdRequest) {
        int i10 = f1093 + 37;
        f1094 = i10 % 128;
        if (i10 % 2 != 0) {
            return inneractiveAdRequest.getSpotId();
        }
        inneractiveAdRequest.getSpotId();
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static void m5855(InneractiveContentController inneractiveContentController, InneractiveContentController.EventsListener eventsListener) {
        int i10 = f1094 + 109;
        f1093 = i10 % 128;
        int i11 = i10 % 2;
        inneractiveContentController.setEventsListener(eventsListener);
        if (i11 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static Object m5849(InneractiveFullscreenAdActivity inneractiveFullscreenAdActivity) {
        int i10 = f1093 + 29;
        f1094 = i10 % 128;
        if (i10 % 2 == 0) {
            inneractiveFullscreenAdActivity.getLayout();
            throw null;
        }
        ViewGroup layout = inneractiveFullscreenAdActivity.getLayout();
        int i11 = f1094 + 25;
        f1093 = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 58 / 0;
        }
        return layout;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static InneractiveAdSpot m5848(InneractiveAdViewUnitController inneractiveAdViewUnitController) {
        int i10 = f1094 + 69;
        f1093 = i10 % 128;
        if (i10 % 2 == 0) {
            return inneractiveAdViewUnitController.getAdSpot();
        }
        inneractiveAdViewUnitController.getAdSpot();
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m5851(int i10, char c10, int i11) {
        String str;
        synchronized (d.f1646) {
            try {
                char[] cArr = new char[i11];
                d.f1647 = 0;
                while (true) {
                    int i12 = d.f1647;
                    if (i12 < i11) {
                        cArr[i12] = (char) ((((long) f1091[i10 + i12]) ^ (((long) i12) * f1092)) ^ ((long) c10));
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
}
