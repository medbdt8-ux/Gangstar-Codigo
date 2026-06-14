package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.net.http.SslError;
import android.os.Message;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.ClientCertRequest;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ExpandableListView;
import androidx.annotation.RequiresApi;
import com.ironsource.adqualitysdk.sdk.i.bb;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.EventTypeExtended;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class hk extends WebViewClient implements bb.e, ck {

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f2323 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static long f2324;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f2325;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char[] f2326;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private WebViewClient f2327;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private WebViewClient f2328;

    static {
        char[] cArr = new char[IronSourceError.ERROR_RV_LOAD_FAIL_WRONG_AUCTION_ID];
        ByteBuffer.wrap("\u0000W\u009cð9HÕér=\u000e\u008c«\tHPäÄ\u0081T\u001d·º\tV\u0088óÕ\u0090C,ØÉ?e\u0097\u0002\u001b\u009f{;ËØK\u0000E\u009cç9XÕÐr&\u000eÉ«\u0017H}ä\u0088\u0081P\u001d\u0086º\u0005V°óø\u0090U,ÏÉ5e\u008b\u0002\u001f\u009f};\u0084ØJt¦\u0011\f\u00ad\u008dJáçF\u0083ø :¼\u0084Y\u0004öy\u0092É/QË¯h\n\u0004\u0086¡å>RÚÜw)\u0013¹°\u001bMiéû\u0086\u0019\"³¿)[\u009cø¬\u0000E\u009cç9XÕÐr&\u000eÉ«\u0017H}ä\u0088\u0081P\u001d\u009dº\u0015V\u0095óö\u0090O,ÕÉ\u0013e\u0089\u0002\u0013\u009fj;ÊØMtî\u0011\u0010\u00ad\u0090JâçW\u0083Û (¼®Y\u0000ön\u0092Ò/GË£h;\u0004\u0091¡Ü>lÚßw\u0004\u0013²°\u0013Mcéõ\u0086_\"¡¿s[\u0085ø÷\u0095v1\u0086\u0000E\u009cç9XÕÐr&\u000eÉ«\u0017H}ä\u0088\u0081P\u001d\u0086º\u0005V°óø\u0090U,ÏÉ5e\u008b\u0002\u001f\u009f};\u0084ØJt¦\u0011\f\u00ad\u008dJáçF\u0083ø :¼\u0084Y\u0004öy\u0092É/QË¯h\n\u0004\u0086¡å>RÚÜw)\u0013¹°\u001bMiéû\u0086\u0019\"´¿>[\u0081øð\u0095\u007f1ÜÎ0jð\u0000E\u009cç9XÕÐr&\u000eÉ«\u0017H}ä\u0088\u0081P\u001d\u009dº\u0015V\u0095óö\u0090O,ÕÉ\u0013e\u0089\u0002\u0013\u009fj;ÊØMtî\u0011\u0010\u00ad\u0090JâçW\u0083Û (¼®Y\u0000ön\u0092Ò/GË£h;\u0004\u0091¡Ü>lÚßw\u0004\u0013²°\u0013Mcéõ\u0086_\"¡¿s[\u0082øà\u0095k1ÚÎ!jª\u0007\u001a¤*\u0000E\u009cç9XÕÐr&\u000eÉ«\u0017H}ä\u0088\u0081P\u001d\u0086º\u0005V°óø\u0090U,ÏÉ5e\u008b\u0002\u001f\u009f};\u0084ØVt \u00113\u00ad\u0099JêçG\u0083ä 8¼\u0080Y\u0004ö\u007f\u0092Å/Q\u0000E\u009cç9XÕÐr&\u000eÉ«\u0017H}ä\u0088\u0081P\u001d\u0086º\u0005V°óø\u0090U,ÏÉ5e\u008b\u0002\u001f\u009f};\u0084ØVt \u00113\u00ad\u0099JêçG\u0083ñ %¼\u008fY\u001föx\u0092È/PË®\u0000E\u009cç9XÕÐr&\u000eÉ«\u0017H}ä\u0088\u0081P\u001d\u0086º\u0005V°óø\u0090U,ÏÉ5e\u008b\u0002\u001f\u009f};\u0084ØVt \u0011/\u00ad\u0097JìçF\u0083å )¼\u0092Y\u0019ö~\u0092Ò/VË¯\u0005Ä\u0099f<ÙÐQw§\u000bH®\u0096Müá\t\u0084Ñ\u0018\u0007¿\u0084S1öy\u0095Ô)NÌ´`\n\u0007\u009e\u009aü>\u0005ÝËq'\u0014\u008d¨\fO`âÇ\u0086\u007f%£¹\u0014\\\u0092óø\u0097B*ÑÎ;mª\u0001'¤m;îßGr¬\u0016/µ\u0087\u0000E\u009cç9XÕÐr&\u000eÉ«\u0017H}ä\u0088\u0081P\u001d\u0086º\u0005V°óø\u0090U,ÏÉ5e\u008b\u0002\u001f\u009f};\u0084ØVt \u00117\u00ad\u0097Jâço\u0083Ö \"¼\u0098Y$ön\u0092Ä/\\Ë¸h:\u0004\u0097¡ý>m\u0000E\u009cç9XÕÐr&\u000eÉ«\u0017H}ä\u0088\u0081P\u001d\u0086º\u0005V°óø\u0090U,ÏÉ5e\u008b\u0002\u001f\u009f};\u0084ØVt \u00111\u00ad\u009dJîçG\u0083Þ :¼\u0084Y\u0012öN\u0092Ò/GË¥h-\u0000E\u009cç9XÕÐr&\u000eÉ«\u0017H}ä\u0088\u0081P\u001d\u0086º\u0005V°óø\u0090U,ÏÉ5e\u008b\u0002\u001f\u009f};\u0084ØVt \u0011%\u00ad\u0097JÿçO\u0083å )¼\u0092Y\u0003öi\u0092Í/\\Ë¹h,\u0004\u009d¡æ>p\\5À\u0097e(\u0089 .VR¹÷g\u0014\r¸øÝ\"AÌæQ\nã¯\u0093Ì;p\u0099\u0095E9æ^\u007fÃ\u001dg¹\u0084 (ÍM`ñá\u0016\u0092»<0ú¬X\tçåoB\u0099>v\u009b¨xÂÔ7±ï-9\u008aºf\u000fÃG ê\u001cpù\u008aU42 ¯Â\u000b;èâD\u001e!\u0089\u009d7zV×ü³|\u0010\u0096\u008c\bi ÆÇ¢v\u001fþû\u0010X\u00844\u0003\u0091_\u000eÒêxG\u0098#\u0010\u0080´\u0000E\u009cç9XÕÐr&\u000eÉ«\u0017H}ä\u0088\u0081P\u001d\u0086º\u0005V°óø\u0090U,ÏÉ5e\u008b\u0002\u001f\u009f};\u0084ØVt \u00111\u00ad\u009dJîçG\u0083Þ :¼\u0084Y\u0012öX\u0092Ó/YË\u008fh-\u0004\u0086¡æ>l\u0000E\u009cç9XÕÐr&\u000eÉ«\u0017H}ä\u0088\u0081P\u001d\u0086º\u0005V°óø\u0090U,ÏÉ5e\u008b\u0002\u001f\u009f};\u0084ØVt \u00111\u00ad\u009dJîçG\u0083Þ :¼\u0084Y\u0012öH\u0092Ì/\\Ë¯h1\u0004\u0080¡Ê>{ÚÁw<\u0013\u008f°\u0017Mvéé\u0086T\"µ¿/\u0000E\u009cç9XÕÐr&\u000eÉ«\u0017H}ä\u0088\u0081^\u001d³º\u000bV\u0090óø\u0090H,ÜÉpe\u008a\u0002\b\u009ff;ÃØPt \u0011C\u00ad\u0097Jãçp\u0083Ò /¼\u0084Y\u001fö}\u0092Å/QË\u0089h3\u0004\u009d¡ì>pÚÇw\u000b\u0013¸°\u0000MséÎ\u0086T\"·¿.[\u0095øö\u0095n\u0000E\u009cç9XÕÐr&\u000eÉ«\u0017H}ä\u0088\u0081P\u001d\u0086º\u0005V°óø\u0090U,ÏÉ5e\u008b\u0002\u001f\u009f};\u0084ØVt \u00111\u00ad\u009dJîçG\u0083Þ :¼\u0084Y\u0012öC\u0092Ô/AËºh\u001e\u0004\u0081¡ý>vÚáw-\u0013¬°\u0007Mbéï\u0086E\u0000E\u009cç9XÕÐr&\u000eÉ«\u0017H}ä\u0088\u0081P\u001d\u0086º\u0005V°óø\u0090U,ÏÉ5e\u008b\u0002\u001f\u009f};\u0084ØJt¦\u0011\f\u00ad\u008dJáçF\u0083ø :¼\u0084Y\u0004öy\u0092É/QË¯h\u0014\u0004\u0091¡ð>[ÚÅw-\u0013³°\u0006P\u001eÌ¼i\u0003\u0085\u008b\"}^\u0092ûL\u0018&´ÓÑ\u000bMÝê^\u0006ë££À\u000e|\u0094\u0099n5ÐRDÏ&kß\u0088\r$ûAmýÍ\u001a¾·\u0018Ó\u0082psìÖ\tH¦4Â°\u007f\u000b\u009bè8ATÙñ·n+\u008a\u009c\u0000E\u009cç9XÕÐr&\u000eÉ«\u0017H}ä\u0088\u0081P\u001d\u0086º\u0005V°óø\u0090U,ÏÉ5e\u008b\u0002\u001f\u009f};\u0084ØVt \u00110\u00ad\u009bJìçN\u0083Ò \u000f¼\u0089Y\u0017öe\u0092Ç/PË®ZhÆÊcu\u008fý(\u000bTäñ:\u0012P¾¥Û}G«à(\f\u009d©ÕÊxvâ\u0093\u0018?¦X2ÅPa©\u0082{.\u008dK\u001c÷°\u0010Ã½jÙóz\u0017æ©\u0003?¬jÈâu\u007f\u0091\u008e2\u001c^\u008bûÁdB\u0080ë-\u0000I\u0083ê+\u0000E\u009cç9XÕÐr&\u000eÉ«\u0017H}ä\u0088\u0081P\u001d\u0086º\u0005V°óø\u0090U,ÏÉ5e\u008b\u0002\u001f\u009f};\u0084ØVt \u00111\u00ad\u009dJîçG\u0083Þ :¼\u0084Y\u0012öC\u0092Ô/AËºh\u001a\u0004\u0086¡û>qÚÁ\u0000E\u009cç9XÕÐr&\u000eÉ«\u0017H}ä\u0088\u0081P\u001d\u0086º\u0005V°óø\u0090U,ÏÉ5e\u008b\u0002\u001f\u009f};\u0084ØVt \u00111\u00ad\u009dJãçF\u0083Ò >¼±Y\u0004öd\u0092Ã/PË¹h,\u0004³¡æ>pÚÖçT{ÃÞm2Û\u0095\u0015é»L=¯P\u0003þfjú¶]1±\u00ad\u0014ôw|Ëí.\u0014\u0082\u0095å%xUÜò?d\u0093\u0089\u0000g\u009cð9^Õër6\u000e¾«\u001bHqäþ\u0081T\u001d·º\u0010V¿óý\u0090O,ÞÉ>e\u0091".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, IronSourceError.ERROR_RV_LOAD_FAIL_WRONG_AUCTION_ID);
        f2326 = cArr;
        f2324 = -1539401425107706731L;
    }

    public hk(WebViewClient webViewClient, WebViewClient webViewClient2) {
        this.f2327 = webViewClient;
        this.f2328 = webViewClient2;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private Object m6845() {
        int i10 = f2325 + 61;
        f2323 = i10 % 128;
        if (i10 % 2 != 0) {
            return this.f2328;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0083 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean m6847(android.webkit.WebView r9, java.lang.String r10, boolean r11) {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.hk.m6847(android.webkit.WebView, java.lang.String, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean m6848() {
        /*
            r3 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.hk.f2325
            int r0 = r0 + 95
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.hk.f2323 = r1
            int r0 = r0 % 2
            r1 = 0
            if (r0 != 0) goto L15
            android.webkit.WebViewClient r0 = r3.f2327
            r2 = 57
            int r2 = r2 / r1
            if (r0 == 0) goto L36
            goto L19
        L15:
            android.webkit.WebViewClient r0 = r3.f2327
            if (r0 == 0) goto L36
        L19:
            android.webkit.WebViewClient r0 = r3.f2327
            java.lang.Class r0 = r0.getClass()
            java.lang.Class<android.webkit.WebViewClient> r2 = android.webkit.WebViewClient.class
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L36
            int r0 = com.ironsource.adqualitysdk.sdk.i.hk.f2325
            int r0 = r0 + 57
            int r2 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.hk.f2323 = r2
            int r0 = r0 % 2
            if (r0 != 0) goto L34
            return r1
        L34:
            r0 = 1
            return r0
        L36:
            int r0 = com.ironsource.adqualitysdk.sdk.i.hk.f2325
            int r0 = r0 + 103
            int r0 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.hk.f2323 = r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.hk.m6848():boolean");
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private WebViewClient m6850() {
        int i10 = (f2325 + 71) % 128;
        f2323 = i10;
        WebViewClient webViewClient = this.f2327;
        int i11 = i10 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE;
        f2325 = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 26 / 0;
        }
        return webViewClient;
    }

    @Override // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(WebView webView, String str, boolean z10) {
        int i10 = f2323 + 5;
        f2325 = i10 % 128;
        try {
        } catch (Throwable th) {
            jz.m7384(m6846((-1) - Process.getGidForName(""), (char) (ViewConfiguration.getDoubleTapTimeout() >> 16), Color.argb(0, 0, 0, 0) + 22).intern(), m6846(522 - Color.green(0), (char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 12478), TextUtils.getOffsetBefore("", 0) + 43).intern(), th, false);
        }
        if (i10 % 2 != 0) {
            this.f2328.doUpdateVisitedHistory(webView, str, z10);
            throw null;
        }
        this.f2328.doUpdateVisitedHistory(webView, str, z10);
        WebViewClient webViewClient = this.f2327;
        if (webViewClient == null) {
            super.doUpdateVisitedHistory(webView, str, z10);
            int i11 = f2325 + 5;
            f2323 = i11 % 128;
            if (i11 % 2 == 0) {
                throw null;
            }
            return;
        }
        int i12 = f2323 + 93;
        f2325 = i12 % 128;
        if (i12 % 2 == 0) {
            webViewClient.doUpdateVisitedHistory(webView, str, z10);
        } else {
            webViewClient.doUpdateVisitedHistory(webView, str, z10);
            throw null;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onFormResubmission(WebView webView, Message message, Message message2) {
        f2323 = (f2325 + 31) % 128;
        try {
            this.f2328.onFormResubmission(webView, message, message2);
        } catch (Throwable th) {
            jz.m7384(m6846(TextUtils.getOffsetAfter("", 0), (char) (Process.myTid() >> 22), View.resolveSizeAndState(0, 0, 0) + 22).intern(), m6846(Color.blue(0) + 456, (char) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), (ViewConfiguration.getEdgeSlop() >> 16) + 39).intern(), th, false);
        }
        try {
            WebViewClient webViewClient = this.f2327;
            if (webViewClient == null) {
                super.onFormResubmission(webView, message, message2);
                return;
            }
            int i10 = f2323 + 105;
            f2325 = i10 % 128;
            if (i10 % 2 == 0) {
                webViewClient.onFormResubmission(webView, message, message2);
            } else {
                webViewClient.onFormResubmission(webView, message, message2);
                throw null;
            }
        } catch (Error e10) {
            jz.m7384(m6846((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (char) (ViewConfiguration.getScrollBarSize() >> 8), 22 - ((Process.getThreadPriority(0) + 20) >> 6)).intern(), m6846(TextUtils.lastIndexOf("", '0', 0, 0) + 496, (char) (23663 - TextUtils.lastIndexOf("", '0', 0)), 27 - Color.green(0)).intern(), e10, false);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        f2323 = (f2325 + 67) % 128;
        try {
            this.f2328.onLoadResource(webView, str);
        } catch (Throwable th) {
            jz.m7384(m6846(TextUtils.indexOf("", ""), (char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), 22 - ExpandableListView.getPackedPositionType(0L)).intern(), m6846((ViewConfiguration.getFadingEdgeLength() >> 16) + 303, (char) Gravity.getAbsoluteGravity(0, 0), TextUtils.indexOf("", "", 0, 0) + 35).intern(), th, false);
        }
        WebViewClient webViewClient = this.f2327;
        if (webViewClient == null) {
            super.onLoadResource(webView, str);
        } else {
            f2325 = (f2323 + 109) % 128;
            webViewClient.onLoadResource(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 23)
    public void onPageCommitVisible(WebView webView, String str) {
        f2325 = (f2323 + 63) % 128;
        try {
            this.f2328.onPageCommitVisible(webView, str);
            f2325 = (f2323 + 15) % 128;
        } catch (Throwable th) {
            jz.m7384(m6846(((byte) KeyEvent.getModifierMetaStateMask()) + 1, (char) TextUtils.getOffsetBefore("", 0), 22 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))).intern(), m6846(ExpandableListView.getPackedPositionType(0L) + 234, (char) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1), 34 - View.getDefaultSize(0, 0)).intern(), th, false);
        }
        WebViewClient webViewClient = this.f2327;
        if (webViewClient != null) {
            webViewClient.onPageCommitVisible(webView, str);
        } else {
            super.onPageCommitVisible(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        int i10 = f2325 + 37;
        f2323 = i10 % 128;
        try {
        } catch (Throwable th) {
            jz.m7384(m6846(1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (char) TextUtils.getCapsMode("", 0, 0), 21 - TextUtils.indexOf((CharSequence) "", '0')).intern(), m6846(269 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), (char) KeyEvent.keyCodeFromString(""), Process.getGidForName("") + 36).intern(), th, false);
        }
        if (i10 % 2 == 0) {
            this.f2328.onPageFinished(webView, str);
            throw null;
        }
        this.f2328.onPageFinished(webView, str);
        WebViewClient webViewClient = this.f2327;
        if (webViewClient == null) {
            super.onPageFinished(webView, str);
            return;
        }
        webViewClient.onPageFinished(webView, str);
        int i11 = f2323 + 45;
        f2325 = i11 % 128;
        if (i11 % 2 != 0) {
            throw null;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        f2325 = (f2323 + 61) % 128;
        try {
            this.f2328.onPageStarted(webView, str, bitmap);
        } catch (Throwable th) {
            jz.m7384(m6846(View.MeasureSpec.makeMeasureSpec(0, 0), (char) TextUtils.indexOf("", "", 0), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 22).intern(), m6846(234 - (KeyEvent.getMaxKeyCode() >> 16), (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16), 34 - View.getDefaultSize(0, 0)).intern(), th, false);
        }
        WebViewClient webViewClient = this.f2327;
        if (webViewClient != null) {
            webViewClient.onPageStarted(webView, str, bitmap);
            return;
        }
        super.onPageStarted(webView, str, bitmap);
        int i10 = f2323 + 97;
        f2325 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 11 / 0;
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x0022 -> B:24:0x0060). Please report as a decompilation issue!!! */
    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 21)
    public void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
        int i10 = f2323 + 39;
        f2325 = i10 % 128;
        try {
            if (i10 % 2 != 0) {
                this.f2328.onReceivedClientCertRequest(webView, clientCertRequest);
                int i11 = 19 / 0;
            } else {
                this.f2328.onReceivedClientCertRequest(webView, clientCertRequest);
            }
        } catch (Throwable th) {
            jz.m7384(m6846(Process.myTid() >> 22, (char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 1), TextUtils.getOffsetAfter("", 0) + 22).intern(), m6846(605 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (char) Color.alpha(0), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 47).intern(), th, false);
        }
        try {
            WebViewClient webViewClient = this.f2327;
            if (webViewClient != null) {
                webViewClient.onReceivedClientCertRequest(webView, clientCertRequest);
                return;
            }
            super.onReceivedClientCertRequest(webView, clientCertRequest);
            int i12 = f2323 + 27;
            f2325 = i12 % 128;
            if (i12 % 2 != 0) {
                throw null;
            }
        } catch (Throwable th2) {
            jz.m7384(m6846((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1, (char) View.resolveSizeAndState(0, 0, 0), 'F' - AndroidCharacter.getMirror('0')).intern(), m6846(652 - TextUtils.getCapsMode("", 0, 0), (char) Color.blue(0), Color.argb(0, 0, 0, 0) + 51).intern(), th2, false);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i10, String str, String str2) {
        int i11 = f2325 + 91;
        f2323 = i11 % 128;
        try {
        } catch (Throwable th) {
            jz.m7384(m6846(Drawable.resolveOpacity(0, 0), (char) ExpandableListView.getPackedPositionGroup(0L), KeyEvent.getDeadChar(0, 0) + 22).intern(), m6846(420 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 35).intern(), th, false);
        }
        if (i11 % 2 == 0) {
            this.f2328.onReceivedError(webView, i10, str, str2);
            throw null;
        }
        this.f2328.onReceivedError(webView, i10, str, str2);
        WebViewClient webViewClient = this.f2327;
        if (webViewClient != null) {
            f2325 = (f2323 + 7) % 128;
            webViewClient.onReceivedError(webView, i10, str, str2);
        } else {
            super.onReceivedError(webView, i10, str, str2);
            f2323 = (f2325 + 93) % 128;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        try {
            this.f2328.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
        } catch (Throwable th) {
            jz.m7384(m6846(ViewConfiguration.getJumpTapTimeout() >> 16, (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16), (ViewConfiguration.getDoubleTapTimeout() >> 16) + 22).intern(), m6846(703 - (ViewConfiguration.getScrollBarSize() >> 8), (char) Color.alpha(0), 45 - Process.getGidForName("")).intern(), th, false);
        }
        WebViewClient webViewClient = this.f2327;
        if (webViewClient == null) {
            super.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
            return;
        }
        f2325 = (f2323 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        webViewClient.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
        int i10 = f2323 + 3;
        f2325 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 23)
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        f2325 = (f2323 + 21) % 128;
        try {
            this.f2328.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            f2325 = (f2323 + 49) % 128;
        } catch (Throwable th) {
            jz.m7384(m6846(ViewConfiguration.getTapTimeout() >> 16, (char) ((-1) - ((byte) KeyEvent.getModifierMetaStateMask())), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 22).intern(), m6846((Process.myTid() >> 22) + EventTypeExtended.EVENT_TYPE_EXTENDED_AD_UNIT_PAID_VALUE, (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0)), 40 - (ViewConfiguration.getPressedStateDuration() >> 16)).intern(), th, false);
        }
        WebViewClient webViewClient = this.f2327;
        if (webViewClient == null) {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        } else {
            f2325 = (f2323 + 35) % 128;
            webViewClient.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
        try {
            this.f2328.onReceivedLoginRequest(webView, str, str2, str3);
            f2323 = (f2325 + 39) % 128;
        } catch (Throwable th) {
            jz.m7384(m6846((-1) - ExpandableListView.getPackedPositionChild(0L), (char) (ViewConfiguration.getTouchSlop() >> 8), 22 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)).intern(), m6846(867 - (ViewConfiguration.getScrollBarSize() >> 8), (char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 23085), 43 - (ViewConfiguration.getDoubleTapTimeout() >> 16)).intern(), th, false);
        }
        WebViewClient webViewClient = this.f2327;
        if (webViewClient == null) {
            super.onReceivedLoginRequest(webView, str, str2, str3);
        } else {
            f2325 = (f2323 + 75) % 128;
            webViewClient.onReceivedLoginRequest(webView, str, str2, str3);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        try {
            this.f2328.onReceivedSslError(webView, sslErrorHandler, sslError);
        } catch (Throwable th) {
            jz.m7384(m6846(KeyEvent.getMaxKeyCode() >> 16, (char) (ViewConfiguration.getTapTimeout() >> 16), 22 - Color.red(0)).intern(), m6846(565 - TextUtils.indexOf("", ""), (char) View.MeasureSpec.makeMeasureSpec(0, 0), ((Process.getThreadPriority(0) + 20) >> 6) + 39).intern(), th, false);
        }
        WebViewClient webViewClient = this.f2327;
        if (webViewClient != null) {
            f2323 = (f2325 + 47) % 128;
            webViewClient.onReceivedSslError(webView, sslErrorHandler, sslError);
            return;
        }
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        int i10 = f2325 + 55;
        f2323 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 26)
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        try {
            this.f2328.onRenderProcessGone(webView, renderProcessGoneDetail);
        } catch (Throwable th) {
            jz.m7384(m6846(KeyEvent.keyCodeFromString(""), (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16), Color.rgb(0, 0, 0) + 16777238).intern(), m6846(View.MeasureSpec.getMode(0) + 950, (char) ((-1) - ExpandableListView.getPackedPositionChild(0L)), 40 - TextUtils.getCapsMode("", 0, 0)).intern(), th, false);
        }
        WebViewClient webViewClient = this.f2327;
        if (webViewClient != null) {
            f2325 = (f2323 + 19) % 128;
            return webViewClient.onRenderProcessGone(webView, renderProcessGoneDetail);
        }
        int i10 = f2323 + 67;
        f2325 = i10 % 128;
        if (i10 % 2 == 0) {
            return true;
        }
        throw null;
    }

    @Override // android.webkit.WebViewClient
    public void onScaleChanged(WebView webView, float f10, float f11) {
        f2323 = (f2325 + 97) % 128;
        try {
            this.f2328.onScaleChanged(webView, f10, f11);
        } catch (Throwable th) {
            jz.m7384(m6846(TextUtils.indexOf("", "", 0), (char) ExpandableListView.getPackedPositionGroup(0L), (ViewConfiguration.getWindowTouchSlop() >> 8) + 22).intern(), m6846((ViewConfiguration.getFadingEdgeLength() >> 16) + 832, (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0)), 35 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)).intern(), th, false);
        }
        WebViewClient webViewClient = this.f2327;
        if (webViewClient != null) {
            f2325 = (f2323 + 13) % 128;
            webViewClient.onScaleChanged(webView, f10, f11);
            return;
        }
        super.onScaleChanged(webView, f10, f11);
        int i10 = f2325 + 61;
        f2323 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onTooManyRedirects(WebView webView, Message message, Message message2) {
        try {
            this.f2328.onTooManyRedirects(webView, message, message2);
            f2323 = (f2325 + 93) % 128;
        } catch (Throwable th) {
            jz.m7384(m6846(ViewConfiguration.getKeyRepeatDelay() >> 16, (char) View.MeasureSpec.makeMeasureSpec(0, 0), ((byte) KeyEvent.getModifierMetaStateMask()) + 23).intern(), m6846(ImageFormat.getBitsPerPixel(0) + 382, (char) ((-1) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), Color.green(0) + 39).intern(), th, false);
        }
        WebViewClient webViewClient = this.f2327;
        if (webViewClient == null) {
            super.onTooManyRedirects(webView, message, message2);
        } else {
            f2325 = (f2323 + 47) % 128;
            webViewClient.onTooManyRedirects(webView, message, message2);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
        int i10 = f2325 + 53;
        f2323 = i10 % 128;
        try {
        } catch (Throwable th) {
            jz.m7384(m6846(ViewConfiguration.getWindowTouchSlop() >> 8, (char) View.resolveSizeAndState(0, 0, 0), TextUtils.getOffsetAfter("", 0) + 22).intern(), m6846(791 - TextUtils.indexOf((CharSequence) "", '0'), (char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 20570), 40 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern(), th, false);
        }
        if (i10 % 2 == 0) {
            this.f2328.onUnhandledKeyEvent(webView, keyEvent);
            throw null;
        }
        this.f2328.onUnhandledKeyEvent(webView, keyEvent);
        WebViewClient webViewClient = this.f2327;
        if (webViewClient == null) {
            super.onUnhandledKeyEvent(webView, keyEvent);
            return;
        }
        int i11 = f2325 + 31;
        f2323 = i11 % 128;
        if (i11 % 2 != 0) {
            webViewClient.onUnhandledKeyEvent(webView, keyEvent);
        } else {
            webViewClient.onUnhandledKeyEvent(webView, keyEvent);
            int i12 = 70 / 0;
        }
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        try {
            this.f2328.shouldInterceptRequest(webView, str);
            f2323 = (f2325 + 5) % 128;
        } catch (Throwable th) {
            jz.m7384(m6846(ExpandableListView.getPackedPositionGroup(0L), (char) TextUtils.getTrimmedLength(""), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 22).intern(), m6846((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 338, (char) (TextUtils.indexOf("", "", 0, 0) + 1409), Color.rgb(0, 0, 0) + 16777259).intern(), th, false);
        }
        WebViewClient webViewClient = this.f2327;
        if (webViewClient == null) {
            return super.shouldInterceptRequest(webView, str);
        }
        int i10 = f2323 + 77;
        f2325 = i10 % 128;
        if (i10 % 2 == 0) {
            return webViewClient.shouldInterceptRequest(webView, str);
        }
        WebResourceResponse webResourceResponseShouldInterceptRequest = webViewClient.shouldInterceptRequest(webView, str);
        int i11 = 85 / 0;
        return webResourceResponseShouldInterceptRequest;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        try {
            this.f2328.shouldOverrideKeyEvent(webView, keyEvent);
        } catch (Throwable th) {
            jz.m7384(m6846(ViewConfiguration.getScrollBarSize() >> 8, (char) ExpandableListView.getPackedPositionGroup(0L), 22 - (ViewConfiguration.getTouchSlop() >> 8)).intern(), m6846(748 - ImageFormat.getBitsPerPixel(0), (char) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1), TextUtils.getCapsMode("", 0, 0) + 43).intern(), th, false);
        }
        WebViewClient webViewClient = this.f2327;
        if (webViewClient == null) {
            return super.shouldOverrideKeyEvent(webView, keyEvent);
        }
        f2323 = (f2325 + 33) % 128;
        boolean zShouldOverrideKeyEvent = webViewClient.shouldOverrideKeyEvent(webView, keyEvent);
        int i10 = f2325 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE;
        f2323 = i10 % 128;
        if (i10 % 2 != 0) {
            return zShouldOverrideKeyEvent;
        }
        throw null;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        int i10 = f2325 + 43;
        f2323 = i10 % 128;
        int i11 = i10 % 2;
        return m6847(webView, str, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0028, code lost:
    
        if (r12 == false) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    @androidx.annotation.RequiresApi(api = 24)
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean m6849(android.webkit.WebView r10, android.webkit.WebResourceRequest r11, boolean r12) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.hk.m6849(android.webkit.WebView, android.webkit.WebResourceRequest, boolean):boolean");
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 24)
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        int i10 = f2323 + 69;
        f2325 = i10 % 128;
        return m6849(webView, webResourceRequest, i10 % 2 != 0);
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 23)
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        f2325 = (f2323 + 7) % 128;
        try {
            this.f2328.onReceivedError(webView, webResourceRequest, webResourceError);
        } catch (Throwable th) {
            jz.m7384(m6846(ViewConfiguration.getMinimumFlingVelocity() >> 16, (char) TextUtils.getOffsetBefore("", 0), (ViewConfiguration.getScrollBarSize() >> 8) + 22).intern(), m6846(420 - View.combineMeasuredStates(0, 0), (char) Color.blue(0), 36 - TextUtils.getOffsetBefore("", 0)).intern(), th, false);
        }
        WebViewClient webViewClient = this.f2327;
        if (webViewClient != null) {
            webViewClient.onReceivedError(webView, webResourceRequest, webResourceError);
            return;
        }
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        int i10 = f2325 + 75;
        f2323 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 21)
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        try {
            this.f2328.shouldInterceptRequest(webView, webResourceRequest);
        } catch (Throwable th) {
            jz.m7384(m6846(TextUtils.indexOf((CharSequence) "", '0') + 1, (char) (KeyEvent.getMaxKeyCode() >> 16), 22 - (ViewConfiguration.getTapTimeout() >> 16)).intern(), m6846(Process.getGidForName("") + 339, (char) (1409 - (ViewConfiguration.getJumpTapTimeout() >> 16)), 42 - TextUtils.indexOf((CharSequence) "", '0')).intern(), th, false);
        }
        WebViewClient webViewClient = this.f2327;
        if (webViewClient != null) {
            int i10 = f2323 + 59;
            f2325 = i10 % 128;
            if (i10 % 2 == 0) {
                return webViewClient.shouldInterceptRequest(webView, webResourceRequest);
            }
            webViewClient.shouldInterceptRequest(webView, webResourceRequest);
            throw null;
        }
        WebResourceResponse webResourceResponseShouldInterceptRequest = super.shouldInterceptRequest(webView, webResourceRequest);
        int i11 = f2323 + 71;
        f2325 = i11 % 128;
        if (i11 % 2 == 0) {
            return webResourceResponseShouldInterceptRequest;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6846(int i10, char c10, int i11) {
        String str;
        synchronized (d.f1646) {
            try {
                char[] cArr = new char[i11];
                d.f1647 = 0;
                while (true) {
                    int i12 = d.f1647;
                    if (i12 < i11) {
                        cArr[i12] = (char) ((((long) f2326[i10 + i12]) ^ (((long) i12) * f2324)) ^ ((long) c10));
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x0073  */
    @Override // com.ironsource.adqualitysdk.sdk.i.ck
    /* JADX INFO: renamed from: ｋ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mo5407(java.lang.String r6, java.util.List<java.lang.Object> r7, com.ironsource.adqualitysdk.sdk.i.ch r8) {
        /*
            r5 = this;
            int r7 = com.ironsource.adqualitysdk.sdk.i.hk.f2325
            int r7 = r7 + 25
            int r7 = r7 % 128
            com.ironsource.adqualitysdk.sdk.i.hk.f2323 = r7
            int r7 = r6.hashCode()
            r8 = 368095040(0x15f0af40, float:9.7211724E-26)
            r0 = 48
            java.lang.String r1 = ""
            r2 = 1
            r3 = 0
            if (r7 == r8) goto L41
            r8 = 381550901(0x16be0135, float:3.0696917E-25)
            if (r7 == r8) goto L1d
            goto L73
        L1d:
            int r7 = android.text.TextUtils.lastIndexOf(r1, r0)
            int r7 = r7 + 991
            r8 = 59187(0xe733, float:8.2939E-41)
            int r0 = android.graphics.Color.blue(r3)
            int r8 = r8 - r0
            char r8 = (char) r8
            int r0 = android.view.View.MeasureSpec.getMode(r3)
            int r0 = r0 + 23
            java.lang.String r7 = m6846(r7, r8, r0)
            java.lang.String r7 = r7.intern()
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L74
            goto L73
        L41:
            int r7 = android.text.TextUtils.lastIndexOf(r1, r0, r3)
            int r7 = r7 + 1014
            long r0 = android.os.SystemClock.uptimeMillis()
            r3 = 0
            int r8 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            int r8 = 1 - r8
            char r8 = (char) r8
            float r0 = android.media.AudioTrack.getMinVolume()
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            int r0 = 18 - r0
            java.lang.String r7 = m6846(r7, r8, r0)
            java.lang.String r7 = r7.intern()
            boolean r6 = r6.equals(r7)
            if (r6 == 0) goto L73
            int r6 = com.ironsource.adqualitysdk.sdk.i.hk.f2323
            int r6 = r6 + 123
            int r6 = r6 % 128
            com.ironsource.adqualitysdk.sdk.i.hk.f2325 = r6
            r3 = r2
            goto L74
        L73:
            r3 = -1
        L74:
            if (r3 == 0) goto L7f
            if (r3 == r2) goto L7a
            r6 = 0
            return r6
        L7a:
            java.lang.Object r6 = r5.m6845()
            return r6
        L7f:
            android.webkit.WebViewClient r6 = r5.m6850()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.hk.mo5407(java.lang.String, java.util.List, com.ironsource.adqualitysdk.sdk.i.ch):java.lang.Object");
    }
}
