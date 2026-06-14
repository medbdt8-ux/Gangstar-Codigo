package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebView;
import io.bidmachine.protobuf.ErrorReason;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class y<T> extends w<WebView, T> {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private iq f3165;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private aa f3167;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private Map<T, aa> f3166 = new WeakHashMap();

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private y<T>.c f3164 = new c();

    public class c {

        /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
        private boolean f3179;

        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
        private boolean f3180;

        /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
        private boolean f3181;

        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
        private boolean f3182;

        /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
        private boolean f3183;

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        private boolean f3184;

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private List<String> f3185;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private String f3186;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        protected List<String> f3187 = new ArrayList();

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private boolean f3188;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private boolean f3189;

        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
        public final y<T>.c m7670(boolean z10) {
            this.f3181 = z10;
            return this;
        }

        /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
        public final y<T>.c m7671(boolean z10) {
            this.f3180 = z10;
            return this;
        }

        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
        public final y<T>.c m7672(boolean z10) {
            this.f3179 = z10;
            return this;
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        public final y<T>.c m7673(boolean z10) {
            this.f3184 = z10;
            return this;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        public final y<T>.c m7675(boolean z10) {
            this.f3183 = z10;
            return this;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        public final y<T>.c m7676(String str) {
            this.f3186 = str;
            return this;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        public final y<T>.c m7679(boolean z10) {
            this.f3182 = z10;
            return this;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        public final y<T>.c m7680(boolean z10) {
            this.f3189 = z10;
            return this;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        public final y<T>.c m7674(List<String> list) {
            if (list != null) {
                this.f3187 = list;
            }
            return this;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        public final y<T>.c m7677(List<String> list) {
            this.f3185 = list;
            return this;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        public final y<T>.c m7678(boolean z10) {
            this.f3188 = z10;
            return this;
        }
    }

    public y(iq iqVar) {
        this.f3165 = iqVar;
    }

    /* JADX INFO: renamed from: ﻐ */
    abstract View mo4875(T t10);

    /* JADX INFO: renamed from: ﻐ */
    abstract r<WebView, T> mo4876();

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    final void m7656(iq iqVar) {
        this.f3165 = iqVar;
    }

    /* JADX INFO: renamed from: ﻐ */
    abstract void mo4878(T t10, List<WebView> list);

    /* JADX INFO: renamed from: ｋ */
    abstract aa mo4881();

    /* JADX INFO: renamed from: ｋ */
    void mo7616(T t10) {
        mo6289(new JSONObject(), (((c) this.f3164).f3181 ? this.f3166.get(t10) : this.f3167).m4852(), t10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ironsource.adqualitysdk.sdk.i.w, com.ironsource.adqualitysdk.sdk.i.r
    /* JADX INFO: renamed from: ﾒ */
    public final /* synthetic */ void mo4857(JSONObject jSONObject, Object obj, Object obj2) {
        super.mo4855(jSONObject, (WebView) obj, obj2);
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    final void m7657(y<T>.c cVar) {
        this.f3164 = cVar;
    }

    /* JADX INFO: renamed from: ﾒ */
    void mo7619(T t10, String str) {
        m7658(new JSONObject(), (Object) t10, str);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    final void m7658(final JSONObject jSONObject, final T t10, String str) {
        aa aaVarMo4881;
        boolean z10 = ((c) this.f3164).f3188 && !TextUtils.isEmpty(((c) this.f3164).f3186);
        if (((c) this.f3164).f3181) {
            aaVarMo4881 = this.f3166.get(t10);
        } else {
            aaVarMo4881 = this.f3167;
        }
        if (aaVarMo4881 == null) {
            aaVarMo4881 = mo4881();
            if (((c) this.f3164).f3181) {
                this.f3166.put(t10, aaVarMo4881);
            } else {
                this.f3167 = aaVarMo4881;
            }
            aaVarMo4881.m7638(mo4876());
        }
        aaVarMo4881.m4847();
        aaVarMo4881.m4851(((c) this.f3164).f3186, ((c) this.f3164).f3185, z10, ((c) this.f3164).f3183, ((c) this.f3164).f3180);
        aaVarMo4881.m4854(str);
        if (!((c) this.f3164).f3182) {
            super.mo4857(jSONObject, (Object) null, t10);
            return;
        }
        ArrayList arrayList = new ArrayList();
        mo4878(t10, arrayList);
        List<WebView> arrayList2 = new ArrayList<>();
        iq iqVar = this.f3165;
        if (iqVar != null) {
            arrayList2 = iqVar.mo6324(t10);
        }
        final List<WebView> listM7373 = jy.m7373(arrayList, arrayList2);
        if (listM7373.isEmpty() || ((c) this.f3164).f3184) {
            View viewMo4875 = mo4875(t10);
            if (viewMo4875 != null) {
                viewMo4875.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.ironsource.adqualitysdk.sdk.i.y.5

                    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
                    private static int f3172 = 0;

                    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
                    private static int f3173 = 1;

                    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                    private static char f3174 = 0;

                    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                    private static int f3175 = 1905982161;

                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    private static long f3176;

                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    private static String m7659(char c10, int i10, String str2, String str3, String str4) {
                        String str5;
                        Object charArray = str4;
                        if (str4 != null) {
                            charArray = str4.toCharArray();
                        }
                        char[] cArr = (char[]) charArray;
                        Object charArray2 = str3;
                        if (str3 != null) {
                            charArray2 = str3.toCharArray();
                        }
                        char[] cArr2 = (char[]) charArray2;
                        Object charArray3 = str2;
                        if (str2 != null) {
                            charArray3 = str2.toCharArray();
                        }
                        char[] cArr3 = (char[]) charArray3;
                        synchronized (j.f2655) {
                            try {
                                char[] cArr4 = (char[]) cArr2.clone();
                                char[] cArr5 = (char[]) cArr.clone();
                                cArr4[0] = (char) (c10 ^ cArr4[0]);
                                cArr5[2] = (char) (cArr5[2] + ((char) i10));
                                int length = cArr3.length;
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
                                        cArr6[i15] = (char) (((((long) (c12 ^ cArr3[i15])) ^ f3176) ^ ((long) f3175)) ^ ((long) f3174));
                                        j.f2657 = i15 + 1;
                                    } else {
                                        str5 = new String(cArr6);
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return str5;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                        try {
                            ArrayList arrayList3 = new ArrayList();
                            y.this.mo4878(t10, arrayList3);
                            if (!arrayList3.isEmpty()) {
                                int i18 = f3172 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE;
                                f3173 = i18 % 128;
                                if (i18 % 2 == 0) {
                                    y.this.mo4875(t10);
                                    throw null;
                                }
                                View viewMo48752 = y.this.mo4875(t10);
                                if (viewMo48752 != null && !y.this.f3164.f3184) {
                                    viewMo48752.removeOnLayoutChangeListener(this);
                                }
                                y.this.m7654(t10, arrayList3);
                                y.this.mo6293(new JSONObject(), arrayList3.get(0), t10);
                            }
                            f3172 = (f3173 + 87) % 128;
                        } catch (Throwable th) {
                            jz.m7384(m7659((char) ((-16727976) - Color.rgb(0, 0, 0)), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1095484235, "㢛翚\ue83b⸾꛵ㅁ冄哮胀潑嗙嵙ꏰ⋒⠨眖蘅\u0ef3牄", "뚏됼墾뻀", "\u0000\u0000\u0000\u0000").intern(), m7659((char) Gravity.getAbsoluteGravity(0, 0), (-863455626) - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), "茸抅昏䟘㛺\u0bac嘯끤정簏薦薗悻ｒ䠈\u0c91\ued31䐁ᴵゥ\udbe5벰ㅙ", "疗袶濌\u0eea", "\u0000\u0000\u0000\u0000").intern(), th, false);
                        }
                    }
                });
            }
            if (listM7373.isEmpty()) {
                super.mo4857(jSONObject, (Object) null, t10);
                return;
            }
        }
        if (!((c) this.f3164).f3179) {
            m7654(t10, listM7373);
            super.mo4857(jSONObject, listM7373.get(0), t10);
        } else {
            t.m7585().post(new Runnable() { // from class: com.ironsource.adqualitysdk.sdk.i.y.3
                @Override // java.lang.Runnable
                public final void run() {
                    y.this.m7654(t10, listM7373);
                    y.super.mo4857(jSONObject, (WebView) listM7373.get(0), t10);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public void m7654(T t10, List<WebView> list) {
        aa aaVar;
        aa aaVar2;
        if (((c) this.f3164).f3181) {
            aaVar = this.f3166.get(t10);
        } else {
            aaVar = this.f3167;
        }
        aaVar.m4850(list);
        if (((c) this.f3164).f3189) {
            if (((c) this.f3164).f3181) {
                aaVar2 = this.f3166.get(t10);
            } else {
                aaVar2 = this.f3167;
            }
            aaVar2.m4854(Integer.toHexString(list.get(0).hashCode()));
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.w
    /* JADX INFO: renamed from: ﾒ */
    protected final String mo4856(T t10) {
        aa aaVar;
        if (((c) this.f3164).f3181) {
            aaVar = this.f3166.get(t10);
        } else {
            aaVar = this.f3167;
        }
        return aaVar.mo4856(t10);
    }
}
