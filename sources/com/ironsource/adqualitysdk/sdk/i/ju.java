package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.MediaPlayer;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.VideoView;
import com.ironsource.adqualitysdk.sdk.i.hc;
import com.ironsource.adqualitysdk.sdk.i.hd;
import com.ironsource.adqualitysdk.sdk.i.he;
import com.ironsource.adqualitysdk.sdk.i.hg;
import com.ironsource.adqualitysdk.sdk.i.hj;
import com.ironsource.adqualitysdk.sdk.i.hl;
import com.vungle.ads.internal.protos.Sdk;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class ju {

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    private static int f2871 = 1;

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private static boolean f2872 = true;

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private static boolean f2873 = true;

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private static char[] f2874 = {177, 190, 180, 194, 191, 185, '~', 198, 181, 199, 167, 157, 183, 151, 188, 178, 196, 153, 195, 179, 149, 'p', 138, 189, 160, 201, 159, 182, 156, 192, 163, 187, 147, 148, 150};

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private static int f2875 = 80;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private static int f2876 = 0;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static char f2877 = 20695;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static char f2878 = 55939;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static Field f2879 = null;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static char f2880 = 57075;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static char f2881 = 27501;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static Field f2882;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static Object f2883;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static Class f2884;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static Field f2885;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static Field f2886;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static View.OnClickListener m7324(View view) {
        try {
            Object objM7336 = m7336(view);
            if (objM7336 == null) {
                return null;
            }
            Class<?> cls = objM7336.getClass();
            synchronized (jy.class) {
                try {
                    if (f2886 == null) {
                        f2886 = m7329(cls, m7332("ퟤ̧렣\uf73e쇙쾶ⴰ䝧낽\uf49d⡍ꊐ\uec63㰆椑ۊ", 16 - KeyEvent.normalizeMetaState(0)).intern());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return (View.OnClickListener) f2886.get(objM7336);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static View.OnTouchListener m7328(View view) {
        try {
            Object objM7336 = m7336(view);
            if (objM7336 == null) {
                return null;
            }
            Class<?> cls = objM7336.getClass();
            synchronized (jy.class) {
                try {
                    if (f2879 == null) {
                        f2879 = m7329(cls, m7332("ퟤ̧⦋\ue8e1ꩈ⾦炟쟥낽\uf49d⡍ꊐ\uec63㰆椑ۊ", Drawable.resolveOpacity(0, 0) + 16).intern());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return (View.OnTouchListener) f2879.get(objM7336);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static List<View> m7333() {
        try {
            if (f2884 == null || f2883 == null) {
                Class<?> cls = Class.forName(m7325(null, Color.blue(0) + 127, null, "\u008f\u0081\u0090\u0085\u008f\u008e\u0084\u0089\u008d\u0081\u0082\u0081\u008c\u008a\u0085\u0083\u0082\u0086\u008b\u0087\u008a\u0089\u0086\u0088\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081").intern());
                f2884 = cls;
                f2883 = cls.getMethod(m7325(null, 127 - TextUtils.getOffsetAfter("", 0), null, "\u0089\u0094\u0082\u0081\u0091\u0093\u0082\u0092\u0091\u0089\u008d").intern(), null).invoke(null, null);
                f2871 = (f2876 + 21) % 128;
            }
            return m7334(f2884, f2883);
        } catch (Throwable th) {
            String strIntern = m7332("ɞ\uf648邈൙ې堍ߚ日ꀱﲼ⧗둉", 12 - (ViewConfiguration.getPressedStateDuration() >> 16)).intern();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m7325(null, View.combineMeasuredStates(0, 0) + 127, null, "\u0096\u0097\u0093\u008a\u0089\u0086\u0088\u0096\u0084\u0089\u008d\u0081\u0082\u0081\u008c\u008a\u0085\u0083\u0082\u0086\u008b\u0096\u008d\u0082\u0086\u0091\u0091\u0089\u008d\u0096\u0084\u0085\u0084\u0084\u0095").intern());
            sb2.append(th.getLocalizedMessage());
            k.m7391(strIntern, sb2.toString());
            return new ArrayList();
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m7338(MediaPlayer mediaPlayer, hg.a aVar) {
        Field fieldM7329;
        MediaPlayer.OnInfoListener onInfoListener;
        int i10 = f2876 + 57;
        f2871 = i10 % 128;
        try {
            if (i10 % 2 == 0) {
                fieldM7329 = m7329(MediaPlayer.class, m7325(null, 2495 >> TextUtils.indexOf((CharSequence) "", (char) 19, 1, 1), null, "\u0084\u0089\u0082\u0089\u0091\u0093\u0086\u009d\u0085\u009c\u0082\u0092\u0082\u009b\u0098").intern());
                onInfoListener = (MediaPlayer.OnInfoListener) fieldM7329.get(mediaPlayer);
                if (!(onInfoListener instanceof hg)) {
                    fieldM7329.set(mediaPlayer, new hg(onInfoListener, aVar));
                }
            } else {
                fieldM7329 = m7329(MediaPlayer.class, m7325(null, TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 128, null, "\u0084\u0089\u0082\u0089\u0091\u0093\u0086\u009d\u0085\u009c\u0082\u0092\u0082\u009b\u0098").intern());
                onInfoListener = (MediaPlayer.OnInfoListener) fieldM7329.get(mediaPlayer);
                if (!(onInfoListener instanceof hg)) {
                    fieldM7329.set(mediaPlayer, new hg(onInfoListener, aVar));
                }
            }
            int i11 = f2876 + 19;
            f2871 = i11 % 128;
            if (i11 % 2 == 0) {
                throw null;
            }
        } catch (Exception e10) {
            jz.m7384(m7332("ɞ\uf648邈൙ې堍ߚ日ꀱﲼ⧗둉", TextUtils.indexOf((CharSequence) "", '0') + 13).intern(), m7325(null, 128 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), null, "\u0084\u0089\u0082\u0089\u0091\u0093\u0086\u009d\u0085\u009c\u0082\u0092\u0081\u0086\u0083\u0089\u008c\u0082\u009b\u0089\u0094\u0081\u008f\u009e\u0089\u0084\u0096\u0082\u0086\u0096\u0084\u0085\u0084\u0084\u0089").intern(), e10, false);
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static void m7335(View view, he.b bVar) {
        f2871 = (f2876 + 27) % 128;
        View.OnClickListener onClickListenerM7324 = m7324(view);
        if (onClickListenerM7324 instanceof he) {
            return;
        }
        view.setOnClickListener(new he(onClickListenerM7324, bVar));
        f2871 = (f2876 + 71) % 128;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static void m7326(View view, hl.b bVar) {
        f2871 = (f2876 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE) % 128;
        View.OnTouchListener onTouchListenerM7328 = m7328(view);
        if (!(onTouchListenerM7328 instanceof hl)) {
            view.setOnTouchListener(new hl(onTouchListenerM7328, bVar));
        }
        int i10 = f2876 + 23;
        f2871 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static MediaPlayer m7327(VideoView videoView) {
        f2876 = (f2871 + 53) % 128;
        try {
            Field fieldM7329 = m7329(VideoView.class, m7325(null, 127 - (ViewConfiguration.getWindowTouchSlop() >> 8), null, "\u0084\u0089\u009a\u0081\u008f\u0099\u0081\u0086\u0083\u0089\u008c\u0098").intern());
            if (fieldM7329 != null) {
                int i10 = f2871 + 45;
                f2876 = i10 % 128;
                if (i10 % 2 == 0) {
                    return (MediaPlayer) fieldM7329.get(videoView);
                }
                throw null;
            }
        } catch (Exception e10) {
            jz.m7384(m7332("ɞ\uf648邈൙ې堍ߚ日ꀱﲼ⧗둉", 12 - Color.argb(0, 0, 0, 0)).intern(), m7332("椑ۊ\udfc6릊じꔏ鷐煨纶⎪\u05f7ԛ픠\uf804\ued98酱蔴訊\uf794㺁\u2450콼ަ䄖", 23 - TextUtils.getOffsetAfter("", 0)).intern(), e10, false);
        }
        return null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m7337(MediaPlayer mediaPlayer, hc.c cVar) {
        f2876 = (f2871 + 51) % 128;
        try {
            Field fieldM7329 = m7329(MediaPlayer.class, m7332("ퟤ̧렣\uf73e큆鳶鿣資\u05f7ԛ렒䵃㾕\udc33쳡㒜踗\ue99aॻ좂ަ䄖", TextUtils.getOffsetAfter("", 0) + 21).intern());
            MediaPlayer.OnCompletionListener onCompletionListener = (MediaPlayer.OnCompletionListener) fieldM7329.get(mediaPlayer);
            if (!(onCompletionListener instanceof hc)) {
                fieldM7329.set(mediaPlayer, new hc(onCompletionListener, cVar));
            }
            int i10 = f2876 + 31;
            f2871 = i10 % 128;
            if (i10 % 2 == 0) {
                throw null;
            }
        } catch (Exception e10) {
            jz.m7384(m7332("ɞ\uf648邈൙ې堍ߚ日ꀱﲼ⧗둉", 12 - View.resolveSize(0, 0)).intern(), m7332("椑ۊ\udfc6릊じꔏ鷐煨ꂪ⩫ö捊\uf794㺁詷젉ǒ쮵픠\uf804\ued98酱㭞绍큆鳶鿣資\u05f7ԛ렒䵃㾕\udc33쳡㒜踗\ue99aॻ좂ަ䄖", Color.red(0) + 41).intern(), e10, false);
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static List<View> m7334(Class cls, Object obj) throws Exception {
        if (f2882 == null) {
            f2871 = (f2876 + 13) % 128;
            Field declaredField = cls.getDeclaredField(m7332("烒艈ᕀꪼ护犵", (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 5).intern());
            f2882 = declaredField;
            declaredField.setAccessible(true);
        }
        Object obj2 = f2882.get(obj);
        if (obj2 instanceof List) {
            int i10 = f2876 + 11;
            f2871 = i10 % 128;
            if (i10 % 2 != 0) {
                return (List) f2882.get(obj);
            }
            throw null;
        }
        if (obj2 instanceof View[]) {
            int i11 = f2871 + 89;
            f2876 = i11 % 128;
            if (i11 % 2 == 0) {
                return Arrays.asList((View[]) f2882.get(obj));
            }
            Arrays.asList((View[]) f2882.get(obj));
            throw null;
        }
        return new ArrayList();
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m7325(String str, int i10, int[] iArr, String str2) throws UnsupportedEncodingException {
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
                char[] cArr2 = f2874;
                int i11 = f2875;
                if (f2872) {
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
                if (f2873) {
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

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static void m7330(MediaPlayer mediaPlayer, hd.c cVar) {
        Field fieldM7329;
        MediaPlayer.OnPreparedListener onPreparedListener;
        int i10 = f2871 + 29;
        f2876 = i10 % 128;
        try {
            if (i10 % 2 != 0) {
                fieldM7329 = m7329(MediaPlayer.class, m7332("ퟤ̧鐨ꦪ柵➞쯡\udc14柵➞뷕⭜쳡㒜踗\ue99aॻ좂ަ䄖", 0 / (ViewConfiguration.getWindowTouchSlop() << Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE)).intern());
                onPreparedListener = (MediaPlayer.OnPreparedListener) fieldM7329.get(mediaPlayer);
                if (!(onPreparedListener instanceof hd)) {
                    fieldM7329.set(mediaPlayer, new hd(onPreparedListener, cVar));
                    f2871 = (f2876 + 61) % 128;
                }
            } else {
                fieldM7329 = m7329(MediaPlayer.class, m7332("ퟤ̧鐨ꦪ柵➞쯡\udc14柵➞뷕⭜쳡㒜踗\ue99aॻ좂ަ䄖", 19 - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern());
                onPreparedListener = (MediaPlayer.OnPreparedListener) fieldM7329.get(mediaPlayer);
                if (!(onPreparedListener instanceof hd)) {
                    fieldM7329.set(mediaPlayer, new hd(onPreparedListener, cVar));
                    f2871 = (f2876 + 61) % 128;
                }
            }
            f2871 = (f2876 + 31) % 128;
        } catch (Exception e10) {
            jz.m7384(m7332("ɞ\uf648邈൙ې堍ߚ日ꀱﲼ⧗둉", 12 - Color.green(0)).intern(), m7332("椑ۊ\udfc6릊じꔏ鷐煨ꂪ⩫ö捊\uf794㺁詷젉ǒ쮵픠\uf804\ued98酱蔴訊柵➞쯡\udc14柵➞뷕⭜쳡㒜踗\ue99aॻ좂ަ䄖", 39 - TextUtils.getOffsetAfter("", 0)).intern(), e10, false);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static Object m7336(View view) {
        try {
            synchronized (jy.class) {
                try {
                    if (f2885 == null) {
                        f2885 = m7329(View.class, m7332("ܽ\uf4af쳡㒜踗\ue99aॻ좂祵빮ᑚ፷\uea00\uf711", MotionEvent.axisFromString("") + 14).intern());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return f2885.get(view);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static void m7331(MediaPlayer mediaPlayer, hj.c cVar) {
        Field fieldM7329;
        MediaPlayer.OnSeekCompleteListener onSeekCompleteListener;
        int i10 = f2876 + 109;
        f2871 = i10 % 128;
        try {
            if (i10 % 2 == 0) {
                fieldM7329 = m7329(MediaPlayer.class, m7332("ퟤ̧躺\udbbf뙽툿廓桗큆鳶鿣資\u05f7ԛⒷ鷋쳡㒜踗\ue99aॻ좂ަ䄖", 51 >> (PointF.length(0.0f, 0.0f) > 2.0f ? 1 : (PointF.length(0.0f, 0.0f) == 2.0f ? 0 : -1))).intern());
                onSeekCompleteListener = (MediaPlayer.OnSeekCompleteListener) fieldM7329.get(mediaPlayer);
                if (!(onSeekCompleteListener instanceof hj)) {
                    fieldM7329.set(mediaPlayer, new hj(onSeekCompleteListener, cVar));
                }
            } else {
                fieldM7329 = m7329(MediaPlayer.class, m7332("ퟤ̧躺\udbbf뙽툿廓桗큆鳶鿣資\u05f7ԛⒷ鷋쳡㒜踗\ue99aॻ좂ަ䄖", (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 23).intern());
                onSeekCompleteListener = (MediaPlayer.OnSeekCompleteListener) fieldM7329.get(mediaPlayer);
                if (!(onSeekCompleteListener instanceof hj)) {
                    fieldM7329.set(mediaPlayer, new hj(onSeekCompleteListener, cVar));
                }
            }
            f2876 = (f2871 + 19) % 128;
        } catch (Exception e10) {
            jz.m7384(m7332("ɞ\uf648邈൙ې堍ߚ日ꀱﲼ⧗둉", 12 - TextUtils.indexOf("", "")).intern(), m7325(null, Color.green(0) + 127, null, "\u0084\u0089\u0082\u0089\u0091\u0093\u0086\u009d\u0089\u0091\u0089\u008f\u009e\u0098\u0085¡ \u0089\u0089\u009f\u0082\u009b\u0089\u0094\u0081\u008f\u009e\u0089\u0084\u0096\u0082\u0086\u0096\u0084\u0085\u0084\u0084\u0089").intern(), e10, false);
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m7332(String str, int i10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (n.f2972) {
            try {
                char[] cArr2 = new char[cArr.length];
                n.f2971 = 0;
                char[] cArr3 = new char[2];
                while (true) {
                    int i11 = n.f2971;
                    if (i11 < cArr.length) {
                        cArr3[0] = cArr[i11];
                        cArr3[1] = cArr[i11 + 1];
                        int i12 = 58224;
                        for (int i13 = 0; i13 < 16; i13++) {
                            char c10 = cArr3[1];
                            char c11 = cArr3[0];
                            char c12 = (char) (c10 - (((c11 + i12) ^ ((c11 << 4) + f2877)) ^ ((c11 >>> 5) + f2881)));
                            cArr3[1] = c12;
                            cArr3[0] = (char) (c11 - (((c12 >>> 5) + f2878) ^ ((c12 + i12) ^ ((c12 << 4) + f2880))));
                            i12 -= 40503;
                        }
                        int i14 = n.f2971;
                        cArr2[i14] = cArr3[0];
                        cArr2[i14 + 1] = cArr3[1];
                        n.f2971 = i14 + 2;
                    } else {
                        str2 = new String(cArr2, 0, i10);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static Field m7329(Class cls, String str) {
        Field declaredField;
        int i10 = f2876 + 109;
        f2871 = i10 % 128;
        try {
            if (i10 % 2 == 0) {
                declaredField = cls.getDeclaredField(str);
            } else {
                declaredField = cls.getDeclaredField(str);
            }
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Exception e10) {
            jz.m7384(m7332("ɞ\uf648邈൙ې堍ߚ日ꀱﲼ⧗둉", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 11).intern(), m7325(null, 127 - TextUtils.getOffsetBefore("", 0), null, "\u0083\u008f\u0089\u0086£\u0083\u0089\u0084\u0081\u008f\u0094\u0089¢\u0091\u0089\u008d\u0096\u0082\u0086\u0096\u0084\u0085\u0084\u0084\u0089").intern(), e10, false);
            return null;
        }
    }
}
