package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Color;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.applovin.adview.AdViewController;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinInterstitialAdDialog;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.communicator.CommunicatorMessageImpl;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdEventListener;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import com.applovin.mediation.MaxAd;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinSdk;
import com.ironsource.adqualitysdk.sdk.i.bg;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class bj extends bg {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f796 = 0;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char[] f797 = null;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f798 = 1;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static long f799;

    static {
        char[] cArr = new char[2053];
        ByteBuffer.wrap("Qv,\u0085ªÃ(=¦P%\u008b£Ò!\u0017¿t:\u0081¸È\u0094\u0007éôo²íLc!àúf£äfz\u0017ÿðz\u009b\u0007h\u0081.\u0003Ð\u008d½\u000ef\u0088?\nú\u0094\u008b\u0011l\u0093\u0018\u001då\u009f§\u0018w\u009f{âµdñæphqë¢mäï:qgô¼våø z.ý£\u007fàÁ0CQÆ\u009fHËÊPLqÏ\u0082QÄÓ:UGØ\u009cZÅÜ\u0000^a¡\u0086#ò¥\u000f'=©mHÂ5%³Q1¬¿î<>ºL8¢¦ý#%¡e/º\u00ad÷*5¨z\u0016¯!B\\±Ú÷X\tÖdU¿ÓæQ#ÏZJ¿ÈãF0ÄiCªÁë\u007f4ýWx\u0088öÆt\tòjq\u008aïÛm\u0004ëEf\u0098äÃb\f\u0000A}²ûôy\n÷gt¼òåp îYk¼éàg3åjb©àè^7ÜTY\u008b×ÅU\nÓiP\u008eÎèL\u0007ÊQG\u009eÅÛC\u0011\u0000A}²ûôy\n÷gt¼òåp îQk¶é×g:åqb¹à÷^\u0012ÜIY\u0091×ÐU\u0003ÓFP\u008fÎÞ\u0000A}²ûôy\n÷gt¼òåp îQk¶éÐg?åkbªàð^?ÜYY®×ÍU\u0015Ó\\P\u008fÎÂL\u000bÊB\u0000A}²ûôy\n÷gt¼òåp îQk¶éÆg3åob»àî^:ÜlY\u008b××U\u0012ÓMP\u0084ÎÉL\u001cf\u0080\u001bs\u009d5\u001fË\u0091¦\u0012}\u0094$\u0016á\u0088\u0090\rw\u008f\u0003\u0001þ\u0083½\u0004~\u008628Ïº\u008d?B±\u001c3Åµ\u00886H¨\u0006*ã¬\u0098!@£\u0001%Ò§\u0097X^Ú\u000f\u0000A}²ûôy\n÷gt¼òåp îQk¶éÇg?åbb¿îU\u0093¦\u0015à\u0097\u001e\u0019s\u009a¨\u001cñ\u009e4\u0000E\u0085¢\u0007Ô\u0089;\u000b|\u008c«þ^\u0083\u00ad\u0005ë\u0087\u0015\tx\u008a£\fú\u008e?\u0010F\u0095£\u0017è\u0099,\u001bi\u009c±\u001eê 7\"V§\u0087)Þ«\u001d-~®\u009b0Ç²\u00144]¹\u009e;ß½\u0000?SÀ\u008cBÂÄ\rÚý§\u000e!H£¶-Û®\u0000(Yª\u009c4å±\u00003\\½\u008f?Ö¸\u0015:T\u0084\u008b\u0006è\u00837\ry\u008f¶\tÕ\u008a2#h^\u009bØÝZ#ÔNW\u0095ÑÌS\tÍnH\u009eÊßD)ÆXA\u0096ÃÂ}6ÿjz¿ôäv9ðhs·íü\u0000A}²ûôy\n÷gt¼òåp îQk¶éÇg3åjb¬àõ^=ÜEY«×ÉU\u0016ÓDøâ\u0085\u0011\u0003W\u0081©\u000fÄ\u008c\u001f\nF\u0088\u0083\u0016ò\u0093\u0015\u0011a\u009f\u009c\u001dÞ\u009a\u000e\u0018z¦\u008b$æ¡//s\u00ad\u0089+â¨:6{´¨2ý¿4=e\u0000A}²ûôy\n÷gt¼òåp îFk»éðg3åwb\u008càõ^;ÜW\u001b¯fHà<bÁì\u0083oSé!kÏõ\u0090pHò\b|×þ\u009ayXû\u0017EÂÇ\u0087BaÌ:Nä\u0000A}²ûôy\n÷gt¼òåp îQk¶éÖg7åkb¿6HK¦ÍùO\u0002ÁiB\u0099ÄàF.Øb\u0000M}£ûüy\u000f÷ft¾òép<îck¦éýg\"åqb»àð^\u001fÜD\u0000M}£ûüy\u0014÷mt½òíp<îtk·éðg\u0017å|Y\u0094$z¢% Þ®µ-E«<)ò·¾2B° >ÿ¼\u00adk\u007f\u0016\u0091\u0090Î\u00122\u009cO\u001f\u0094\u0099Ò\u001b\u000f\u0085A\u0000\u0092\u0082Ã\f\u0001\u008eD\t©\u008bÊ5%·\u007f2 ¼ú\u0000M}£ûüy\u0007÷lt«òüp:îuk éÄg7åjb»àñ^;ÜTY\u0087×ÖU\u0015ÓaP\u0087ÎÜL\u0002\u0019ºdPâ\u0017`Øî\u009emIë\u0012iÖ÷\u0089rvð\u0006~Óü\u0099{Dù\bGÌÅ\u009e@xÎ#Lýò\u001f\u008fñ\t®\u008bU\u0005>\u0086ù\u0000®\u0082h\u001c'\u0099òI&4È²\u00970l¾\u0007\u0004?yÑÿ\u008e}uó\u001epþö\u0091tNê\u000foÁí\u0092\u0000M}£ûüy\u0007÷lt\u0086òåp=îdk·éúg3åj\u0000M}£ûüy\u0007÷lt\u009còåp+îgk\u0093éðg\u001aåqb©àè^;ÜNY\u0087×ÖØÜ¥2#m¡\u0085/ü¬,*|¨\u00ad6å\u0000M}£ûüy\u0014÷mt½òíp<îtk·éðg\u0017å|b\u0096àõ^-ÜTY\u0087×ÊU\u0003ÓZ\u009cÈá\"geåªkìè;n`ì¤rû÷\u0016uuû²yíþ+||Â©@çÅ\u0006KRÉ\u0086ö\u0093\u008b`\r&\u008fØ\u0001µ\u0082n\u00047\u0086ò\u0018\u008f\u009de\u001f\"\u0091í\u0013«\u0094|\u0016'¨ã*\u009c¯q!\u0012£Õ%\u008a¦L8\u001bºÎ\u0000M}§ûày/÷it¾òåp!î~k\u0093éðg7åhb®àù^,ÜrY\u008d×ÑU\u0012ÓMP\u0098\u0000M}£ûüy\u0007÷lt\u009còåp+îgk\u0093éðg7åhb®àù^,\u0000M}£ûüy\u000f÷ft¾òép<îck¦éýg\"åqb»àð^\u001fÜDY\u0083×ÔU\u0012ÓMP\u0098\u0000M}£ûüy\u0014÷mt½òíp<îtk·éðg\u0017å|b»àì^*ÜEY\u0090Ó\u0094®z(%ªÌ$¸§t!;£ö=¥¸[:?´à6·±j3!\u008dâ\u000f\u008b\u0000M}£ûüy\u0007÷lt«òüp:îuk éÄg7åjb»àñ^;ÜTY\u0087×ÖU\u0015\u0000M}£ûüy\u0007÷lt«òüp:îuk éÆg3åkbªàó^0ÜSY\u0087×ôU\u0007ÓZP\u008bÎÁL\u000bÊDG\u0097ÅÆC\u0005\u0000M}£ûüy\u0007÷lt«òüp:îuk éÇg?å\u007fb´àý^2ÜcY\u008d×ÈU\nÓMP\u0089ÎØL\u0007Ê_G\u009cÅäC\u0017ÁJ>\u009b¼Ñ:\u001b¸46g³¶1õ~\u0011\u0003ÿ\u0085 \u0007[\u00890\n÷\u008c \u000ef\u0090)\u0015ü\u0097\u0081\u0019d\u009b-\u001cò\u009e© c¢\u0010'×©\u0082+[\u00ad\u0000.ß°\u009f2\\´<9Ï»\u009a=K¿\t@ÃÂ\u0094DGÆnH-\u0000M}£ûüy\u0007÷lt«òüp:îuk éØg?åkb®àù^0ÜEY\u0090\u009b°æ^`\u0001âúl\u0091ïai\u0018ëÖu\u009aðnr\rüÊ~\u0095ùS{\u0004ÅÑG\u0091ÂvL*ÎïH°ËyU4×á\u0000M}£ûüy\u000f÷ft¾òép<îck¦éýg\"åqb»àð^\u001fÜDY\u0083×ÔU\u0012ÓMP\u0098ÎàL\u0007ÊCG\u0086ÅÑC\u0018Á]>\u0088#¨^FØ\u0019ZñÔ\u0088WXÑ\bSÙÍ\u0091HRÊ\u0015DòÆ\u0099A^Ã\t}Ïÿ zuô\rvêð¾s{í,oåé°de_B\"¬¤ó&\u001a¨n+¢\u00adí/ ±s4\u009e¶ô85º{=°¿ð\u0001%\u0083F\u0006\u0082\u0088Å\n%\u008cN\u000f\u0096\u0091×\u0013\u0004\u0095Q\u0018\u0098\u009aÉ\u0000M}£ûüy\u0003÷zt¸òãp<\u0000A}²ûôy\n÷gt¼òåp îRk éûg7å|b¹àý^-ÜTY¯×ÅU\bÓIP\u008dÎÉL\u001cÎ\u0002³ñ5··I9$ºÿ<¦¾c \u0011¥ã'¸©t+?¬ú.¾\u0090n\u0012\u0017\u0097ì\u0019\u0086\u009bK\u001d\n\u009eÎ\u0000\u008a\u0082_\u0004!\u0089Ô\u000b\u0094\u008dP\u000f\u0012ðÏr\u009aôO\u0000A}²ûôy\n÷gt¼òåp îSk½éùg;åmb´àõ^=ÜAY\u0096×ËU\u0014ÓeP\u008fÎßL\u001dÊQG\u0095ÅÑ\u0000C}\u00adûéy+÷}t¤òåp-îqk¦éûg$åUb¿àï^-ÜAY\u0085×ÁU/ÓEP\u009aÎÀ.ÔS'ÕaW\u009fÙòZ)Üp^µÀÆE(ÇlI®ËøL!Î`p¨òÔw\u0003ù^{\u0081\u0000A}²ûôy\n÷gt¼òåp îSk½éùg;åmb´àõ^=ÜAY\u0096×ËU\u0014Ó{P\u009fÎÎL\u001dÊSG\u0080ÅÝC\u0014Á]>\u0088\u0000A}²ûôy\n÷gt¼òåp îSk½éùg;åmb´àõ^=ÜAY\u0096×ËU\u0014ÓxP\u009fÎÎL\u0002ÊYG\u0081ÅÜC\u0013ÁJ\u0000A}²ûôy\n÷gt¼òåp îSk½éùg;åmb´àõ^=ÜAY\u0096×ËU\u0014ÓeP\u008fÎßL\u001dÊQG\u0095ÅÝC\u0018Á_>©¼Ù:\f¸66k³§1ãMé0\u001a¶\\4¢ºÏ9\u0014¿M=\u0088£û&\u0015¤Q*\u0093¨Å/\u001c\u00ad]\u0013\u0095\u0091é\u0014>\u009ac\u0018¼\u009eÅ\u001d,\u0083p\u0001¯\u0087ì\n#r\u009e\u000fm\u0089+\u000bÕ\u0085¸\u0006c\u0080:\u0002ÿ\u009c\u0089\u0019x\u009b'\u0015å\u0097´\u0010f\u00921,ä®\u009a+S¥/'Ñ¡\u0092\"X¼\u0016>Õ¸®5N·\u001f1À³\u0091LLÎ\u0017HØ\u0000c}\u00adûéyh÷itºòüp\"î\u007fk¤éýg8å6b»àø^(ÜIY\u0087×ÓUHÓiP\u009aÎÜL\"Ê_G\u0084ÅÝC\u0018Á~>\u008f¼Ð:\u0012¸36a³¶1ã¯--dª\u0098(æ¦5$\u007f¡±\u001fò\u009d\u0019\u001by\u0098¨\u0016÷\u0094\u0016\u0012K\u008f\u0090\rß\u0082\u008eÿ`y?ûËuªö}p&òûl¶éPk3\u0000M}£ûüy\b÷it¾òåp8îuk\u0093éðg\u001aåqb©àè^;ÜNY\u0087×Ö¸\u0089ÅgC8ÁÌO\u00adÌzJ!ÈüV±ÓWQ4ßÞ]³Ú\u007fX<æÿd\u0096\u0000M}£ûüy\b÷it¾òåp8îuk\u0093éðg\u001fåubªàð/YR·ÔèV\u001cØ}[ªÝñ_,ÁaD\u0087ÆäH\u0014ÊeM«ÏÿÎÓ³\u001d5Y·Ø9Ùº\n<L¾\u0092 Ï¥\u0014'M©\u0088+\u0086¬\u0007.I\u0090\u008a\u0012ù\u00973\u0019`\u009b¿\u001d÷\u009e4\u00002\u0082°\u0004á\u00896\u000bm\u008d°\u000fíð\u000brhô½vÞøÿ}\u0015ÿNa¶ãÛd\bæWh\u0096êÇo%ÑBS¾ÕÃV\tØYµ\u0005ÈëN´Ì@B!ÁöG\u00adÅp[=ÞÛ\\¸ÒHP9×÷U£ëTi\u0001ìÄb\u0088àKf\u0012\u0000A}²ûôy\n÷gt¼òåp î^k³éàg?ånb¿àÝ^:ðC\u008d°\u000bö\u0089\b\u0007e\u0084¾\u0002ç\u0080\"\u001e\\\u009b±\u0019â\u0097=\u0015l\u0092½\u0010ß®8,g©\u0096'Ã¥\n#^ ¤>Ç¼\u001f:F·\u00955Ø³\u00111H\u0000A}²ûôy\n÷gt¼òåp î^k³éàg?ånb¿àÝ^:ÜsY\u0087×ÖU\u0010ÓAP\u0089ÎÉ\u0000A}²ûôy\n÷gt¼òåp î]k·éðg?åyb\u008càõ^;ÜW\u0000A}²ûôy\n÷gt¼òåp îFk³éçg\"åUb¿àø^7ÜAY´×ÍU\u0003Ó_\u0000A}²ûôy\n÷gt¼òåp î^k³éàg?ånb¿àÝ^:ÜiY\u008f×ÔU\n§nÚ¿\\îÞ-PyÓ½Uú\u0000^}\u009eûày\u001d÷Tt®ò¢p\u0013î;k\u008eéðgr\u0000s}§ûðy\u0007÷lt\u0089òàp'îsk¹éØg?åkb®àù^0ÜEY\u0090\u0000s}§ûðy\u0007÷lt\u009còåp*îuk½éÄg:åyb£àþ^?ÜCY\u0089×èU\u000fÓ[P\u009eÎÉL\u0000ÊUG\u0080\u0000s}§ûðy\u0007÷lt\u008eòåp=î`k¾éõg/åTb³àï^*ÜEY\u008c×ÁU\u0014EY8\u0099¾Î<9²R1¢·Û5\u0015«Y.¯¬Å\"\u0006 R'\u0096¥Í\u001b\f\u0099r\u001c¹\u0092è\u001aÐg\u0010áGc°íÛn4è_j·ôÒq\bóA}\u0084ÿÝ\u0000g}§ûðy\u0015÷at°òé¼ùÁ9GnÅ\u008cKïÈ$NwÁ\u0010¼Ð:\u0087¸k6\u0010µÓ3\u009e±p/\u0003\u0000g}§ûðy\u0005÷zt¯òíp:îyk¤éñg\u001få|Ñz¬¢*Á¨<&\u007f¥¼#ð¡\u001c?g\u0000i}±ûÆy'÷ft¤òép<\u0000i}±ûÍy(÷kt¯òâp:îyk¤éýg,å}b¾àÝ^:\u0000g}§ûðy\u0007÷xtºòÀp!îfk»éúg\u0014åjbµàý^:ÜCY\u0083××U\u0012ÓeP\u008bÎÂL\u000fÊWG\u0097ÅÆ\u0000r}§ûãy/÷{t¾òép<îQk¢éäg\u001aåwb¬àõ^0ÜbY\u0090×ËU\u0007ÓLP\u0089ÎÍL\u001dÊDG ÅÑC\u0015Á]>\u0093¼Ê:\u001b¸2Íý°$6~´«:ç¹+?w½²#ý¦($]ª®(à¯\u001e-{\u0093 \u0011Á\u0094\u0004\u001an\u0098\u009c\u001eÏ\u009d\u0003\u0003@\u0081\u0085\u0007Ù\u008a\t\bH\u008e¬\fÕó\u0011qQ÷\u009fu¾ûï~>Rf/¦©ñ+\u0006¥y&» Á\" ¼g9º»û5\u0014·v0¶²ð\f*\u008eO\u000b\u008a\u0085Æ\u0007\u0006\u0081]\u0002\u0084\u009cß\u001e\"\u0098T\u0015\u0080\u0097Æ\u0011\u0016\u0093^l\u009eîùh\u001eê5db\u008aí÷)qxó«}õþ&x{ú²dëá\u0018ceí\u0089oöè4jNÔ¯VÈÓ\u0015]Tß»YÙÚ\u0019D_Æ\u0085@ÀÍ\u0005OIÉ\u0089KÒ´\u000b6P\u0000g}§ûðy\b÷it¾òåp8îuk\u0093éðg\u001båyb³àò^\u0017ÜMY\u0083×ÃU\u0003Ó}P\u0098ÎÅWó*'¬p.\u0088 é#>¥e'¸¹õ<\u0013¾p0\u0093²î5?·r\tª\u008bì\u000e\u000b\u0080W\u0002\u0092\u0084Í\u0007\u0004\u0099I\u001b\u009c\u0000g}§ûðy\b÷it¾òåp8îuk\u0093éðg\u001få{bµàò^\u000bÜRY\u008b".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 2053);
        f797 = cArr;
        f799 = -2864473968669000254L;
    }

    public bj(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private static boolean m5431(AppLovinAd appLovinAd) {
        f796 = (f798 + 85) % 128;
        boolean zIsVideoAd = appLovinAd.isVideoAd();
        int i10 = f798 + 3;
        f796 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 88 / 0;
        }
        return zIsVideoAd;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0025, code lost:
    
        if (r3.equals(com.applovin.sdk.AppLovinAdType.INCENTIVIZED) != false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
    
        com.ironsource.adqualitysdk.sdk.i.bj.f798 = (com.ironsource.adqualitysdk.sdk.i.bj.f796 + 59) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0030, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001c, code lost:
    
        if (r3.equals(com.applovin.sdk.AppLovinAdType.INCENTIVIZED) != false) goto L11;
     */
    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean m5432(com.applovin.sdk.AppLovinAd r3) {
        /*
            r0 = 0
            if (r3 == 0) goto L31
            int r1 = com.ironsource.adqualitysdk.sdk.i.bj.f798
            int r1 = r1 + 37
            int r2 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.bj.f796 = r2
            int r1 = r1 % 2
            com.applovin.sdk.AppLovinAdType r3 = r3.getType()
            if (r1 == 0) goto L1f
            com.applovin.sdk.AppLovinAdType r1 = com.applovin.sdk.AppLovinAdType.INCENTIVIZED
            boolean r3 = r3.equals(r1)
            r1 = 83
            int r1 = r1 / r0
            if (r3 == 0) goto L31
            goto L27
        L1f:
            com.applovin.sdk.AppLovinAdType r1 = com.applovin.sdk.AppLovinAdType.INCENTIVIZED
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L31
        L27:
            int r3 = com.ironsource.adqualitysdk.sdk.i.bj.f796
            int r3 = r3 + 59
            int r3 = r3 % 128
            com.ironsource.adqualitysdk.sdk.i.bj.f798 = r3
            r3 = 1
            return r3
        L31:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bj.m5432(com.applovin.sdk.AppLovinAd):boolean");
    }

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private static boolean m5433(AppLovinAd appLovinAd) {
        if (appLovinAd == null) {
            return false;
        }
        f798 = (f796 + 63) % 128;
        if (m5436(appLovinAd) != AppLovinAdSize.BANNER) {
            f796 = (f798 + 61) % 128;
            if (m5436(appLovinAd) != AppLovinAdSize.LEADER && m5436(appLovinAd) != AppLovinAdSize.MREC) {
                return false;
            }
        }
        f798 = (f796 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE) % 128;
        return true;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    static /* synthetic */ boolean m5434(AppLovinAd appLovinAd) {
        f798 = (f796 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE) % 128;
        boolean zM5432 = m5432(appLovinAd);
        int i10 = f796 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f798 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 5 / 0;
        }
        return zM5432;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static AppLovinAdType m5435(AppLovinAd appLovinAd) {
        f796 = (f798 + 21) % 128;
        AppLovinAdType type = appLovinAd.getType();
        f798 = (f796 + 83) % 128;
        return type;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static AppLovinAdSize m5436(AppLovinAd appLovinAd) {
        int i10 = f796 + 53;
        f798 = i10 % 128;
        int i11 = i10 % 2;
        AppLovinAdSize size = appLovinAd.getSize();
        if (i11 == 0) {
            int i12 = 89 / 0;
        }
        return size;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static String m5437(AppLovinAd appLovinAd) {
        f796 = (f798 + 89) % 128;
        String zoneId = appLovinAd.getZoneId();
        int i10 = f798 + 33;
        f796 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 72 / 0;
        }
        return zoneId;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static long m5438(AppLovinAd appLovinAd) {
        f796 = (f798 + 83) % 128;
        long adIdNumber = appLovinAd.getAdIdNumber();
        f796 = (f798 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE) % 128;
        return adIdNumber;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ Uri m5439(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        int i10 = f796 + 35;
        f798 = i10 % 128;
        if (i10 % 2 != 0) {
            return m5453(appLovinNativeAdImpl);
        }
        m5453(appLovinNativeAdImpl);
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ void m5448(AppLovinBroadcastManager appLovinBroadcastManager, AppLovinBroadcastManager.Receiver receiver) {
        f798 = (f796 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
        m5456(appLovinBroadcastManager, receiver);
        int i10 = f798 + 89;
        f796 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 62 / 0;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ long m5452(AppLovinAd appLovinAd) {
        long jM5438;
        int i10 = f796 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE;
        f798 = i10 % 128;
        if (i10 % 2 == 0) {
            jM5438 = m5438(appLovinAd);
            int i11 = 28 / 0;
        } else {
            jM5438 = m5438(appLovinAd);
        }
        f798 = (f796 + 105) % 128;
        return jM5438;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ AdViewController m5457(AppLovinAdView appLovinAdView) {
        f798 = (f796 + 3) % 128;
        AdViewController adViewControllerM5446 = m5446(appLovinAdView);
        f796 = (f798 + 51) % 128;
        return adViewControllerM5446;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ Uri m5465(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        int i10 = f796 + 101;
        f798 = i10 % 128;
        int i11 = i10 % 2;
        Uri uriM5445 = m5445(appLovinNativeAdImpl);
        if (i11 == 0) {
            int i12 = 12 / 0;
        }
        return uriM5445;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ AppLovinAdSize m5441(AppLovinAd appLovinAd) {
        int i10 = f796 + 15;
        f798 = i10 % 128;
        if (i10 % 2 != 0) {
            return m5436(appLovinAd);
        }
        m5436(appLovinAd);
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ boolean m5451(AppLovinAd appLovinAd) {
        int i10 = f796 + 53;
        f798 = i10 % 128;
        if (i10 % 2 == 0) {
            m5431(appLovinAd);
            throw null;
        }
        boolean zM5431 = m5431(appLovinAd);
        int i11 = f796 + 83;
        f798 = i11 % 128;
        if (i11 % 2 != 0) {
            return zM5431;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ Bundle m5454(CommunicatorMessageImpl communicatorMessageImpl) {
        int i10 = f798 + 5;
        f796 = i10 % 128;
        if (i10 % 2 != 0) {
            m5440(communicatorMessageImpl);
            throw null;
        }
        Bundle bundleM5440 = m5440(communicatorMessageImpl);
        int i11 = f798 + 1;
        f796 = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 29 / 0;
        }
        return bundleM5440;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ AppLovinAdType m5458(AppLovinAd appLovinAd) {
        f798 = (f796 + 37) % 128;
        AppLovinAdType appLovinAdTypeM5435 = m5435(appLovinAd);
        f796 = (f798 + 61) % 128;
        return appLovinAdTypeM5435;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ AppLovinBroadcastManager m5466(Context context) {
        int i10 = f796 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f798 = i10 % 128;
        if (i10 % 2 == 0) {
            m5455(context);
            throw null;
        }
        AppLovinBroadcastManager appLovinBroadcastManagerM5455 = m5455(context);
        f798 = (f796 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        return appLovinBroadcastManagerM5455;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ String m5442(MaxAd maxAd) {
        f796 = (f798 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        String strM5459 = m5459(maxAd);
        int i10 = f796 + 89;
        f798 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 47 / 0;
        }
        return strM5459;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static void m5447(AppLovinInterstitialAdDialog appLovinInterstitialAdDialog, AppLovinAdClickListener appLovinAdClickListener) {
        f796 = (f798 + 21) % 128;
        appLovinInterstitialAdDialog.setAdClickListener(appLovinAdClickListener);
        f798 = (f796 + 79) % 128;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ void m5462(AppLovinInterstitialAdDialog appLovinInterstitialAdDialog, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        f796 = (f798 + 93) % 128;
        m5444(appLovinInterstitialAdDialog, appLovinAdVideoPlaybackListener);
        f796 = (f798 + 75) % 128;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ String m5468(AppLovinAd appLovinAd) {
        int i10 = f796 + 33;
        f798 = i10 % 128;
        int i11 = i10 % 2;
        String strM5437 = m5437(appLovinAd);
        if (i11 == 0) {
            int i12 = 76 / 0;
        }
        return strM5437;
    }

    /* JADX WARN: Removed duplicated region for block: B:164:0x0844  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x09cd A[PHI: r4
      0x09cd: PHI (r4v3 char) = (r4v1 char), (r4v0 char) binds: [B:223:0x0b1f, B:196:0x09cb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x046a  */
    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Class mo5351(java.lang.String r21) {
        /*
            Method dump skipped, instruction units count: 3798
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bj.mo5351(java.lang.String):java.lang.Class");
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ void m5443(AdViewController adViewController, AppLovinAdDisplayListener appLovinAdDisplayListener) {
        int i10 = f798 + 9;
        f796 = i10 % 128;
        int i11 = i10 % 2;
        m5461(adViewController, appLovinAdDisplayListener);
        if (i11 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static AdViewController m5446(AppLovinAdView appLovinAdView) {
        int i10 = f798 + 3;
        f796 = i10 % 128;
        if (i10 % 2 != 0) {
            appLovinAdView.getAdViewController();
            throw null;
        }
        AdViewController adViewController = appLovinAdView.getAdViewController();
        int i11 = f796 + 3;
        f798 = i11 % 128;
        if (i11 % 2 != 0) {
            return adViewController;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ void m5463(AppLovinNativeAdImpl appLovinNativeAdImpl, AppLovinNativeAdEventListener appLovinNativeAdEventListener) {
        f796 = (f798 + 81) % 128;
        m5450(appLovinNativeAdImpl, appLovinNativeAdEventListener);
        f798 = (f796 + 43) % 128;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ void m5469(AppLovinInterstitialAdDialog appLovinInterstitialAdDialog, AppLovinAdClickListener appLovinAdClickListener) {
        int i10 = f796 + 7;
        f798 = i10 % 128;
        int i11 = i10 % 2;
        m5447(appLovinInterstitialAdDialog, appLovinAdClickListener);
        if (i11 == 0) {
            int i12 = 93 / 0;
        }
        f798 = (f796 + 93) % 128;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static void m5444(AppLovinInterstitialAdDialog appLovinInterstitialAdDialog, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        f796 = (f798 + 85) % 128;
        appLovinInterstitialAdDialog.setAdVideoPlaybackListener(appLovinAdVideoPlaybackListener);
        f796 = (f798 + 67) % 128;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static void m5449(AppLovinBroadcastManager appLovinBroadcastManager, AppLovinBroadcastManager.Receiver receiver, IntentFilter intentFilter) {
        int i10 = f796 + 83;
        f798 = i10 % 128;
        int i11 = i10 % 2;
        a0.a();
        if (i11 == 0) {
            int i12 = 60 / 0;
        }
        f798 = (f796 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) % 128;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ void m5464(bj bjVar, Context context, String str, String str2) {
        f798 = (f796 + 1) % 128;
        bjVar.m5460(context, str, str2);
        f796 = (f798 + 85) % 128;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ void m5470(AppLovinBroadcastManager appLovinBroadcastManager, AppLovinBroadcastManager.Receiver receiver, IntentFilter intentFilter) {
        int i10 = f796 + 5;
        f798 = i10 % 128;
        int i11 = i10 % 2;
        m5449(appLovinBroadcastManager, receiver, intentFilter);
        if (i11 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static Bundle m5440(CommunicatorMessageImpl communicatorMessageImpl) {
        int i10 = f798 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
        f796 = i10 % 128;
        if (i10 % 2 == 0) {
            return communicatorMessageImpl.getMessageData();
        }
        communicatorMessageImpl.getMessageData();
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static void m5450(AppLovinNativeAdImpl appLovinNativeAdImpl, AppLovinNativeAdEventListener appLovinNativeAdEventListener) {
        f796 = (f798 + 103) % 128;
        appLovinNativeAdImpl.setEventListener(appLovinNativeAdEventListener);
        f798 = (f796 + 55) % 128;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ boolean m5471(bj bjVar, AppLovinAd appLovinAd) {
        f798 = (f796 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE) % 128;
        boolean zM5433 = m5433(appLovinAd);
        int i10 = f796 + 15;
        f798 = i10 % 128;
        if (i10 % 2 != 0) {
            return zM5433;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﾇ */
    final Map<String, bg.e> mo5353() {
        HashMap map = new HashMap();
        map.put(m5467(1663 - (Process.myPid() >> 22), (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), TextUtils.getTrimmedLength("") + 18).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.4
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                bj.m5469((AppLovinInterstitialAdDialog) list.get(0), (AppLovinAdClickListener) list.get(1));
                return null;
            }
        });
        map.put(m5467((ViewConfiguration.getScrollDefaultDelay() >> 16) + 1681, (char) (ViewConfiguration.getEdgeSlop() >> 16), 26 - KeyEvent.getDeadChar(0, 0)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.15
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                bj.m5462((AppLovinInterstitialAdDialog) list.get(0), (AppLovinAdVideoPlaybackListener) list.get(1));
                return null;
            }
        });
        map.put(m5467((ViewConfiguration.getScrollBarSize() >> 8) + 1707, (char) (ViewConfiguration.getWindowTouchSlop() >> 8), ExpandableListView.getPackedPositionChild(0L) + 21).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.11
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                bj.m5443((AdViewController) list.get(0), (AppLovinAdDisplayListener) list.get(1));
                return null;
            }
        });
        map.put(m5467(1727 - (ViewConfiguration.getFadingEdgeLength() >> 16), (char) ((KeyEvent.getMaxKeyCode() >> 16) + 17726), 19 - TextUtils.getOffsetAfter("", 0)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.16
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bj.m5457((AppLovinAdView) list.get(0));
            }
        });
        map.put(m5467((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 1746, (char) (6839 - (Process.myTid() >> 22)), View.MeasureSpec.getSize(0) + 13).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.20
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return Long.valueOf(bj.m5452((AppLovinAd) list.get(0)));
            }
        });
        map.put(m5467(((Process.getThreadPriority(0) + 20) >> 6) + 1759, (char) (ViewConfiguration.getLongPressTimeout() >> 16), TextUtils.indexOf((CharSequence) "", '0', 0) + 8).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.18
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bj.m5441((AppLovinAd) list.get(0));
            }
        });
        map.put(m5467(1766 - KeyEvent.normalizeMetaState(0), (char) (TextUtils.getOffsetBefore("", 0) + 48286), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 7).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.19
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bj.m5458((AppLovinAd) list.get(0));
            }
        });
        map.put(m5467(1773 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (char) (49528 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), 9 - (ViewConfiguration.getScrollDefaultDelay() >> 16)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.17
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bj.m5468((AppLovinAd) list.get(0));
            }
        });
        map.put(m5467(1783 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (char) KeyEvent.getDeadChar(0, 0), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 13).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.21
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bj.m5442((MaxAd) list.get(0));
            }
        });
        map.put(m5467(View.resolveSizeAndState(0, 0, 0) + 1795, (char) (53523 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)), 10 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.1
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return Boolean.valueOf(bj.m5451((AppLovinAd) list.get(0)));
            }
        });
        map.put(m5467((ViewConfiguration.getDoubleTapTimeout() >> 16) + 1804, (char) (TextUtils.lastIndexOf("", '0', 0) + 1), Color.rgb(0, 0, 0) + 16777224).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.3
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return Boolean.valueOf(bj.m5471(bj.this, (AppLovinAd) list.get(0)));
            }
        });
        map.put(m5467(TextUtils.getCapsMode("", 0, 0) + 1812, (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), 15 - MotionEvent.axisFromString("")).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.2
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return Boolean.valueOf(bj.m5434((AppLovinAd) list.get(0)));
            }
        });
        map.put(m5467(KeyEvent.keyCodeFromString("") + 1828, (char) Gravity.getAbsoluteGravity(0, 0), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 27).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.5
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bj.m5466((Context) list.get(0));
            }
        });
        map.put(m5467(KeyEvent.normalizeMetaState(0) + 1855, (char) TextUtils.getOffsetBefore("", 0), 33 - Color.blue(0)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.6
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                bj.m5470((AppLovinBroadcastManager) list.get(0), (AppLovinBroadcastManager.Receiver) list.get(1), (IntentFilter) list.get(2));
                return null;
            }
        });
        map.put(m5467(1888 - Color.red(0), (char) (52616 - Color.alpha(0)), 35 - KeyEvent.keyCodeFromString("")).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.7
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                bj.m5448((AppLovinBroadcastManager) list.get(0), (AppLovinBroadcastManager.Receiver) list.get(1));
                return null;
            }
        });
        map.put(m5467((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 1922, (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 20994), TextUtils.indexOf((CharSequence) "", '0', 0) + 35).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.10
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bj.m5454((AppLovinCommunicatorMessage) list.get(0));
            }
        });
        map.put(m5467(1957 - View.MeasureSpec.getSize(0), (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 35486), TextUtils.lastIndexOf("", '0', 0) + 32).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.9
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                bj.m5464(bj.this, (Context) list.get(0), (String) list.get(1), (String) list.get(2));
                return null;
            }
        });
        map.put(m5467(1988 - TextUtils.getTrimmedLength(""), (char) ExpandableListView.getPackedPositionType(0L), Color.alpha(0) + 23).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.8
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bj.m5439((AppLovinNativeAdImpl) list.get(0));
            }
        });
        map.put(m5467((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 2011, (char) (22400 - TextUtils.indexOf("", "", 0, 0)), 23 - ExpandableListView.getPackedPositionChild(0L)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.14
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                bj.m5463((AppLovinNativeAdImpl) list.get(0), (AppLovinNativeAdEventListener) list.get(1));
                return null;
            }
        });
        map.put(m5467(2034 - Process.getGidForName(""), (char) (ViewConfiguration.getTouchSlop() >> 8), 18 - Color.argb(0, 0, 0, 0)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.13
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bj.m5465((AppLovinNativeAdImpl) list.get(0));
            }
        });
        f798 = (f796 + 95) % 128;
        return map;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static Uri m5445(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        int i10 = f796 + 25;
        f798 = i10 % 128;
        if (i10 % 2 == 0) {
            appLovinNativeAdImpl.getIconUri();
            throw null;
        }
        Uri iconUri = appLovinNativeAdImpl.getIconUri();
        f798 = (f796 + 85) % 128;
        return iconUri;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m5467(int i10, char c10, int i11) {
        String str;
        synchronized (d.f1646) {
            try {
                char[] cArr = new char[i11];
                d.f1647 = 0;
                while (true) {
                    int i12 = d.f1647;
                    if (i12 < i11) {
                        cArr[i12] = (char) ((((long) f797[i10 + i12]) ^ (((long) i12) * f799)) ^ ((long) c10));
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
    private static void m5461(AdViewController adViewController, AppLovinAdDisplayListener appLovinAdDisplayListener) {
        int i10 = f796 + 103;
        f798 = i10 % 128;
        int i11 = i10 % 2;
        adViewController.setAdDisplayListener(appLovinAdDisplayListener);
        if (i11 == 0) {
            int i12 = 0 / 0;
        }
        f796 = (f798 + 55) % 128;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m5459(MaxAd maxAd) {
        f796 = (f798 + 43) % 128;
        String creativeId = maxAd.getCreativeId();
        f796 = (f798 + 15) % 128;
        return creativeId;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private void m5460(Context context, final String str, String str2) {
        AppLovinCommunicator.getInstance(context).subscribe(new AppLovinCommunicatorSubscriber() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.12
            @Override // com.applovin.communicator.AppLovinCommunicatorEntity
            public final String getCommunicatorId() {
                return str;
            }

            @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
            public final void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
            }
        }, str2);
        f796 = (f798 + 97) % 128;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    public final String mo5352() {
        f796 = (f798 + 11) % 128;
        try {
            try {
                String str = (String) AppLovinSdk.class.getDeclaredField(m5467(1643 - ((byte) KeyEvent.getModifierMetaStateMask()), (char) (42808 - View.combineMeasuredStates(0, 0)), KeyEvent.keyCodeFromString("") + 7).intern()).get(null);
                int i10 = f796 + 5;
                f798 = i10 % 128;
                if (i10 % 2 != 0) {
                    return str;
                }
                throw null;
            } catch (Exception unused) {
                return null;
            }
        } catch (Exception unused2) {
            return hs.m6907().m6910().m6977(AppLovinSdk.class, m5467(1651 - View.MeasureSpec.getMode(0), (char) (1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), 12 - View.combineMeasuredStates(0, 0)).intern());
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static AppLovinBroadcastManager m5455(Context context) {
        int i10 = f798 + 109;
        f796 = i10 % 128;
        int i11 = i10 % 2;
        AppLovinBroadcastManager appLovinBroadcastManager = AppLovinBroadcastManager.getInstance(context);
        if (i11 != 0) {
            int i12 = 57 / 0;
        }
        return appLovinBroadcastManager;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static void m5456(AppLovinBroadcastManager appLovinBroadcastManager, AppLovinBroadcastManager.Receiver receiver) {
        int i10 = f796 + 43;
        f798 = i10 % 128;
        int i11 = i10 % 2;
        a0.a();
        if (i11 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static Uri m5453(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        f796 = (f798 + 99) % 128;
        Uri mainImageUri = appLovinNativeAdImpl.getMainImageUri();
        f796 = (f798 + 111) % 128;
        return mainImageUri;
    }
}
