package com.ironsource.adqualitysdk.sdk.i;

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
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.applovin.shadow.okio.Utf8;
import com.google.protobuf.ByteString;
import com.ironsource.adqualitysdk.sdk.i.bg;
import com.ironsource.mediationsdk.demandOnly.e;
import com.unity3d.ads.AdFormat;
import com.unity3d.ads.IUnityAdsListener;
import com.unity3d.ads.IUnityAdsShowListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsBaseOptions;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer;
import com.unity3d.ads.adplayer.FullScreenWebViewDisplay;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.mediation.IUnityAdsExtendedListener;
import com.unity3d.services.ads.adunit.AdUnitActivity;
import com.unity3d.services.banners.BannerErrorCode;
import com.unity3d.services.banners.BannerErrorInfo;
import com.unity3d.services.banners.BannerHide;
import com.unity3d.services.banners.BannerShow;
import com.unity3d.services.banners.BannerView;
import com.unity3d.services.banners.BannerViewCache;
import com.unity3d.services.banners.IUnityBannerListener;
import com.unity3d.services.banners.UnityBannerSize;
import com.unity3d.services.banners.UnityBanners;
import com.unity3d.services.banners.api.Banner;
import com.unity3d.services.banners.api.BannerListener;
import com.unity3d.services.banners.configuration.BannersModuleConfiguration;
import com.unity3d.services.banners.properties.BannerProperties;
import com.unity3d.services.banners.view.BannerEvent;
import com.unity3d.services.banners.view.BannerPosition;
import com.unity3d.services.banners.view.BannerWebPlayerContainer;
import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.configuration.ErrorState;
import com.unity3d.services.core.properties.ClientProperties;
import com.unity3d.services.core.request.WebRequest;
import com.unity3d.services.core.request.WebRequestEvent;
import com.unity3d.services.core.webview.WebView;
import com.unity3d.services.core.webview.WebViewApp;
import com.unity3d.services.core.webview.WebViewEventCategory;
import com.unity3d.services.core.webview.bridge.Invocation;
import com.unity3d.services.core.webview.bridge.NativeCallback;
import com.unity3d.services.monetization.UnityMonetization;
import com.unity3d.services.monetization.placementcontent.ads.ShowAdListenerAdapter;
import com.unity3d.services.monetization.placementcontent.core.CustomEvent;
import com.vungle.ads.internal.protos.Sdk;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import io.bidmachine.protobuf.ErrorReason;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class cf extends bg {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f1272 = 0;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f1273 = 1;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static long f1274;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char[] f1275;

    static {
        char[] cArr = new char[1265];
        ByteBuffer.wrap("eZÉ¸öà·Bw°4\u0018õCµÛr+2 óø°ZpØ10ñ«¾ã\u007fS\u0000U?\r~¯¾]ýõ<®|6»ÆûQ:.y°¹(øÐ8~w+¶©öC5ßt\u009f´*óÈ3zrì±\u0080ñ: £\u009fûÞY\u001e«]\u0003\u009cXÜÀ\u001b0[§\u009aØÙF\u0019ÞX&\u0098\u0088×Ý\u0016_Vµ\u0095 Ôx\u0014ÛS/\u0093\u0087Ò\u0010\u0011vQÚ\u0090\u0011Ð\u0091\u000fôNV\u008e¤Í\u0002\fnLä\n\u00035[tù´\u000b÷£6øv`±\u0090ñ\u00190Hsê³Aò\u009b24}K¼Úü\u0016?µ¬½\u0093ÈÒx\u0012¥Q\u0007\u0090PÐÒ\u00179W\u0086\u0096ÓÕG\u0015ØC\u0087|Ö=tý«¾9\u007fN?÷ø\u0000¸»yß:Kúç»\u0011{¹4Î\u000b¶4çuEµ\u009eö\u00047kwÄ°\u0011ð\u008f1ÿrQ²Ôó\u00063\u0087|ÿ½Iý¶>\u001d\u007fe¿Áü\u001dÃE\u0082çB\u0015\u0001½Àê\u0080uG\u0093\u00075ÆG\u0085ÿEs\u0004\u008dÄ;\u008bKJê\n\u0016\u0000S?\u000b~©¾^ýÍ<\u008b|\u001e»Üûk:\u000fy»¹/øÁ8uw+¶©öQ5ãt\u0082´<óÎ\u0000C?\u0016~µ¾]ýã<\u0082|\u0017»Ãû}:\u0015yª¤¬\u009bôÚV\u001a¤Y\f\u0098WØÏ\u001f?_¶\u009eçÝE\u001dî\\4\u009c\u009bÓä\u0000W?\u0006~¤¾{ýé<\u009e|'»Ðûk:\u000f_\u0097`Ñ!Eá\u0091¢3cM#Åä\u0000¤ºeÄ&~æþ§\u0006g¨\u0000B?\u0002~¨¾Gýé<\u009d\u0000U?\r~¯¾]ýõ<\u00ad|3»Ûûv:\u001ey¬¹2QÙn\u0081/#ïÑ¬ym!-¿êWªúk\u0092( è\u009e©Aiñ&\u0083\u0000B?\u0002~¨¾Gýé<\u009d|\u0001»Ýûw:\f\u0000B?\u0002~¨¾Gýé<\u009d|\u001a»Üû|:\u001e\u0005\r:M{ç»\bø¦9ÒyX¾\u008cþ2?Z|å\u0000B?\u0002~¨¾Gýé<\u009d|\u001e»Üûk:\u000fy»¹/øÁ8uã]Ü\u001d\u009d·]X\u001eöß\u0082\u009f>Xç\u0018hÙ\u0000\u009a´Z2\u001bÞÛ[\u0094\u001aU¼\u0015IÖå\u0097\u008eW3\u0010ÑÐa\u0091éR\u0093\u00128ÓÚ\u0000B?\u0002~¨¾Gýé<\u009d|\u0002»Çûw:\u000by»¹3øÐ8nw\u000f¶¾\u0085Íº\u008dû';Èxf¹\u0012ù\u008d>U~ä¿\u009dü%<§}D½æÎ*ñj°Àp/3\u0081òõ²mu¸5\u0012ôC·ÚwH6µö\n¹pxæ87û\u0095ºêzP=½ý\u0019¼\u008f\u007fÿCL|\f=¦ýI¾ç\u007f\u0093?\u0019øÉ¸dy\u001a:¢ú\f»Å{m4\u0001\u0000B?\u0002~¨¾Gýé<\u009d|\u0017»Çûj:\u0014y¬¹\bøÊ8aw\u0005#_\u001c\u001f]µ\u009dZÞô\u001f\u0080_\u0019\u0098ÁØ`\u0019\u0011Ä\rûbºÅzi9\u0097øï¸U\u007f¯?\u000fþ&½Ô}\u0001<¹ü\f³vrÕ27ñ\u009e°ýpD7ü÷\u0013¶\u008duå5Hô ´\u0012kl*\u0094ê\u001b©\u0095hý(`ïÈ¯:n±-ëíD¬«\u0000B?\u0002~¨¾Gýé<\u009d|\u0004»Üû}:\fy\u009d¹ øÇ8ow\u000fÁ»þÄ¿Z\u007f²<\nýd½âz&:\u0084ûç¸IxÁ9\u001aù\u009c¶ëwK7§ô\u000fµauÙÇGø\u0007¹\u00adyB:ìû\u0098»\u0001|Ù<xý\t¾\u0092~\b?Èÿq°\u001bq\u00ad1[òó³\u0081\u00021=q|Û¼4ÿ\u009a>î~w¹¯ù\u000e8\u007f{á»[ú¤:\u0000u|´Ðô&7\u0092\u0000B?\u0002~¨¾Gýé<\u009d|\u0004»Üû}:\fy\u0091¹-øÀ\u0000c?\f~«¾\u0007ýù<\u0081|;»Áûa:Hyº¹oø×8bw\u0018¶»öY5ðt\u0093´*ó\u00923}rã±\u008bñ&0Îp|¯\u0002îú.Amó¬\u0098ì\u0017+íkdªèé\u0082)!h×¨gç.&²f[¥Ö\u0000F?\u0016~ª¾Eýÿ<\u008c| »Ðû}:\u0015y\u0089¹$øÆ8Qw\u0003¶¨öG5×t\u009f´*óÌ3srã±\u009c\u0000c?\f~«¾\u0007ýù<\u0081|;»Áûa:Hyº¹oøÅ8cw\u0019¶ãöQ5÷t\u0086´5óÝ3frç±\u0097ñf0íp{¯\u001dî¸.dmù¬\u008fì\u0005+¦kHªÞé\u0089)-hä¨|ç\u001d&¬fz¥Èåw$\u0017c¦£Lâé\u0088U·\u0013ö\u009d6_uò´\u009eô%3Õ\u0099ç¦«ç\u0004'ýdE¥ å\u0090\"UbË£±à\u0014 \u0094aa¡Óî©/\u000eoø¬bí5-\u009djLªÐëA(4h¯©iéø6»w\u0013·èôY5)\u0000U?\r~¯¾]ýõ<®|6»ÆûT:\u0014y¿¹%øë8ww\u001e¶¤ö_5ýt\u0085\u0000U?\r~¯¾]ýõ<®|6»ÆûZ:\u001ay\u00ad¹$øë8ww\u001e¶¤ö_5ýt\u0085\u0000A?\u0007~\u0080¾Fýþ<\u0082|3»Á\u0000C?\u000f~¯¾Lýâ<\u009b|\u0002»Çûw:\u000by»¹3øÐ8nw\u000f¶¾\u0000D?\n~§¾Nýâ<\u0080|!»Áûq:\u0018y\u009b¹7øÁ8iw\u001e\u0000I?6~¨¾@ýø<\u0096|\u0013»Ñûk:(y¶¹.øÓ8Kw\u0003¶¾öD5öt\u0098´<óÎ2#\rBLö\u008c.Ï½\u000eÙNd\u0089\u0094É2\bKKÍ\u008b`Ê\u0082\n\u0015EG\u0084ìÄ\u0003\u0007\u0096FÂ\u0086m\u0000c?\u0011~£¾Hýø<\u008a|\u0006»÷ûO:\u001ey¼¹\u0017øÍ8bw\u001d¶\u008cö@5ãé@Ö5\u0097\u0081WY\u0014ÊÕ®\u0095\u0013Rã\u0012EÓ<\u0090ºP\u0017\u0011õÑb\u009e0_\u009b\u001ftÜá\u009dµ]\u001as\nLk\rßÍ\u0003\u008e\u0080Oï\u000fZÈ\u0091\u0088\u0011\u0000g?\u0006~²¾|ýâ<\u0086|&»ÌûY:\u001fy\u00ad¹\røÍ8tw\u001e¶¨ö^5öt\u0084\u0000s?\u0006~²¾|ýâ<\u0086|&»ÌûY:\u001fy\u00ad¹\røÍ8tw\u001e¶¨ö^5öt\u0084\u0000a?\u0007~¢¾|ýâ<\u0086|&»ÌûY:\u001fy\u00ad¹\røÍ8tw\u001e¶¨ö^5öt\u0084ü=ÃI\u0082äB\t\u0001µÀÅ\u0080HG\u0094\u0007>Æ@\u0085èEO\u0004\u008fÄ;\u008biJë\n\fÉ¨\u0088ÜHx\u000f\u0096Ï\"#]\u001c<]\u0088\u009dDÞÓ\u001f·_>\u0098æØG\u00196Z¡\u009a\rÛû\u001bST$\u0095´Õk\u0016ÝW©\u0097\u0004Ðé\u0010WQÁ\u0000g?\u0006~²¾~ýé<\u008d|\u0000»Ðûi:\u000ey»¹2øÐ8Bw\u001c¶¨ö^5ç\u0000g?\u0006~²¾yýà<\u008e|1»Ðûu:\u001ey°¹5øí8cxþG\u009f\u0006+Æò\u0085tD\u0018\u0004¥ÃI\u0083óB®\u0001.Á«\u0080I@û\u000f\u009dÎ1\u008eÛJÏuº4\u000eô×·Qv=6\u0080ñl±Öp\u008b3\u000bó\u008e²lrÞ=¸ü\u0014¼þ\u0000g?\u0006~²¾fýü<\u009f|=»Çûl:\u000ey°¹(øÐ8~w#¶©\u0000g?\u0006~²¾yýà<\u008e|1»Ðûu:\u001ey°¹5øí8cw,¶¿ö_5þt·´=óó3}rè±\u0080ñ+0ß5ã\n\u0082K6\u008báÈg\t\nI²\u008e~Îì\u000f\u008bL3\u008cªÍN\rð\u0000g?\u0006~²¾mýí<\u009b|3\u0098\u0090§ñæE&\u0099e\u001a¤uäÀ#\u000bc\u008b¢Êá[!Ù`> ³ïñ.Sn¢\u00ad\nìu,þk9«\u0087ê\u0005)wiÍ¨(è\u00907ãvP-Æ\u0012§S\u0013\u0093ØÐA\u0011/Q\u0090\u0096qÖÔ\u0017¿T\u0011\u0094\u0094ÕL\u0015ÂZ\u008d\u009b\u001eÛþ\u0018_Y\u0013\u0099\u0091Þ|\u001eÙ_M\u009c+Ü\u009a\u001d~]Æ\u0082³Ã0\u0003à@^\u00812Áµ\u0000g?\u0006~²¾zýø<\u009d|;»Ûû\u007f:/y¿¹&ø×bÅ]£\u001c\u0017Üã\u009fA^?\u0000V?*~\u0082¾lýÃ<¿|\u001e»ôûA:>y\u008c\u0000R?&~\u0097¾|ýÉ<¼|\u0006\u0000R?&~\u0095¾fýÀ<¹|\u0017XGg&&\u0081æe¥Í\u0000C?,~\u0088¾gýÉ<¬|\u0006»üûN:2y\u008a¹\u0018\u0000S?7~\u0089¾{ýÍ<¨|\u0017~¶AÅ\u0000}À\u009c\u0083<BX\u0002çÅ\u0012\u0085¸\n25Ttþ´\u0012÷±6Èvo±\u0087ñ#\u0003¯<À}g½\u0095þ,?F\u007fê¸\u001c\u0084\u0000»dúÉ:#y\u008f¸í".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 1265);
        f1275 = cArr;
        f1274 = 2541155127942332259L;
    }

    public cf(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private static String m6075() {
        int i10 = f1273 + 33;
        f1272 = i10 % 128;
        if (i10 % 2 == 0) {
            return ClientProperties.getGameId();
        }
        ClientProperties.getGameId();
        throw null;
    }

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    static /* synthetic */ String m6076() {
        f1273 = (f1272 + 57) % 128;
        String strM6075 = m6075();
        int i10 = f1273 + 31;
        f1272 = i10 % 128;
        if (i10 % 2 == 0) {
            return strM6075;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    static /* synthetic */ Object m6077() {
        f1273 = (f1272 + 93) % 128;
        Object objM6078 = m6078();
        int i10 = f1272 + 47;
        f1273 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 68 / 0;
        }
        return objM6078;
    }

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private static Object m6078() {
        f1272 = (f1273 + 25) % 128;
        IUnityAdsListener listener = UnityAds.getListener();
        int i10 = f1272 + 33;
        f1273 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 46 / 0;
        }
        return listener;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static void m6081(IUnityAdsListener iUnityAdsListener) {
        int i10 = f1272 + 37;
        f1273 = i10 % 128;
        int i11 = i10 % 2;
        UnityAds.removeListener(iUnityAdsListener);
        if (i11 == 0) {
            throw null;
        }
        int i12 = f1273 + 1;
        f1272 = i12 % 128;
        if (i12 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public static String m6083() {
        f1272 = (f1273 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE) % 128;
        String gameId = ClientProperties.getGameId();
        f1273 = (f1272 + 53) % 128;
        return gameId;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ ByteString m6084(AdObject adObject) {
        f1273 = (f1272 + 9) % 128;
        ByteString byteStringM6090 = m6090(adObject);
        f1272 = (f1273 + 1) % 128;
        return byteStringM6090;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ JSONObject m6093(UnityAdsLoadOptions unityAdsLoadOptions) {
        int i10 = f1273 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE;
        f1272 = i10 % 128;
        if (i10 % 2 == 0) {
            return m6101(unityAdsLoadOptions);
        }
        m6101(unityAdsLoadOptions);
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ UnityAdsLoadOptions m6096(AdObject adObject) {
        int i10 = f1273 + 85;
        f1272 = i10 % 128;
        if (i10 % 2 == 0) {
            return m6082(adObject);
        }
        m6082(adObject);
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ String m6100(DiagnosticEventRequestOuterClass.DiagnosticEvent diagnosticEvent) {
        f1272 = (f1273 + 23) % 128;
        String strM6092 = m6092(diagnosticEvent);
        int i10 = f1272 + 75;
        f1273 = i10 % 128;
        if (i10 % 2 != 0) {
            return strM6092;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ String m6105(AdObject adObject) {
        f1272 = (f1273 + 29) % 128;
        String strM6099 = m6099(adObject);
        f1273 = (f1272 + 101) % 128;
        return strM6099;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public static Object m6080() {
        f1273 = (f1272 + 81) % 128;
        WebViewApp currentApp = WebViewApp.getCurrentApp();
        int i10 = f1272 + 81;
        f1273 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 87 / 0;
        }
        return currentApp;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static UnityAdsLoadOptions m6082(AdObject adObject) {
        int i10 = f1273 + 57;
        f1272 = i10 % 128;
        int i11 = i10 % 2;
        UnityAdsLoadOptions loadOptions = adObject.getLoadOptions();
        if (i11 != 0) {
            int i12 = 88 / 0;
        }
        return loadOptions;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ BannerView.IListener m6085(BannerView bannerView) {
        int i10 = f1273 + 101;
        f1272 = i10 % 128;
        if (i10 % 2 == 0) {
            return m6097(bannerView);
        }
        m6097(bannerView);
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ void m6094(IUnityAdsListener iUnityAdsListener) {
        f1272 = (f1273 + 75) % 128;
        m6098(iUnityAdsListener);
        int i10 = f1273 + 5;
        f1272 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 67 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ void m6102(IUnityAdsListener iUnityAdsListener) {
        int i10 = f1272 + 13;
        f1273 = i10 % 128;
        int i11 = i10 % 2;
        m6108(iUnityAdsListener);
        if (i11 == 0) {
            throw null;
        }
        f1272 = (f1273 + 77) % 128;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ String m6106(BannerView bannerView) {
        int i10 = f1273 + 91;
        f1272 = i10 % 128;
        if (i10 % 2 == 0) {
            return m6091(bannerView);
        }
        m6091(bannerView);
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    public final String mo5352() {
        f1273 = (f1272 + 33) % 128;
        String version = UnityAds.getVersion();
        if (version == null) {
            return null;
        }
        int i10 = f1272 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE;
        f1273 = i10 % 128;
        return i10 % 2 == 0 ? version.split(m6104((-1) >>> TextUtils.indexOf((CharSequence) "", ')', 1, 0), (char) (31543 << (ViewConfiguration.getLongPressTimeout() << 19)), 1 - ExpandableListView.getPackedPositionGroup(1L)).intern())[1] : version.split(m6104((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0), (char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 25975), 1 - ExpandableListView.getPackedPositionGroup(0L)).intern())[0];
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005d  */
    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Enum m6079(java.lang.String r7) {
        /*
            int r0 = com.ironsource.adqualitysdk.sdk.i.cf.f1273
            int r0 = r0 + 103
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.cf.f1272 = r1
            int r0 = r0 % 2
            r1 = 2066319421(0x7b29883d, float:8.802614E35)
            r2 = 183181625(0xaeb2139, float:2.2642174E-32)
            r3 = 1
            r4 = -1
            r5 = 0
            if (r0 == 0) goto L21
            int r0 = r7.hashCode()
            r6 = 91
            int r6 = r6 / r5
            if (r0 == r2) goto L5d
            if (r0 == r1) goto L2a
            goto L82
        L21:
            int r0 = r7.hashCode()
            if (r0 == r2) goto L5d
            if (r0 == r1) goto L2a
            goto L82
        L2a:
            int r0 = android.view.ViewConfiguration.getTapTimeout()
            int r0 = r0 >> 16
            int r0 = r0 + 1259
            r1 = 33862(0x8446, float:4.7451E-41)
            int r2 = android.graphics.Color.red(r5)
            int r1 = r1 - r2
            char r1 = (char) r1
            java.lang.String r2 = ""
            r6 = 48
            int r2 = android.text.TextUtils.lastIndexOf(r2, r6, r5, r5)
            int r2 = r2 + 7
            java.lang.String r0 = m6104(r0, r1, r2)
            java.lang.String r0 = r0.intern()
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L82
            int r7 = com.ironsource.adqualitysdk.sdk.i.cf.f1273
            int r7 = r7 + 47
            int r7 = r7 % 128
            com.ironsource.adqualitysdk.sdk.i.cf.f1272 = r7
            r4 = r3
            goto L82
        L5d:
            int r0 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r0 = r0 >> 16
            int r0 = r0 + 1251
            int r1 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r1 = (byte) r1
            int r1 = r1 + 1005
            char r1 = (char) r1
            int r2 = android.graphics.Color.blue(r5)
            int r2 = 8 - r2
            java.lang.String r0 = m6104(r0, r1, r2)
            java.lang.String r0 = r0.intern()
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L82
            r4 = r5
        L82:
            if (r4 == 0) goto L8b
            if (r4 == r3) goto L88
            r7 = 0
            return r7
        L88:
            com.unity3d.services.core.request.WebRequestEvent r7 = com.unity3d.services.core.request.WebRequestEvent.FAILED
            return r7
        L8b:
            com.unity3d.services.core.request.WebRequestEvent r7 = com.unity3d.services.core.request.WebRequestEvent.COMPLETE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cf.m6079(java.lang.String):java.lang.Enum");
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ Map m6086(DiagnosticEventRequestOuterClass.DiagnosticEvent diagnosticEvent) {
        int i10 = f1272 + 87;
        f1273 = i10 % 128;
        int i11 = i10 % 2;
        Map mapM6107 = m6107(diagnosticEvent);
        if (i11 == 0) {
            int i12 = 37 / 0;
        }
        f1272 = (f1273 + 51) % 128;
        return mapM6107;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6091(BannerView bannerView) {
        int i10 = f1273 + 1;
        f1272 = i10 % 128;
        int i11 = i10 % 2;
        String placementId = bannerView.getPlacementId();
        if (i11 != 0) {
            int i12 = 91 / 0;
        }
        return placementId;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static void m6108(IUnityAdsListener iUnityAdsListener) {
        f1272 = (f1273 + 3) % 128;
        UnityAds.setListener(iUnityAdsListener);
        int i10 = f1273 + 101;
        f1272 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 48 / 0;
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﾇ */
    final Map<String, bg.e> mo5353() {
        HashMap map = new HashMap();
        map.put(m6104(805 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 12867), (-16777196) - Color.rgb(0, 0, 0)).intern(), new bg.e(this) { // from class: com.ironsource.adqualitysdk.sdk.i.cf.4
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return cf.m6080();
            }
        });
        map.put(m6104(825 - TextUtils.getTrimmedLength(""), (char) TextUtils.indexOf("", "", 0), 17 - TextUtils.lastIndexOf("", '0', 0, 0)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cf.13
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return cf.this.m6109(list.get(0), chVar);
            }
        });
        map.put(m6104(843 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (char) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 59699), 20 - View.combineMeasuredStates(0, 0)).intern(), new bg.e(this) { // from class: com.ironsource.adqualitysdk.sdk.i.cf.15
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                cf.m6089(list.get(0));
                return null;
            }
        });
        map.put(m6104(862 - TextUtils.lastIndexOf("", '0', 0, 0), (char) (ExpandableListView.getPackedPositionType(0L) + 29549), 9 - View.resolveSizeAndState(0, 0, 0)).intern(), new bg.e(this) { // from class: com.ironsource.adqualitysdk.sdk.i.cf.11
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return cf.m6083();
            }
        });
        map.put(m6104(872 - (ViewConfiguration.getTapTimeout() >> 16), (char) Drawable.resolveOpacity(0, 0), Color.green(0) + 19).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cf.16
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return cf.m6077();
            }
        });
        map.put(m6104(890 - TextUtils.lastIndexOf("", '0', 0, 0), (char) View.MeasureSpec.getMode(0), 19 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cf.19
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                cf.m6102((IUnityAdsListener) list.get(0));
                return null;
            }
        });
        map.put(m6104(910 - TextUtils.getCapsMode("", 0, 0), (char) KeyEvent.getDeadChar(0, 0), 20 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cf.17
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                cf.m6094((IUnityAdsListener) list.get(0));
                return null;
            }
        });
        map.put(m6104(928 - TextUtils.lastIndexOf("", '0', 0), (char) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 64591), TextUtils.indexOf((CharSequence) "", '0', 0) + 23).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cf.20
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                cf.m6087((IUnityAdsListener) list.get(0));
                return null;
            }
        });
        map.put(m6104(950 - ExpandableListView.getPackedPositionChild(0L), (char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 9017), ExpandableListView.getPackedPositionGroup(0L) + 23).intern(), new bg.e(this) { // from class: com.ironsource.adqualitysdk.sdk.i.cf.18
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return cf.m6103((String) list.get(0));
            }
        });
        map.put(m6104(Color.red(0) + 974, (char) (ViewConfiguration.getJumpTapTimeout() >> 16), 18 - (ViewConfiguration.getScrollDefaultDelay() >> 16)).intern(), new bg.e(this) { // from class: com.ironsource.adqualitysdk.sdk.i.cf.5
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return cf.m6079((String) list.get(0));
            }
        });
        map.put(m6104(Gravity.getAbsoluteGravity(0, 0) + 992, (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 14 - KeyEvent.getDeadChar(0, 0)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cf.2
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return cf.m6106((BannerView) list.get(0));
            }
        });
        map.put(m6104(ImageFormat.getBitsPerPixel(0) + 1007, (char) (30873 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))), 17 - (ViewConfiguration.getFadingEdgeLength() >> 16)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cf.1
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return cf.m6085((BannerView) list.get(0));
            }
        });
        map.put(m6104(1023 - (ViewConfiguration.getJumpTapTimeout() >> 16), (char) (TextUtils.getOffsetAfter("", 0) + 19132), 16 - TextUtils.indexOf((CharSequence) "", '0', 0, 0)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cf.3
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                cf.m6088((BannerView) list.get(0), (BannerView.IListener) list.get(1));
                return null;
            }
        });
        map.put(m6104(1040 - TextUtils.indexOf("", "", 0, 0), (char) TextUtils.getCapsMode("", 0, 0), Color.green(0) + 16).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cf.7
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return cf.m6084((AdObject) list.get(0));
            }
        });
        map.put(m6104(((byte) KeyEvent.getModifierMetaStateMask()) + 1057, (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), MotionEvent.axisFromString("") + 27).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cf.10
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return cf.m6105((AdObject) list.get(0));
            }
        });
        map.put(m6104(1082 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (char) ((ViewConfiguration.getDoubleTapTimeout() >> 16) + 13700), View.combineMeasuredStates(0, 0) + 14).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cf.6
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return cf.m6096((AdObject) list.get(0));
            }
        });
        map.put(m6104(ExpandableListView.getPackedPositionGroup(0L) + 1096, (char) (ViewConfiguration.getTapTimeout() >> 16), 7 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cf.8
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return cf.m6093((UnityAdsLoadOptions) list.get(0));
            }
        });
        map.put(m6104((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 1103, (char) (39159 - TextUtils.getTrimmedLength("")), 28 - TextUtils.indexOf((CharSequence) "", '0', 0, 0)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cf.9
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return cf.m6076();
            }
        });
        map.put(m6104(View.resolveSizeAndState(0, 0, 0) + 1132, (char) (11681 - View.MeasureSpec.getSize(0)), ((byte) KeyEvent.getModifierMetaStateMask()) + 34).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cf.12
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return cf.m6100((DiagnosticEventRequestOuterClass.DiagnosticEvent) list.get(0));
            }
        });
        map.put(m6104((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + e.a.f37956j, (char) (Process.myTid() >> 22), 13 - TextUtils.indexOf("", "", 0, 0)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cf.14
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return cf.m6086((DiagnosticEventRequestOuterClass.DiagnosticEvent) list.get(0));
            }
        });
        f1273 = (f1272 + 27) % 128;
        return map;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ void m6087(IUnityAdsListener iUnityAdsListener) {
        f1273 = (f1272 + 77) % 128;
        m6081(iUnityAdsListener);
        f1272 = (f1273 + 51) % 128;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static void m6095(BannerView bannerView, BannerView.IListener iListener) {
        int i10 = f1272 + 47;
        f1273 = i10 % 128;
        int i11 = i10 % 2;
        bannerView.setListener(iListener);
        if (i11 == 0) {
            int i12 = 28 / 0;
        }
        int i13 = f1272 + 81;
        f1273 = i13 % 128;
        if (i13 % 2 == 0) {
            int i14 = 67 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static Enum m6103(String str) {
        byte b10 = 1;
        switch (str.hashCode()) {
            case -1810696374:
                b10 = !str.equals(m6104(View.MeasureSpec.makeMeasureSpec(0, 0) + 1242, (char) (View.MeasureSpec.getMode(0) + 2686), TextUtils.lastIndexOf("", '0', 0) + 10).intern()) ? (byte) -1 : (byte) 8;
                break;
            case -1166291365:
                if (!str.equals(m6104((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 1226, (char) ('0' - AndroidCharacter.getMirror('0')), 6 - ((byte) KeyEvent.getModifierMetaStateMask())).intern())) {
                    b10 = -1;
                } else {
                    int i10 = f1272 + 71;
                    f1273 = i10 % 128;
                    b10 = i10 % 2 != 0 ? (byte) 6 : (byte) 113;
                }
                break;
            case -276710660:
                if (!str.equals(m6104(1184 - (ViewConfiguration.getDoubleTapTimeout() >> 16), (char) ((-1) - MotionEvent.axisFromString("")), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 10).intern())) {
                    b10 = -1;
                } else {
                    f1273 = (f1272 + 75) % 128;
                }
                break;
            case -54373961:
                if (!str.equals(m6104((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 1213, (char) (ViewConfiguration.getTouchSlop() >> 8), 12 - View.MeasureSpec.makeMeasureSpec(0, 0)).intern())) {
                    b10 = -1;
                } else {
                    f1272 = (f1273 + 1) % 128;
                    b10 = 5;
                }
                break;
            case 63879010:
                b10 = !str.equals(m6104(1209 - View.getDefaultSize(0, 0), (char) ((ViewConfiguration.getScrollBarSize() >> 8) + 22532), 6 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))).intern()) ? (byte) -1 : (byte) 4;
                break;
            case 1167718561:
                if (!str.equals(m6104(1232 - TextUtils.lastIndexOf("", '0', 0, 0), (char) (Drawable.resolveOpacity(0, 0) + 32500), 9 - Color.alpha(0)).intern())) {
                    b10 = -1;
                } else {
                    int i11 = f1272 + 49;
                    f1273 = i11 % 128;
                    b10 = i11 % 2 != 0 ? (byte) 7 : (byte) 109;
                }
                break;
            case 1813675631:
                b10 = !str.equals(m6104(1196 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (char) View.resolveSize(0, 0), 6 - ImageFormat.getBitsPerPixel(0)).intern()) ? (byte) -1 : (byte) 2;
                break;
            case 1815350732:
                b10 = !str.equals(m6104(1202 - (ViewConfiguration.getJumpTapTimeout() >> 16), (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16), 6 - TextUtils.indexOf((CharSequence) "", '0')).intern()) ? (byte) -1 : (byte) 3;
                break;
            case 1926303783:
                b10 = !str.equals(m6104((ViewConfiguration.getTapTimeout() >> 16) + 1178, (char) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 25220), 6 - View.MeasureSpec.getSize(0)).intern()) ? (byte) -1 : (byte) 0;
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                return WebViewEventCategory.ADUNIT;
            case 1:
                return WebViewEventCategory.VIDEOPLAYER;
            case 2:
                return WebViewEventCategory.REQUEST;
            case 3:
                return WebViewEventCategory.RESOLVE;
            case 4:
                return WebViewEventCategory.CACHE;
            case 5:
                return WebViewEventCategory.CONNECTIVITY;
            case 6:
                return WebViewEventCategory.STORAGE;
            case 7:
                return WebViewEventCategory.BROADCAST;
            case 8:
                return WebViewEventCategory.LIFECYCLE;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ void m6088(BannerView bannerView, BannerView.IListener iListener) {
        int i10 = f1273 + 17;
        f1272 = i10 % 128;
        int i11 = i10 % 2;
        m6095(bannerView, iListener);
        if (i11 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static ByteString m6090(AdObject adObject) {
        int i10 = f1273 + 87;
        f1272 = i10 % 128;
        if (i10 % 2 == 0) {
            return adObject.getOpportunityId();
        }
        adObject.getOpportunityId();
        throw null;
    }

    public static class e extends bg {

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static int f1302 = 0;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static long f1303 = -4623249515066247482L;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static int f1304 = 1;

        public e(String str) {
            super(str);
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static String m6113(String str, int i10) {
            String str2;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (f.f2026) {
                try {
                    f.f2028 = i10;
                    char[] cArr2 = new char[cArr.length];
                    f.f2027 = 0;
                    while (true) {
                        int i11 = f.f2027;
                        if (i11 < cArr.length) {
                            cArr2[i11] = (char) (((long) (cArr[i11] ^ (f.f2028 * i11))) ^ f1303);
                            f.f2027++;
                        } else {
                            str2 = new String(cArr2);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return str2;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.bg
        /* JADX INFO: renamed from: ｋ */
        public final String mo5352() {
            int i10 = f1304 + 91;
            f1302 = i10 % 128;
            if (i10 % 2 != 0) {
                UnityAds.getVersion();
                throw null;
            }
            String version = UnityAds.getVersion();
            if (version == null) {
                return null;
            }
            String str = version.split(m6113("뛫", (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 32831).intern())[0];
            f1304 = (f1302 + 81) % 128;
            return str;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.bg
        /* JADX INFO: renamed from: ﾇ */
        final Map<String, bg.e> mo5353() {
            HashMap map = new HashMap();
            int i10 = f1302 + 49;
            f1304 = i10 % 128;
            if (i10 % 2 != 0) {
                return map;
            }
            throw null;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:17:0x008d  */
        @Override // com.ironsource.adqualitysdk.sdk.i.bg
        /* JADX INFO: renamed from: ｋ */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Class mo5351(java.lang.String r7) {
            /*
                r6 = this;
                int r0 = com.ironsource.adqualitysdk.sdk.i.cf.e.f1302
                int r0 = r0 + 91
                int r0 = r0 % 128
                com.ironsource.adqualitysdk.sdk.i.cf.e.f1304 = r0
                int r0 = r7.hashCode()
                r1 = 2
                r2 = 3
                r3 = 1
                r4 = 0
                switch(r0) {
                    case 252148886: goto L6e;
                    case 961844241: goto L4b;
                    case 1067215379: goto L2f;
                    case 1531208100: goto L15;
                    default: goto L13;
                }
            L13:
                goto L8d
            L15:
                int r0 = android.view.ViewConfiguration.getPressedStateDuration()
                int r0 = r0 >> 16
                int r0 = 18043 - r0
                java.lang.String r4 = "뚥\uf0d2㩝料꽟훏၍寯蕧첦癬놡ﭱ⊜氎鞅턟ᢎ䈅趔㝴纰렰\ue3b8ⵠ咤黜\ud84aϜ䵀\uf4d8㸍秧ꍹ\ueac5ᑹ忣饵샅ਘ떊＜⚞怆ꮖ픠"
                java.lang.String r0 = m6113(r4, r0)
                java.lang.String r0 = r0.intern()
                boolean r7 = r7.equals(r0)
                if (r7 == 0) goto L8d
                r4 = r3
                goto L8e
            L2f:
                int r0 = android.view.ViewConfiguration.getEdgeSlop()
                int r0 = r0 >> 16
                r4 = 39521(0x9a61, float:5.5381E-41)
                int r0 = r0 + r4
                java.lang.String r4 = "뚥Ⳉ艩秋\udf37땍⣩踕斷\udb9c녨ᓃ訹恎쟺봟Ⴟ\uf6d4汱쎆를ὑ\uf2f1栟쾰ꗚ᭮ﺎ呴쩹ꇹܗ愈倢㙖귓̋\ue6a6峗"
                java.lang.String r0 = m6113(r4, r0)
                java.lang.String r0 = r0.intern()
                boolean r7 = r7.equals(r0)
                if (r7 == 0) goto L8d
                r4 = r2
                goto L8e
            L4b:
                r0 = 0
                float r4 = android.util.TypedValue.complexToFraction(r4, r0, r0)
                int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                int r0 = r0 + 14107
                java.lang.String r4 = "뚄膼\ud89eᏹ櫏ꔳﰲ㜒\u0e7b奂"
                java.lang.String r0 = m6113(r4, r0)
                java.lang.String r0 = r0.intern()
                boolean r7 = r7.equals(r0)
                if (r7 == 0) goto L8d
                int r7 = com.ironsource.adqualitysdk.sdk.i.cf.e.f1304
                int r7 = r7 + 25
                int r7 = r7 % 128
                com.ironsource.adqualitysdk.sdk.i.cf.e.f1302 = r7
                r4 = r1
                goto L8e
            L6e:
                int r0 = android.view.View.MeasureSpec.getSize(r4)
                int r0 = 9539 - r0
                java.lang.String r5 = "뚇鏡ﰕ\ud961⎣\u0cfd椕뉰鲪林숮⽎খ勘"
                java.lang.String r0 = m6113(r5, r0)
                java.lang.String r0 = r0.intern()
                boolean r7 = r7.equals(r0)
                if (r7 == 0) goto L8d
                int r7 = com.ironsource.adqualitysdk.sdk.i.cf.e.f1302
                int r7 = r7 + 69
                int r7 = r7 % 128
                com.ironsource.adqualitysdk.sdk.i.cf.e.f1304 = r7
                goto L8e
            L8d:
                r4 = -1
            L8e:
                if (r4 == 0) goto L9b
                if (r4 == r3) goto L9b
                if (r4 == r1) goto L98
                if (r4 == r2) goto L98
                r7 = 0
                return r7
            L98:
                java.lang.Class<com.unity3d.services.banners.BannerView> r7 = com.unity3d.services.banners.BannerView.class
                return r7
            L9b:
                java.lang.Class<com.unity3d.services.ads.adunit.AdUnitActivity> r7 = com.unity3d.services.ads.adunit.AdUnitActivity.class
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cf.e.mo5351(java.lang.String):java.lang.Class");
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static void m6089(Object obj) {
        int i10 = f1273 + 45;
        f1272 = i10 % 128;
        int i11 = i10 % 2;
        WebViewApp.setCurrentApp((c) obj);
        if (i11 != 0) {
            int i12 = 46 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6092(DiagnosticEventRequestOuterClass.DiagnosticEvent diagnosticEvent) {
        f1273 = (f1272 + 57) % 128;
        String placementId = diagnosticEvent.getPlacementId();
        f1272 = (f1273 + 43) % 128;
        return placementId;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    public final Class mo5351(String str) {
        byte b10 = 10;
        switch (str.hashCode()) {
            case -2043984616:
                b10 = !str.equals(m6104(View.getDefaultSize(0, 0) + 362, (char) (52840 - (KeyEvent.getMaxKeyCode() >> 16)), KeyEvent.normalizeMetaState(0) + 24).intern()) ? (byte) -1 : (byte) 23;
                break;
            case -2015334886:
                b10 = !str.equals(m6104(745 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (char) (Process.myTid() >> 22), (ViewConfiguration.getLongPressTimeout() >> 16) + 8).intern()) ? (byte) -1 : (byte) 40;
                break;
            case -1797664962:
                b10 = str.equals(m6104(Color.blue(0) + 140, (char) ((Process.myTid() >> 22) + 64584), TextUtils.getOffsetAfter("", 0) + 17).intern()) ? (byte) 7 : (byte) -1;
                break;
            case -1769924254:
                b10 = !str.equals(m6104(667 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), (char) (ImageFormat.getBitsPerPixel(0) + 34837), 8 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))).intern()) ? (byte) -1 : (byte) 36;
                break;
            case -1719935914:
                b10 = !str.equals(m6104((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 537, (char) Color.argb(0, 0, 0, 0), 12 - TextUtils.lastIndexOf("", '0', 0, 0)).intern()) ? (byte) -1 : (byte) 32;
                break;
            case -1673897431:
                if (!str.equals(m6104(386 - View.combineMeasuredStates(0, 0), (char) (17166 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)), TextUtils.lastIndexOf("", '0', 0, 0) + 16).intern())) {
                    b10 = -1;
                } else {
                    int i10 = f1273 + 37;
                    f1272 = i10 % 128;
                    b10 = i10 % 2 == 0 ? (byte) 24 : (byte) 96;
                }
                break;
            case -1673719574:
                if (!str.equals(m6104((ViewConfiguration.getTouchSlop() >> 8) + 401, (char) (ExpandableListView.getPackedPositionChild(0L) + 1), TextUtils.getTrimmedLength("") + 15).intern())) {
                    b10 = -1;
                } else {
                    f1272 = (f1273 + 83) % 128;
                    b10 = 25;
                }
                break;
            case -1627944928:
                b10 = !str.equals(m6104(((byte) KeyEvent.getModifierMetaStateMask()) + 293, (char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1), 14 - (ViewConfiguration.getLongPressTimeout() >> 16)).intern()) ? (byte) -1 : (byte) 19;
                break;
            case -1543737546:
                b10 = !str.equals(m6104(1 - Gravity.getAbsoluteGravity(0, 0), (char) ((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 51693), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 15).intern()) ? (byte) -1 : (byte) 0;
                break;
            case -1347165098:
                b10 = !str.equals(m6104(Gravity.getAbsoluteGravity(0, 0) + 93, (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 44266), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 12).intern()) ? (byte) -1 : (byte) 4;
                break;
            case -1258512514:
                b10 = !str.equals(m6104(753 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (char) View.getDefaultSize(0, 0), 17 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))).intern()) ? (byte) -1 : (byte) 41;
                break;
            case -1251710408:
                b10 = !str.equals(m6104(View.combineMeasuredStates(0, 0) + 550, (char) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 43).intern()) ? (byte) -1 : (byte) 33;
                break;
            case -858834302:
                b10 = !str.equals(m6104(246 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), (char) ((ViewConfiguration.getPressedStateDuration() >> 16) + 20876), TextUtils.indexOf((CharSequence) "", '0') + 16).intern()) ? (byte) -1 : (byte) 15;
                break;
            case -800280637:
                if (!str.equals(m6104(305 - TextUtils.indexOf((CharSequence) "", '0', 0), (char) (ExpandableListView.getPackedPositionChild(0L) + 58144), 26 - View.MeasureSpec.getMode(0)).intern())) {
                    b10 = -1;
                } else {
                    f1272 = (f1273 + 27) % 128;
                    b10 = 20;
                }
                break;
            case -618035586:
                if (!str.equals(m6104((ViewConfiguration.getWindowTouchSlop() >> 8) + 189, (char) ((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 42233), 15 - (ViewConfiguration.getScrollBarSize() >> 8)).intern())) {
                    b10 = -1;
                }
                break;
            case -598903877:
                b10 = !str.equals(m6104(156 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), (char) (ViewConfiguration.getKeyRepeatDelay() >> 16), 22 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))).intern()) ? (byte) -1 : (byte) 8;
                break;
            case -553681069:
                b10 = !str.equals(m6104(View.resolveSize(0, 0) + 675, (char) (39335 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), 32 - View.combineMeasuredStates(0, 0)).intern()) ? (byte) -1 : (byte) 37;
                break;
            case -327500225:
                b10 = !str.equals(m6104(120 - (KeyEvent.getMaxKeyCode() >> 16), (char) (3041 - View.getDefaultSize(0, 0)), (Process.myPid() >> 22) + 20).intern()) ? (byte) -1 : (byte) 6;
                break;
            case -324825325:
                if (!str.equals(m6104(769 - ExpandableListView.getPackedPositionGroup(0L), (char) TextUtils.indexOf("", ""), 14 - MotionEvent.axisFromString("")).intern())) {
                    b10 = -1;
                } else {
                    f1272 = (f1273 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE) % 128;
                    b10 = 42;
                }
                break;
            case -324012869:
                b10 = !str.equals(m6104(204 - ((Process.getThreadPriority(0) + 20) >> 6), (char) (ViewConfiguration.getWindowTouchSlop() >> 8), 10 - ExpandableListView.getPackedPositionType(0L)).intern()) ? (byte) -1 : (byte) 11;
                break;
            case -262912338:
                if (!str.equals(m6104((ViewConfiguration.getEdgeSlop() >> 16) + 281, (char) (1359 - KeyEvent.normalizeMetaState(0)), (-16777205) - Color.rgb(0, 0, 0)).intern())) {
                    b10 = -1;
                } else {
                    f1273 = (f1272 + 73) % 128;
                    b10 = 18;
                }
                break;
            case -249507173:
                b10 = !str.equals(m6104(619 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (char) KeyEvent.normalizeMetaState(0), MotionEvent.axisFromString("") + 50).intern()) ? (byte) -1 : (byte) 35;
                break;
            case -133620343:
                b10 = !str.equals(m6104(View.MeasureSpec.getMode(0) + 178, (char) KeyEvent.keyCodeFromString(""), ((byte) KeyEvent.getModifierMetaStateMask()) + 12).intern()) ? (byte) -1 : (byte) 9;
                break;
            case -30759555:
                b10 = !str.equals(m6104(Color.argb(0, 0, 0, 0) + 17, (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 24).intern()) ? (byte) -1 : (byte) 1;
                break;
            case 29694293:
                b10 = !str.equals(m6104(784 - (ViewConfiguration.getPressedStateDuration() >> 16), (char) (Process.myTid() >> 22), 21 - (ViewConfiguration.getLongPressTimeout() >> 16)).intern()) ? (byte) -1 : (byte) 43;
                break;
            case 67119908:
                b10 = !str.equals(m6104((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 594, (char) TextUtils.getCapsMode("", 0, 0), 24 - Color.alpha(0)).intern()) ? (byte) -1 : (byte) 34;
                break;
            case 252148886:
                b10 = !str.equals(m6104((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE, (char) (24534 - ExpandableListView.getPackedPositionGroup(0L)), 14 - ExpandableListView.getPackedPositionType(0L)).intern()) ? (byte) -1 : (byte) 12;
                break;
            case 539301490:
                b10 = !str.equals(m6104(774 - AndroidCharacter.getMirror('0'), (char) ((-1) - ImageFormat.getBitsPerPixel(0)), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 19).intern()) ? (byte) -1 : (byte) 39;
                break;
            case 626721475:
                b10 = !str.equals(m6104(75 - ExpandableListView.getPackedPositionGroup(0L), (char) ((ViewConfiguration.getTapTimeout() >> 16) + 2646), ((byte) KeyEvent.getModifierMetaStateMask()) + 19).intern()) ? (byte) -1 : (byte) 3;
                break;
            case 692588017:
                b10 = !str.equals(m6104((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 465, (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 14).intern()) ? (byte) -1 : (byte) 28;
                break;
            case 819533772:
                b10 = !str.equals(m6104((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 479, (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 49650), 21 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))).intern()) ? (byte) -1 : (byte) 29;
                break;
            case 961427118:
                if (!str.equals(m6104((ViewConfiguration.getLongPressTimeout() >> 16) + 271, (char) (ImageFormat.getBitsPerPixel(0) + 1), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 9).intern())) {
                    b10 = -1;
                } else {
                    int i11 = f1273 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
                    f1272 = i11 % 128;
                    b10 = i11 % 2 == 0 ? (byte) 17 : (byte) 93;
                }
                break;
            case 961754217:
                if (str.equals(m6104(260 - TextUtils.lastIndexOf("", '0', 0), (char) (TextUtils.lastIndexOf("", '0', 0) + 1), ExpandableListView.getPackedPositionChild(0L) + 11).intern())) {
                    f1272 = (f1273 + 97) % 128;
                    b10 = 16;
                } else {
                    b10 = -1;
                }
                break;
            case 961844241:
                b10 = !str.equals(m6104(TextUtils.getCapsMode("", 0, 0) + 416, (char) (8988 - TextUtils.indexOf((CharSequence) "", '0', 0)), 10 - (ViewConfiguration.getTapTimeout() >> 16)).intern()) ? (byte) -1 : (byte) 26;
                break;
            case 1067215379:
                b10 = !str.equals(m6104((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + TypedValues.CycleType.TYPE_WAVE_PHASE, (char) (ExpandableListView.getPackedPositionType(0L) + 50286), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 38).intern()) ? (byte) -1 : (byte) 27;
                break;
            case 1246120607:
                b10 = !str.equals(m6104(105 - View.MeasureSpec.getMode(0), (char) (17360 - (ViewConfiguration.getFadingEdgeLength() >> 16)), 14 - TextUtils.lastIndexOf("", '0', 0)).intern()) ? (byte) -1 : (byte) 5;
                break;
            case 1326268204:
                b10 = !str.equals(m6104((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 501, (char) (50949 - Gravity.getAbsoluteGravity(0, 0)), 19 - (KeyEvent.getMaxKeyCode() >> 16)).intern()) ? (byte) -1 : (byte) 30;
                break;
            case 1374920114:
                b10 = !str.equals(m6104(TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 235, (char) (ViewConfiguration.getLongPressTimeout() >> 16), 13 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))).intern()) ? (byte) -1 : (byte) 14;
                break;
            case 1407526303:
                b10 = str.equals(m6104(332 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1), 15 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern()) ? (byte) 21 : (byte) -1;
                break;
            case 1646468069:
                if (!str.equals(m6104((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 518, (char) ((-16776589) - Color.rgb(0, 0, 0)), 18 - View.MeasureSpec.makeMeasureSpec(0, 0)).intern())) {
                    b10 = -1;
                } else {
                    f1272 = (f1273 + 69) % 128;
                    b10 = 31;
                }
                break;
            case 1658279126:
                b10 = !str.equals(m6104(41 - TextUtils.lastIndexOf("", '0', 0, 0), (char) (TextUtils.lastIndexOf("", '0') + 41207), 34 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))).intern()) ? (byte) -1 : (byte) 2;
                break;
            case 1982491468:
                b10 = !str.equals(m6104(229 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (char) ((Process.getThreadPriority(0) + 20) >> 6), (-16777210) - Color.rgb(0, 0, 0)).intern()) ? (byte) -1 : (byte) 13;
                break;
            case 2020034237:
                if (!str.equals(m6104(Color.argb(0, 0, 0, 0) + 707, (char) ExpandableListView.getPackedPositionGroup(0L), 19 - (Process.myTid() >> 22)).intern())) {
                    b10 = -1;
                } else {
                    f1272 = (f1273 + 105) % 128;
                    b10 = 38;
                }
                break;
            case 2068667541:
                b10 = str.equals(m6104(View.MeasureSpec.getSize(0) + 348, (char) (34191 - ExpandableListView.getPackedPositionType(0L)), (ViewConfiguration.getWindowTouchSlop() >> 8) + 14).intern()) ? (byte) 22 : (byte) -1;
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                return UnityAds.class;
            case 1:
                return IUnityAdsListener.class;
            case 2:
                return IUnityAdsExtendedListener.class;
            case 3:
                return WebViewApp.class;
            case 4:
                return c.class;
            case 5:
                return WebRequestEvent.class;
            case 6:
                return WebViewEventCategory.class;
            case 7:
                return UnityMonetization.class;
            case 8:
                return ShowAdListenerAdapter.class;
            case 9:
                return CustomEvent.class;
            case 10:
                return WebView.class;
            case 11:
                f1273 = (f1272 + 45) % 128;
                return WebRequest.class;
            case 12:
                return AdUnitActivity.class;
            case 13:
                return Banner.class;
            case 14:
                return UnityBanners.class;
            case 15:
                return UnityBannerSize.class;
            case 16:
                return BannerShow.class;
            case 17:
                return BannerHide.class;
            case 18:
                return BannerEvent.class;
            case 19:
                return BannerListener.class;
            case 20:
                return BannersModuleConfiguration.class;
            case 21:
                return BannerProperties.class;
            case 22:
                return BannerPosition.class;
            case 23:
                return BannerWebPlayerContainer.class;
            case 24:
                return BannerErrorCode.class;
            case 25:
                return BannerErrorInfo.class;
            case 26:
            case 27:
                return BannerView.class;
            case 28:
                return BannerViewCache.class;
            case 29:
                return IUnityBannerListener.class;
            case 30:
                return BannerView.IListener.class;
            case 31:
                return BannerView.Listener.class;
            case 32:
            case 33:
                return com.unity3d.services.banners.view.BannerView.class;
            case 34:
            case 35:
                return FullScreenWebViewDisplay.class;
            case 36:
                return AdObject.class;
            case 37:
                return AndroidFullscreenWebViewAdPlayer.class;
            case 38:
                return UnityAdsLoadOptions.class;
            case 39:
                return UnityAdsBaseOptions.class;
            case 40:
                return AdFormat.class;
            case 41:
                return ClientProperties.class;
            case 42:
                return DiagnosticEventRequestOuterClass.DiagnosticEvent.class;
            case 43:
                return IUnityAdsShowListener.class;
            default:
                return null;
        }
    }

    class c extends WebViewApp implements hf<WebViewApp> {

        /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
        private static int f1291 = 1;

        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
        private static short[] f1294 = null;

        /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
        private static int f1295 = 0;

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        private static int f1296 = -343606645;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static int f1297 = -427759184;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static int f1298 = 110;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private WebViewApp f1300;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private ch f1301;

        /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
        private static byte[] f1293 = {-81, -79, -77, -94, -45, -116, -80, -33, -113, -83, -66, -109, -65, -94, -11, 110, -80, -33, 122, -62, -84, -61, -92, -83, -66, 127, -121, 111, -127, -113, -103, 105, 116, 126, -118, -124, -119, -100, 87, -127, -80, 96, 126, -113, 100, -112, 115, -58, Utf8.REPLACEMENT_BYTE, -127, -80, 75, -109, 125, -108, 117, 126, -113, 19, 7, 62, -16, 5, 15, 27, 21, 26, 45, -24, 18, 65, -15, 15, 32, -11, 33, 4, 87, -48, 18, 65, -36, 36, 14, 37, 6, 15, 32, 25, 33, 9, 27, 41, 51, 3, 14, 24, 36, 30, 35, 54, -15, 27, 74, -6, 24, 41, -2, 42, 25, 84, -39, 27, 74, -27, 45, 23, 46, 15, 24, 41, -33, -26, -43, -13, -49, -35, -18, -34, -29, -40, -33, 12, -81, -17, -46, 37, -98, -32, 15, -86, -14, -36, -13, -44, -35, -18, -4, -1, -27, 39, -41, -20, -1, -24, 59, -76, -10, 37, -64, 8, -14, 9, -22, -13, 4, -55, -61, -64, -73, -63, -52, -33, -97, -69, -67, -70, -55, -58, -4, 127, -63, -16, -117, -45, -67, -44, -75, -66, -49, 20, 14, 11, 2, 12, 23, 42, -21, 12, 15, Utf8.REPLACEMENT_BYTE, -54, 12, 59, -42, 30, 8, 31, 0, 9, 26, -95, -107, -52, 115, -96, -49, 127, -99, -82, -118, -98, -99, -52, -127, -111, -77, -115, -63, -127, -93, -99, -96, -51, 113, -81, -98, -39, 94, -96, -49, 106, -78, -100, -77, -108, -99, -82, 0, 0, 0, 0, 0, 0, 0, 0, 0};

        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
        private static long f1292 = 7255621328884352549L;

        c(WebViewApp webViewApp, ch chVar) {
            this.f1300 = webViewApp;
            this.f1301 = chVar;
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private WebViewApp m6110() {
            int i10 = f1295 + 27;
            f1291 = i10 % 128;
            if (i10 % 2 != 0) {
                return this.f1300;
            }
            int i11 = 71 / 0;
            return this.f1300;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static String m6111(int i10, short s10, int i11, byte b10, int i12) {
            String string;
            synchronized (o.f2973) {
                try {
                    StringBuilder sb2 = new StringBuilder();
                    int i13 = f1298;
                    int i14 = i12 + i13;
                    int i15 = i14 == -1 ? 1 : 0;
                    if (i15 != 0) {
                        byte[] bArr = f1293;
                        i14 = bArr != null ? (byte) (bArr[f1297 + i10] + i13) : (short) (f1294[f1297 + i10] + i13);
                    }
                    if (i14 > 0) {
                        o.f2975 = ((i10 + i14) - 2) + f1297 + i15;
                        o.f2977 = b10;
                        char c10 = (char) (i11 + f1296);
                        o.f2976 = c10;
                        sb2.append(c10);
                        o.f2978 = o.f2976;
                        o.f2974 = 1;
                        while (o.f2974 < i14) {
                            byte[] bArr2 = f1293;
                            if (bArr2 != null) {
                                int i16 = o.f2975;
                                o.f2975 = i16 - 1;
                                o.f2976 = (char) (o.f2978 + (((byte) (bArr2[i16] + s10)) ^ o.f2977));
                            } else {
                                short[] sArr = f1294;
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

        @Override // com.unity3d.services.core.webview.WebViewApp
        public void addCallback(NativeCallback nativeCallback) {
            f1295 = (f1291 + 91) % 128;
            cf.this.m5409(this, this.f1301, m6111(427759374 - View.resolveSize(0, 0), (short) ((-12) - ExpandableListView.getPackedPositionGroup(0L)), ExpandableListView.getPackedPositionChild(0L) + 343606733, (byte) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) - 88).intern(), nativeCallback);
            WebViewApp webViewApp = this.f1300;
            if (webViewApp != null) {
                f1295 = (f1291 + 21) % 128;
                webViewApp.addCallback(nativeCallback);
            }
            int i10 = f1295 + 19;
            f1291 = i10 % 128;
            if (i10 % 2 == 0) {
                throw null;
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x005a, code lost:
        
            if ((r0 % 2) == 0) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0062, code lost:
        
            return r6.f1300.getCallback(r7);
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0063, code lost:
        
            r6.f1300.getCallback(r7);
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0068, code lost:
        
            throw null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0069, code lost:
        
            return null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x002e, code lost:
        
            if (r6.f1300 != null) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x004e, code lost:
        
            if (r6.f1300 != null) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x0050, code lost:
        
            r0 = com.ironsource.adqualitysdk.sdk.i.cf.c.f1295 + 43;
            com.ironsource.adqualitysdk.sdk.i.cf.c.f1291 = r0 % 128;
         */
        @Override // com.unity3d.services.core.webview.WebViewApp
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public com.unity3d.services.core.webview.bridge.NativeCallback getCallback(java.lang.String r7) {
            /*
                r6 = this;
                int r0 = com.ironsource.adqualitysdk.sdk.i.cf.c.f1291
                int r0 = r0 + 115
                int r1 = r0 % 128
                com.ironsource.adqualitysdk.sdk.i.cf.c.f1295 = r1
                int r0 = r0 % 2
                r1 = 0
                java.lang.String r2 = "䙲㞛ꗱᏢ脠缇\ued70媙좍䛦㒅ꈫင蹎羜\ued91对짂䜡㔅ꍚႹ"
                if (r0 == 0) goto L31
                com.ironsource.adqualitysdk.sdk.i.cf r0 = com.ironsource.adqualitysdk.sdk.i.cf.this
                com.ironsource.adqualitysdk.sdk.i.ch r3 = r6.f1301
                int r4 = android.os.Process.myTid()
                int r4 = r4 % 91
                r5 = 27167(0x6a1f, float:3.8069E-41)
                int r4 = r5 << r4
                java.lang.String r2 = m6112(r2, r4)
                java.lang.String r2 = r2.intern()
                java.lang.Object[] r4 = new java.lang.Object[]{r7}
                r0.m5409(r6, r3, r2, r4)
                com.unity3d.services.core.webview.WebViewApp r0 = r6.f1300
                if (r0 == 0) goto L69
                goto L50
            L31:
                com.ironsource.adqualitysdk.sdk.i.cf r0 = com.ironsource.adqualitysdk.sdk.i.cf.this
                com.ironsource.adqualitysdk.sdk.i.ch r3 = r6.f1301
                int r4 = android.os.Process.myTid()
                int r4 = r4 >> 22
                int r4 = 29147 - r4
                java.lang.String r2 = m6112(r2, r4)
                java.lang.String r2 = r2.intern()
                java.lang.Object[] r4 = new java.lang.Object[]{r7}
                r0.m5409(r6, r3, r2, r4)
                com.unity3d.services.core.webview.WebViewApp r0 = r6.f1300
                if (r0 == 0) goto L69
            L50:
                int r0 = com.ironsource.adqualitysdk.sdk.i.cf.c.f1295
                int r0 = r0 + 43
                int r2 = r0 % 128
                com.ironsource.adqualitysdk.sdk.i.cf.c.f1291 = r2
                int r0 = r0 % 2
                if (r0 == 0) goto L63
                com.unity3d.services.core.webview.WebViewApp r0 = r6.f1300
                com.unity3d.services.core.webview.bridge.NativeCallback r7 = r0.getCallback(r7)
                return r7
            L63:
                com.unity3d.services.core.webview.WebViewApp r0 = r6.f1300
                r0.getCallback(r7)
                throw r1
            L69:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cf.c.getCallback(java.lang.String):com.unity3d.services.core.webview.bridge.NativeCallback");
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x005c, code lost:
        
            if ((r2 % 2) != 0) goto L12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x005e, code lost:
        
            return r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x005f, code lost:
        
            throw null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0060, code lost:
        
            return null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x002d, code lost:
        
            if (r8.f1300 != null) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x004a, code lost:
        
            if (r8.f1300 != null) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x004c, code lost:
        
            r0 = r8.f1300.getConfiguration();
            r2 = com.ironsource.adqualitysdk.sdk.i.cf.c.f1291 + com.vungle.ads.internal.protos.Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE;
            com.ironsource.adqualitysdk.sdk.i.cf.c.f1295 = r2 % 128;
         */
        @Override // com.unity3d.services.core.webview.WebViewApp
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public com.unity3d.services.core.configuration.Configuration getConfiguration() {
            /*
                r8 = this;
                int r0 = com.ironsource.adqualitysdk.sdk.i.cf.c.f1291
                int r0 = r0 + 59
                int r1 = r0 % 128
                com.ironsource.adqualitysdk.sdk.i.cf.c.f1295 = r1
                int r0 = r0 % 2
                r1 = 0
                r2 = 0
                r3 = 50021(0xc365, float:7.0094E-41)
                java.lang.String r4 = "䙲蔥삍\u0c5c䯘隹툌ᆧ嵽飘\ue7f9⌕滼ꩰ\ue9e0㒡瀛뿶ﭖ옽ִ䄞質졂᜴劗鸉"
                if (r0 == 0) goto L30
                com.ironsource.adqualitysdk.sdk.i.cf r0 = com.ironsource.adqualitysdk.sdk.i.cf.this
                com.ironsource.adqualitysdk.sdk.i.ch r5 = r8.f1301
                r6 = 1
                int r6 = android.widget.ExpandableListView.getPackedPositionType(r6)
                int r3 = r3 / r6
                java.lang.String r3 = m6112(r4, r3)
                java.lang.String r3 = r3.intern()
                java.lang.Object[] r2 = new java.lang.Object[r2]
                r0.m5409(r8, r5, r3, r2)
                com.unity3d.services.core.webview.WebViewApp r0 = r8.f1300
                if (r0 == 0) goto L60
                goto L4c
            L30:
                com.ironsource.adqualitysdk.sdk.i.cf r0 = com.ironsource.adqualitysdk.sdk.i.cf.this
                com.ironsource.adqualitysdk.sdk.i.ch r5 = r8.f1301
                r6 = 0
                int r6 = android.widget.ExpandableListView.getPackedPositionType(r6)
                int r6 = r6 + r3
                java.lang.String r3 = m6112(r4, r6)
                java.lang.String r3 = r3.intern()
                java.lang.Object[] r2 = new java.lang.Object[r2]
                r0.m5409(r8, r5, r3, r2)
                com.unity3d.services.core.webview.WebViewApp r0 = r8.f1300
                if (r0 == 0) goto L60
            L4c:
                com.unity3d.services.core.webview.WebViewApp r0 = r8.f1300
                com.unity3d.services.core.configuration.Configuration r0 = r0.getConfiguration()
                int r2 = com.ironsource.adqualitysdk.sdk.i.cf.c.f1291
                int r2 = r2 + 115
                int r3 = r2 % 128
                com.ironsource.adqualitysdk.sdk.i.cf.c.f1295 = r3
                int r2 = r2 % 2
                if (r2 != 0) goto L5f
                return r0
            L5f:
                throw r1
            L60:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cf.c.getConfiguration():com.unity3d.services.core.configuration.Configuration");
        }

        @Override // com.unity3d.services.core.webview.WebViewApp
        public ErrorState getErrorStateFromWebAppCode() {
            f1295 = (f1291 + 93) % 128;
            cf.this.m5409(this, this.f1301, m6111(427759395 - View.resolveSizeAndState(0, 0, 0), (short) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 97), 343606731 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), (byte) (ViewConfiguration.getScrollBarFadeDuration() >> 16), (-72) - Color.blue(0)).intern(), new Object[0]);
            WebViewApp webViewApp = this.f1300;
            if (webViewApp == null) {
                f1291 = (f1295 + 87) % 128;
                return null;
            }
            int i10 = f1295 + 19;
            f1291 = i10 % 128;
            if (i10 % 2 == 0) {
                webViewApp.getErrorStateFromWebAppCode();
                throw null;
            }
            ErrorState errorStateFromWebAppCode = webViewApp.getErrorStateFromWebAppCode();
            int i11 = f1291 + 75;
            f1295 = i11 % 128;
            if (i11 % 2 == 0) {
                return errorStateFromWebAppCode;
            }
            throw null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x005b, code lost:
        
            return r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x005c, code lost:
        
            return 0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x002d, code lost:
        
            if (r6.f1300 != null) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x004b, code lost:
        
            if (r6.f1300 != null) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x004d, code lost:
        
            r0 = r6.f1300.getWebAppFailureCode();
            com.ironsource.adqualitysdk.sdk.i.cf.c.f1291 = (com.ironsource.adqualitysdk.sdk.i.cf.c.f1295 + io.bidmachine.protobuf.ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE) % 128;
         */
        @Override // com.unity3d.services.core.webview.WebViewApp
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int getWebAppFailureCode() {
            /*
                r6 = this;
                int r0 = com.ironsource.adqualitysdk.sdk.i.cf.c.f1291
                int r0 = r0 + 47
                int r1 = r0 % 128
                com.ironsource.adqualitysdk.sdk.i.cf.c.f1295 = r1
                int r0 = r0 % 2
                r1 = 0
                java.lang.String r2 = "䙲㢓믡㨊봀㱟뺠ㆡ냍㌾눵㕓랤㛦꧸⠝ꭷ⩧것\u2ffc긟ℋꁮ⊼ꖘⓌꜮ☧饞ᮦ髺"
                if (r0 == 0) goto L30
                com.ironsource.adqualitysdk.sdk.i.cf r0 = com.ironsource.adqualitysdk.sdk.i.cf.this
                com.ironsource.adqualitysdk.sdk.i.ch r3 = r6.f1301
                int r4 = android.os.Process.myPid()
                int r4 = r4 % 27
                r5 = 15050(0x3aca, float:2.109E-41)
                int r4 = r5 >>> r4
                java.lang.String r2 = m6112(r2, r4)
                java.lang.String r2 = r2.intern()
                r4 = 1
                java.lang.Object[] r4 = new java.lang.Object[r4]
                r0.m5409(r6, r3, r2, r4)
                com.unity3d.services.core.webview.WebViewApp r0 = r6.f1300
                if (r0 == 0) goto L5c
                goto L4d
            L30:
                com.ironsource.adqualitysdk.sdk.i.cf r0 = com.ironsource.adqualitysdk.sdk.i.cf.this
                com.ironsource.adqualitysdk.sdk.i.ch r3 = r6.f1301
                int r4 = android.os.Process.myPid()
                int r4 = r4 >> 22
                int r4 = 32467 - r4
                java.lang.String r2 = m6112(r2, r4)
                java.lang.String r2 = r2.intern()
                java.lang.Object[] r4 = new java.lang.Object[r1]
                r0.m5409(r6, r3, r2, r4)
                com.unity3d.services.core.webview.WebViewApp r0 = r6.f1300
                if (r0 == 0) goto L5c
            L4d:
                com.unity3d.services.core.webview.WebViewApp r0 = r6.f1300
                int r0 = r0.getWebAppFailureCode()
                int r1 = com.ironsource.adqualitysdk.sdk.i.cf.c.f1295
                int r1 = r1 + 107
                int r1 = r1 % 128
                com.ironsource.adqualitysdk.sdk.i.cf.c.f1291 = r1
                return r0
            L5c:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cf.c.getWebAppFailureCode():int");
        }

        @Override // com.unity3d.services.core.webview.WebViewApp
        public String getWebAppFailureMessage() {
            f1295 = (f1291 + 3) % 128;
            cf.this.m5409(this, this.f1301, m6111(427759271 - TextUtils.lastIndexOf("", '0', 0), (short) ((-26) - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), 343606732 - (KeyEvent.getMaxKeyCode() >> 16), (byte) (MotionEvent.axisFromString("") + 1), (-76) - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), new Object[0]);
            WebViewApp webViewApp = this.f1300;
            if (webViewApp == null) {
                return null;
            }
            f1295 = (f1291 + 65) % 128;
            String webAppFailureMessage = webViewApp.getWebAppFailureMessage();
            f1295 = (f1291 + 85) % 128;
            return webAppFailureMessage;
        }

        @Override // com.unity3d.services.core.webview.WebViewApp
        public WebView getWebView() {
            int i10 = f1291 + 61;
            f1295 = i10 % 128;
            if (i10 % 2 != 0) {
                cf.this.m5409(this, this.f1301, m6112("䙲偳模ӪẀ⢿썠\udd01\uf7cd膞鯵뉳䰤曆炸ઽ╷㼐짚\ue389ﶮ", 19021 - TextUtils.getTrimmedLength("")).intern(), new Object[1]);
                if (this.f1300 == null) {
                    return null;
                }
            } else {
                cf.this.m5409(this, this.f1301, m6112("䙲偳模ӪẀ⢿썠\udd01\uf7cd膞鯵뉳䰤曆炸ઽ╷㼐짚\ue389ﶮ", TextUtils.getTrimmedLength("") + 5683).intern(), new Object[0]);
                if (this.f1300 == null) {
                    return null;
                }
            }
            WebView webView = this.f1300.getWebView();
            f1295 = (f1291 + 15) % 128;
            return webView;
        }

        @Override // com.unity3d.services.core.webview.WebViewApp
        public boolean invokeCallback(Invocation invocation) {
            f1295 = (f1291 + 23) % 128;
            cf.this.m5409(this, this.f1301, m6111((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 427759349, (short) (63 - View.resolveSize(0, 0)), 343606731 - TextUtils.lastIndexOf("", '0'), (byte) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (-85) - View.getDefaultSize(0, 0)).intern(), invocation);
            WebViewApp webViewApp = this.f1300;
            if (webViewApp == null) {
                return false;
            }
            f1291 = (f1295 + 57) % 128;
            return webViewApp.invokeCallback(invocation);
        }

        @Override // com.unity3d.services.core.webview.WebViewApp, com.unity3d.services.core.webview.bridge.IWebViewBridgeInvoker
        public boolean invokeMethod(String str, String str2, Method method, Object... objArr) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
            f1295 = (f1291 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
            cf.this.m5409(this, this.f1301, m6112("䙲Ⓝ荁懺챀\uaacfी\uf7f1前ノ鼕緭\ud86f䛴╠菣湰쳛ꭶ২\uf471勵\u3103", MotionEvent.axisFromString("") + 25220).intern(), str, str2, method, Arrays.asList(objArr));
            WebViewApp webViewApp = this.f1300;
            if (webViewApp != null) {
                boolean zInvokeMethod = webViewApp.invokeMethod(str, str2, method, objArr);
                f1295 = (f1291 + 59) % 128;
                return zInvokeMethod;
            }
            int i10 = f1295 + 15;
            f1291 = i10 % 128;
            if (i10 % 2 != 0) {
                return false;
            }
            throw null;
        }

        @Override // com.unity3d.services.core.webview.WebViewApp
        public boolean isWebAppInitialized() {
            f1295 = (f1291 + 35) % 128;
            cf.this.m5409(this, this.f1301, m6112("䙲ᵥ\uf00d圜⫘臹撌㡧齽爘쥹곛Ϫ\ue693멆ᅬ\uf434䬠⻏藓墯㱅鍿瘟촼ꃔގ\udab8빌ᕰ", 23332 - TextUtils.indexOf((CharSequence) "", '0', 0, 0)).intern(), new Object[0]);
            WebViewApp webViewApp = this.f1300;
            if (webViewApp == null) {
                return false;
            }
            f1295 = (f1291 + 3) % 128;
            return webViewApp.isWebAppInitialized();
        }

        @Override // com.unity3d.services.core.webview.WebViewApp
        public boolean isWebAppLoaded() {
            f1291 = (f1295 + 79) % 128;
            cf.this.m5409(this, this.f1301, m6112("䙲䂱䮥加嶈擵濴盳燝砬͡ਗᔚᱏ❮⹘⥴ご㪧얊첞힁\udef7\ud9e7\ue0d9", 1776 - TextUtils.indexOf((CharSequence) "", '0', 0)).intern(), new Object[0]);
            WebViewApp webViewApp = this.f1300;
            if (webViewApp == null) {
                int i10 = f1295 + 13;
                f1291 = i10 % 128;
                if (i10 % 2 != 0) {
                    return false;
                }
                throw null;
            }
            int i11 = f1291 + 57;
            f1295 = i11 % 128;
            if (i11 % 2 == 0) {
                return webViewApp.isWebAppLoaded();
            }
            int i12 = 12 / 0;
            return webViewApp.isWebAppLoaded();
        }

        @Override // com.unity3d.services.core.webview.WebViewApp
        public void removeCallback(NativeCallback nativeCallback) {
            cf.this.m5409(this, this.f1301, m6112("䙲\udf5f瑹贮∰믛탨榽躭⑂봽툂欴胛᧸뺂ힰ浩艪ᬄ뀥짌滮螏Ღ", 39199 - KeyEvent.getDeadChar(0, 0)).intern(), nativeCallback);
            WebViewApp webViewApp = this.f1300;
            if (webViewApp != null) {
                f1295 = (f1291 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
                webViewApp.removeCallback(nativeCallback);
                f1291 = (f1295 + 77) % 128;
            }
            int i10 = f1295 + 101;
            f1291 = i10 % 128;
            if (i10 % 2 == 0) {
                throw null;
            }
        }

        @Override // com.unity3d.services.core.webview.WebViewApp
        public void resetWebViewAppInitialization() {
            cf.this.m5409(this, this.f1301, m6112("䙲㋛꽱ᮢ鐠Ňﷰ癙\ue28d弦젅䓾\u3104궉☺鍄࿂\uf80b璡\ue1f2婐훷䌀㾉\ua8dd╶釒\u0a12蚸珞\uec66墁픩䆷㫉띵⎝鰫ै藖", 29851 - KeyEvent.getDeadChar(0, 0)).intern(), new Object[0]);
            WebViewApp webViewApp = this.f1300;
            if (webViewApp != null) {
                int i10 = f1291 + 37;
                f1295 = i10 % 128;
                int i11 = i10 % 2;
                webViewApp.resetWebViewAppInitialization();
                if (i11 != 0) {
                    int i12 = 48 / 0;
                }
                f1291 = (f1295 + 101) % 128;
            }
        }

        @Override // com.unity3d.services.core.webview.WebViewApp
        public boolean sendEvent(Enum r92, Enum r10, Object... objArr) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
            cf.this.m5409(this, this.f1301, m6111(AndroidCharacter.getMirror('0') + 5811, (short) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 10), 343606732 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (byte) (ViewConfiguration.getScrollBarSize() >> 8), Color.argb(0, 0, 0, 0) - 90).intern(), r92, r10, Arrays.asList(objArr));
            WebViewApp webViewApp = this.f1300;
            if (webViewApp == null) {
                return false;
            }
            f1295 = (f1291 + 99) % 128;
            boolean zSendEvent = webViewApp.sendEvent(r92, r10, objArr);
            f1295 = (f1291 + 53) % 128;
            return zSendEvent;
        }

        @Override // com.unity3d.services.core.webview.WebViewApp
        public void setConfiguration(Configuration configuration) {
            f1295 = (f1291 + 11) % 128;
            cf.this.m5409(this, this.f1301, m6111(427759305 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), (short) (View.MeasureSpec.getSize(0) + 32), 343606732 - ExpandableListView.getPackedPositionType(0L), (byte) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), View.resolveSize(0, 0) - 83).intern(), configuration);
            WebViewApp webViewApp = this.f1300;
            if (webViewApp != null) {
                webViewApp.setConfiguration(configuration);
                f1295 = (f1291 + 99) % 128;
            }
        }

        @Override // com.unity3d.services.core.webview.WebViewApp
        public void setWebAppFailureCode(int i10) {
            f1295 = (f1291 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
            cf.this.m5409(this, this.f1301, m6111(427759241 - TextUtils.lastIndexOf("", '0'), (short) ((-19) - TextUtils.indexOf((CharSequence) "", '0')), 343606733 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (byte) (AndroidCharacter.getMirror('0') - '0'), (-79) - (ViewConfiguration.getMinimumFlingVelocity() >> 16)).intern(), Integer.valueOf(i10));
            WebViewApp webViewApp = this.f1300;
            if (webViewApp != null) {
                int i11 = f1291 + 85;
                f1295 = i11 % 128;
                int i12 = i11 % 2;
                webViewApp.setWebAppFailureCode(i10);
                if (i12 != 0) {
                    throw null;
                }
            }
            int i13 = f1291 + 101;
            f1295 = i13 % 128;
            if (i13 % 2 != 0) {
                int i14 = 67 / 0;
            }
        }

        @Override // com.unity3d.services.core.webview.WebViewApp
        public void setWebAppFailureMessage(String str) {
            f1291 = (f1295 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE) % 128;
            cf.this.m5409(this, this.f1301, m6111((ViewConfiguration.getEdgeSlop() >> 16) + 427759209, (short) ((KeyEvent.getMaxKeyCode() >> 16) + 127), TextUtils.indexOf("", "", 0) + 343606732, (byte) Color.green(0), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) - 76).intern(), str);
            WebViewApp webViewApp = this.f1300;
            if (webViewApp != null) {
                f1295 = (f1291 + 103) % 128;
                webViewApp.setWebAppFailureMessage(str);
            }
            int i10 = f1295 + 3;
            f1291 = i10 % 128;
            if (i10 % 2 == 0) {
                throw null;
            }
        }

        @Override // com.unity3d.services.core.webview.WebViewApp
        public void setWebAppInitialized(boolean z10) {
            int i10 = f1295 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE;
            f1291 = i10 % 128;
            if (i10 % 2 == 0) {
                cf cfVar = cf.this;
                ch chVar = this.f1301;
                String strIntern = m6112("䙲꒽莽\uee84춸⢱ូ犏冽벰鯩蚉\ue59c삈⾤ઓ榗咩뎟麒ﶨ\ud88a쟲⋪Ǵ泱䯻뛣闳\uf0e9\udfe7", ViewConfiguration.getScrollBarSize() + 58121).intern();
                Object[] objArr = new Object[1];
                objArr[1] = Boolean.valueOf(z10);
                cfVar.m5409(this, chVar, strIntern, objArr);
                if (this.f1300 == null) {
                    return;
                }
            } else {
                cf.this.m5409(this, this.f1301, m6112("䙲꒽莽\uee84춸⢱ូ犏冽벰鯩蚉\ue59c삈⾤ઓ榗咩뎟麒ﶨ\ud88a쟲⋪Ǵ泱䯻뛣闳\uf0e9\udfe7", (ViewConfiguration.getScrollBarSize() >> 8) + 58109).intern(), Boolean.valueOf(z10));
                if (this.f1300 == null) {
                    return;
                }
            }
            this.f1300.setWebAppInitialized(z10);
            f1295 = (f1291 + 27) % 128;
        }

        @Override // com.unity3d.services.core.webview.WebViewApp
        public void setWebAppLoaded(boolean z10) {
            f1295 = (f1291 + 9) % 128;
            cf.this.m5409(this, this.f1301, m6111((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 427759184, (short) (80 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), 343606732 - (Process.myTid() >> 22), (byte) (TextUtils.lastIndexOf("", '0', 0, 0) + 1), (Process.myPid() >> 22) - 84).intern(), Boolean.valueOf(z10));
            WebViewApp webViewApp = this.f1300;
            if (webViewApp != null) {
                webViewApp.setWebAppLoaded(z10);
                f1291 = (f1295 + 75) % 128;
            }
        }

        @Override // com.unity3d.services.core.webview.WebViewApp
        public void setWebView(WebView webView) {
            f1295 = (f1291 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) % 128;
            cf.this.m5409(this, this.f1301, m6112("䙲縟㛹\uef6eꜰ徛ᑨ쳽蒭봂疽⩃\ue234骂區\u0bd1쎷\uf83c냢楍ℾ", 14431 - View.resolveSizeAndState(0, 0, 0)).intern(), webView);
            WebViewApp webViewApp = this.f1300;
            if (webViewApp != null) {
                webViewApp.setWebView(webView);
            }
            f1291 = (f1295 + 91) % 128;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.hf
        /* JADX INFO: renamed from: ﾒ */
        public final /* synthetic */ WebViewApp mo5358() {
            int i10 = f1291 + 55;
            f1295 = i10 % 128;
            if (i10 % 2 == 0) {
                return m6110();
            }
            int i11 = 22 / 0;
            return m6110();
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static String m6112(String str, int i10) {
            String str2;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (f.f2026) {
                try {
                    f.f2028 = i10;
                    char[] cArr2 = new char[cArr.length];
                    f.f2027 = 0;
                    while (true) {
                        int i11 = f.f2027;
                        if (i11 < cArr.length) {
                            cArr2[i11] = (char) (((long) (cArr[i11] ^ (f.f2028 * i11))) ^ f1292);
                            f.f2027++;
                        } else {
                            str2 = new String(cArr2);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return str2;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static Map m6107(DiagnosticEventRequestOuterClass.DiagnosticEvent diagnosticEvent) {
        f1272 = (f1273 + 65) % 128;
        Map<String, String> stringTagsMap = diagnosticEvent.getStringTagsMap();
        int i10 = f1272 + 75;
        f1273 = i10 % 128;
        if (i10 % 2 != 0) {
            return stringTagsMap;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m6104(int i10, char c10, int i11) {
        String str;
        synchronized (d.f1646) {
            try {
                char[] cArr = new char[i11];
                d.f1647 = 0;
                while (true) {
                    int i12 = d.f1647;
                    if (i12 < i11) {
                        cArr[i12] = (char) ((((long) f1275[i10 + i12]) ^ (((long) i12) * f1274)) ^ ((long) c10));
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

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m6099(AdObject adObject) {
        int i10 = f1273 + 3;
        f1272 = i10 % 128;
        if (i10 % 2 != 0) {
            adObject.getPlacementId();
            throw null;
        }
        String placementId = adObject.getPlacementId();
        int i11 = f1273 + 85;
        f1272 = i11 % 128;
        if (i11 % 2 == 0) {
            return placementId;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static JSONObject m6101(UnityAdsLoadOptions unityAdsLoadOptions) {
        f1273 = (f1272 + 49) % 128;
        JSONObject data = unityAdsLoadOptions.getData();
        int i10 = f1272 + 35;
        f1273 = i10 % 128;
        if (i10 % 2 != 0) {
            return data;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static void m6098(IUnityAdsListener iUnityAdsListener) {
        int i10 = f1273 + 47;
        f1272 = i10 % 128;
        int i11 = i10 % 2;
        UnityAds.addListener(iUnityAdsListener);
        if (i11 != 0) {
            int i12 = 94 / 0;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Object m6109(Object obj, ch chVar) {
        c cVar = new c((WebViewApp) obj, chVar);
        f1273 = (f1272 + 37) % 128;
        return cVar;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static BannerView.IListener m6097(BannerView bannerView) {
        int i10 = f1273 + 83;
        f1272 = i10 % 128;
        int i11 = i10 % 2;
        BannerView.IListener listener = bannerView.getListener();
        if (i11 != 0) {
            int i12 = 46 / 0;
        }
        return listener;
    }
}
