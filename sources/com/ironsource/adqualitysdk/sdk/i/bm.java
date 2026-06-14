package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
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
import com.explorestack.protobuf.Any;
import com.explorestack.protobuf.ByteString;
import com.explorestack.protobuf.adcom.Ad;
import com.ironsource.adqualitysdk.sdk.i.bg;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.AdRequestParameters;
import io.bidmachine.AdsType;
import io.bidmachine.BidMachine;
import io.bidmachine.protobuf.ErrorReason;
import io.bidmachine.protobuf.RequestExtension;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class bm extends bg {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f887 = 0;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f888 = 1;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static long f889;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char[] f890;

    static {
        char[] cArr = new char[1179];
        ByteBuffer.wrap("Åâ\u0016]b¢¾Ð\u008b\u0014çi3ü\u000fÊX\u007f´E\u0080ºÜ\u0087\u0000AÓÙ§9{XN\u009a\"Åö\u000bÊE\u009d\u009cqñE\u001b\u0019oì¹\u0081\u009aR\u0002&åú\u0085Ï\\£\u001awÙK\u0091\u001cJ\u0000AÓÙ§,{^N\u0090\"Ôö\u0001\u0000AÓÙ§<{BN\u0098\"Ýö=ÊH\u009d\u009aqÀE\u0007\u0019qì\u0090Àð\u0094%hg;µ\u000fãã/·u~y\u00adáÙ\u000e\u0005f0¿\\ý\u00883´}ãµ\u000fï¿¨l0\u0018ÁÄ»ñl\u009d-Iâu±\"u\u0000AÓÙ§({RN\u0085\"Äö\u000bÊX\u009d\u009cqõE\u0003\u0019mì½Àô\u00943hg;µ\u000fÿã9\u0000AÓÙ§\t{cN\u008d\"Áö\u000b\u0000AÓÙ§,{^N\u0091\"Æ:ªé4\u009düA±ty\u0018+ÌÊðª§sK9\u007fï#\u0099ÖQú\u0003\u0000BÓÜ§\u0014{YN\u0091\"Ãö8ÊB\u009d\u008dqÒØ\u000f\u000b´\u007f2£3\u0096ûú³.e\u0012,Eí©«\u009dmÁ\u00174ß\u0018ÑLR°\u0014ãØ×\u0085;Io\u0013R\u008c\u0086¥ê9Ýó\u0001°uvY&\u008cßð£$j\b7ÊB\u0019Ôm\u001e±z\u0084\u0095èÒ<\u0006\u0000BW\u0086»Àÿ\u0082,\u0014XÞ\u0084º±UÝ\u0012\tÆ5\u0082bF\u008e\u0000ºãæ»,³ÿ?\u008bïW¦bp\u000e(Úèæ¾±^]:ià5\u0082ÀMì\u001d\u0000IÓÐ§\u001b{PN\u0091\"õö\u000fÊ_\u009d\u0089è,;¶Ok\u00937¦ãÊ§\u001e\u007f\"'uù\u0099©\u00adfñ\u0016\u0004ø(\u0098@\u0000\u0093\u009açG;\u001b\u000eÏb\u008b¶S\u008a\u000bÝÕ1\u0085\u0005JY:¬Ù\u0080¹Ôl(.{üOª£f÷<¯ø|v\b¨Ôåá\u0019\u008dlY¢eð23Þuê\u009d¶Å\u0000MÓØ§\u001e{^N\u0095\"ðö\u001dÊX\u009d\u008dqÑE6\u0019fì¬Àü\u007fI¬ÜØ\u001a\u0004Z1\u0091]ã\u0089\u0003µJâ\u009b\u0000iÓÒ§T{UN\u009d\"Õö\u0003ÊJ\u009d\u008bqÍE\u000b\u0019qì¹À·\u00948hr;¤\u000fäã<·b\u008a¥^å2\u0010\u0005\u008dÙÑ\u00ad\u0010\u0081ETÁ(áü\fÐB£\u008awÁK\u000b\u001fsò²Æã\u0000NÓÜ§\u000e{^N\u0082\"Ôö/ÊO\u0000NÓÜ§\u000e{^N\u0082\"Ôö\"ÊB\u009d\u009bqÑE\u0007\u0019qì¹Àë\u0000NÓÜ§\u000e{^N\u0082\"Ôö#ÊN\u009d\u008cqÌE\u0003\u0019IìµÀü\u0094!mû¾qÊ¤\u0016ÿ#/O|\u009b¢§æð\u0000\u001ch \u0001s\u008b\u0007^Û\u0005îÕ\u0082\u0086VXj\u001c=÷Ñ\u009fåB¹8Lê`¤4`È2\u008cn_è+%÷cÂ\u0085®èz6F~\u0011µýÕÉ7\u0095P`\u0094LÀ\u0018\u0004äJ·\u009e\u0000RÓÔ§\u0019{_N¹\"Ôö\nÊB\u009d\u0089qóE\u000b\u0019zì«\u0000iÓÒ§T{UN\u009d\"Õö\u0003ÊJ\u009d\u008bqÍE\u000b\u0019qì¹À·\u0094$hz;³\u000fåã'·b\u008a ^è2_\u0005ÕÙê\u00ad\u001c\u0081QT\u0087(áü\fÐB£\u008awÁK\u000b\u001fsò²Æã\u0096çEe1¯íãØ*´P`³\\û\u000b çqÓ¡\u008fïz\u000eV\\\u0002\u008eþÔ\u00ad\b\u0099Hu\u0082¾\nm±\u00197Å6ðþ\u009c¶H`t)#èÏ®ûh§\u0012RÚ~Ô*[Ö\u0011\u0085Ç±\u0087]_\t\u00014Æà\u0086\u008cs»îg²\u0013s?&ê¢\u0096\u0099Bcn!\u001dåÉ¬õn¡\u0015LÕx\u008e$WÐ\u001fÿé«\u0088WR\u0003\b.ªÚv\u0086.µì\u0000AÓÙ\u0000MÓÏ§\u001b{^N\u0090\"ðö\rÊ_\u009d\u0081qÓE\u000b\u0019kì¥\u0000cÓÒ§\u0017{\u0019N\u0091\"Éö\u001eÊG\u009d\u0087q×E\u0007\u0019lì¨Àø\u00945hx;þ\u000fäã+·e\u008aê^ì2L\u0005\u009aÙÑ\u00ad\u0011\u0081\u001cT¢(Þü\bÐO£\u0087wáK>\u001fnò¾Æâ\u009a8nzA²\u0000MÓÏ§\u001b{^N\u0090\"õö\u0007ÊJ\u009d\u0084qÊE\u0005\u0019^ì¿Àí\u0094?he;¹\u000fùã3\u0000cÓÒ§\u0017{\u0019N\u0091\"Éö\u001eÊG\u009d\u0087q×E\u0007\u0019lì¨Àø\u00945hx;þ\u000fäã+·e\u008aê^ì2L\u0005\u009aÙÑ\u00ad\u0011\u0081\u001cT¢(Þü\bÐO£\u0087wäK4\u001f{ò»Æû\u009a6nOA¨\u0015üé,½t\u0090Öd\b8@\u0080.S¬'xû=Îó¢\u009bvcJ<\u001dîñ´År\u0099\blÖ@\u008e\u0014\\è\u0011»ßP£\u0083!÷õ+°\u001e~r\u0016¦î\u009a±Íc!9\u0015ÿI\u0085¼[\u0090\u0003ÄÑ8\u009ckR_/³Íç\u009aÚ^\u000e\nb¾Up\u0089$\u0000MÓÏ§\u001b{^N\u0090\"çö\u0007ÊN\u009d\u009fæÄ5uA°\u009d¾¨6Än\u0010¹,à{ \u0097p£ ÿË\n\u000f&_r\u0092\u008eßÝYéC\u0005\u008cQÂlM¸KÔëã=?vK¶g»²\u0005Îy\u001a¯6èE \u0091Q\u00ad\u0093ùØ\u0014\u0007¦\ru\u008f\u0001[Ý\u001eèÐ\u0084§PGl\u000e;ß×©ãK¿,Jèf¼2xÎ6\u009dâ\u0000VÓÜ§\t{CNµ\"Òö\u001aÊB\u009d\u009eqÌE\u0016\u0019f¾\u0007m¶\u0019sÅ}ðõ\u009c\u00adHzt##ãÏ³ûc§\bRÌ~\u009c*QÖ\u001c\u0085\u009a±\u0080]O\t\u00014\u008eà\u0093\u008c;»ìg¨\u0013??7êè\u0096¼Bdn4\u001dîÉ°õ@¡PLåx\u0091$FÐ\u001eÿî«\u008fWU\u0003\u000f.\u00adÚq\u0086)µë\u0000VÓÜ§\t{CN¢\"Øö\u000bÊ\\\u0000cÓÒ§\u0017{\u0019N\u0091\"Éö\u001eÊG\u009d\u0087q×E\u0007\u0019lì¨Àø\u00945hx;þ\u000fäã+·e\u008aê^÷2_\u0005\u0088ÙÌ\u00ad[\u0081ST\u008c(Øü\u0000ÐP£\u008awÔK$\u001f4ò\u0081Æõ\u009a\"nzA\u009d\u0015áé ½ué\u0091:\u0013NÇ\u0092\u0082§LË,\u001fÖ#¡t]\u0098\u001c¬É\u0000cÓÒ§\u0017{\u0019N\u0091\"Éö\u001eÊG\u009d\u0087q×E\u0007\u0019lì¨Àø\u00945hx;þ\u000fäã+·e\u008aê^ì2L\u0005\u009aÙÑ\u00ad\u0011\u0081\u001cT¢(Þü\bÐO£\u0087wáK9\u001fLò¾Æñ\u009a&ò\u000b!\u0081UT\u0089\u001e¼ÿÐ\u0085\u0004V8\u0001où\u0083\u0091·Lë6\u001eä2ªfn\u009a<\u0000RÓØ§\u000b{BN\u0091\"Âö\u001aÊn\u009d\u0090qÑE\u0007\u0019qì¯Àð\u00949h}\u0016óÅL±\u009amçX\t4Và\u008aÜÓ\u008b\u001dgHS·\u000fïú%\u0000gÓØ§\u000e{aN\u009d\"Õö\u000bÊD\u009d©qÁE\u000f\u0000gÓØ§\u000e{uN\u0081\"ßö\nÊG\u009d\u008d\u008c¾_\u0001+×÷ªÂD®\u001bzÇF\u009e\u0011Pý\u0005$)÷\u0096\u0083@_=jÓ\u0006\u008cÒPî\t¹ÇU\u0092an=0Èüä¹°}L/\u0099\u0099J&>ðâ\u008b×k»!oþS°\u0004dè\u001eÜä\u0080\u0095urY\u0015\rÇñ\u0099¢A\u0096?zÝ.\u008a\u0013N\u0000gÓØ§\u000e{aN\u009d\"Õö\u000bÊDÎ\u0015\u001dªi|µ\u0004\u0080âì¬8q\u00048Só¿¹\u0000gÓØ§\u000e{tN\u0086\"Ôö\u000fÊ_\u009d\u0081qÓE\u0007\u0019Vì¸Sö\u0080Iô\u009f(ö\u001d\tqA¥\u009c\u0099ßÎ\u0014\"Q\u0016\u009dJú¿\u0004\u0093l\u0000gÓØ§\u000e{vN\u0090\"åö\u0017Ê[\u009d\u008d§$t\u009b\u0000MÜ'éÒ\u0085\u009eQAm\r:ÙÖ¯âE\u001a¬É\u0007½Ña¡TE8\u001aìÔÐ\u0086\u0087Dk\u000e_Ô\u0003´öjÚ'\u008eår\u0080!f\u0015!ùá\u00ad½\u0090uD;(\u0093\u001dZÎñº'fLS¸?ïë&×p\u0080¥léX/\u0004zñ\u009cÝÃ\u0089\u000bu_&\u0097\u0012Áþ\u0011¢Äqo\u0005¹ÙÂì\"\u0080hT·hù?-Ó^ç¼»ÛN\u001fbK6\u008fÊÁ\u0099\u0015\u007fO¬ðØ&\u0004Z1¤]í\u0089\u0016µqâ¯\u000eù:%f{\u0093\u009d¿Âë\næb5ÝA\u000b\u009dp¨\u0088ÄÀ\u0010\u000e,}{\u0099\u0097Ò£\u000eÿt\n¾\u0000bÓÄ§\u000e{RN§\"Åö\u001cÊB\u009d\u0086qÂE6\u0019pì\u008fÀí\u0094$hz;¾\u000fê".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 1179);
        f890 = cArr;
        f889 = 5700559702094697405L;
    }

    public bm(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static Ad.Video m5546(Ad ad2) {
        f887 = (f888 + 23) % 128;
        Ad.Video video = ad2.getVideo();
        f888 = (f887 + 21) % 128;
        return video;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static String m5547(Ad ad2) {
        f888 = (f887 + 15) % 128;
        String id2 = ad2.getId();
        f887 = (f888 + 17) % 128;
        return id2;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static List<Any> m5548(Ad ad2) {
        f888 = (f887 + 59) % 128;
        List<Any> extProtoList = ad2.getExtProtoList();
        f888 = (f887 + 35) % 128;
        return extProtoList;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ Ad.Video m5549(Ad ad2) {
        f888 = (f887 + 99) % 128;
        Ad.Video videoM5546 = m5546(ad2);
        f887 = (f888 + 59) % 128;
        return videoM5546;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ Ad.Display.Banner m5556(Ad.Display display) {
        int i10 = f888 + 97;
        f887 = i10 % 128;
        int i11 = i10 % 2;
        Ad.Display.Banner bannerM5576 = m5576(display);
        if (i11 != 0) {
            int i12 = 33 / 0;
        }
        int i13 = f887 + 95;
        f888 = i13 % 128;
        if (i13 % 2 == 0) {
            int i14 = 43 / 0;
        }
        return bannerM5576;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ ByteString m5562(Any any) {
        f888 = (f887 + 19) % 128;
        ByteString byteStringM5568 = m5568(any);
        f887 = (f888 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE) % 128;
        return byteStringM5568;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ String m5569(ByteString byteString) {
        f887 = (f888 + 65) % 128;
        String strM5550 = m5550(byteString);
        f888 = (f887 + 39) % 128;
        return strM5550;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ Ad.Display m5577(Ad ad2) {
        f887 = (f888 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        Ad.Display displayM5557 = m5557(ad2);
        f887 = (f888 + 109) % 128;
        return displayM5557;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ String m5553(Ad ad2, int i10) {
        f888 = (f887 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        String strM5571 = m5571(ad2, i10);
        f887 = (f888 + 95) % 128;
        return strM5571;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ String m5559(AdRequestParameters adRequestParameters) {
        int i10 = f888 + 105;
        f887 = i10 % 128;
        if (i10 % 2 != 0) {
            m5579(adRequestParameters);
            throw null;
        }
        String strM5579 = m5579(adRequestParameters);
        int i11 = f888 + 25;
        f887 = i11 % 128;
        if (i11 % 2 == 0) {
            return strM5579;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ String m5564(Ad ad2) {
        int i10 = f887 + 5;
        f888 = i10 % 128;
        if (i10 % 2 == 0) {
            m5547(ad2);
            throw null;
        }
        String strM5547 = m5547(ad2);
        f887 = (f888 + 79) % 128;
        return strM5547;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ String m5570(Ad.Display display) {
        int i10 = f887 + 109;
        f888 = i10 % 128;
        if (i10 % 2 == 0) {
            m5551(display);
            throw null;
        }
        String strM5551 = m5551(display);
        int i11 = f887 + 37;
        f888 = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 34 / 0;
        }
        return strM5551;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ String m5578(Ad.Video video) {
        f888 = (f887 + 29) % 128;
        String strM5552 = m5552(video);
        f887 = (f888 + 109) % 128;
        return strM5552;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ void m5555(a7.e eVar, a7.c cVar) {
        f888 = (f887 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
        m5581(eVar, cVar);
        int i10 = f888 + 15;
        f887 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ List m5560(Ad.Display.Banner banner) {
        int i10 = f887 + 23;
        f888 = i10 % 128;
        if (i10 % 2 == 0) {
            m5554(banner);
            throw null;
        }
        List<Any> listM5554 = m5554(banner);
        f887 = (f888 + 5) % 128;
        return listM5554;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ String m5565(Ad ad2, int i10) {
        int i11 = f887 + 15;
        f888 = i11 % 128;
        int i12 = i11 % 2;
        String strM5558 = m5558(ad2, i10);
        if (i12 == 0) {
            int i13 = 4 / 0;
        }
        return strM5558;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ String m5573(RequestExtension requestExtension) {
        int i10 = f888 + 13;
        f887 = i10 % 128;
        if (i10 % 2 != 0) {
            m5580(requestExtension);
            throw null;
        }
        String strM5580 = m5580(requestExtension);
        int i11 = f887 + 45;
        f888 = i11 % 128;
        if (i11 % 2 != 0) {
            return strM5580;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static Ad.Display.Banner m5576(Ad.Display display) {
        int i10 = f888 + 13;
        f887 = i10 % 128;
        if (i10 % 2 == 0) {
            return display.getBanner();
        }
        display.getBanner();
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m5551(Ad.Display display) {
        f887 = (f888 + 51) % 128;
        String adm = display.getAdm();
        int i10 = f888 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE;
        f887 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 40 / 0;
        }
        return adm;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m5558(Ad ad2, int i10) {
        f887 = (f888 + 83) % 128;
        String bundle = ad2.getBundle(i10);
        f888 = (f887 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE) % 128;
        return bundle;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ String m5566(AdRequestParameters adRequestParameters) {
        f887 = (f888 + 99) % 128;
        String strM5572 = m5572(adRequestParameters);
        int i10 = f888 + 5;
        f887 = i10 % 128;
        if (i10 % 2 == 0) {
            return strM5572;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ List m5574(Ad ad2) {
        int i10 = f888 + 55;
        f887 = i10 % 128;
        if (i10 % 2 == 0) {
            return m5548(ad2);
        }
        m5548(ad2);
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m5579(AdRequestParameters adRequestParameters) {
        int i10 = f887 + 69;
        f888 = i10 % 128;
        if (i10 % 2 != 0) {
            return adRequestParameters.getPlacementId();
        }
        adRequestParameters.getPlacementId();
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m5552(Ad.Video video) {
        int i10 = f887 + 59;
        f888 = i10 % 128;
        int i11 = i10 % 2;
        String adm = video.getAdm();
        if (i11 == 0) {
            int i12 = 23 / 0;
        }
        return adm;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static Ad.Display m5557(Ad ad2) {
        f888 = (f887 + 81) % 128;
        Ad.Display display = ad2.getDisplay();
        f887 = (f888 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
        return display;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ void m5567(y9.a aVar, y9.c cVar) {
        f888 = (f887 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
        m5582(aVar, cVar);
        int i10 = f888 + 21;
        f887 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 51 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ void m5575(m7.a aVar, m7.c cVar) {
        int i10 = f887 + 75;
        f888 = i10 % 128;
        int i11 = i10 % 2;
        m5561(aVar, cVar);
        if (i11 == 0) {
            int i12 = 19 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m5580(RequestExtension requestExtension) {
        int i10 = f887 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE;
        f888 = i10 % 128;
        int i11 = i10 % 2;
        String sellerId = requestExtension.getSellerId();
        if (i11 == 0) {
            int i12 = 31 / 0;
        }
        return sellerId;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static List<Any> m5554(Ad.Display.Banner banner) {
        f887 = (f888 + 97) % 128;
        List<Any> extProtoList = banner.getExtProtoList();
        int i10 = f887 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
        f888 = i10 % 128;
        if (i10 % 2 != 0) {
            return extProtoList;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static void m5561(m7.a aVar, m7.c cVar) {
        f888 = (f887 + 91) % 128;
        aVar.setListener(cVar);
        int i10 = f887 + 81;
        f888 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static void m5582(y9.a aVar, y9.c cVar) {
        int i10 = f888 + 41;
        f887 = i10 % 128;
        int i11 = i10 % 2;
        aVar.setListener(cVar);
        if (i11 != 0) {
            int i12 = 91 / 0;
        }
        int i13 = f887 + 103;
        f888 = i13 % 128;
        if (i13 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    public final String mo5352() {
        f887 = (f888 + 3) % 128;
        try {
            String strM6977 = hs.m6907().m6910().m6977(BidMachine.class, m5563((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (char) (TextUtils.getTrimmedLength("") + 50620), 12 - Color.red(0)).intern());
            f887 = (f888 + 83) % 128;
            return strM6977;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﾇ */
    final Map<String, bg.e> mo5353() {
        HashMap map = new HashMap();
        map.put(m5563(929 - View.resolveSize(0, 0), (char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 5779), Drawable.resolveOpacity(0, 0) + 13).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bm.5
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bm.m5570((Ad.Display) list.get(0));
            }
        });
        map.put(m5563(((byte) KeyEvent.getModifierMetaStateMask()) + 943, (char) TextUtils.indexOf("", "", 0, 0), 10 - TextUtils.lastIndexOf("", '0')).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bm.15
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bm.m5578((Ad.Video) list.get(0));
            }
        });
        map.put(m5563((ViewConfiguration.getTapTimeout() >> 16) + 953, (char) TextUtils.getOffsetAfter("", 0), 9 - View.combineMeasuredStates(0, 0)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bm.11
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bm.m5565((Ad) list.get(0), ((Integer) list.get(1)).intValue());
            }
        });
        map.put(m5563((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 962, (char) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 36057), (ViewConfiguration.getTapTimeout() >> 16) + 10).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bm.14
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bm.m5577((Ad) list.get(0));
            }
        });
        map.put(m5563(972 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (9294 - TextUtils.indexOf("", "", 0)), KeyEvent.keyCodeFromString("") + 16).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bm.12
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bm.m5556((Ad.Display) list.get(0));
            }
        });
        map.put(m5563(TextUtils.indexOf("", "", 0) + 988, (char) ((ViewConfiguration.getScrollBarSize() >> 8) + 39422), 21 - View.MeasureSpec.getMode(0)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bm.13
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bm.m5560((Ad.Display.Banner) list.get(0));
            }
        });
        map.put(m5563(1009 - (ViewConfiguration.getJumpTapTimeout() >> 16), (char) Color.green(0), View.combineMeasuredStates(0, 0) + 8).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bm.18
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bm.m5549((Ad) list.get(0));
            }
        });
        map.put(m5563((ViewConfiguration.getPressedStateDuration() >> 16) + 1017, (char) (52850 - Gravity.getAbsoluteGravity(0, 0)), 11 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bm.16
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bm.m5553((Ad) list.get(0), ((Integer) list.get(1)).intValue());
            }
        });
        map.put(m5563(1027 - (Process.myPid() >> 22), (char) View.MeasureSpec.getSize(0), 13 - View.resolveSize(0, 0)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bm.17
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bm.m5564((Ad) list.get(0));
            }
        });
        map.put(m5563(1088 - AndroidCharacter.getMirror('0'), (char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 21392), 14 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bm.4
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bm.m5559((AdRequestParameters) list.get(0));
            }
        });
        map.put(m5563(1054 - KeyEvent.getDeadChar(0, 0), (char) (ViewConfiguration.getPressedStateDuration() >> 16), Color.alpha(0) + 9).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bm.1
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bm.m5566((AdRequestParameters) list.get(0));
            }
        });
        map.put(m5563(1063 - Color.blue(0), (char) ((-16734397) - Color.rgb(0, 0, 0)), 11 - ExpandableListView.getPackedPositionType(0L)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bm.2
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bm.m5573((RequestExtension) list.get(0));
            }
        });
        map.put(m5563(1074 - TextUtils.indexOf("", "", 0), (char) (6880 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), MotionEvent.axisFromString("") + 24).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bm.3
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                bm.m5575((m7.a) list.get(0), (m7.c) list.get(1));
                return null;
            }
        });
        map.put(m5563((-16776119) - Color.rgb(0, 0, 0), (char) (KeyEvent.keyCodeFromString("") + 7465), KeyEvent.getDeadChar(0, 0) + 19).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bm.6
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                bm.m5567((y9.a) list.get(0), (y9.c) list.get(1));
                return null;
            }
        });
        map.put(m5563((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 1116, (char) (KeyEvent.getDeadChar(0, 0) + 41655), TextUtils.indexOf("", "", 0, 0) + 17).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bm.9
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                bm.m5555((a7.e) list.get(0), (a7.c) list.get(1));
                return null;
            }
        });
        map.put(m5563(1133 - Color.blue(0), (char) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 32553), Process.getGidForName("") + 16).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bm.7
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bm.m5574((Ad) list.get(0));
            }
        });
        map.put(m5563(AndroidCharacter.getMirror('0') + 1100, (char) (58885 - KeyEvent.keyCodeFromString("")), 13 - ExpandableListView.getPackedPositionGroup(0L)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bm.8
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bm.m5562((Any) list.get(0));
            }
        });
        map.put(m5563(1161 - Drawable.resolveOpacity(0, 0), (char) (ExpandableListView.getPackedPositionChild(0L) + 1), 18 - View.combineMeasuredStates(0, 0)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bm.10
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bm.m5569((ByteString) list.get(0));
            }
        });
        int i10 = f887 + 3;
        f888 = i10 % 128;
        if (i10 % 2 != 0) {
            return map;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m5550(ByteString byteString) {
        int i10 = f887 + 85;
        f888 = i10 % 128;
        if (i10 % 2 == 0) {
            byteString.toStringUtf8();
            throw null;
        }
        String stringUtf8 = byteString.toStringUtf8();
        f888 = (f887 + 15) % 128;
        return stringUtf8;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static void m5581(a7.e eVar, a7.c cVar) {
        f887 = (f888 + 75) % 128;
        eVar.setListener(cVar);
        int i10 = f888 + 5;
        f887 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 5 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x07c6 A[PHI: r4
      0x07c6: PHI (r4v5 char) = (r4v0 char), (r4v8 char) binds: [B:172:0x0848, B:158:0x07c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x02ba  */
    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final java.lang.Class mo5351(java.lang.String r20) {
        /*
            Method dump skipped, instruction units count: 2602
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bm.mo5351(java.lang.String):java.lang.Class");
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static ByteString m5568(Any any) {
        int i10 = f887 + 51;
        f888 = i10 % 128;
        if (i10 % 2 == 0) {
            any.getValue();
            throw null;
        }
        ByteString value = any.getValue();
        f887 = (f888 + 105) % 128;
        return value;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m5571(Ad ad2, int i10) {
        f888 = (f887 + 97) % 128;
        String adomain = ad2.getAdomain(i10);
        int i11 = f888 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE;
        f887 = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 33 / 0;
        }
        return adomain;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m5572(AdRequestParameters adRequestParameters) {
        int i10 = f887 + 105;
        f888 = i10 % 128;
        int i11 = i10 % 2;
        AdsType adsType = adRequestParameters.getAdsType();
        if (i11 == 0) {
            adsType.getName();
            throw null;
        }
        String name = adsType.getName();
        f888 = (f887 + 111) % 128;
        return name;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m5563(int i10, char c10, int i11) {
        String str;
        synchronized (d.f1646) {
            try {
                char[] cArr = new char[i11];
                d.f1647 = 0;
                while (true) {
                    int i12 = d.f1647;
                    if (i12 < i11) {
                        cArr[i12] = (char) ((((long) f890[i10 + i12]) ^ (((long) i12) * f889)) ^ ((long) c10));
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
