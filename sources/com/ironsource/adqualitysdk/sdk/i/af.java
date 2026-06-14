package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.i.ah;
import com.ironsource.adqualitysdk.sdk.i.jc;
import com.ironsource.adqualitysdk.sdk.i.je;
import com.vungle.ads.internal.protos.Sdk;
import java.io.UnsupportedEncodingException;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class af {

    /* JADX INFO: renamed from: リ, reason: contains not printable characters */
    private static char f154 = 26834;

    /* JADX INFO: renamed from: ヮ, reason: contains not printable characters */
    private static int[] f155 = {394986453, -422424246, 1189789998, 2082212276, -1630827491, -2045957555, 1379603135, -1288608034, -769044789, 1218918368, -148073193, 1090458187, 1841975597, 1121641210, -449440884, 1221443340, 97099852, 1485199022};

    /* JADX INFO: renamed from: ヶ, reason: contains not printable characters */
    private static int f156 = 0;

    /* JADX INFO: renamed from: 乁, reason: contains not printable characters */
    private static int f157 = 1;

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    private static char f158 = 63384;

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    private static char f159 = 28072;

    /* JADX INFO: renamed from: ףּ, reason: contains not printable characters */
    private static char f160 = 39118;

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    private q f161;

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    private String f162;

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private jo f163;

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private ae f165;

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private ir f166;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private Context f167;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private Handler f169;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private boolean f171;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private boolean f172;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private ix f173;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private boolean f174;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private an f175;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private ah f176;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private je f177;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private List<ag> f170 = new ArrayList();

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private List<jc.e> f168 = new ArrayList();

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private Thread.UncaughtExceptionHandler f164 = Thread.getDefaultUncaughtExceptionHandler();

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.af$1, reason: invalid class name */
    final class AnonymousClass1 implements iw, je.d {
        AnonymousClass1() {
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.iw
        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        public final void mo4964(is isVar) {
            af.m4927(af.this);
            af.m4937(af.this);
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.iw
        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        public final void mo4965(is isVar, String str) {
            af.m4927(af.this);
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.je.d
        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        public final void mo4966(List<jb> list) {
            if (list != null) {
                try {
                    if (!list.isEmpty()) {
                        PriorityQueue priorityQueue = new PriorityQueue();
                        Iterator<jb> it = list.iterator();
                        while (it.hasNext()) {
                            priorityQueue.add(new ai(it.next()));
                        }
                        ArrayList arrayList = new ArrayList();
                        for (ai aiVar = (ai) priorityQueue.poll(); aiVar != null; aiVar = (ai) priorityQueue.poll()) {
                            if (af.m4934(af.this, aiVar)) {
                                if (TextUtils.isEmpty(aiVar.m5008())) {
                                    aiVar.m5007(af.m4912(af.this).m7306().m5145());
                                }
                                arrayList.add(aiVar);
                            } else {
                                af.m4913(af.this).m7227(aiVar.m5004());
                            }
                        }
                        if (arrayList.isEmpty()) {
                            return;
                        }
                        af.m4938(af.this, arrayList, this);
                        return;
                    }
                } catch (Exception unused) {
                    af.m4927(af.this);
                    return;
                }
            }
            af.m4927(af.this);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.af$2, reason: invalid class name */
    class AnonymousClass2 implements ah.a {

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        final /* synthetic */ JSONArray f190;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        final /* synthetic */ List f192;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        final /* synthetic */ iw f193;

        AnonymousClass2(JSONArray jSONArray, List list, iw iwVar) {
            this.f190 = jSONArray;
            this.f192 = list;
            this.f193 = iwVar;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ah.a
        public void onEventGenerated(JSONObject jSONObject) {
            af.m4950(af.this).m4905(jSONObject);
            af.m4910(af.this).m7130(af.m4917(af.this).m5044(af.m4919(af.this)), jSONObject, new iw() { // from class: com.ironsource.adqualitysdk.sdk.i.af.2.5

                /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
                private static int f194 = 1;

                /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                private static char f195 = 0;

                /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                private static int f196 = 0;

                /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                private static int f197 = 0;

                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                private static long f198 = 305897956850037498L;

                @Override // com.ironsource.adqualitysdk.sdk.i.iw
                /* JADX INFO: renamed from: ﻐ */
                public final void mo4964(final is isVar) {
                    final int iM7106 = isVar.m7102().m7106();
                    final String strM7105 = isVar.m7102().m7105();
                    if (iM7106 >= 200 && iM7106 <= 299) {
                        k.m7412(m4971((char) (ViewConfiguration.getEdgeSlop() >> 16), "ꫳ\ue27f癆줥", 32730 - AndroidCharacter.getMirror('0'), "쒥樥У䢲虎ᓏ볁\u17ebꗩ", "狺⾐쒒о").intern(), m4971((char) ((-1) - Process.getGidForName("")), "\uf6baﱗ껙譆", (ViewConfiguration.getMaximumFlingVelocity() >> 16) - 637773834, "ᗜ蠑庘牼鐏\udf88\u2e71\uf2b8์எ祓嶺❱蒇⟎ᓁ僂\udf5b\udd2b箟料束旾邼뵊\ue080⎥⭏䚣圽龓綳ᘐ녽孬炕嗱", "狺⾐쒒о").intern(), AnonymousClass2.this.f190);
                        Iterator it = AnonymousClass2.this.f192.iterator();
                        while (it.hasNext()) {
                            af.m4913(af.this).m7227(((ai) it.next()).m5004());
                        }
                        t.m7582(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.af.2.5.5
                            @Override // com.ironsource.adqualitysdk.sdk.i.it
                            /* JADX INFO: renamed from: ｋ */
                            public final void mo4866() {
                                AnonymousClass2.this.f193.mo4964(isVar);
                            }
                        });
                        return;
                    }
                    if (iM7106 == 403) {
                        synchronized (af.this) {
                            try {
                                for (final jc.e eVar : af.m4909(af.this)) {
                                    t.m7582(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.af.2.5.2
                                        @Override // com.ironsource.adqualitysdk.sdk.i.it
                                        /* JADX INFO: renamed from: ｋ */
                                        public final void mo4866() {
                                            eVar.mo7201();
                                        }
                                    });
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } else {
                        String strIntern = m4971((char) (ViewConfiguration.getKeyRepeatTimeout() >> 16), "ꫳ\ue27f癆줥", 1189248938 - View.MeasureSpec.getSize(0), "쒥樥У䢲虎ᓏ볁\u17ebꗩ", "狺⾐쒒о").intern();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(m4971((char) ((Process.getThreadPriority(0) + 20) >> 6), "滺ﮎ濒汘", (-755265939) - TextUtils.lastIndexOf("", '0'), "꼺\ue364\ueaa1埠ഓ犂突涝紽뾋\u0d49䱊꺸⇀늞\udf91焱㈵숟唫ꖵⱔ\u0019䊍乙㜒ᐵ蕽\ueb2a㉵䛌\u0a63᳛\udaee䲕딧\uda72왺壬\uf0ea鷮\uef4d兎\ua6fe䷨磩쬌ꋨᆉ九䢈", "狺⾐쒒о").intern());
                        sb2.append(iM7106);
                        sb2.append(m4971((char) (46696 - Color.blue(0)), "ᇴ룀棽䲶", TextUtils.indexOf("", "", 0, 0) - 38223855, "椃", "狺⾐쒒о").intern());
                        sb2.append(strM7105);
                        k.m7402(strIntern, sb2.toString());
                    }
                    t.m7582(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.af.2.5.4

                        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
                        private static int f204 = 1;

                        /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
                        private static int f205 = 0;

                        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                        private static int f206 = 58;

                        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                        private static String m4972(int i10, int i11, int i12, String str, boolean z10) {
                            String str2;
                            Object charArray = str;
                            if (str != null) {
                                charArray = str.toCharArray();
                            }
                            char[] cArr = (char[]) charArray;
                            synchronized (b.f640) {
                                try {
                                    char[] cArr2 = new char[i10];
                                    b.f641 = 0;
                                    while (true) {
                                        int i13 = b.f641;
                                        if (i13 >= i10) {
                                            break;
                                        }
                                        b.f643 = cArr[i13];
                                        cArr2[b.f641] = (char) (b.f643 + i11);
                                        int i14 = b.f641;
                                        cArr2[i14] = (char) (cArr2[i14] - f206);
                                        b.f641 = i14 + 1;
                                    }
                                    if (i12 > 0) {
                                        b.f642 = i12;
                                        char[] cArr3 = new char[i10];
                                        System.arraycopy(cArr2, 0, cArr3, 0, i10);
                                        int i15 = b.f642;
                                        System.arraycopy(cArr3, 0, cArr2, i10 - i15, i15);
                                        int i16 = b.f642;
                                        System.arraycopy(cArr3, i16, cArr2, 0, i10 - i16);
                                    }
                                    if (z10) {
                                        char[] cArr4 = new char[i10];
                                        b.f641 = 0;
                                        while (true) {
                                            int i17 = b.f641;
                                            if (i17 >= i10) {
                                                break;
                                            }
                                            cArr4[i17] = cArr2[(i10 - i17) - 1];
                                            b.f641 = i17 + 1;
                                        }
                                        cArr2 = cArr4;
                                    }
                                    str2 = new String(cArr2);
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            return str2;
                        }

                        @Override // com.ironsource.adqualitysdk.sdk.i.it
                        /* JADX INFO: renamed from: ｋ */
                        public final void mo4866() {
                            iw iwVar = AnonymousClass2.this.f193;
                            is isVar2 = isVar;
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(m4972(Color.alpha(0) + 51, (ViewConfiguration.getFadingEdgeLength() >> 16) + 152, 39 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), "\u0011￩ￂ\uffd0\u0016\u0010\u0007\u0018\uffe7\u0006\u0010\u0007\u0015ￂ\n\u0016\u000b\u0019ￂ\t\u0010\u0011\u0014\u0019ￂ\u0016\u0010\u0007\u0019ￂ\t\u0010\u000b\n\u0016\u0007\u000f\u0011\ufff5ￂￜ\u0007\u0015\u0010\u0011\u0012\u0015\u0007\u0014ￂ\u0016", true).intern());
                            sb3.append(iM7106);
                            sb3.append(m4972(Drawable.resolveOpacity(0, 0) + 1, 90 - View.MeasureSpec.getSize(0), 1 - (ViewConfiguration.getLongPressTimeout() >> 16), "\u0000", false).intern());
                            sb3.append(strM7105);
                            iwVar.mo4965(isVar2, sb3.toString());
                            int i10 = f204 + 111;
                            f205 = i10 % 128;
                            if (i10 % 2 != 0) {
                                throw null;
                            }
                        }
                    });
                }

                @Override // com.ironsource.adqualitysdk.sdk.i.iw
                /* JADX INFO: renamed from: ﻛ */
                public final void mo4965(final is isVar, final String str) {
                    t.m7582(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.af.2.5.1
                        @Override // com.ironsource.adqualitysdk.sdk.i.it
                        /* JADX INFO: renamed from: ｋ */
                        public final void mo4866() {
                            AnonymousClass2.this.f193.mo4965(isVar, str);
                        }
                    });
                    int i10 = f194 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
                    f197 = i10 % 128;
                    if (i10 % 2 != 0) {
                        int i11 = 3 / 0;
                    }
                }

                /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                private static String m4971(char c10, String str, int i10, String str2, String str3) {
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
                            char[] cArr4 = (char[]) cArr3.clone();
                            char[] cArr5 = (char[]) cArr.clone();
                            cArr4[0] = (char) (c10 ^ cArr4[0]);
                            cArr5[2] = (char) (cArr5[2] + ((char) i10));
                            int length = cArr2.length;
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
                                    cArr6[i15] = (char) (((((long) (c12 ^ cArr2[i15])) ^ f198) ^ ((long) f196)) ^ ((long) f195));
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
            });
        }
    }

    public af(Context context, ar arVar, an anVar, boolean z10, String str, q qVar) {
        this.f161 = qVar;
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.ironsource.adqualitysdk.sdk.i.af.5

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private static int f222 = 1;

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private static int f223;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static char[] f224 = {'9', 'k', 'f', 'n', 'v', 'r', 'f', 'g', 'W', '2', 'j', 'r', 'n', 'l', 'n', 'a', 'a', 'h', 'b', 'k', 'n', 'g', 'n', 'J', 'B', 'n', 'm', 'p', 239, 245, 238, 240, 239, 237, 238, 243};

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static String m4974(boolean z11, int[] iArr, String str2) throws UnsupportedEncodingException {
                String str3;
                Object bytes = str2;
                if (str2 != null) {
                    bytes = str2.getBytes("ISO-8859-1");
                }
                byte[] bArr = (byte[]) bytes;
                synchronized (i.f2431) {
                    try {
                        int i10 = iArr[0];
                        int i11 = iArr[1];
                        int i12 = iArr[2];
                        int i13 = iArr[3];
                        char[] cArr = new char[i11];
                        System.arraycopy(f224, i10, cArr, 0, i11);
                        if (bArr != null) {
                            char[] cArr2 = new char[i11];
                            i.f2430 = 0;
                            char c10 = 0;
                            while (true) {
                                int i14 = i.f2430;
                                if (i14 >= i11) {
                                    break;
                                }
                                if (bArr[i14] == 1) {
                                    cArr2[i14] = (char) (((cArr[i14] << 1) + 1) - c10);
                                } else {
                                    cArr2[i14] = (char) ((cArr[i14] << 1) - c10);
                                }
                                c10 = cArr2[i14];
                                i.f2430 = i14 + 1;
                            }
                            cArr = cArr2;
                        }
                        if (i13 > 0) {
                            char[] cArr3 = new char[i11];
                            System.arraycopy(cArr, 0, cArr3, 0, i11);
                            int i15 = i11 - i13;
                            System.arraycopy(cArr3, 0, cArr, i15, i13);
                            System.arraycopy(cArr3, i13, cArr, 0, i15);
                        }
                        if (z11) {
                            char[] cArr4 = new char[i11];
                            i.f2430 = 0;
                            while (true) {
                                int i16 = i.f2430;
                                if (i16 >= i11) {
                                    break;
                                }
                                cArr4[i16] = cArr[(i11 - i16) - 1];
                                i.f2430 = i16 + 1;
                            }
                            cArr = cArr4;
                        }
                        if (i12 > 0) {
                            i.f2430 = 0;
                            while (true) {
                                int i17 = i.f2430;
                                if (i17 >= i11) {
                                    break;
                                }
                                cArr[i17] = (char) (cArr[i17] - iArr[2]);
                                i.f2430 = i17 + 1;
                            }
                        }
                        str3 = new String(cArr);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str3;
            }

            @Override // java.lang.Thread.UncaughtExceptionHandler
            public final void uncaughtException(Thread thread, Throwable th) {
                f222 = (f223 + 47) % 128;
                jz.m7379(m4974(true, new int[]{0, 9, 0, 0}, "\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001").intern(), m4974(false, new int[]{9, 18, 0, 6}, "\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001").intern(), m4974(false, new int[]{27, 9, 140, 0}, "\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0000").intern(), th);
                af.this.m4960();
                af.m4931(af.this).uncaughtException(thread, th);
                f222 = (f223 + 61) % 128;
            }
        });
        this.f175 = anVar;
        this.f167 = context;
        jc jcVar = new jc(context, m4951("醱䑇봈횋獔㧮봈횋☿볮鋥嚫\udbd0Ӎ⼦곉㽗ⴶ声䌍亮猲옏᭐揮㡣", 25 - (ViewConfiguration.getScrollDefaultDelay() >> 16)).intern(), m4936(new int[]{387450596, 474987864, 2058778231, -1030605725, -2044381454, 1724633918, 509999549, -1688312414, 1324888717, -1283051616, 831639836, 1032574165}, 24 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))).intern());
        this.f177 = new je(m4951("ꪀ鉅ࣝ枅Ĭ䞀⻍該", View.combineMeasuredStates(0, 0) + 8).intern(), m4951("䪒릌Ĭ䞀㑸㺅", TextUtils.indexOf("", "") + 6).intern(), jcVar);
        int iM4930 = m4930(jcVar);
        this.f176 = new ah(context, arVar, iM4930, m4942(jcVar), ap.m5057().mo5061());
        this.f173 = new ix(context);
        this.f174 = false;
        HandlerThread handlerThread = new HandlerThread(m4936(new int[]{1591236952, 1690648646, -232318798, -1094916011, 584511288, -2023951537, -1958223154, -1263248827}, 14 - (Process.myTid() >> 22)).intern());
        handlerThread.start();
        this.f169 = new Handler(handlerThread.getLooper());
        this.f165 = new ae(iM4930);
        this.f171 = !z10;
        this.f162 = str;
        m4946(true);
        m4926();
    }

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    static /* synthetic */ List m4909(af afVar) {
        int i10 = f157 + 39;
        f156 = i10 % 128;
        int i11 = i10 % 2;
        List<jc.e> list = afVar.f168;
        if (i11 != 0) {
            int i12 = 68 / 0;
        }
        return list;
    }

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    static /* synthetic */ ix m4910(af afVar) {
        int i10 = (f157 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
        f156 = i10;
        ix ixVar = afVar.f173;
        int i11 = i10 + 61;
        f157 = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 14 / 0;
        }
        return ixVar;
    }

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    static /* synthetic */ ah m4912(af afVar) {
        int i10 = f156 + 17;
        f157 = i10 % 128;
        int i11 = i10 % 2;
        ah ahVar = afVar.f176;
        if (i11 != 0) {
            return ahVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    static /* synthetic */ je m4913(af afVar) {
        int i10 = f157 + 69;
        f156 = i10 % 128;
        int i11 = i10 % 2;
        je jeVar = afVar.f177;
        if (i11 == 0) {
            return jeVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    static /* synthetic */ int m4915(af afVar) {
        int i10 = f156 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
        f157 = i10 % 128;
        int i11 = i10 % 2;
        int iM4911 = afVar.m4911();
        if (i11 == 0) {
            int i12 = 61 / 0;
        }
        return iM4911;
    }

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    static /* synthetic */ an m4917(af afVar) {
        int i10 = f157 + 5;
        f156 = i10 % 128;
        int i11 = i10 % 2;
        an anVar = afVar.f175;
        if (i11 == 0) {
            return anVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    static /* synthetic */ String m4919(af afVar) throws UnsupportedEncodingException {
        int i10 = f156 + 67;
        f157 = i10 % 128;
        int i11 = i10 % 2;
        String strM4908 = afVar.m4908();
        if (i11 == 0) {
            int i12 = 74 / 0;
        }
        f156 = (f157 + 17) % 128;
        return strM4908;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    static /* synthetic */ Handler m4921(af afVar) {
        int i10 = f156 + 57;
        int i11 = i10 % 128;
        f157 = i11;
        int i12 = i10 % 2;
        Handler handler = afVar.f169;
        if (i12 == 0) {
            throw null;
        }
        f156 = (i11 + 89) % 128;
        return handler;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    static /* synthetic */ void m4923(af afVar) {
        f157 = (f156 + 47) % 128;
        afVar.m4918();
        int i10 = f156 + 65;
        f157 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    static /* synthetic */ void m4925(af afVar) {
        f157 = (f156 + 87) % 128;
        afVar.m4933(true);
        f157 = (f156 + 21) % 128;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    static /* synthetic */ void m4927(af afVar) {
        int i10 = f156 + 29;
        f157 = i10 % 128;
        afVar.m4948(i10 % 2 == 0);
        f156 = (f157 + 87) % 128;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    static /* synthetic */ void m4929(af afVar) {
        int i10 = f156 + 93;
        f157 = i10 % 128;
        int i11 = i10 % 2;
        afVar.m4922();
        if (i11 == 0) {
            int i12 = 32 / 0;
        }
        f157 = (f156 + 91) % 128;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ Thread.UncaughtExceptionHandler m4931(af afVar) {
        int i10 = f156;
        f157 = (i10 + 3) % 128;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = afVar.f164;
        int i11 = i10 + 21;
        f157 = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 71 / 0;
        }
        return uncaughtExceptionHandler;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ void m4937(af afVar) {
        f157 = (f156 + 65) % 128;
        afVar.m4946(false);
        f157 = (f156 + 69) % 128;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ void m4943(af afVar) {
        f157 = (f156 + 33) % 128;
        afVar.m4928();
        int i10 = f156 + 105;
        f157 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ q m4947(af afVar) {
        int i10 = f157;
        f156 = (i10 + 17) % 128;
        q qVar = afVar.f161;
        int i11 = i10 + 5;
        f156 = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 52 / 0;
        }
        return qVar;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ ae m4950(af afVar) {
        int i10 = f157;
        int i11 = i10 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f156 = i11 % 128;
        int i12 = i11 % 2;
        ae aeVar = afVar.f165;
        if (i12 != 0) {
            throw null;
        }
        int i13 = i10 + 103;
        f156 = i13 % 128;
        if (i13 % 2 == 0) {
            return aeVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    private String m4908() throws UnsupportedEncodingException {
        if (ap.m5057().mo5075()) {
            return m4916().m5049();
        }
        int i10 = f157 + 29;
        f156 = i10 % 128;
        if (i10 % 2 != 0) {
            m4916().m5051();
            throw null;
        }
        String strM5051 = m4916().m5051();
        int i11 = f156 + 101;
        f157 = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 88 / 0;
        }
        return strM5051;
    }

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private int m4911() {
        int i10 = f156 + 21;
        f157 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 0 / 0;
            if (m4916() == null) {
                return 100;
            }
        } else if (m4916() == null) {
            return 100;
        }
        if (ap.m5057().mo5075()) {
            return 100;
        }
        f157 = (f156 + 3) % 128;
        return m4916().m5055();
    }

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private synchronized boolean m4914() {
        boolean z10;
        int i10 = f156;
        z10 = this.f172;
        f157 = (i10 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        return z10;
    }

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private synchronized ao m4916() {
        ao aoVarMo5072;
        try {
            int i10 = f156 + 55;
            f157 = i10 % 128;
            if (i10 % 2 == 0) {
                aoVarMo5072 = ap.m5057().mo5072();
                int i11 = 41 / 0;
            } else {
                aoVarMo5072 = ap.m5057().mo5072();
            }
        } catch (Throwable th) {
            throw th;
        }
        return aoVarMo5072;
    }

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private synchronized void m4918() {
        if (m4920()) {
            f156 = (f157 + 111) % 128;
            if (!TextUtils.isEmpty(this.f176.m7306().m5145()) && !m4914()) {
                m4948(true);
                k.m7402(m4951("ꙻ짲声䌍亮猲옏᭐揮㡣", (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 9).intern(), m4951("ᵯ믁\udc5d㇟ಂ쏯瀷༐䪒릌Ĭ䞀⻍該砦ƾ⩣〲\ueef8貪⒨녕믵꯲뙲엇", 25 - Color.alpha(0)).intern());
                this.f177.m7226(m4916().m5053(), new AnonymousClass1());
                f157 = (f156 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE) % 128;
            }
        }
    }

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private synchronized boolean m4920() {
        boolean z10;
        int i10 = f156;
        z10 = this.f174;
        int i11 = i10 + 73;
        f157 = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
        return z10;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private void m4922() {
        int i10 = f157;
        f156 = (i10 + 77) % 128;
        if (this.f171) {
            int i11 = i10 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
            f156 = i11 % 128;
            if (i11 % 2 != 0) {
                m4962();
                throw null;
            }
            m4962();
        }
        this.f171 = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m4924() {
        /*
            r2 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.af.f157
            int r0 = r0 + 49
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.af.f156 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L15
            com.ironsource.adqualitysdk.sdk.i.ir r0 = r2.f166
            r1 = 10
            int r1 = r1 / 0
            if (r0 == 0) goto L2c
            goto L19
        L15:
            com.ironsource.adqualitysdk.sdk.i.ir r0 = r2.f166
            if (r0 == 0) goto L2c
        L19:
            com.ironsource.adqualitysdk.sdk.i.ix r0 = r2.f173
            com.ironsource.adqualitysdk.sdk.i.iz r0 = r0.m7129()
            com.ironsource.adqualitysdk.sdk.i.ir r1 = r2.f166
            r0.m7163(r1)
            int r0 = com.ironsource.adqualitysdk.sdk.i.af.f156
            int r0 = r0 + 99
            int r0 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.af.f157 = r0
        L2c:
            com.ironsource.adqualitysdk.sdk.i.jo r0 = r2.f163
            r0.m7292()
            r0 = 0
            r2.f163 = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.af.m4924():void");
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private void m4926() {
        this.f166 = new ir() { // from class: com.ironsource.adqualitysdk.sdk.i.af.6
            @Override // com.ironsource.adqualitysdk.sdk.i.ir
            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            public final void mo4975() {
                af.m4943(af.this);
            }
        };
        this.f173.m7129().m7161(this.f166);
        this.f163 = new jo(new jn() { // from class: com.ironsource.adqualitysdk.sdk.i.af.7

            /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
            private static int f227 = 0;

            /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
            private static short[] f228 = null;

            /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
            private static int f229 = 1;

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private static int f230 = 98;

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private static int f231 = -837125172;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static byte[] f232 = {-59, -47, -16, -89, -18, -33, 39, 125, -118, 124, 50, 44, -124, 82, 0, 116, 9, -74, -35, 123, 113, 9, 115, 11, 103, 122, -73, -65, -1, 123, 123, 120, 121, -73, -42, 121, 3, 120, 83, 0, 0, 0};

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static int f233 = 2116888380;

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            static /* synthetic */ JSONObject m4977(Activity activity) {
                int i10 = f229 + 1;
                f227 = i10 % 128;
                if (i10 % 2 != 0) {
                    m4978(activity);
                    throw null;
                }
                JSONObject jSONObjectM4978 = m4978(activity);
                int i11 = f229 + 85;
                f227 = i11 % 128;
                if (i11 % 2 != 0) {
                    int i12 = 77 / 0;
                }
                return jSONObjectM4978;
            }

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static JSONObject m4978(Activity activity) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(m4976((short) (ExpandableListView.getPackedPositionChild(0L) + 48), (-90) - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), (byte) (12 - View.resolveSize(0, 0)), 837125172 - (ViewConfiguration.getWindowTouchSlop() >> 8), View.resolveSizeAndState(0, 0, 0) - 2116888283).intern(), activity.getClass().getName());
                } catch (JSONException unused) {
                    k.m7411(m4976((short) (36 - View.MeasureSpec.makeMeasureSpec(0, 0)), (-90) - ((byte) KeyEvent.getModifierMetaStateMask()), (byte) (90 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), Color.argb(0, 0, 0, 0) + 837125178, (-2116888316) - MotionEvent.axisFromString("")).intern(), m4976((short) ((-63) - Color.red(0)), (-72) - View.MeasureSpec.getSize(0), (byte) ((ViewConfiguration.getDoubleTapTimeout() >> 16) + 57), (ViewConfiguration.getPressedStateDuration() >> 16) + 837125186, (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 2116888312).intern());
                }
                int i10 = f227 + 3;
                f229 = i10 % 128;
                if (i10 % 2 != 0) {
                    return jSONObject;
                }
                throw null;
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.jn
            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            public final void mo4979(final Activity activity) {
                t.m7577(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.af.7.3

                    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
                    private static char f235 = 6915;

                    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
                    private static int f236 = 1;

                    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
                    private static int f237 = 0;

                    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                    private static char f238 = 12310;

                    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                    private static char f239 = 16348;

                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    private static char f240 = 58776;

                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    private static String m4981(String str, int i10) {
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
                                            char c12 = (char) (c10 - (((c11 + i12) ^ ((c11 << 4) + f239)) ^ ((c11 >>> 5) + f235)));
                                            cArr3[1] = c12;
                                            cArr3[0] = (char) (c11 - (((c12 >>> 5) + f238) ^ ((c12 + i12) ^ ((c12 << 4) + f240))));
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

                    @Override // com.ironsource.adqualitysdk.sdk.i.it
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo4866() {
                        f237 = (f236 + 73) % 128;
                        af.m4947(af.this).onEvent(m4981("馆\ue3c9藺瑩\ue12dꋂ빃릸矍矉", 10 - ((Process.getThreadPriority(0) + 20) >> 6)).intern());
                        af.this.m4963(m4981("馆\ue3c9藺瑩\ue12dꋂ빃릸矍矉", 10 - (Process.myTid() >> 22)).intern(), AnonymousClass7.m4977(activity));
                        int i10 = f236 + 61;
                        f237 = i10 % 128;
                        if (i10 % 2 != 0) {
                            int i11 = 40 / 0;
                        }
                    }
                });
                int i10 = f229 + 105;
                f227 = i10 % 128;
                if (i10 % 2 != 0) {
                    throw null;
                }
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.jn
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void mo4980(final Activity activity) {
                t.m7577(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.af.7.5

                    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
                    private static short[] f243 = null;

                    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
                    private static int f244 = 0;

                    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
                    private static byte[] f245 = {-4, -16, 0, -8, -2, 11, -16, 16, -23, -5, 15, -15, 6, 0};

                    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
                    private static int f246 = 1;

                    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                    private static int f247 = 69;

                    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                    private static int f248 = 105568849;

                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    private static int f249 = 771562940;

                    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                    private static String m4982(short s10, int i10, byte b10, int i11, int i12) {
                        String string;
                        synchronized (o.f2973) {
                            try {
                                StringBuilder sb2 = new StringBuilder();
                                int i13 = f247;
                                int i14 = i10 + i13;
                                int i15 = i14 == -1 ? 1 : 0;
                                if (i15 != 0) {
                                    byte[] bArr = f245;
                                    i14 = bArr != null ? (byte) (bArr[f249 + i11] + i13) : (short) (f243[f249 + i11] + i13);
                                }
                                if (i14 > 0) {
                                    o.f2975 = ((i11 + i14) - 2) + f249 + i15;
                                    o.f2977 = b10;
                                    char c10 = (char) (i12 + f248);
                                    o.f2976 = c10;
                                    sb2.append(c10);
                                    o.f2978 = o.f2976;
                                    o.f2974 = 1;
                                    while (o.f2974 < i14) {
                                        byte[] bArr2 = f245;
                                        if (bArr2 != null) {
                                            int i16 = o.f2975;
                                            o.f2975 = i16 - 1;
                                            o.f2976 = (char) (o.f2978 + (((byte) (bArr2[i16] + s10)) ^ o.f2977));
                                        } else {
                                            short[] sArr = f243;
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

                    @Override // com.ironsource.adqualitysdk.sdk.i.it
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo4866() {
                        f244 = (f246 + 83) % 128;
                        af.m4947(af.this).onEvent(m4982((short) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 3), View.combineMeasuredStates(0, 0) - 55, (byte) (ViewConfiguration.getFadingEdgeLength() >> 16), (-771562940) - View.getDefaultSize(0, 0), (-105568747) - (ViewConfiguration.getFadingEdgeLength() >> 16)).intern());
                        af.this.m4963(m4982((short) (3 - (ViewConfiguration.getLongPressTimeout() >> 16)), (-55) - TextUtils.indexOf("", ""), (byte) ('0' - AndroidCharacter.getMirror('0')), (-771562940) - (ViewConfiguration.getKeyRepeatDelay() >> 16), (ViewConfiguration.getDoubleTapTimeout() >> 16) - 105568747).intern(), AnonymousClass7.m4977(activity));
                        f244 = (f246 + 75) % 128;
                    }
                });
                int i10 = f227 + 95;
                f229 = i10 % 128;
                if (i10 % 2 == 0) {
                    throw null;
                }
            }

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private static String m4976(short s10, int i10, byte b10, int i11, int i12) {
                String string;
                synchronized (o.f2973) {
                    try {
                        StringBuilder sb2 = new StringBuilder();
                        int i13 = f230;
                        int i14 = i10 + i13;
                        int i15 = i14 == -1 ? 1 : 0;
                        if (i15 != 0) {
                            byte[] bArr = f232;
                            i14 = bArr != null ? (byte) (bArr[f231 + i11] + i13) : (short) (f228[f231 + i11] + i13);
                        }
                        if (i14 > 0) {
                            o.f2975 = ((i11 + i14) - 2) + f231 + i15;
                            o.f2977 = b10;
                            char c10 = (char) (i12 + f233);
                            o.f2976 = c10;
                            sb2.append(c10);
                            o.f2978 = o.f2976;
                            o.f2974 = 1;
                            while (o.f2974 < i14) {
                                byte[] bArr2 = f232;
                                if (bArr2 != null) {
                                    int i16 = o.f2975;
                                    o.f2975 = i16 - 1;
                                    o.f2976 = (char) (o.f2978 + (((byte) (bArr2[i16] + s10)) ^ o.f2977));
                                } else {
                                    short[] sArr = f228;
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
        });
        jg.m7241().m7247(new ji() { // from class: com.ironsource.adqualitysdk.sdk.i.af.10
            @Override // com.ironsource.adqualitysdk.sdk.i.ji, com.ironsource.adqualitysdk.sdk.i.jh
            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            public final void mo4967(Activity activity) {
                af.this.m4960();
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.ji, com.ironsource.adqualitysdk.sdk.i.jh
            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            public final void mo4968(Activity activity) {
                af.m4929(af.this);
            }
        });
        ap.m5057().mo5081(new av() { // from class: com.ironsource.adqualitysdk.sdk.i.af.12
            @Override // com.ironsource.adqualitysdk.sdk.i.av
            /* JADX INFO: renamed from: ｋ */
            public final void mo4907() {
                af.m4925(af.this);
            }
        });
        int i10 = f157 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f156 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private void m4928() {
        f156 = (f157 + 83) % 128;
        m4946(false);
        int i10 = f157 + 9;
        f156 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 31 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ boolean m4934(af afVar, ai aiVar) {
        f157 = (f156 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE) % 128;
        boolean zM4935 = afVar.m4935(aiVar);
        f157 = (f156 + 9) % 128;
        return zM4935;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ void m4938(af afVar, List list, iw iwVar) {
        int i10 = f157 + 83;
        f156 = i10 % 128;
        int i11 = i10 % 2;
        afVar.m4952((List<ai>) list, iwVar);
        if (i11 != 0) {
            throw null;
        }
        f156 = (f157 + 7) % 128;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ void m4944(af afVar, JSONObject jSONObject, it itVar) {
        f157 = (f156 + 65) % 128;
        afVar.m4940(jSONObject, itVar);
        int i10 = f157 + 33;
        f156 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ boolean m4949(af afVar, int i10) {
        f157 = (f156 + 105) % 128;
        boolean zM4941 = afVar.m4941(i10);
        int i11 = f156 + 25;
        f157 = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 86 / 0;
        }
        return zM4941;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public final String m4954() {
        String strM4942 = m4942(new jc(this.f167, m4951("醱䑇봈횋獔㧮봈횋☿볮鋥嚫\udbd0Ӎ⼦곉㽗ⴶ声䌍亮猲옏᭐揮㡣", 25 - View.getDefaultSize(0, 0)).intern(), m4936(new int[]{387450596, 474987864, 2058778231, -1030605725, -2044381454, 1724633918, 509999549, -1688312414, 1324888717, -1283051616, 831639836, 1032574165}, TextUtils.indexOf("", "", 0) + 24).intern()));
        f157 = (f156 + 39) % 128;
        return strM4942;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m4962() {
        t.m7577(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.af.9

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private static int f262 = 0;

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private static int[] f263 = {-335285559, 575612413, -1455603893, -1746350853, -760596938, -596859684, -339129701, -1808786231, -875421076, -1680890290, 747706652, -1467607934, -122346896, 779881487, 1758472205, -476216456, 108660268, 1919530073};

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static int f264 = 1;

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private static String m4984(int[] iArr, int i10) {
                String str;
                synchronized (e.f1914) {
                    try {
                        char[] cArr = new char[4];
                        char[] cArr2 = new char[iArr.length << 1];
                        int[] iArr2 = (int[]) f263.clone();
                        e.f1913 = 0;
                        while (true) {
                            int i11 = e.f1913;
                            if (i11 < iArr.length) {
                                int i12 = iArr[i11];
                                char c10 = (char) (i12 >> 16);
                                cArr[0] = c10;
                                char c11 = (char) i12;
                                cArr[1] = c11;
                                char c12 = (char) (iArr[i11 + 1] >> 16);
                                cArr[2] = c12;
                                char c13 = (char) iArr[i11 + 1];
                                cArr[3] = c13;
                                e.f1915 = (c10 << 16) + c11;
                                e.f1912 = (c12 << 16) + c13;
                                e.m6722(iArr2);
                                for (int i13 = 0; i13 < 16; i13++) {
                                    int i14 = e.f1915 ^ iArr2[i13];
                                    e.f1915 = i14;
                                    e.f1912 = e.m6723(i14) ^ e.f1912;
                                    int i15 = e.f1915;
                                    e.f1915 = e.f1912;
                                    e.f1912 = i15;
                                }
                                int i16 = e.f1915;
                                e.f1915 = e.f1912;
                                e.f1912 = i16;
                                e.f1912 = i16 ^ iArr2[16];
                                e.f1915 ^= iArr2[17];
                                int i17 = e.f1913;
                                int i18 = e.f1915;
                                cArr[0] = (char) (i18 >>> 16);
                                cArr[1] = (char) i18;
                                int i19 = e.f1912;
                                cArr[2] = (char) (i19 >>> 16);
                                cArr[3] = (char) i19;
                                e.m6722(iArr2);
                                int i20 = e.f1913;
                                cArr2[i20 << 1] = cArr[0];
                                cArr2[(i20 << 1) + 1] = cArr[1];
                                cArr2[(i20 << 1) + 2] = cArr[2];
                                cArr2[(i20 << 1) + 3] = cArr[3];
                                e.f1913 = i20 + 2;
                            } else {
                                str = new String(cArr2, 0, i10);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str;
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                af.m4947(af.this).onEvent(m4984(new int[]{-503296972, 1081048589, -1082208148, 432458241, -893812605, -1918110607, 499833519, -1470073981}, (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 12).intern());
                af.this.m4963(m4984(new int[]{-503296972, 1081048589, -1082208148, 432458241, -893812605, -1918110607, 499833519, -1470073981}, (ViewConfiguration.getFadingEdgeLength() >> 16) + 13).intern(), new JSONObject());
                f262 = (f264 + 11) % 128;
            }
        });
        int i10 = f157 + 25;
        f156 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 49 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private synchronized void m4933(boolean z10) {
        try {
            int i10 = f156 + 7;
            f157 = i10 % 128;
            if (i10 % 2 == 0) {
                this.f174 = true;
            } else {
                this.f174 = true;
            }
            m4946(true);
            int i11 = f156 + 43;
            f157 = i11 % 128;
            if (i11 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final synchronized void m4958(ag agVar) {
        f156 = (f157 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE) % 128;
        this.f170.add(agVar);
        int i10 = f156 + 41;
        f157 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final void m4960() {
        f157 = (f156 + 99) % 128;
        try {
            this.f171 = true;
            m4955();
            m4957();
            int i10 = f157 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE;
            f156 = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 49 / 0;
            }
        } catch (Exception e10) {
            jz.m7384(m4951("ꙻ짲声䌍亮猲옏᭐揮㡣", KeyEvent.normalizeMetaState(0) + 9).intern(), m4951("\ueb15崵⩣〲쟐\uec1eಂ쏯꒙끗\ue6b9῭㐒え쏧䝛\ud8a6신膇毞燦￣较珁\udc5d㇟", 26 - TextUtils.indexOf("", "")).intern(), e10, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0028 A[Catch: all -> 0x0015, TryCatch #1 {all -> 0x0015, blocks: (B:3:0x0001, B:5:0x000e, B:12:0x001d, B:14:0x0028, B:15:0x002e, B:18:0x0035, B:19:0x0036, B:10:0x0017, B:16:0x0033), top: B:26:0x0001, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002e A[Catch: all -> 0x0015, TRY_LEAVE, TryCatch #1 {all -> 0x0015, blocks: (B:3:0x0001, B:5:0x000e, B:12:0x001d, B:14:0x0028, B:15:0x002e, B:18:0x0035, B:19:0x0036, B:10:0x0017, B:16:0x0033), top: B:26:0x0001, inners: #0 }] */
    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void m4961() {
        /*
            r3 = this;
            monitor-enter(r3)
            int r0 = com.ironsource.adqualitysdk.sdk.i.af.f157     // Catch: java.lang.Throwable -> L15
            int r0 = r0 + 73
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.af.f156 = r1     // Catch: java.lang.Throwable -> L15
            int r0 = r0 % 2
            r2 = 0
            if (r0 == 0) goto L17
            r3.f174 = r2     // Catch: java.lang.Throwable -> L15
            android.os.Handler r0 = r3.f169     // Catch: java.lang.Throwable -> L15
            if (r0 == 0) goto L36
            goto L1d
        L15:
            r0 = move-exception
            goto L40
        L17:
            r3.f174 = r2     // Catch: java.lang.Throwable -> L15
            android.os.Handler r0 = r3.f169     // Catch: java.lang.Throwable -> L15
            if (r0 == 0) goto L36
        L1d:
            int r1 = r1 + 101
            int r0 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.af.f157 = r0     // Catch: java.lang.Throwable -> L15
            int r1 = r1 % 2
            r0 = 0
            if (r1 == 0) goto L2e
            android.os.Handler r1 = r3.f169     // Catch: java.lang.Throwable -> L15
            r1.removeCallbacksAndMessages(r0)     // Catch: java.lang.Throwable -> L15
            goto L36
        L2e:
            android.os.Handler r1 = r3.f169     // Catch: java.lang.Throwable -> L15
            r1.removeCallbacksAndMessages(r0)     // Catch: java.lang.Throwable -> L15
            throw r0     // Catch: java.lang.Throwable -> L34
        L34:
            r0 = move-exception
            throw r0     // Catch: java.lang.Throwable -> L15
        L36:
            com.ironsource.adqualitysdk.sdk.i.ix r0 = r3.f173     // Catch: java.lang.Throwable -> L15
            r0.m7128()     // Catch: java.lang.Throwable -> L15
            r3.m4924()     // Catch: java.lang.Throwable -> L15
            monitor-exit(r3)
            return
        L40:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L15
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.af.m4961():void");
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m4963(String str, JSONObject jSONObject) {
        int i10 = f156 + 27;
        f157 = i10 % 128;
        int i11 = i10 % 2;
        m4945(str, jSONObject, (JSONObject) null);
        if (i11 == 0) {
            throw null;
        }
        f157 = (f156 + 5) % 128;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private void m4952(List<ai> list, iw iwVar) {
        JSONArray jSONArray = new JSONArray();
        Iterator<ai> it = list.iterator();
        f156 = (f157 + 69) % 128;
        while (!(!it.hasNext())) {
            ai next = it.next();
            JSONObject jSONObjectM5006 = next.m5006();
            if (!jSONObjectM5006.has(m4951("쩾\ude44揮㡣", 3 - ((Process.getThreadPriority(0) + 20) >> 6)).intern())) {
                try {
                    jSONObjectM5006.put(m4951("쩾\ude44揮㡣", 3 - (ViewConfiguration.getTapTimeout() >> 16)).intern(), jSONObjectM5006.optLong(ii.f2538));
                } catch (JSONException unused) {
                }
            }
            if (this.f165.m4905(jSONObjectM5006)) {
                int i10 = f157 + 79;
                f156 = i10 % 128;
                if (i10 % 2 != 0) {
                    this.f177.m7228(next.m5004(), (it) null);
                    throw null;
                }
                this.f177.m7228(next.m5004(), (it) null);
            }
            jSONArray.put(jSONObjectM5006);
        }
        this.f176.m4993(jSONArray, this.f173.m7129().m7164(), new AnonymousClass2(jSONArray, list, iwVar));
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final void m4957() {
        synchronized (this) {
            try {
                Handler handler = this.f169;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
                m4946(true);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private void m4945(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        f156 = (f157 + 57) % 128;
        m4959(str, jSONObject, jSONObject2, null);
        f156 = (f157 + 53) % 128;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final synchronized void m4956(jc.e eVar) {
        int i10 = f156 + 31;
        f157 = i10 % 128;
        if (i10 % 2 == 0) {
            this.f168.add(eVar);
            throw null;
        }
        this.f168.add(eVar);
        f156 = (f157 + 37) % 128;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m4942(jc jcVar) {
        int i10 = f156 + 29;
        f157 = i10 % 128;
        if (i10 % 2 == 0) {
            String strM7194 = jcVar.m7194(m4951("ᳱ䵔䁺ﭺ╴ࣖ拘쫠늢ꦣ褵僺\ua7cf䜃ጚ䞷", 6 / TextUtils.indexOf("", "", 1, 0)).intern());
            if (!TextUtils.isEmpty(strM7194)) {
                return strM7194;
            }
        } else {
            String strM71942 = jcVar.m7194(m4951("ᳱ䵔䁺ﭺ╴ࣖ拘쫠늢ꦣ褵僺\ua7cf䜃ጚ䞷", TextUtils.indexOf("", "", 0, 0) + 16).intern());
            if (!TextUtils.isEmpty(strM71942)) {
                return strM71942;
            }
        }
        String string = UUID.randomUUID().toString();
        jcVar.m7198(m4951("ᳱ䵔䁺ﭺ╴ࣖ拘쫠늢ꦣ褵僺\ua7cf䜃ጚ䞷", 17 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))).intern(), string);
        f157 = (f156 + 1) % 128;
        return string;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m4955() {
        t.m7577(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.af.4

            /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
            private static int f215 = 1;

            /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
            private static int f216 = 0;

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private static char[] f217 = {289, 285, 268, 288, 274, 283, 273};

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private static boolean f218 = true;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static int f219 = 173;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static boolean f220 = true;

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private static String m4973(int i10, String str, int[] iArr, String str2) throws UnsupportedEncodingException {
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
                        char[] cArr2 = f217;
                        int i11 = f219;
                        if (f220) {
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
                        if (f218) {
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

            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                af.m4947(af.this).onEvent(m4973(TextUtils.getTrimmedLength("") + 127, null, null, "\u0087\u0086\u0085\u0083\u0084\u0084\u0085\u0084\u0083\u0082\u0081").intern());
                af.this.m4963(m4973(127 - (ViewConfiguration.getScrollBarSize() >> 8), null, null, "\u0087\u0086\u0085\u0083\u0084\u0084\u0085\u0084\u0083\u0082\u0081").intern(), new JSONObject());
                f216 = (f215 + 75) % 128;
            }
        });
        f156 = (f157 + 67) % 128;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final void m4959(String str, JSONObject jSONObject, JSONObject jSONObject2, final it itVar) {
        String strIntern = m4951("ꙻ짲声䌍亮猲옏᭐揮㡣", (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 9).intern();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m4951("ꗣ蟆\ue13b\ue5ce╴ࣖ濿䫺燙ை뇬障\udc5d㇟鸦썙\ue438㥎ₔ\u0bbcႳꖒ", Process.getGidForName("") + 23).intern());
        sb2.append(str);
        sb2.append(m4951("ŗ苷폺庍\ueea3讲᧘\ue538醱䑇ⱽ欫ಂ쏯슷\ud85b侲ᳱ", 16 - TextUtils.lastIndexOf("", '0')).intern());
        k.m7412(strIntern, sb2.toString(), jSONObject);
        try {
            if (m4916().m5056().contains(str)) {
                String strIntern2 = m4951("ꙻ짲声䌍亮猲옏᭐揮㡣", 9 - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(m4936(new int[]{547324693, 72391968, 987749148, 1549726187, 2088260897, 2124230466, 1235352098, 791701827, 278745183, -1658947510, 1915771861, 1493463052, 189593146, -513617664, -827187641, 1546855410}, Color.rgb(0, 0, 0) + 16777245).intern());
                sb3.append(str);
                sb3.append(m4951("釓㢗᧘\ue538ນタ䁥얪뭤\ue732뗐붴䃧㫺뇬障ᓵ\ue30c輾퀄⡣悔", (ViewConfiguration.getWindowTouchSlop() >> 8) + 21).intern());
                k.m7402(strIntern2, sb3.toString());
                f157 = (f156 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
                return;
            }
            String strIntern3 = m4951("ꙻ짲声䌍亮猲옏᭐揮㡣", KeyEvent.keyCodeFromString("") + 9).intern();
            StringBuilder sb4 = new StringBuilder();
            sb4.append(m4951("ꗣ蟆\ue13b\ue5ce╴ࣖ濿䫺燙ை뇬障\udc5d㇟鸦썙\ue438㥎ₔ\u0bbcŗ苷폺庍\ueea3讲\udbf4ᩔ渼\uaa3cႳꖒ", 32 - View.MeasureSpec.getMode(0)).intern());
            sb4.append(str);
            k.m7402(strIntern3, sb4.toString());
            this.f176.m4994(str, jSONObject, jSONObject2, this.f173.m7129().m7164(), new ah.a() { // from class: com.ironsource.adqualitysdk.sdk.i.af.8
                @Override // com.ironsource.adqualitysdk.sdk.i.ah.a
                public void onEventGenerated(JSONObject jSONObject3) {
                    af.m4950(af.this).m4905(jSONObject3);
                    af.m4944(af.this, jSONObject3, new it() { // from class: com.ironsource.adqualitysdk.sdk.i.af.8.3

                        /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
                        private static int f254 = 0;

                        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
                        private static int f255 = 1;

                        /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
                        private static short[] f256 = null;

                        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                        private static int f257 = -325681353;

                        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                        private static byte[] f258 = {-11, -52, -74, -79, -73, -55, -57, -81, -23, 12, 15, 22, 5, 31, 9, 12, 19, 14, 60, -27, 15, 95, -10, -42, 22, 25, -1, 65, -15, 6, 25, 2, 99, -62, 21, 89, -66, 19, 13, 16, 61};

                        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                        private static int f259 = 20;

                        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                        private static int f260 = 1545004222;

                        @Override // com.ironsource.adqualitysdk.sdk.i.it
                        /* JADX INFO: renamed from: ｋ */
                        public final void mo4866() {
                            int i10 = f255 + 59;
                            f254 = i10 % 128;
                            if (i10 % 2 != 0) {
                                af.m4937(af.this);
                                int i11 = 34 / 0;
                                if (itVar == null) {
                                    return;
                                }
                            } else {
                                af.m4937(af.this);
                                if (itVar == null) {
                                    return;
                                }
                            }
                            try {
                                itVar.mo4866();
                                int i12 = f255 + 57;
                                f254 = i12 % 128;
                                if (i12 % 2 != 0) {
                                    throw null;
                                }
                            } catch (Exception e10) {
                                jz.m7389(m4983((short) (69 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), (-21) - Color.blue(0), (byte) ((-1) - TextUtils.lastIndexOf("", '0')), TextUtils.indexOf((CharSequence) "", '0', 0) + 325681354, (-1545004157) - (ViewConfiguration.getScrollDefaultDelay() >> 16)).intern(), m4983((short) ((-17) - TextUtils.lastIndexOf("", '0')), (-21) - TextUtils.getTrimmedLength(""), (byte) ((-1) - MotionEvent.axisFromString("")), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 325681363, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) - 1545004153).intern(), e10, false, false, true);
                            }
                        }

                        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                        private static String m4983(short s10, int i10, byte b10, int i11, int i12) {
                            String string;
                            synchronized (o.f2973) {
                                try {
                                    StringBuilder sb5 = new StringBuilder();
                                    int i13 = f259;
                                    int i14 = i10 + i13;
                                    int i15 = i14 == -1 ? 1 : 0;
                                    if (i15 != 0) {
                                        byte[] bArr = f258;
                                        if (bArr != null) {
                                            i14 = (byte) (bArr[f257 + i11] + i13);
                                        } else {
                                            i14 = (short) (f256[f257 + i11] + i13);
                                        }
                                    }
                                    if (i14 > 0) {
                                        o.f2975 = ((i11 + i14) - 2) + f257 + i15;
                                        o.f2977 = b10;
                                        char c10 = (char) (i12 + f260);
                                        o.f2976 = c10;
                                        sb5.append(c10);
                                        o.f2978 = o.f2976;
                                        o.f2974 = 1;
                                        while (o.f2974 < i14) {
                                            byte[] bArr2 = f258;
                                            if (bArr2 != null) {
                                                int i16 = o.f2975;
                                                o.f2975 = i16 - 1;
                                                o.f2976 = (char) (o.f2978 + (((byte) (bArr2[i16] + s10)) ^ o.f2977));
                                            } else {
                                                short[] sArr = f256;
                                                int i17 = o.f2975;
                                                o.f2975 = i17 - 1;
                                                o.f2976 = (char) (o.f2978 + (((short) (sArr[i17] + s10)) ^ o.f2977));
                                            }
                                            sb5.append(o.f2976);
                                            o.f2978 = o.f2976;
                                            o.f2974++;
                                        }
                                    }
                                    string = sb5.toString();
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            return string;
                        }
                    });
                }
            });
            int i10 = f156 + 11;
            f157 = i10 % 128;
            if (i10 % 2 == 0) {
                throw null;
            }
        } catch (Exception e10) {
            jz.m7389(m4951("ꙻ짲声䌍亮猲옏᭐揮㡣", (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 9).intern(), m4951("\ueb15崵⩣〲쟐\uec1eಂ쏯慲ἎĬ䞀䔗Ց\ue438㥎ₔ\u0bbc", TextUtils.getCapsMode("", 0, 0) + 18).intern(), e10, false, false, true);
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static JSONObject m4932(String str, String str2, String str3, String str4, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put(m4951("輾퀄곷\uef9fㄬ앵", MotionEvent.axisFromString("") + 6).intern(), str);
            jSONObject2.put(m4951("輾퀄ᤕⲷㄬ앵", (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 6).intern(), str2);
            jSONObject2.put(m4936(new int[]{-380596999, 1982887758, 89789499, -2143298612}, Color.argb(0, 0, 0, 0) + 6).intern(), str3);
            if (!TextUtils.isEmpty(str4)) {
                jSONObject2.put(m4951("輾퀄ᳱ䵔寏壠", 5 - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern(), str4);
            }
            if (jSONObject != null) {
                kb.m7438(jSONObject2, jSONObject);
                f156 = (f157 + 93) % 128;
            }
        } catch (JSONException e10) {
            k.m7410(m4951("ꙻ짲声䌍亮猲옏᭐揮㡣", (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 9).intern(), m4936(new int[]{-1355316291, -43762099, -765190103, 863317383, -2142343968, 2044395387, -919030865, -1662458414, -584172068, -997172621, 760068155, -908894733, 1105937892, 1567171900}, 26 - TextUtils.getTrimmedLength("")).intern(), e10);
        }
        f157 = (f156 + 11) % 128;
        return jSONObject2;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private synchronized void m4948(boolean z10) {
        try {
            int i10 = f156 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE;
            int i11 = i10 % 128;
            f157 = i11;
            if (i10 % 2 == 0) {
                this.f172 = z10;
                throw null;
            }
            this.f172 = z10;
            int i12 = i11 + 17;
            f156 = i12 % 128;
            if (i12 % 2 != 0) {
                throw null;
            }
        } catch (Throwable th) {
            throw th;
        }
        throw th;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private boolean m4941(int i10) {
        if (i10 < m4916().m5053()) {
            return false;
        }
        int i11 = f156 + 35;
        int i12 = i11 % 128;
        f157 = i12;
        boolean z10 = i11 % 2 != 0;
        int i13 = i12 + 63;
        f156 = i13 % 128;
        if (i13 % 2 != 0) {
            int i14 = 99 / 0;
        }
        return z10;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private void m4953(final JSONObject jSONObject) {
        final ArrayList arrayList;
        if (s.m7541().m7566()) {
            synchronized (this) {
                arrayList = new ArrayList(this.f170);
            }
            t.m7582(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.af.3
                @Override // com.ironsource.adqualitysdk.sdk.i.it
                /* JADX INFO: renamed from: ｋ */
                public final void mo4866() {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((ag) it.next()).onEventReceived(jSONObject);
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m4940(JSONObject jSONObject, it itVar) {
        m4939(jSONObject);
        ai aiVar = new ai(je.m7215(jSONObject));
        aiVar.m5009(m4916().m5054());
        this.f177.m7228(aiVar.m5004(), itVar);
        m4953(aiVar.m5006());
        t.m7582(itVar);
        int i10 = f156 + 105;
        f157 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 90 / 0;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private synchronized void m4946(final boolean z10) {
        this.f177.m7225(new je.b() { // from class: com.ironsource.adqualitysdk.sdk.i.af.11
            @Override // com.ironsource.adqualitysdk.sdk.i.je.b
            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            public final void mo4969(int i10) {
                af.m4921(af.this).removeCallbacksAndMessages(null);
                af.m4921(af.this).postDelayed(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.af.11.4

                    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
                    private static int f182 = 0;

                    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
                    private static int f183 = 1;

                    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                    private static char f184 = 50248;

                    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                    private static char f185 = 40943;

                    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                    private static char f186 = 57424;

                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    private static char f187 = 1279;

                    @Override // com.ironsource.adqualitysdk.sdk.i.it
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo4866() {
                        int i11 = f183 + 47;
                        f182 = i11 % 128;
                        try {
                            if (i11 % 2 != 0) {
                                af.m4923(af.this);
                                int i12 = 37 / 0;
                            } else {
                                af.m4923(af.this);
                            }
                        } catch (Throwable th) {
                            k.m7396(m4970("隸ﶲՊ\uf116춣襣貺䩒툋쫰", 9 - View.getDefaultSize(0, 0)).intern(), m4970("ﭳ铡ࠖ鮙⻲≽㆕㛶ਪ釷பꮃㄿ\uf331堔䚫\ue791抦ϐ딐顑簪ࠖ鮙\uf5da〟垁䊄畃뙯㷫揩", 31 - Color.argb(0, 0, 0, 0)).intern(), th);
                            af.m4927(af.this);
                        }
                    }

                    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                    private static String m4970(String str, int i11) {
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
                                    int i12 = n.f2971;
                                    if (i12 < cArr.length) {
                                        cArr3[0] = cArr[i12];
                                        cArr3[1] = cArr[i12 + 1];
                                        int i13 = 58224;
                                        for (int i14 = 0; i14 < 16; i14++) {
                                            char c10 = cArr3[1];
                                            char c11 = cArr3[0];
                                            char c12 = (char) (c10 - (((c11 + i13) ^ ((c11 << 4) + f186)) ^ ((c11 >>> 5) + f187)));
                                            cArr3[1] = c12;
                                            cArr3[0] = (char) (c11 - (((c12 >>> 5) + f185) ^ ((c12 + i13) ^ ((c12 << 4) + f184))));
                                            i13 -= 40503;
                                        }
                                        int i15 = n.f2971;
                                        cArr2[i15] = cArr3[0];
                                        cArr2[i15 + 1] = cArr3[1];
                                        n.f2971 = i15 + 2;
                                    } else {
                                        str2 = new String(cArr2, 0, i11);
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return str2;
                    }
                }, (af.m4949(af.this, i10) || z10) ? 0L : af.m4915(af.this));
            }
        });
        f157 = (f156 + 39) % 128;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int m4930(jc jcVar) {
        f156 = (f157 + 103) % 128;
        String strM7194 = jcVar.m7194(m4951("ಂ쏯㑸㺅뇬障閚跍龝气", (ViewConfiguration.getTouchSlop() >> 8) + 10).intern());
        int i10 = TextUtils.isEmpty(strM7194) ? 1 : 1 + Integer.parseInt(strM7194);
        jcVar.m7198(m4951("ಂ쏯㑸㺅뇬障閚跍龝气", 10 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)).intern(), String.valueOf(i10));
        f157 = (f156 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
        return i10;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m4951(String str, int i10) {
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
                            char c12 = (char) (c10 - (((c11 + i12) ^ ((c11 << 4) + f158)) ^ ((c11 >>> 5) + f154)));
                            cArr3[1] = c12;
                            cArr3[0] = (char) (c11 - (((c12 >>> 5) + f159) ^ ((c12 + i12) ^ ((c12 << 4) + f160))));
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
    private void m4939(JSONObject jSONObject) {
        int i10 = f157 + 53;
        f156 = i10 % 128;
        if (i10 % 2 == 0) {
            Iterator<String> it = m4916().m5052().iterator();
            while (it.hasNext()) {
                jSONObject.remove(it.next());
            }
            int i11 = f156 + 45;
            f157 = i11 % 128;
            if (i11 % 2 == 0) {
                int i12 = 64 / 0;
                return;
            }
            return;
        }
        m4916().m5052().iterator();
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private boolean m4935(ai aiVar) {
        int i10 = f157 + 103;
        f156 = i10 % 128;
        if (i10 % 2 == 0) {
            return ap.m5057().mo5083(aiVar.m5005(), this.f162);
        }
        ap.m5057().mo5083(aiVar.m5005(), this.f162);
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m4936(int[] iArr, int i10) {
        String str;
        synchronized (e.f1914) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f155.clone();
                e.f1913 = 0;
                while (true) {
                    int i11 = e.f1913;
                    if (i11 < iArr.length) {
                        int i12 = iArr[i11];
                        char c10 = (char) (i12 >> 16);
                        cArr[0] = c10;
                        char c11 = (char) i12;
                        cArr[1] = c11;
                        char c12 = (char) (iArr[i11 + 1] >> 16);
                        cArr[2] = c12;
                        char c13 = (char) iArr[i11 + 1];
                        cArr[3] = c13;
                        e.f1915 = (c10 << 16) + c11;
                        e.f1912 = (c12 << 16) + c13;
                        e.m6722(iArr2);
                        for (int i13 = 0; i13 < 16; i13++) {
                            int i14 = e.f1915 ^ iArr2[i13];
                            e.f1915 = i14;
                            e.f1912 = e.m6723(i14) ^ e.f1912;
                            int i15 = e.f1915;
                            e.f1915 = e.f1912;
                            e.f1912 = i15;
                        }
                        int i16 = e.f1915;
                        e.f1915 = e.f1912;
                        e.f1912 = i16;
                        e.f1912 = i16 ^ iArr2[16];
                        e.f1915 ^= iArr2[17];
                        int i17 = e.f1913;
                        int i18 = e.f1915;
                        cArr[0] = (char) (i18 >>> 16);
                        cArr[1] = (char) i18;
                        int i19 = e.f1912;
                        cArr[2] = (char) (i19 >>> 16);
                        cArr[3] = (char) i19;
                        e.m6722(iArr2);
                        int i20 = e.f1913;
                        cArr2[i20 << 1] = cArr[0];
                        cArr2[(i20 << 1) + 1] = cArr[1];
                        cArr2[(i20 << 1) + 2] = cArr[2];
                        cArr2[(i20 << 1) + 3] = cArr[3];
                        e.f1913 = i20 + 2;
                    } else {
                        str = new String(cArr2, 0, i10);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
