package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.hyprmx.android.BuildConfig;
import com.hyprmx.android.sdk.api.data.Ad;
import com.hyprmx.android.sdk.api.data.OfferCacheEntity;
import com.hyprmx.android.sdk.api.data.WebTrafficObject;
import com.hyprmx.android.sdk.core.DependencyHolder;
import com.hyprmx.android.sdk.core.HyprMXController;
import com.hyprmx.android.sdk.model.PreloadedVastData;
import com.hyprmx.android.sdk.placement.PlacementController;
import com.ironsource.adqualitysdk.sdk.i.bg;
import com.vungle.ads.internal.protos.Sdk;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class bp extends bg {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f963 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f964;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static long f965;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char[] f966;

    static {
        char[] cArr = new char[1080];
        ByteBuffer.wrap("?Oë\u0006\u0097ÿBDn8\u001a\u0094ÅKñ0\u009d\u0087HrtÐ \u0082\u0000^Ô\u0006¨Ð}UQ4%¦ú2Î+¢ûwvKà\u001fúí\u009e9õE\u0012\u0090ª¼óÈLw\u0089£âß\u0005\n½&äR[\u008d\u009e¹ØÕ\u007f\u0000\u009f<7hp\u0083\u0095¿?ëH\u0006õz\\®:ÒÙ\u0007a+\u0001_£\u0080u´\u0014Ø¨\rr1ñe¢\u008eQ\u0000AÔ>OÎ\u009bµçN2á\u001e\u008cj,µó\u0081\u0092í98Ù\u0004FP;»Þ\u0087|Ó\u0003>¾\u0094^@&<ßélÅ\t±\u00adnvZ\u001d6ºãrßë\u008b£`B\\Ø\b\u0083å<ÑÏoÿ»\u0094Çs\u0012Ë>\u0092J-\u0095û¡³Í\b\u0018í$Vp\u001b\u009bû§Ló>\u001e\u0082Ïª\u001bÁg&²\u009e\u009eÇêx5©\u0001ñmP¸\u009e\u0084\u000fÐY;\u00ad\u0007'Sg¾Ð\u008a*Ö[!Ú\r#X\u0099¤áð<Û\u0098'÷sf^§ªêöxÁ±-\u001cñ\u009c%ÊY&\u008cß ÿÔD\u000b\u0093?ûSB\u0086\u00adºUî@\u0005©9\tma\u0080Ö´6èa\u001f\u00853\"f\u0093\u009aöÎmå\u008e\u0019ýMT`«\u0094éÈNÿ®\u0013\u0000G7z÷®\u001cÂ{ùÃ-\u001a@¥tô¨,ß\u008dóÃ'RZ\u0084\u008eð¢zÙº\r\r!wT\u0086\u0088\u0007¼~ÓÄ\u0007<;anÅ\u0082*¹»íú\u000174¥hì\u009cA\u0006»ÒÐ®7{\u008fWÖ#iü¡Èê¤lq¿M\u0011\u0019Hò¹Î\u0012\u009a^wÖC'\u001f`èÑÄ4\u0091\u008fmè\u0000cÔ5¨Ù} Q\u0000%»úlÎ\u0004¢½wRKª\u001f¿ôVÈö\u009c\u009eq)EÉ\u0019\u009eîzÂÝ\u0097lk\t?\u0092\u0014wè\u0013¼¾\u0091Me\b9±\u000eFâõ¶È\u008b\b_ã3\u0084\b<Üå±Z\u0085\u0012YÙ._\u0002\fÖ¢«{\u007f\nS¡(müåÐ\u0094¥SyâM\u0087\"<öÛé]=6AÑ\u0094i¸0Ì\u008f\u0013F'\u0005K£\u009eZ¢ãö\u009d\u001dD!âu\u008e\u00986¬Çð®\u0007\"+Ï~t\u0082\u0001ÖÀýw\u0001\u001c0\u0013äE\u0098©MPap\u0015ËÊ\u001cþt\u0092ÍG\"{Ú/ÏÄ&ø\u0086¬îAYu¹)îÞ\nò\u00ad§\u001c[y\u000fâ$\u0007Øc\u008cÎ¡=Ux\tÁ>6Ò\u0085\u0086¸»xo\u0093\u0003ô8Lì\u0095\u0081*µci \u001e\u00062\u007fæÆ\u009b8OacÇ\u0018+Ì\u0093àâ\u0095\u000bI\u0087}ê\u0012QÆ¤úå¯RC¹6Ñâº\u009e]Kåg¼\u0013\u0003Ì×ø\u008a\u00948AÆ}t)5ÂÄþoª<G±s_/\fØ¿ôZ¡ð]\u008f\tL\"àÞ\u0087\u008a\u0012§ÞS\u0093\u000f(8ÝÔ|\u0080\u000b½ fE²\u0013Îÿ\u001b\u00067&C\u009d\u009cJ¨\"Ä\u009b\u0011t-\u008cy\u0099\u0092p®Ðú¸\u0017\u000f#ï\u007f¸\u0088\\¤ûñJ\r/Y´rQ\u008e5Ú\u0098÷k\u0003._\u0097h`\u0084ÓÐîí.9ÅU¢n\u001aºÃ×|ã(?õHGd9°\u008bÍJ\u0019;5\u0090NC\u009aÎ¶ Ãs\u001fÀ+¥D\u000f\u0090ð¬³ù\u001f\u0015ø.mz!\u0096ì£Wÿ\"\u000b\u0083$tpßÔ\u008d\u0000æ|\u0001©¹\u0085àñ_.\u009b\u001aÒvf£\u008a\u009f\u0017Ër \u0098\u001c Hj¥ì\u0091\u000bÍK:ã\u0016\u0004C¡¿Ëë\u001cÀ¡$uð\u001e\u008cùYAu\u0018\u0001§Þwê*\u0086\u009eScoï;\u008aÐ`ìØ¸\u0092U\u0014aó=³Ê\u001bæü³YO3\u001bä0Y\u0000HÔ#¨Ä}|Q%%\u009aúKÎ\u0013¢²w~Kö\u001f¿ô^Èô\u009c\u0085q%Eö\u0019\u0093î1ÂÙ\u0097Kk\r?Ò\u0014bè\u0002¼¥\u0091He\u00129½\u000e@\u0000OÔ<¨Ò}kQ\u001a%\u0081ú}Î\u0015¢¸wOKÁ\u001f°ôLÈû\u009c\u0098q?ãx7\u0010Kù\u009eu²5Æ\u008c\u0019U-?A\u0096\u0094f¨äü\u0093\u0017}+Ø\u007f \u0092\u001d\u0000WÔ?¨Ö}ZQ\u001a%£úzÎ\u0010¢¹wIKÑ\u001f\u008côt\u0000HÔ#¨Ä}|Q%%\u009aúPÎ\u0013¢±wXKê\u001f\u0093ôWÈà\u009c\u0089q\u0005EÏ\u0019\u0094î ÂÜ\u0097gk\u000e?Ð\u0014sè\u0002Ü'\bLt«¡\u0013\u008dJùõ&>\u0012k~Þ«,\u0097\u008fÃç(>\u0014\u0098@ô\u00adj\u0099 Åû2O\u001e³K\b·aã¿È\u001c4m\u0000HÔ#¨Ä}|Q%%\u009aúSÎ\u0010¢¶wOKö\u001f\u0089ô]Èð\u009cºq/EÅ\u0019\u008dî\u0017ÂÁ\u0097fk\u0016?Î\u0014yè\u001c¼¦\u0091Ae\f\u0000HÔ#¨Ä}|Q%%\u009aúKÎ\u0013¢²w|Kí\u001f»ôOµ»aÐ\u001d7È\u008fäÖ\u0090iO¸{à\u0017AÂ\u008fþ\u001eªHA¼}\")sÄÜð6¬g[Ó\u0000HÔ#¨Ä}|Q%%\u009aúSÎ\u0010¢¶wOKö\u001f\u0088ôQÈ÷\u009c\u009bq#EÒ\u0019²î5ÂÀ\u0097lk\u000e?Ù\u0014d\u0000OÔ<¨Ò}kQ\u001a%\u0094úuÎ\u0013¢§wOKö\u001f\u0096ôYÈü\u009c\u0088q*EÅ\u0019\u0088î\u0018ÂÇ\u0097{k\u0016?Ù\u0014xè\u0015¼¸áº5ÑI6\u009c\u008e°×Äh\u001b½/ïCK\u0096¨ª5þC\u0015¤)\u0014}l\u0090Û¤>ød\u000fÃ#.\u0000HÔ#¨Ä}|Q%%\u009aúOÎ\u001d¢¹wZKÇ\u001f±ôVÈæ\u009c\u009eq)EÌ\u0019\u0096î1ÂÜ\u0097Dk\u000b?Ï\u0014bè\u0015¼¤\u0091Ae\f\u0000HÔ#¨Ä}|Q%%\u009aú^Î\u0004¢¿w]K÷\u001f»ôJÈÓ\u009c\u008fq2EÉ\u0019\u008cî=ÂÚ\u0097q¶\u008dbÛ\u001e7ËÎçî\u0093UL\u0082xê\u0014SÁ¼ýD©QB¸~\u0018*pÇÇó'¯pX\u0094t3!\u0082Ýç\u0089|¢\u0097^è\nA'¸Óü\u008fW¸¥TL\u0000@=×é\u0004\u0085h¾íj\u001e\u0007®3Àï7\u0098\u0089´÷`O\u001d\u0082É×å_\u009e¶J\u0001fx\u0013½Ï\u000eûy\u0000gÔ?¨À}YQ\r% úHÎ\u0004¢±wLKâ\u001f·ô[ÈÝ\u009c\u008eq,EÅ\u0019\u0099î Âû\u0097zk\u000e?Ï\u0000gÔ?¨À}AQ\u000e%¤úyÎ\u0004¢\u0093wKKç\u001f¶ô]ÈÑ\u009c\u0080q/EÃ\u0019\u0091î\u0000ÂÆ\u0097zk\r?É\u0014qè\u0018¼\u009f\u0091Ve\u0012\u0000gÔ?¨À}OQ\f%\u0096úeÎ\u0006¢µ\u0000gÔ?¨À}^Q\u0004%£ú\u007fÎ\u0013¢½wOKê\u001fªôlÈë\u009c\u009cq#Eå\u0019\u0094î!ÂÃ\u0000gÔ?¨À}JQ\r%²úyÎ\u0018¢´wOKê\u001f½ôAÈÚ\u009c\u0083q*EÄ\u0019\u009fî&Âç\u0097fk\u0011?È\u0014wè\u001e¼©\u0091A\u0012ÞÆ\u0086ºyoóC¸7\bèÑÜ½°\u0000eñYH\r\u0013æîÚY\u008e\u001cc\u009b\u0000gÔ?¨À}^Q\u0004%£ú\u007fÎ\u0013¢½wOKê\u001fªô{Èý\u009c\u0082q2EÒ\u0019\u0095î8ÂÂ\u0097mk\u0010yt\u00ad,ÑÓ\u0004M(\t\\´\u0083c·\nÛ¢\u000e]2òf©\u008do±àå\u008b\b4\u0000gÔ?¨À}^Q\t%°ú}Î\u001b¢µw^Ká\u001f¬ôK7¨ãå\u009f\u0019JµfÀ\u0012|Í£ùÈ\u0000IÔ\u0014¨à}KQ:%\u0091úHÎ?¢\u0084wcKÅ\u001f\u0092rÜ¦\u0081Úw\u000fÚ#±W\u001e\u0088Í\u0000NÔ\u0015¨à}QQ!%\u008cúUÎ\"¢\u0099wkKÈ\u001f\u0097ôbÈ×\u009c¨".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 1080);
        f966 = cArr;
        f965 = 1477540790836515930L;
    }

    public bp(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    static /* synthetic */ DependencyHolder m5650() {
        f963 = (f964 + 69) % 128;
        DependencyHolder dependencyHolderM5652 = m5652();
        int i10 = f964 + 89;
        f963 = i10 % 128;
        if (i10 % 2 != 0) {
            return dependencyHolderM5652;
        }
        throw null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00cb  */
    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.Object m5651(java.lang.String r10) {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bp.m5651(java.lang.String):java.lang.Object");
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static DependencyHolder m5652() {
        f963 = (f964 + 19) % 128;
        DependencyHolder dependencyHolder = DependencyHolder.INSTANCE;
        f963 = (f964 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        return dependencyHolder;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ PreloadedVastData m5653(DependencyHolder dependencyHolder) {
        int i10 = f964 + 81;
        f963 = i10 % 128;
        int i11 = i10 % 2;
        PreloadedVastData preloadedVastDataM5654 = m5654(dependencyHolder);
        if (i11 == 0) {
            int i12 = 74 / 0;
        }
        return preloadedVastDataM5654;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ List m5656(WebTrafficObject webTrafficObject) {
        f963 = (f964 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE) % 128;
        List<WebTrafficObject.WebTrafficURL> listM5660 = m5660(webTrafficObject);
        f963 = (f964 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) % 128;
        return listM5660;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ String m5658(OfferCacheEntity offerCacheEntity) {
        int i10 = f963 + 53;
        f964 = i10 % 128;
        int i11 = i10 % 2;
        String strM5662 = m5662(offerCacheEntity);
        if (i11 != 0) {
            int i12 = 19 / 0;
        }
        return strM5662;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ PlacementController m5663(HyprMXController hyprMXController) {
        f964 = (f963 + 29) % 128;
        PlacementController placementControllerM5657 = m5657(hyprMXController);
        f964 = (f963 + 75) % 128;
        return placementControllerM5657;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﾇ */
    final Map<String, bg.e> mo5353() {
        HashMap map = new HashMap();
        map.put(m5665(View.resolveSizeAndState(0, 0, 0) + 864, (char) (ViewConfiguration.getTouchSlop() >> 8), TextUtils.indexOf("", "", 0) + 23).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bp.2
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bp.m5656((WebTrafficObject) list.get(0));
            }
        });
        map.put(m5665(887 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (ViewConfiguration.getDoubleTapTimeout() >> 16), TextUtils.indexOf((CharSequence) "", '0', 0) + 29).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bp.1
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bp.m5658((OfferCacheEntity) list.get(0));
            }
        });
        map.put(m5665(ImageFormat.getBitsPerPixel(0) + 916, (char) TextUtils.getTrimmedLength(""), View.MeasureSpec.getSize(0) + 9).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bp.5
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bp.m5666((Ad) list.get(0));
            }
        });
        map.put(m5665(View.combineMeasuredStates(0, 0) + 924, (char) (ViewConfiguration.getKeyRepeatDelay() >> 16), 20 - TextUtils.getCapsMode("", 0, 0)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bp.3
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bp.m5664((String) list.get(0));
            }
        });
        map.put(m5665(TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 945, (char) View.combineMeasuredStates(0, 0), TextUtils.lastIndexOf("", '0') + 28).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bp.4
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bp.m5650();
            }
        });
        map.put(m5665((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 970, (char) (4792 - TextUtils.lastIndexOf("", '0')), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 16).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bp.7
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bp.m5659((DependencyHolder) list.get(0));
            }
        });
        map.put(m5665((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 986, (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1), 23 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bp.8
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bp.m5663((HyprMXController) list.get(0));
            }
        });
        map.put(m5665((KeyEvent.getMaxKeyCode() >> 16) + 1009, (char) (30995 - KeyEvent.getDeadChar(0, 0)), 16 - (ViewConfiguration.getScrollDefaultDelay() >> 16)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bp.10
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bp.m5653((DependencyHolder) list.get(0));
            }
        });
        map.put(m5665(TextUtils.indexOf((CharSequence) "", '0', 0) + 1026, (char) (MotionEvent.axisFromString("") + 1), 13 - Color.alpha(0)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bp.9
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bp.m5668((PreloadedVastData) list.get(0));
            }
        });
        f963 = (f964 + 65) % 128;
        return map;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static PreloadedVastData m5654(DependencyHolder dependencyHolder) {
        int i10 = f964 + 7;
        f963 = i10 % 128;
        if (i10 % 2 != 0) {
            return dependencyHolder.getPreloadedData();
        }
        dependencyHolder.getPreloadedData();
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ String m5659(DependencyHolder dependencyHolder) {
        int i10 = f964 + 1;
        f963 = i10 % 128;
        if (i10 % 2 != 0) {
            return m5667(dependencyHolder);
        }
        m5667(dependencyHolder);
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ Object m5664(String str) {
        int i10 = f963 + 97;
        f964 = i10 % 128;
        if (i10 % 2 == 0) {
            return m5651(str);
        }
        m5651(str);
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m5655(Ad ad2) {
        int i10 = f963 + 65;
        f964 = i10 % 128;
        int i11 = i10 % 2;
        String str = ad2.type;
        if (i11 != 0) {
            throw null;
        }
        int i12 = f963 + 91;
        f964 = i12 % 128;
        if (i12 % 2 == 0) {
            return str;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ String m5666(Ad ad2) {
        int i10 = f964 + 93;
        f963 = i10 % 128;
        int i11 = i10 % 2;
        String strM5655 = m5655(ad2);
        if (i11 == 0) {
            int i12 = 2 / 0;
        }
        return strM5655;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    public final String mo5352() {
        int i10 = f964 + 21;
        f963 = i10 % 128;
        try {
            try {
                return (String) (i10 % 2 == 0 ? BuildConfig.class.getDeclaredField(m5665(ViewConfiguration.getTapTimeout() * 68, (char) (30890 >>> (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), '0' / AndroidCharacter.getMirror('/')).intern()) : BuildConfig.class.getDeclaredField(m5665(ViewConfiguration.getTapTimeout() >> 16, (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 16154), AndroidCharacter.getMirror('0') - '$').intern())).get(null);
            } catch (Exception unused) {
                return null;
            }
        } catch (Exception unused2) {
            return hs.m6907().m6910().m6977(BuildConfig.class, m5665(TextUtils.getTrimmedLength("") + 12, (char) TextUtils.indexOf("", ""), View.combineMeasuredStates(0, 0) + 12).intern());
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ JSONObject m5668(PreloadedVastData preloadedVastData) {
        f964 = (f963 + 27) % 128;
        JSONObject jSONObjectM5661 = m5661(preloadedVastData);
        int i10 = f964 + 59;
        f963 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 11 / 0;
        }
        return jSONObjectM5661;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m5667(DependencyHolder dependencyHolder) {
        int i10 = f963 + 89;
        f964 = i10 % 128;
        int i11 = i10 % 2;
        String distributorId = dependencyHolder.getDistributorId();
        if (i11 != 0) {
            int i12 = 69 / 0;
        }
        return distributorId;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m5665(int i10, char c10, int i11) {
        String str;
        synchronized (d.f1646) {
            try {
                char[] cArr = new char[i11];
                d.f1647 = 0;
                while (true) {
                    int i12 = d.f1647;
                    if (i12 < i11) {
                        cArr[i12] = (char) ((((long) f966[i10 + i12]) ^ (((long) i12) * f965)) ^ ((long) c10));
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

    /* JADX WARN: Removed duplicated region for block: B:47:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x042e  */
    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final java.lang.Class mo5351(java.lang.String r21) {
        /*
            Method dump skipped, instruction units count: 1698
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bp.mo5351(java.lang.String):java.lang.Class");
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m5662(OfferCacheEntity offerCacheEntity) {
        int i10 = f964 + 47;
        f963 = i10 % 128;
        int i11 = i10 % 2;
        String str = offerCacheEntity.clickThroughUrl;
        if (i11 == 0) {
            throw null;
        }
        f963 = (f964 + 61) % 128;
        return str;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static List<WebTrafficObject.WebTrafficURL> m5660(WebTrafficObject webTrafficObject) {
        int i10 = f963 + 27;
        f964 = i10 % 128;
        int i11 = i10 % 2;
        List<WebTrafficObject.WebTrafficURL> list = webTrafficObject.urls;
        if (i11 != 0) {
            throw null;
        }
        int i12 = f964 + 77;
        f963 = i12 % 128;
        if (i12 % 2 != 0) {
            return list;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static JSONObject m5661(PreloadedVastData preloadedVastData) {
        f964 = (f963 + 97) % 128;
        JSONObject parameters = preloadedVastData.getParameters();
        f964 = (f963 + 63) % 128;
        return parameters;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static PlacementController m5657(HyprMXController hyprMXController) {
        f963 = (f964 + 67) % 128;
        PlacementController placementController = hyprMXController.getPlacementController();
        int i10 = f964 + 47;
        f963 = i10 % 128;
        if (i10 % 2 != 0) {
            return placementController;
        }
        throw null;
    }
}
