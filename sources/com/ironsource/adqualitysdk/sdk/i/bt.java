package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.i.bg;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.mediationsdk.ads.nativead.LevelPlayNativeAd;
import com.ironsource.mediationsdk.ads.nativead.LevelPlayNativeAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.mediation.impression.LevelPlayImpressionData;
import com.unity3d.mediation.impression.LevelPlayImpressionDataListener;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class bt extends bg {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f1022 = 0;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char[] f1023 = null;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static long f1024 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f1025 = 1;

    static {
        char[] cArr = new char[1642];
        ByteBuffer.wrap("ÑþýÝ\u0089ÌUËaÍ\rÞÙÜåË±þ]ÛiÞ5ÏÁËíÚ¹ÍéBÅ~±smqYw5\u007fáwÝ|\u0089f\u0014f8JLK\u0090Q¤WÈJ\u001cI It@\u0098W¬dðF\u0004Q(L|S\u0080LÔQø\\\u0000c,oXm\u0084.°iÜr\bo4n`s\u008co¸uär\u0010c<eh.\u0094sÀdìk\u0018.Dcpo\u009cnÈtôr oLlxl¤eÐrü.(CTo\u0080n¬tØr\u0004o0l\\l\u0088e´ràA\fc8tdi\u0090v¼ièt\u0014y\u0085\u0003©$Ý>\u0001/58Y9\u008d>±#å>\t#=+a&\u0095\u000b¹)í>\u0011#E<i#\u009d>Á3\u0013x?tKv\u00975£rÏi\u001bt'ush\u009ft«n÷i\u0003x/~{5\u0087hÓ\u007fÿp\u000b5Wxct\u008fuÛoçi3t_wkw·~Ãiï5;RGu\u0093o¿~Ëi\u0017h#oOr\u009bo§róz\u001fw+Zwx\u0083o¯rûm\u0007rSo\u007fbX«t\u0094\u0000\u0081Ü\u008aè±\u0084\u0096P\u0088l¥8\u0087Ô\u0090à\u008d¼\u0092H\u008dd\u00900\u009d\u0000c,oXm\u0084.°iÜr\bo4n`s\u008co¸uär\u0010c<eh.\u0094sÀdìk\u0018.Dcpo\u009cnÈtôr oLlxl¤eÐrü.(OTp\u0080e¬nØU\u0004r0l\\A\u0088c´tài\fv8idt\u0090y\u0000I,rXo\u0084n°SÜo\bu4r`c\u008ce¸Bäa\u0010n<nhe\u0094rÀLìa\u0018yDopu\u009ct{ðWü#þÿ½Ëú§ásüOý\u001bà÷üÃæ\u009fákðGö\u0013½ïþ»ö\u0097÷cú?ò\u000bççú³ü\u008fý[à7÷\u0003øß½«Ú\u0087áSü/ýûÀ×ü£æ\u007fáKð'öóÑÏò\u009býwýCö\u001fáëßÇò\u0093êoü;æ\u0017ç<\u0087\u0010¤d«¸«\u008c à·4\u0096\b¨\\¤°¶\u0084\u00adØ\u0089,¬\u0000¶T±¨ ü«Ð $·×ñûÊ\u008f×SÖgë\u000b×ßÍãÊ·Û[Ý¼â\u0090ÆäÛ8Ù\fÎ`Ø´Ø\u0088ÂÜÄ0Å\u0004ïXÊ¬ß\u0080Ê\u0000I,mXp\u0084r°eÜs\bs4i`o\u008cn¸Däa\u0010t<ahL\u0094iÀsìt\u0018eDnpe\u009crQ\u0010}\u0000\t\u0016Õ\u0015á0\u008d\u0002Y=e11#à9Ì5¸7dtP;<7è;Ô \u00805l4Xt\u0004>ð?Ü,\u00883t9 ?\ftø;¤>\u0090)|t(\u001e\u0014\u000eÀ\u0018¬\u001b\u0098>D\f03\u001c?È-bûNÒ:ÁæÒÒÛ¾çjÛVÖ\u0002ÎîõÚÖ\u0086ÙrÙ^Ò\nÅöû¢Þ\u008eÄzÃ&Ò\u0012ÙþÒªÅ\u0000L,eXv\u0084e°lÜP\bl4a`y\u008cI¸nät\u0010e<rhs\u0094tÀiìt\u0018iDapl\u009cLÈiôs tLexn¤eÐr\u0000L,eXv\u0084e°lÜP\bl4a`y\u008cR¸eäw\u0010a<rhd\u0094eÀdìV\u0018iDdpe\u009coÈAôu tLoxm¤aÐtüi(cTL\u0080i¬sØt\u0004e0n\\e\u0088rl³@\u009a4\u0089è\u009aÜ\u0093°¯d\u0093X\u009e\f\u0086à\u00adÔ\u009a\u0088\u0088|\u009eP\u008d\u0004\u009bø\u009a¬\u009b\u0080©t\u0096(\u009b\u001c\u009að\u0090¤³\u0098\u0096L\u008c \u008b\u0014\u009aÈ\u0091¼\u009a\u0090\u008d\u0097î»ÇÏÔ\u0013Ç'ÎKò\u009fÎ£Ã÷Û\u001bð/ÇsÕ\u0087Ã«ÐÿÆ\u0003ÇWÆ{ô\u008fËÓÆçÇ\u000bÍ_ïcÃ·ÌÛ×ïÃ3ÎGîkË¿ÑÃÖ\u0017Ç;ÌOÇ\u0093Ð\u0000A,dXI\u0084n°fÜoEðiÙ\u001dÊÁÙõÐ\u0099ìMÐqÝ%ÅÉòýÝ¡ÈUÕyÊ-ÙÑý\u0085Ø\u0000N,aXt\u0084i°vÜe\bA4d`L\u008ca¸yäo\u0010u<t\u0000L,eXv\u0084e°lÜP\bl4a`y\u008cN¸aät\u0010i<vhe\u0094AÀdìL\u0018iDspt\u009ceÈnôe rú¼Ö\u0095¢\u0086~\u0095J\u009c& ò\u009cÎ\u0091\u009a\u0089v½B\u0095\u001e\u0094ê\u0099Æ\u0091\u0092¦n\u0099:\u0095\u0016\u0087\u0000A,dXa\u0084p°tÜe\br4N`a\u008ct¸iäv\u0010e<Ahd\u0094DÀaìt\u0018ab\u0086N©:¼æ¡Ò¾¾\u00adj\u0089V¬\u0002\u009eî¡Ú\u00ad\u0086¿r\u0080^§\n¤ö¬¢\u00ad\u008eºådÉC½YaHU_9CíLÑA\u0085ciL]Y\u0001Dõ[ÙH\u008dlqI%a\tDý^¡Y\u0095HyC-H\u0011_\u0000N,aXt\u0084i°vÜe\bA4d`A\u008cd¸aäp\u0010t<ehr\u0094IÀnìt\u0018eDrpf\u009caÈcôe\u0000N,aXt\u0084i°vÜe\bA4d`D\u008ca¸täa\u0010I<nht\u0094eÀrìf\u0018aDcpe\u0000N,aXt\u0084i°vÜe\bA4d`I\u008cn¸täe\u0010r<ahc\u0094tÀiìo\u0018nDLpi\u009csÈtôe nLexrúÊÖå¢ð~íJò&áòÅÎà\u009aÍvêBð\u001eáêöÆâ\u0092ånç:á¥d\u0089Ký^!C\u0015\\yO\u00adk\u0091NÅf)E\u001dKANµf\u0099CÍY1^eOID½OáXI\u000be$\u00111Í,ù3\u0095 A\u0004}!)\u0016Å(ñ$\u00ad6Y-u\t!,Ý6\u00891¥ Q+\r 97 q\u008c^øK$V\u0010I|Z¨~\u0094[Ài,V\u0018ZDH°}\u009cVÈQ4[`ZLM¸väQÐK<ZhMTY\u0080^ì\\ØZÏ¡ã\u0084\u0097¤K\u0081\u007f\u0094\u0013\u0081\u009cå°ÌÄß\u0018Ì,Å@ù\u0094Å¨ÈüÐ\u0010è$Íxà\u008cÇ ÏôÆ\u0000L,eXv\u0084e°lÜP\bl4a`y\u008cB¸aän\u0010n<ehr\u0094AÀdìV\u0018iDepwàµÌ¹¸»døP£<¸è¿Ô¢\u0080¯låX²\u0004øð»Ü³\u0088²t¿ ·\f¢ø¿¤¹\u0090¸|ø(´\u0014·À¸¬¸\u0098³D¤0ø\u001c\u009aÈ³´ `³Lº8\u0086äºÐ·¼¯h\u0094T·\u0000¸ì¸Ø³\u0084¤p\u0097\\²\b\u0080ô¿ ³\u008c¡\u0000L,eXv\u0084e°lÜP\bl4a`y\u008cB¸aän\u0010n<ehr\u0094AÀdìV\u0018iDepw\u009cLÈiôs tLexn¤eÐr\u0000I,rXo\u0084n°SÜo\bu4r`c\u008ce¸Aäd\u0010s<Fho\u0094rÀmìa\u0018tô\u008eØ\u00ad¬¢p¢D©(¾ü\u008dÀ¨\u0094\u0085x¢Lª\u0010£\u00adÅ\u0081æõé)é\u001dâqõ¥Æ\u0099ãÍÕ!â\u0015öIò½â\u0091ôÅó\u0000B,aXn\u0084n°eÜr\bA4d`V\u008ci¸eäw©r\u0085~ñ|-?\u0019du\u007f¡x\u009deÉh%\"\u0011uM?¹x\u0095cÁ~=\u007fibE~±dícÙr5tap]u\u0089bå?Ñs\rpy\u007fU\u007f\u0081týc)?\u0005Sqp\u00ad\u007f\u0099\u007fõt!c\u001dPIu¥G\u0091xÍt9f\n+&\bR\u0007\u008e\u0007º\fÖ\u001b\u0002(>\rj?\u0086\u0000²\fî\u001e\u001a%6\u0000b\u001a\u009e\u001dÊ\fæ\u0007\u0012\fN\u001bÍ\u0003á$\u0095>I/}8\u00119Å>ù#\u00ad>A#u+)&Ý\u000bñ.\u0091/½\bÉ\u0012\u0015\u0003!\u0014M\u0015\u0099\u0012¥\u000fñ\u0012\u001d\u000f)\u0007u\n\u0081'\u00ad\u0002ù/\u0005\bQ\u0000}\t\u0000I,nXt\u0084e°rÜs\bt4i`t\u008ci¸aäl\u0010A<dhL\u0094iÀsìt\u0018eDnpe\u009crüüÐÛ¤ÁxÐLÇ ÆôÁÈÜ\u009cÁpÜDÔ\u0018ÙìôÀÑ\u0094çhÐ<Ä\u0010ÀäÐ¸Æ\u008cÁ_\u009as\u00ad\u0007¿Û©ïº\u0083¬W\u00adk¬?\u0089Ó¬DïhØ\u001cÊÀÜôÏ\u0098ÙLØpÙ$üÈÙüô ÓTÛxÒ¶Ð\u009açîõ2ã\u0006ðjæ¾ç\u0082æÖÃ:æ\u000eÎRë¦ñ\u008aöÞç\"ìvçZð\u0000R,eXw\u0084a°rÜd\be4d`A\u008cd¸Räe\u0010q<uhe\u0094sÀt\u008eW¢~Öm\n~>wRK\u0086wºzîb\u0002R6ujo\u009e~²iæh\u001aoNrbo\u0096rÊzþw\u0012ZF\u007f\u0000L,eXv\u0084e°lÜP\bl4a`y\u008cI¸nät\u0010e<rhs\u0094tÀiìt\u0018iDapl\u009cAÈdôL iLsxt¤eÐnüe(r\u0016J:cNp\u0092c¦jÊV\u001ej\"gv\u007f\u009aT®còq\u0006g*t~b\u0082cÖbúG\u000eb\u0000L,eXv\u0084e°lÜP\bl4a`y\u008cR¸eäw\u0010a<rhd\u0094eÀdìA\u0018dDLpi\u009csÈtôe nLexrW\u001b{2\u000f!Ó2ç;\u008b\u0007_;c67.Û\u0005ï2³ G6k%?3\u0000L,eXv\u0084e°lÜP\bl4a`y\u008cI¸mäp\u0010r<ehs\u0094sÀiìo\u0018nDDpa\u009ctÈaÕ·ù\u009e\u008d\u008dQ\u009ee\u0097\t«Ý\u0097á\u009aµ\u0082Y²m\u00961\u008bÅ\u0089é\u009e½\u0088A\u0088\u0015\u00929\u0094Í\u0095\u0091¿¥\u009aI\u008f\u001d\u009a!·õ\u0092\u0099\u0088\u00ad\u008fq\u009e\u0005\u0095)\u009eý\u0089\u0000g,eXt\u0084P°lÜa\bc4e`m\u008ce¸nät\u0010N<ahm\u0094e\u0000g,eXt\u0084B°aÜn\bn4e`r\u008cL¸aäy\u0010o<uht\u0094PÀlìa\u0018cDepm\u009ceÈnôt NLaxm¤e<x\u0010zdk¸V\u008crào4m\bz\\l°l\u0084vØp,q\u0000[T~¨kü~ÐU$lxpLq\u0000a,dXd\u0084I°mÜp\br4e`s\u008cs¸iäo\u0010n<Dha\u0094tÀaìL\u0018iDspt\u009ceÈnôe r\u0000r,eXm\u0084o°vÜe\bI4m`p\u008cr¸eäs\u0010s<iho\u0094nÀDìa\u0018tDapL\u009ciÈsôt eLnxe¤r\u0000g,eXt\u0084L°eÜv\be4l`P\u008cl¸aäy\u0010I<mhp\u0094rÀeìs\u0018sDipo\u009cnÈDôa tLaxJ¤sÐoün\u008cK NÔN\bf<OP\\\u0084O¸Fìz\u0000F4KhS\u009cc°GäZ\u0018XLO`Y\u0094YÈCüE\u0010DDfxC¬YÀ^ôO(D\\OpX\u0000r,eXm\u0084o°vÜe\bL4e`v\u008ce¸läP\u0010l<ahy\u0094IÀmìp\u0018rDeps\u009csÈiôo nLLxi¤sÐtüe(nTe\u0080r\u0000s,eXt\u0084N°aÜt\bi4v`e\u008cA¸däL\u0010i<sht\u0094eÀnìe\u0018r\u0000g,eXt\u0084S°eÜr\bv4e`r\u008cD¸aät\u0010a".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 1642);
        f1023 = cArr;
        f1024 = -9000052433372959744L;
    }

    public bt(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ JSONObject m5730(ImpressionData impressionData) {
        int i10 = f1025 + 1;
        f1022 = i10 % 128;
        int i11 = i10 % 2;
        JSONObject jSONObjectM5742 = m5742(impressionData);
        if (i11 != 0) {
            int i12 = 47 / 0;
        }
        return jSONObjectM5742;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ String m5733(IronSourceBannerLayout ironSourceBannerLayout) {
        f1025 = (f1022 + 81) % 128;
        String strM5729 = m5729(ironSourceBannerLayout);
        int i10 = f1022 + 103;
        f1025 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 89 / 0;
        }
        return strM5729;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ String m5738(Placement placement) {
        int i10 = f1025 + 39;
        f1022 = i10 % 128;
        int i11 = i10 % 2;
        String strM5734 = m5734(placement);
        if (i11 != 0) {
            int i12 = 46 / 0;
        }
        return strM5734;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ String m5746(AdData adData) {
        f1022 = (f1025 + 89) % 128;
        String strM5737 = m5737(adData);
        f1022 = (f1025 + 37) % 128;
        return strM5737;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﾇ */
    final Map<String, bg.e> mo5353() {
        HashMap map = new HashMap();
        map.put(m5745(1399 - TextUtils.indexOf("", "", 0), (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), 15 - ImageFormat.getBitsPerPixel(0)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bt.4
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bt.m5738((Placement) list.get(0));
            }
        });
        map.put(m5745(1415 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (ViewConfiguration.getLongPressTimeout() >> 16), 28 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bt.5
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bt.m5733((IronSourceBannerLayout) list.get(0));
            }
        });
        map.put(m5745(1442 - TextUtils.indexOf((CharSequence) "", '0'), (char) (15390 - Process.getGidForName("")), 'E' - AndroidCharacter.getMirror('0')).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bt.1
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bt.m5730((ImpressionData) list.get(0));
            }
        });
        map.put(m5745(1465 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (char) (ViewConfiguration.getScrollBarSize() >> 8), 25 - (ViewConfiguration.getPressedStateDuration() >> 16)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bt.3
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                bt.m5732((ImpressionDataListener) list.get(0));
                return null;
            }
        });
        map.put(m5745((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1490, (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16), (ViewConfiguration.getWindowTouchSlop() >> 8) + 28).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bt.7
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                bt.m5735((ImpressionDataListener) list.get(0));
                return null;
            }
        });
        map.put(m5745((ViewConfiguration.getJumpTapTimeout() >> 16) + 1517, (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 30 - Color.blue(0)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bt.9
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bt.m5739((LevelPlayImpressionData) list.get(0));
            }
        });
        map.put(m5745(1548 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (char) (TextUtils.lastIndexOf("", '0') + 35883), 29 - MotionEvent.axisFromString("")).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bt.8
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                bt.m5749((LevelPlayImpressionDataListener) list.get(0));
                return null;
            }
        });
        map.put(m5745(1576 - TextUtils.lastIndexOf("", '0', 0), (char) Color.blue(0), 33 - (ViewConfiguration.getFadingEdgeLength() >> 16)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bt.10
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                bt.m5741((LevelPlayImpressionDataListener) list.get(0));
                return null;
            }
        });
        map.put(m5745(KeyEvent.keyCodeFromString("") + 1610, (char) TextUtils.getCapsMode("", 0, 0), 18 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bt.6
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                bt.m5740((LevelPlayNativeAd) list.get(0), (LevelPlayNativeAdListener) list.get(1));
                return null;
            }
        });
        map.put(m5745(AndroidCharacter.getMirror('0') + 1581, (char) Color.red(0), 13 - TextUtils.indexOf("", "", 0, 0)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bt.2
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bt.m5746((AdData) list.get(0));
            }
        });
        int i10 = f1022 + 7;
        f1025 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 93 / 0;
        }
        return map;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ void m5732(ImpressionDataListener impressionDataListener) {
        int i10 = f1025 + 105;
        f1022 = i10 % 128;
        int i11 = i10 % 2;
        m5748(impressionDataListener);
        if (i11 != 0) {
            int i12 = 91 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ void m5735(ImpressionDataListener impressionDataListener) {
        f1025 = (f1022 + 1) % 128;
        m5743(impressionDataListener);
        f1022 = (f1025 + 33) % 128;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ JSONObject m5739(LevelPlayImpressionData levelPlayImpressionData) {
        int i10 = f1025 + 33;
        f1022 = i10 % 128;
        if (i10 % 2 != 0) {
            m5731(levelPlayImpressionData);
            throw null;
        }
        JSONObject jSONObjectM5731 = m5731(levelPlayImpressionData);
        f1025 = (f1022 + 15) % 128;
        return jSONObjectM5731;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ void m5749(LevelPlayImpressionDataListener levelPlayImpressionDataListener) {
        f1025 = (f1022 + 29) % 128;
        m5736(levelPlayImpressionDataListener);
        int i10 = f1022 + 105;
        f1025 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m5729(IronSourceBannerLayout ironSourceBannerLayout) {
        int i10 = f1022 + 69;
        f1025 = i10 % 128;
        int i11 = i10 % 2;
        String placementName = ironSourceBannerLayout.getPlacementName();
        if (i11 == 0) {
            int i12 = 47 / 0;
        }
        return placementName;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m5734(Placement placement) {
        f1022 = (f1025 + 15) % 128;
        if (placement == null) {
            return null;
        }
        String placementName = placement.getPlacementName();
        f1022 = (f1025 + 55) % 128;
        return placementName;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ void m5740(LevelPlayNativeAd levelPlayNativeAd, LevelPlayNativeAdListener levelPlayNativeAdListener) {
        f1022 = (f1025 + 39) % 128;
        m5747(levelPlayNativeAd, levelPlayNativeAdListener);
        int i10 = f1022 + 9;
        f1025 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static void m5748(ImpressionDataListener impressionDataListener) {
        int i10 = f1022 + 29;
        f1025 = i10 % 128;
        int i11 = i10 % 2;
        IronSource.addImpressionDataListener(impressionDataListener);
        if (i11 == 0) {
            throw null;
        }
        f1025 = (f1022 + 91) % 128;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static JSONObject m5731(LevelPlayImpressionData levelPlayImpressionData) {
        f1025 = (f1022 + 75) % 128;
        JSONObject allData = levelPlayImpressionData.getAllData();
        int i10 = f1025 + 43;
        f1022 = i10 % 128;
        if (i10 % 2 == 0) {
            return allData;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ void m5741(LevelPlayImpressionDataListener levelPlayImpressionDataListener) {
        f1025 = (f1022 + 39) % 128;
        m5744(levelPlayImpressionDataListener);
        f1025 = (f1022 + 19) % 128;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static void m5747(LevelPlayNativeAd levelPlayNativeAd, LevelPlayNativeAdListener levelPlayNativeAdListener) {
        int i10 = f1022 + 75;
        f1025 = i10 % 128;
        int i11 = i10 % 2;
        levelPlayNativeAd.setListener(levelPlayNativeAdListener);
        if (i11 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m5745(int i10, char c10, int i11) {
        String str;
        synchronized (d.f1646) {
            try {
                char[] cArr = new char[i11];
                d.f1647 = 0;
                while (true) {
                    int i12 = d.f1647;
                    if (i12 < i11) {
                        cArr[i12] = (char) ((((long) f1023[i10 + i12]) ^ (((long) i12) * f1024)) ^ ((long) c10));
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

    /* JADX WARN: Removed duplicated region for block: B:187:0x0943  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x09c7 A[PHI: r3
      0x09c7: PHI (r3v13 char) = (r3v5 char), (r3v0 char) binds: [B:207:0x0a3f, B:198:0x09c5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01f0  */
    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Class mo5351(java.lang.String r20) {
        /*
            Method dump skipped, instruction units count: 3220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bt.mo5351(java.lang.String):java.lang.Class");
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static void m5736(LevelPlayImpressionDataListener levelPlayImpressionDataListener) {
        f1025 = (f1022 + 35) % 128;
        LevelPlay.addImpressionDataListener(levelPlayImpressionDataListener);
        int i10 = f1022 + 29;
        f1025 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 54 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static JSONObject m5742(ImpressionData impressionData) {
        f1025 = (f1022 + 61) % 128;
        JSONObject allData = impressionData.getAllData();
        int i10 = f1025 + 21;
        f1022 = i10 % 128;
        if (i10 % 2 == 0) {
            return allData;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static void m5743(ImpressionDataListener impressionDataListener) {
        int i10 = f1022 + 55;
        f1025 = i10 % 128;
        int i11 = i10 % 2;
        IronSource.removeImpressionDataListener(impressionDataListener);
        if (i11 == 0) {
            throw null;
        }
        int i12 = f1022 + 37;
        f1025 = i12 % 128;
        if (i12 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static void m5744(LevelPlayImpressionDataListener levelPlayImpressionDataListener) {
        int i10 = f1025 + 109;
        f1022 = i10 % 128;
        int i11 = i10 % 2;
        LevelPlay.removeImpressionDataListener(levelPlayImpressionDataListener);
        if (i11 != 0) {
            throw null;
        }
        int i12 = f1025 + 73;
        f1022 = i12 % 128;
        if (i12 % 2 != 0) {
            int i13 = 29 / 0;
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    public final String mo5352() {
        int i10 = f1025 + 63;
        f1022 = i10 % 128;
        try {
            try {
                if (i10 % 2 == 0) {
                    return LevelPlay.getSdkVersion();
                }
                LevelPlay.getSdkVersion();
                throw null;
            } catch (Throwable unused) {
                return IronSourceUtils.getSDKVersion();
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m5737(AdData adData) {
        f1025 = (f1022 + 35) % 128;
        String serverData = adData.getServerData();
        int i10 = f1025 + 15;
        f1022 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 71 / 0;
        }
        return serverData;
    }
}
