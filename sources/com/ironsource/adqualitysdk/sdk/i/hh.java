package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Build;
import android.os.Message;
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
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.widget.ExpandableListView;
import androidx.core.view.ViewCompat;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.ironsource.adqualitysdk.sdk.i.bb;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class hh extends WebChromeClient implements bb.e, ck {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f2299 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f2300;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char[] f2301;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static long f2302;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private WebChromeClient f2303;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private WebChromeClient f2304;

    static {
        char[] cArr = new char[1100];
        ByteBuffer.wrap("S«\u0090ÎÕ0\u0019º^È\u0083=Ç\u0099\u0004ðI!\u008d°òö7({\u008d¸ùýJ!¡fé«Xï\u008d,û\u0011QU«\u009aéß_\u0000EÃ%\u0086ÜJj\r.Ð\u0093\u0094cW\u000f\u001a\u0098Þb¡2dß(Xë\u0002®±rm5\u0015ø©¼{\u007f\u0007Bì\u0006LÉ\u0014\u008c\u0081PZ\u0013\u0010Ö±\u009a_]á ¨äA§Êj\u0088.Vñà´\u0082xY;÷Ê\u0017\twL\u008e\u00808Ç|\u001aÁ^1\u009d]ÐÊ\u00140k`®\u008dâ\n!Pdã¸?ÿG2ûv)µU\u0088¾Ì\u001e\u0003FFÑ\u009a\u001fÙN\u001cáP\u0016\u0097 êì.\u0004m\u008f Ûä\u0011;°~Ò\u0000EÃ%\u0086ÜJj\r.Ð\u0093\u0094cW\u000f\u001a\u0098Þb¡2dß(Xë\u0002®±rm5\u0015ø©¼{\u007f\u0007Bì\u0006LÉ\u0014\u008c\u0083PM\u0013\u001cÖ³\u009aD]ò ¾äV§Àj\u0083.Xñà\u0000EÃ%\u0086ÜJj\r.Ð\u0093\u0094cW\u000f\u001a\u0098Þb¡2dß(Xë\u0002®±rm5\u0015ø©¼{\u007f\u0007Bì\u0006LÉ\u0014\u008c\u0083PM\u0013\u001cÖ³\u009aD]ò ¾äV§Ýj\u008f.Bñí´\u008dxu;ðþ\u0085Â/\u0085ÍH\u009d\f*\u0015>Ö^\u0093§_\u0011\u0018UÅè\u0081\u0018Bt\u000fãË\u0019´Iq¤=#þy»Êg\u0016 níÒ©\u0000j|W\u0097\u00137Üo\u0099ùE;\u0006kÃÚ\u008f\u0015H\u008a5Óñ=²\u009d\u007fö;\u001aä\u009c¡ûm0\u0000EÃ%\u0086ÜJj\r.Ð\u0093\u0094cW\u000f\u001a\u0098Þb¡2dß(Xë\u0002®±rm5\u0015ø©¼{\u007f\u0007Bì\u0006LÉ\u0014\u008c\u0099PA\u0013\u001bÖ³\u009an]ñ ¨äF§æj\u008d.añç´\u0080xK\u0000EÃ%\u0086ÜJj\r.Ð\u0093\u0094cW\u000f\u001a\u0098Þb¡2dß(Xë\u0002®±rm5\u0015ø©¼{\u007f\u0007Bì\u0006LÉ\u0014\u008c\u0092PZ\u0013\u001aÖ·\u009aY]á \u008cä[§çj\u0084.Xñùø¦;Æ~?²\u0089õÍ(pl\u0080¯ìâ{&\u0081YÑ\u009c<Ð»\u0013áVR\u008a\u008eÍö\u0000JD\u0098\u0087äº\u000fþ¯1÷t`¨®ëí.@b«¥\u0014ØL\u001c\u0097_\u0005\u0092`Ö¡\t\u001eü¨?Èz1¶\u0087ñÃ,~h\u008e«âæu\"\u008f]ß\u00982Ôµ\u0017ïR\\\u008e\u0080Éø\u0004D@\u0096\u0083ê¾\u0001ú¡5ùp\u007f¬©ïý*Hf¥¡>Ü_\u0018±[\u0000\u0096bÒ\u00ad\u0000EÃ%\u0086ÜJj\r.Ð\u0093\u0094cW\u000f\u001a\u0098Þb¡2dß(Xë\u0002®±rm5\u0015ø©¼{\u007f\u0007Bì\u0006LÉ\u0014\u008c\u009bP[\u0013>Öº\u009aH]ö ¯\u0000EÃ%\u0086ÜJj\r.Ð\u0093\u0094cW\u000f\u001a\u0098Þb¡2dß(Xë\u0002®±rm5\u0015ø©¼{\u007f\u0007Bì\u0006LÉ\u0014\u008c\u009bP[\u0013<Ö¹\u009aC]â ²ä@§äNQ\u008d1ÈÈ\u0004~C:\u009e\u0087Úw\u0019\u001bT\u008c\u0090vï&*ËfL¥\u0016à¥<y{\u0001¶½òo1\u0013\føHX\u0087\u0000Â\u008f\u001eO];\u0098°ÔV\u0013ýn¿ªR\u0000EÃ%\u0086ÜJj\r.Ð\u0093\u0094cW\u000f\u001a\u0098Þb¡2dß(Xë\u0002®±rm5\u0015ø©¼{\u007f\u0007Bì\u0006LÉ\u0014\u008c\u009bP[\u0013=Ö³\u009aK]ë ©äW§Üj\u008e.[ñá´\u0084xX\u0000EÃ%\u0086ÜJj\r.Ð\u0093\u0094cW\u000f\u001a\u0098Þb¡2dß(Xë\u0002®±rm5\u0015ø©¼{\u007f\u0007Bì\u0006LÉ\u0014\u008c\u0094PP\u0013\u001cÖ³\u009aH]à ¾äV§Íj\u0081.Cñï´\u0087x];àþ\u008fÂ\u0010\u0085íH\u0080\f2ÏüÉ:\nZO£\u0083\u0015ÄQ\u0019ì]\u001c\u009epÓç\u0017\u001dhM\u00ad á'\"}gÎ»\u0012üj1Öu\u0004¶x\u008b\u0093Ï3\u0000kEé\u00992Úo\u001fÅS=\u0094\u0098éÅ-9n\u009f£ðç&8¡}ÿ±1ò\u00817ü\u000bML\u0094\u0081ùÅV\u0006\u008c[ø\u009fgÐµ\u0015éiXª\u0088ïó#Ed¾¸\fýQ\u0000EÃ%\u0086ÜJj\r.Ð\u0093\u0094cW\u000f\u001a\u0098Þb¡2dß(Xë\u0002®±rm5\u0015ø©¼{\u007f\u0007Bì\u0006LÉ\u0014\u008c\u0096PM\u0013\u0010Öº\u009aB]ç ºäF§àj\u008f.YñÞ´\u0080xN;þþ\u0083Â2\u0085ëH\u0086\f)Ïó\u0092\u0087V\u0003\u0019ËÜ\u009d 5c÷&\u008cê:\u00adÁqs4.¯Çl§)^åè¢¬\u007f\u0011;áø\u008dµ\u001aqà\u000e°Ë]\u0087ÚD\u0080\u00013Ýï\u009a\u0097W+\u0013ùÐ\u0085ín©Îf\u0096#\u0003ÿÏ¼\u008fy95Æòu\u008f*KÙ\bdÅ\f\u0081ç^i\u001b\u0016×Ë\u0094tQ\u001bm·nÜ\u00ad¼èE$óc·¾\núú9\u0096t\u0001°õÏ\u009e\nHFá\u0085\u009bÀ5\u001cç[É\u00961Òõ\u0011\u0085,2hÓ§\u008dâh>Þ}\u0088¸\u001fôÑ3oN/\u008aÂÉc\u0004\n@Ç\u009fxÚ\u0012\u0016÷Uo\u0090\u0002¬\u00adëd&\u0005b«\u0000EÃ%\u0086ÜJj\r.Ð\u0093\u0094cW\u000f\u001a\u0098Þb¡2dß(Xë\u0002®±rm5\u0015ø©¼{\u007f\u0007Bì\u0006LÉ\u0014\u008c\u0081PM\u0013\rÖ»\u009aD]÷ ¨ä[§æj\u008e.eñë´\u0094xI;öþ\u0099Â5\u0085ÛH\u008e\f(Ïþ\u0092\u0091V'\u0019ÇÜ\u009dÀ±\u0003ÑF(\u008a\u009eÍÚ\u0010gT\u0097\u0097ûÚl\u001e\u0098aó¤%è\u008c+önX²\u008aõ¤8\\|\u0098¿è\u0082_Æ¾\tàL\u0005\u0090³Óå\u0016rZ¼\u009d\u0002àB$¯g\u000eªgîª1\u0015t\u007f¸\u009aû\u0002>o\u0002ÀE\t\u0088hÌÆ\u000f*Ra\u0096ÑÙ5\u001ch`È£6ænðí3\u008dvtºÂý\u0086 ;dË§§ê0.ÊQ\u009a\u0094wØð\u001bª^\u0019\u0082ÅÅ½\b\u0001LÓ\u008f¯²Döä9¼|3 óã\u0083&\u0017jè\u00adIÐ\u001c\u0014ïWU\u0007/ÄO\u0081¶M\u0000\nD×ù\u0093\tPe\u001dòÙ\b¦Xcµ/2ìh©Ûu\u00072\u007fÿÃ»\u0011xmE\u0086\u0001&Î~\u008bøW-\u0014{ÑÏ\u009d(Z\u0082'Ôã\u0015 \u0086mù).ö\u0085³è\u007f3ÊE\t%LÜ\u0080jÇ.\u001a\u0093^c\u009d\u000fÐ\u0098\u0014bk2®ßâX!\u0002d±¸mÿ\u00152©v{µ\u0007\u0088ìÌD\u0003\u001fF¥\u009alÙ\u001a\u001c°PL\u0097ñê·.Fmß \u0089äS;ë~\u008a²lñü4\u0099\b5Oý\u0082\u009dÙà\u001a\u0080_y\u0093ÏÔ\u008b\t6MÆ\u008eªÃ=\u0007Çx\u0097½zñý2§w\u0014«Èì°!\feÞ¦¢\u009bIßá\u0010ºU\u0000\u0089ÛÊ³\u000f\u0017Cí\u0084Nù2=ø~M³!÷û(Em'¡ÉâD' \u001b\u0083\\O\u0091/Õ\u0090\u0016KK\u0007\u008f\u0087Àb\u0005+\u0000EÃ%\u0086ÜJj\r.Ð\u0093\u0094cW\u000f\u001a\u0098Þb¡2dß(Xë\u0002®±rm5\u0015ø©¼{\u007f\u0007Bì\u0006DÉ\u001f\u008c¥P~\u0013\u0016Ö¥\u009aD]ð ¾äV§Áj\u0089.Dñú´\u008axN;ê\u0013\u001dÐ}\u0095\u0084Y2\u001evÃË\u0087;DW\tÀÍ:²jw\u0087;\u0000øZ½éa5&Mëñ¯#l_Q´\u0015\u0014ÚL\u009fÚC\u0018\u0000HÅù\u00893Nµ3ï÷\u000f´\u0092yÐ=\u0000â¹§Îk\u0001(¹\u0000gÃ2\u0086ÚJR\r.ÐÒ\u0094zW\u0011\u001aÝÞk¡1dØ(vë(®ªrk5\u001føª¼{\u007f6B \u0006JÉ\u001f\u008c¿P\\#æà³¥[iÐ.¿óe·ît\u00829zýæ\u0082\u0095GS\u000bøÈ\u008f\u008d\u0000Qô\u0016\u0098Û#\u009fñ\\\u0080".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 1100);
        f2301 = cArr;
        f2302 = -3919941242938473641L;
    }

    public hh(WebChromeClient webChromeClient, WebChromeClient webChromeClient2) {
        this.f2304 = webChromeClient;
        this.f2303 = webChromeClient2;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private Object m6837() {
        int i10 = f2300 + 77;
        int i11 = i10 % 128;
        f2299 = i11;
        if (i10 % 2 == 0) {
            throw null;
        }
        WebChromeClient webChromeClient = this.f2303;
        f2300 = (i11 + 3) % 128;
        return webChromeClient;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private WebChromeClient m6839() {
        int i10 = f2300 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f2299 = i10 % 128;
        if (i10 % 2 != 0) {
            return this.f2304;
        }
        throw null;
    }

    @Override // android.webkit.WebChromeClient
    public Bitmap getDefaultVideoPoster() {
        f2300 = (f2299 + 21) % 128;
        try {
            this.f2303.getDefaultVideoPoster();
        } catch (Throwable th) {
            jz.m7384(m6838(1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (char) (21500 - (ViewConfiguration.getKeyRepeatDelay() >> 16)), TextUtils.getOffsetBefore("", 0) + 24).intern(), m6838((ViewConfiguration.getScrollBarSize() >> 8) + 889, (char) (51712 - View.MeasureSpec.makeMeasureSpec(0, 0)), 42 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f2304;
        if (webChromeClient != null) {
            return webChromeClient.getDefaultVideoPoster();
        }
        Bitmap defaultVideoPoster = super.getDefaultVideoPoster();
        f2300 = (f2299 + 25) % 128;
        return defaultVideoPoster;
    }

    @Override // android.webkit.WebChromeClient
    public View getVideoLoadingProgressView() {
        try {
            this.f2303.getVideoLoadingProgressView();
            f2299 = (f2300 + 5) % 128;
        } catch (Throwable th) {
            jz.m7384(m6838(Color.red(0), (char) (21500 - (ViewConfiguration.getWindowTouchSlop() >> 8)), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 24).intern(), m6838(932 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (char) (55718 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), 48 - Gravity.getAbsoluteGravity(0, 0)).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f2304;
        if (webChromeClient == null) {
            return super.getVideoLoadingProgressView();
        }
        f2299 = (f2300 + 97) % 128;
        return webChromeClient.getVideoLoadingProgressView();
    }

    @Override // android.webkit.WebChromeClient
    public void getVisitedHistory(ValueCallback<String[]> valueCallback) {
        int i10 = f2300 + 51;
        f2299 = i10 % 128;
        try {
            if (i10 % 2 == 0) {
                this.f2303.getVisitedHistory(valueCallback);
                int i11 = 1 / 0;
            } else {
                this.f2303.getVisitedHistory(valueCallback);
            }
        } catch (Throwable th) {
            jz.m7384(m6838(ViewConfiguration.getScrollBarSize() >> 8, (char) (21499 - Process.getGidForName("")), 24 - View.MeasureSpec.getSize(0)).intern(), m6838(View.resolveSizeAndState(0, 0, 0) + 979, (char) (ViewConfiguration.getScrollDefaultDelay() >> 16), 39 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f2304;
        if (webChromeClient == null) {
            super.getVisitedHistory(valueCallback);
            return;
        }
        int i12 = f2299 + 11;
        f2300 = i12 % 128;
        if (i12 % 2 == 0) {
            webChromeClient.getVisitedHistory(valueCallback);
        } else {
            webChromeClient.getVisitedHistory(valueCallback);
            int i13 = 5 / 0;
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onCloseWindow(WebView webView) {
        f2300 = (f2299 + 59) % 128;
        try {
            this.f2303.onCloseWindow(webView);
        } catch (Throwable th) {
            jz.m7384(m6838(ViewConfiguration.getScrollBarFadeDuration() >> 16, (char) (Gravity.getAbsoluteGravity(0, 0) + 21500), 25 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))).intern(), m6838((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 320, (char) (64749 - (Process.myTid() >> 22)), 34 - TextUtils.getOffsetBefore("", 0)).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f2304;
        if (webChromeClient == null) {
            super.onCloseWindow(webView);
            return;
        }
        webChromeClient.onCloseWindow(webView);
        int i10 = f2300 + 51;
        f2299 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    @Override // android.webkit.WebChromeClient
    @Deprecated
    public void onConsoleMessage(String str, int i10, String str2) {
        try {
            this.f2303.onConsoleMessage(str, i10, str2);
            f2299 = (f2300 + 7) % 128;
        } catch (Throwable th) {
            jz.m7384(m6838(ViewConfiguration.getMaximumFlingVelocity() >> 16, (char) (21500 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))), View.MeasureSpec.makeMeasureSpec(0, 0) + 24).intern(), m6838((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 853, (char) (1898 - (ViewConfiguration.getPressedStateDuration() >> 16)), 37 - Color.red(0)).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f2304;
        if (webChromeClient == null) {
            super.onConsoleMessage(str, i10, str2);
        } else {
            f2300 = (f2299 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
            webChromeClient.onConsoleMessage(str, i10, str2);
        }
    }

    @Override // android.webkit.WebChromeClient
    public boolean onCreateWindow(WebView webView, boolean z10, boolean z11, Message message) {
        try {
            this.f2303.onCreateWindow(webView, z10, z11, message);
        } catch (Throwable th) {
            jz.m7384(m6838(TextUtils.indexOf("", ""), (char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 21499), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 24).intern(), m6838((ViewConfiguration.getTouchSlop() >> 8) + ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, (char) ((Process.getThreadPriority(0) + 20) >> 6), 34 - TextUtils.lastIndexOf("", '0', 0, 0)).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f2304;
        if (webChromeClient == null) {
            return super.onCreateWindow(webView, z10, z11, message);
        }
        f2299 = (f2300 + 5) % 128;
        boolean zOnCreateWindow = webChromeClient.onCreateWindow(webView, z10, z11, message);
        int i10 = f2299 + 93;
        f2300 = i10 % 128;
        if (i10 % 2 == 0) {
            return zOnCreateWindow;
        }
        throw null;
    }

    @Override // android.webkit.WebChromeClient
    @Deprecated
    public void onExceededDatabaseQuota(String str, String str2, long j10, long j11, long j12, WebStorage.QuotaUpdater quotaUpdater) {
        int i10 = f2300 + 105;
        f2299 = i10 % 128;
        try {
        } catch (Throwable th) {
            jz.m7384(m6838(View.combineMeasuredStates(0, 0), (char) ((ViewConfiguration.getScrollBarSize() >> 8) + 21500), 24 - (Process.myPid() >> 22)).intern(), m6838(484 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1), 43 - TextUtils.lastIndexOf("", '0')).intern(), th, false);
        }
        if (i10 % 2 == 0) {
            this.f2303.onExceededDatabaseQuota(str, str2, j10, j11, j12, quotaUpdater);
            throw null;
        }
        this.f2303.onExceededDatabaseQuota(str, str2, j10, j11, j12, quotaUpdater);
        WebChromeClient webChromeClient = this.f2304;
        if (webChromeClient == null) {
            super.onExceededDatabaseQuota(str, str2, j10, j11, j12, quotaUpdater);
            return;
        }
        int i11 = f2300 + 13;
        f2299 = i11 % 128;
        if (i11 % 2 != 0) {
            webChromeClient.onExceededDatabaseQuota(str, str2, j10, j11, j12, quotaUpdater);
        } else {
            webChromeClient.onExceededDatabaseQuota(str, str2, j10, j11, j12, quotaUpdater);
            throw null;
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onGeolocationPermissionsHidePrompt() {
        f2300 = (f2299 + 3) % 128;
        try {
            this.f2303.onGeolocationPermissionsHidePrompt();
        } catch (Throwable th) {
            jz.m7384(m6838(KeyEvent.normalizeMetaState(0), (char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 21499), Color.blue(0) + 24).intern(), m6838((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 583, (char) ((-1) - MotionEvent.axisFromString("")), TextUtils.indexOf((CharSequence) "", '0') + 56).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f2304;
        if (webChromeClient != null) {
            webChromeClient.onGeolocationPermissionsHidePrompt();
        } else {
            super.onGeolocationPermissionsHidePrompt();
            f2299 = (f2300 + 53) % 128;
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        f2300 = (f2299 + 81) % 128;
        try {
            this.f2303.onGeolocationPermissionsShowPrompt(str, callback);
            f2299 = (f2300 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        } catch (Throwable th) {
            jz.m7384(m6838(1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), (char) (21500 - (Process.myTid() >> 22)), Process.getGidForName("") + 25).intern(), m6838(528 - (ViewConfiguration.getScrollBarSize() >> 8), (char) (51583 - (ViewConfiguration.getTouchSlop() >> 8)), 55 - View.MeasureSpec.getSize(0)).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f2304;
        if (webChromeClient != null) {
            webChromeClient.onGeolocationPermissionsShowPrompt(str, callback);
        } else {
            super.onGeolocationPermissionsShowPrompt(str, callback);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onHideCustomView() {
        try {
            this.f2303.onHideCustomView();
            f2299 = (f2300 + 21) % 128;
        } catch (Throwable th) {
            jz.m7384(m6838(TextUtils.getOffsetAfter("", 0), (char) ((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 21500), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 23).intern(), m6838(212 - Process.getGidForName(""), (char) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), 37 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f2304;
        if (webChromeClient != null) {
            webChromeClient.onHideCustomView();
        } else {
            super.onHideCustomView();
            f2299 = (f2300 + 111) % 128;
        }
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        try {
            this.f2303.onJsAlert(webView, str, str2, jsResult);
            f2300 = (f2299 + 59) % 128;
        } catch (Throwable th) {
            jz.m7384(m6838(Color.red(0), (char) (View.MeasureSpec.getMode(0) + 21500), 24 - View.resolveSizeAndState(0, 0, 0)).intern(), m6838(View.resolveSize(0, 0) + 354, (char) (ViewConfiguration.getScrollBarSize() >> 8), Process.getGidForName("") + 31).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f2304;
        if (webChromeClient == null) {
            return super.onJsAlert(webView, str, str2, jsResult);
        }
        boolean zOnJsAlert = webChromeClient.onJsAlert(webView, str, str2, jsResult);
        f2300 = (f2299 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        return zOnJsAlert;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
        int i10 = f2300 + 5;
        f2299 = i10 % 128;
        try {
            if (i10 % 2 == 0) {
                this.f2303.onJsBeforeUnload(webView, str, str2, jsResult);
                int i11 = 79 / 0;
            } else {
                this.f2303.onJsBeforeUnload(webView, str, str2, jsResult);
            }
        } catch (Throwable th) {
            jz.m7384(m6838(Color.green(0), (char) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 21500), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 23).intern(), m6838(448 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (char) TextUtils.getOffsetBefore("", 0), View.MeasureSpec.makeMeasureSpec(0, 0) + 37).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f2304;
        if (webChromeClient != null) {
            int i12 = f2299 + 99;
            f2300 = i12 % 128;
            if (i12 % 2 == 0) {
                return webChromeClient.onJsBeforeUnload(webView, str, str2, jsResult);
            }
            webChromeClient.onJsBeforeUnload(webView, str, str2, jsResult);
            throw null;
        }
        boolean zOnJsBeforeUnload = super.onJsBeforeUnload(webView, str, str2, jsResult);
        int i13 = f2300 + 71;
        f2299 = i13 % 128;
        if (i13 % 2 != 0) {
            return zOnJsBeforeUnload;
        }
        throw null;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        f2299 = (f2300 + 93) % 128;
        try {
            this.f2303.onJsConfirm(webView, str, str2, jsResult);
            f2300 = (f2299 + 17) % 128;
        } catch (Throwable th) {
            jz.m7384(m6838(ViewConfiguration.getDoubleTapTimeout() >> 16, (char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 21499), 24 - (Process.myTid() >> 22)).intern(), m6838((Process.myTid() >> 22) + RendererCapabilities.MODE_SUPPORT_MASK, (char) Color.blue(0), 32 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f2304;
        if (webChromeClient == null) {
            return super.onJsConfirm(webView, str, str2, jsResult);
        }
        int i10 = f2300 + 55;
        f2299 = i10 % 128;
        if (i10 % 2 != 0) {
            return webChromeClient.onJsConfirm(webView, str, str2, jsResult);
        }
        webChromeClient.onJsConfirm(webView, str, str2, jsResult);
        throw null;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        int i10 = f2300 + 97;
        f2299 = i10 % 128;
        try {
        } catch (Throwable th) {
            jz.m7384(m6838(KeyEvent.getDeadChar(0, 0), (char) (21500 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)), 23 - TextUtils.lastIndexOf("", '0', 0)).intern(), m6838(416 - TextUtils.indexOf("", "", 0), (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 19989), TextUtils.indexOf((CharSequence) "", '0', 0) + 32).intern(), th, false);
        }
        if (i10 % 2 == 0) {
            this.f2303.onJsPrompt(webView, str, str2, str3, jsPromptResult);
            throw null;
        }
        this.f2303.onJsPrompt(webView, str, str2, str3, jsPromptResult);
        WebChromeClient webChromeClient = this.f2304;
        if (webChromeClient == null) {
            return super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
        }
        int i11 = f2299 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f2300 = i11 % 128;
        if (i11 % 2 == 0) {
            return webChromeClient.onJsPrompt(webView, str, str2, str3, jsPromptResult);
        }
        webChromeClient.onJsPrompt(webView, str, str2, str3, jsPromptResult);
        throw null;
    }

    @Override // android.webkit.WebChromeClient
    @Deprecated
    public boolean onJsTimeout() {
        try {
            this.f2303.onJsTimeout();
            f2300 = (f2299 + 15) % 128;
        } catch (Throwable th) {
            jz.m7384(m6838((-1) - MotionEvent.axisFromString(""), (char) ((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 21500), 23 - ExpandableListView.getPackedPositionChild(0L)).intern(), m6838((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 820, (char) (61608 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)), (ViewConfiguration.getEdgeSlop() >> 16) + 32).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f2304;
        if (webChromeClient == null) {
            return super.onJsTimeout();
        }
        f2300 = (f2299 + 83) % 128;
        return webChromeClient.onJsTimeout();
    }

    @Override // android.webkit.WebChromeClient
    public void onPermissionRequest(PermissionRequest permissionRequest) {
        try {
            this.f2303.onPermissionRequest(permissionRequest);
            f2300 = (f2299 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        } catch (Throwable th) {
            jz.m7384(m6838(Color.red(0), (char) ((ViewConfiguration.getDoubleTapTimeout() >> 16) + 21500), 24 - KeyEvent.keyCodeFromString("")).intern(), m6838(638 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (char) (TextUtils.indexOf("", "", 0) + 44930), 41 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))).intern(), th, false);
        }
        try {
            WebChromeClient webChromeClient = this.f2304;
            if (webChromeClient == null) {
                super.onPermissionRequest(permissionRequest);
                return;
            }
            int i10 = f2299 + 31;
            f2300 = i10 % 128;
            if (i10 % 2 != 0 && Build.VERSION.SDK_INT < 69) {
                return;
            }
            webChromeClient.onPermissionRequest(permissionRequest);
        } catch (Throwable th2) {
            jz.m7384(m6838(ViewConfiguration.getKeyRepeatDelay() >> 16, (char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 21500), 24 - Color.argb(0, 0, 0, 0)).intern(), m6838(677 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), (char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 28313), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 43).intern(), th2, false);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        f2299 = (f2300 + 103) % 128;
        try {
            this.f2303.onPermissionRequestCanceled(permissionRequest);
        } catch (Throwable th) {
            jz.m7384(m6838((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1, (char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 21499), 24 - TextUtils.getCapsMode("", 0, 0)).intern(), m6838(721 - TextUtils.getOffsetAfter("", 0), (char) (ViewConfiguration.getLongPressTimeout() >> 16), 49 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))).intern(), th, false);
        }
        try {
            WebChromeClient webChromeClient = this.f2304;
            if (webChromeClient == null) {
                super.onPermissionRequestCanceled(permissionRequest);
                return;
            }
            int i10 = f2299 + 109;
            f2300 = i10 % 128;
            if (i10 % 2 == 0) {
                webChromeClient.onPermissionRequestCanceled(permissionRequest);
            } else {
                webChromeClient.onPermissionRequestCanceled(permissionRequest);
                throw null;
            }
        } catch (Throwable th2) {
            jz.m7384(m6838(TextUtils.indexOf("", ""), (char) (21499 - MotionEvent.axisFromString("")), (ViewConfiguration.getFadingEdgeLength() >> 16) + 24).intern(), m6838((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 769, (char) (49396 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 51).intern(), th2, false);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i10) {
        int i11 = f2299 + 43;
        f2300 = i11 % 128;
        try {
            if (i11 % 2 != 0) {
                this.f2303.onProgressChanged(webView, i10);
                int i12 = 43 / 0;
            } else {
                this.f2303.onProgressChanged(webView, i10);
            }
        } catch (Throwable th) {
            jz.m7384(m6838(Color.red(0), (char) (View.combineMeasuredStates(0, 0) + 21500), 25 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))).intern(), m6838(TextUtils.getTrimmedLength("") + 24, (char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1), Color.argb(0, 0, 0, 0) + 38).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f2304;
        if (webChromeClient != null) {
            f2300 = (f2299 + 13) % 128;
            webChromeClient.onProgressChanged(webView, i10);
            return;
        }
        super.onProgressChanged(webView, i10);
        int i13 = f2300 + 37;
        f2299 = i13 % 128;
        if (i13 % 2 == 0) {
            throw null;
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedIcon(WebView webView, Bitmap bitmap) {
        f2300 = (f2299 + 23) % 128;
        try {
            this.f2303.onReceivedIcon(webView, bitmap);
        } catch (Throwable th) {
            jz.m7384(m6838(ViewConfiguration.getEdgeSlop() >> 16, (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 21501), (ViewConfiguration.getTapTimeout() >> 16) + 24).intern(), m6838(99 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (char) Color.argb(0, 0, 0, 0), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 35).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f2304;
        if (webChromeClient == null) {
            super.onReceivedIcon(webView, bitmap);
            return;
        }
        f2299 = (f2300 + 35) % 128;
        webChromeClient.onReceivedIcon(webView, bitmap);
        int i10 = f2299 + 105;
        f2300 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedTitle(WebView webView, String str) {
        f2299 = (f2300 + 65) % 128;
        try {
            this.f2303.onReceivedTitle(webView, str);
        } catch (Throwable th) {
            jz.m7384(m6838(ExpandableListView.getPackedPositionGroup(0L), (char) (Color.green(0) + 21500), (Process.myTid() >> 22) + 24).intern(), m6838(62 - KeyEvent.normalizeMetaState(0), (char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 51793), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 35).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f2304;
        if (webChromeClient != null) {
            webChromeClient.onReceivedTitle(webView, str);
            return;
        }
        super.onReceivedTitle(webView, str);
        int i10 = f2300 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE;
        f2299 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedTouchIconUrl(WebView webView, String str, boolean z10) {
        try {
            this.f2303.onReceivedTouchIconUrl(webView, str, z10);
            f2299 = (f2300 + 93) % 128;
        } catch (Throwable th) {
            jz.m7384(m6838(Color.rgb(0, 0, 0) + 16777216, (char) (21500 - View.MeasureSpec.makeMeasureSpec(0, 0)), 23 - TextUtils.lastIndexOf("", '0', 0, 0)).intern(), m6838(181 - AndroidCharacter.getMirror('0'), (char) (KeyEvent.getMaxKeyCode() >> 16), 43 - (ViewConfiguration.getFadingEdgeLength() >> 16)).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f2304;
        if (webChromeClient == null) {
            super.onReceivedTouchIconUrl(webView, str, z10);
            return;
        }
        int i10 = f2299 + 23;
        f2300 = i10 % 128;
        if (i10 % 2 == 0) {
            webChromeClient.onReceivedTouchIconUrl(webView, str, z10);
        } else {
            webChromeClient.onReceivedTouchIconUrl(webView, str, z10);
            int i11 = 86 / 0;
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onRequestFocus(WebView webView) {
        int i10 = f2299 + 5;
        f2300 = i10 % 128;
        try {
        } catch (Throwable th) {
            jz.m7384(m6838(Drawable.resolveOpacity(0, 0), (char) (21500 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))), (ViewConfiguration.getFadingEdgeLength() >> 16) + 24).intern(), m6838(TextUtils.indexOf("", "", 0, 0) + 285, (char) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 63715), TextUtils.getCapsMode("", 0, 0) + 35).intern(), th, false);
        }
        if (i10 % 2 != 0) {
            this.f2303.onRequestFocus(webView);
            throw null;
        }
        this.f2303.onRequestFocus(webView);
        WebChromeClient webChromeClient = this.f2304;
        if (webChromeClient == null) {
            super.onRequestFocus(webView);
            f2300 = (f2299 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE) % 128;
            return;
        }
        int i11 = f2300 + 79;
        f2299 = i11 % 128;
        if (i11 % 2 != 0) {
            webChromeClient.onRequestFocus(webView);
        } else {
            webChromeClient.onRequestFocus(webView);
            throw null;
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        f2300 = (f2299 + 21) % 128;
        try {
            this.f2303.onShowCustomView(view, customViewCallback);
            f2299 = (f2300 + 83) % 128;
        } catch (Throwable th) {
            jz.m7384(m6838((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (21500 - TextUtils.indexOf("", "", 0, 0)), (ViewConfiguration.getTouchSlop() >> 8) + 24).intern(), m6838(176 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 5499), View.MeasureSpec.getMode(0) + 37).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f2304;
        if (webChromeClient == null) {
            super.onShowCustomView(view, customViewCallback);
            return;
        }
        webChromeClient.onShowCustomView(view, customViewCallback);
        int i10 = f2299 + 29;
        f2300 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 93 / 0;
        }
    }

    @Override // android.webkit.WebChromeClient
    public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        f2299 = (f2300 + 73) % 128;
        try {
            this.f2303.onShowFileChooser(webView, valueCallback, fileChooserParams);
            f2300 = (f2299 + 63) % 128;
        } catch (Throwable th) {
            jz.m7384(m6838(ViewCompat.MEASURED_STATE_MASK - Color.rgb(0, 0, 0), (char) (21500 - Drawable.resolveOpacity(0, 0)), 24 - TextUtils.getOffsetBefore("", 0)).intern(), m6838(ExpandableListView.getPackedPositionChild(0L) + 1018, (char) ((ViewConfiguration.getTouchSlop() >> 8) + 4952), 38 - Color.argb(0, 0, 0, 0)).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f2304;
        if (webChromeClient == null) {
            boolean zOnShowFileChooser = super.onShowFileChooser(webView, valueCallback, fileChooserParams);
            f2299 = (f2300 + 57) % 128;
            return zOnShowFileChooser;
        }
        int i10 = f2299 + 59;
        f2300 = i10 % 128;
        if (i10 % 2 == 0) {
            return webChromeClient.onShowFileChooser(webView, valueCallback, fileChooserParams);
        }
        webChromeClient.onShowFileChooser(webView, valueCallback, fileChooserParams);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0052  */
    @Override // com.ironsource.adqualitysdk.sdk.i.ck
    /* JADX INFO: renamed from: ｋ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mo5407(java.lang.String r8, java.util.List<java.lang.Object> r9, com.ironsource.adqualitysdk.sdk.i.ch r10) {
        /*
            r7 = this;
            int r9 = com.ironsource.adqualitysdk.sdk.i.hh.f2299
            int r9 = r9 + 85
            int r10 = r9 % 128
            com.ironsource.adqualitysdk.sdk.i.hh.f2300 = r10
            int r9 = r9 % 2
            r10 = 1
            r0 = 48
            java.lang.String r1 = ""
            r2 = 1442029578(0x55f3a00a, float:3.3483586E13)
            r3 = 1395849045(0x5332f755, float:7.686537E11)
            r4 = -1
            r5 = 0
            if (r9 == 0) goto L24
            int r9 = r8.hashCode()
            r6 = 5
            int r6 = r6 / r5
            if (r9 == r3) goto L52
            if (r9 == r2) goto L2d
            goto L82
        L24:
            int r9 = r8.hashCode()
            if (r9 == r3) goto L52
            if (r9 == r2) goto L2d
            goto L82
        L2d:
            int r9 = android.text.TextUtils.lastIndexOf(r1, r0, r5, r5)
            int r9 = 1054 - r9
            int r0 = android.view.View.getDefaultSize(r5, r5)
            char r0 = (char) r0
            int r1 = android.os.Process.getThreadPriority(r5)
            int r1 = r1 + 20
            int r1 = r1 >> 6
            int r1 = r1 + 25
            java.lang.String r9 = m6838(r9, r0, r1)
            java.lang.String r9 = r9.intern()
            boolean r8 = r8.equals(r9)
            if (r8 == 0) goto L82
            r4 = r5
            goto L82
        L52:
            int r9 = android.view.Gravity.getAbsoluteGravity(r5, r5)
            int r9 = 1080 - r9
            int r2 = android.graphics.Color.red(r5)
            int r2 = 9089 - r2
            char r2 = (char) r2
            int r0 = android.text.TextUtils.lastIndexOf(r1, r0, r5, r5)
            int r0 = r0 + 21
            java.lang.String r9 = m6838(r9, r2, r0)
            java.lang.String r9 = r9.intern()
            boolean r8 = r8.equals(r9)
            if (r8 == 0) goto L82
            int r8 = com.ironsource.adqualitysdk.sdk.i.hh.f2299
            int r8 = r8 + 97
            int r8 = r8 % 128
            com.ironsource.adqualitysdk.sdk.i.hh.f2300 = r8
            int r8 = r8 + 81
            int r8 = r8 % 128
            com.ironsource.adqualitysdk.sdk.i.hh.f2299 = r8
            r4 = r10
        L82:
            if (r4 == 0) goto L8d
            if (r4 == r10) goto L88
            r8 = 0
            return r8
        L88:
            java.lang.Object r8 = r7.m6837()
            return r8
        L8d:
            android.webkit.WebChromeClient r8 = r7.m6839()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.hh.mo5407(java.lang.String, java.util.List, com.ironsource.adqualitysdk.sdk.i.ch):java.lang.Object");
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m6838(int i10, char c10, int i11) {
        String str;
        synchronized (d.f1646) {
            try {
                char[] cArr = new char[i11];
                d.f1647 = 0;
                while (true) {
                    int i12 = d.f1647;
                    if (i12 < i11) {
                        cArr[i12] = (char) ((((long) f2301[i10 + i12]) ^ (((long) i12) * f2302)) ^ ((long) c10));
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

    @Override // android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        int i10 = f2299 + 15;
        f2300 = i10 % 128;
        try {
        } catch (Throwable th) {
            jz.m7384(m6838(TextUtils.indexOf("", "", 0), (char) (21500 - Gravity.getAbsoluteGravity(0, 0)), 24 - KeyEvent.keyCodeFromString("")).intern(), m6838((ViewConfiguration.getFadingEdgeLength() >> 16) + 852, (char) (1898 - TextUtils.getOffsetBefore("", 0)), 37 - (ViewConfiguration.getTouchSlop() >> 8)).intern(), th, false);
        }
        if (i10 % 2 != 0) {
            this.f2303.onConsoleMessage(consoleMessage);
            throw null;
        }
        this.f2303.onConsoleMessage(consoleMessage);
        WebChromeClient webChromeClient = this.f2304;
        if (webChromeClient != null) {
            boolean zOnConsoleMessage = webChromeClient.onConsoleMessage(consoleMessage);
            f2300 = (f2299 + 53) % 128;
            return zOnConsoleMessage;
        }
        boolean zOnConsoleMessage2 = super.onConsoleMessage(consoleMessage);
        int i11 = f2299 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE;
        f2300 = i11 % 128;
        if (i11 % 2 == 0) {
            return zOnConsoleMessage2;
        }
        throw null;
    }

    @Override // android.webkit.WebChromeClient
    @Deprecated
    public void onShowCustomView(View view, int i10, WebChromeClient.CustomViewCallback customViewCallback) {
        try {
            this.f2303.onShowCustomView(view, i10, customViewCallback);
        } catch (Throwable th) {
            jz.m7384(m6838((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0), (char) (21501 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), 24 - TextUtils.getCapsMode("", 0, 0)).intern(), m6838((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 176, (char) (5498 - TextUtils.indexOf((CharSequence) "", '0', 0)), 37 - (KeyEvent.getMaxKeyCode() >> 16)).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f2304;
        if (webChromeClient == null) {
            super.onShowCustomView(view, i10, customViewCallback);
            return;
        }
        f2299 = (f2300 + 97) % 128;
        webChromeClient.onShowCustomView(view, i10, customViewCallback);
        f2300 = (f2299 + 79) % 128;
    }
}
