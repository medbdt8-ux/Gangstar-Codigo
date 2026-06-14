package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.i.hp;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class ho extends hp {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private int f2350;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private List<Class> f2351 = new ArrayList();

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private boolean f2352;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private Class f2353;

    public ho() {
        super.mo6866();
        this.f2353 = null;
        this.f2350 = 0;
        this.f2352 = true;
        this.f2351.clear();
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public final List<Class> m6861() {
        return this.f2351;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public final boolean m6862() {
        return this.f2352;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public final Class m6863() {
        return this.f2353;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final int m6864() {
        return this.f2350;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m6865(Class cls) {
        this.f2353 = cls;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.hp
    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    protected final void mo6866() {
        super.mo6866();
        this.f2353 = null;
        this.f2350 = 0;
        this.f2352 = true;
        this.f2351.clear();
    }

    public static class a extends hp.a implements ck {

        /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
        private static int f2354 = 1;

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        private static int f2355 = 0;

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static char f2356 = 54797;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static char f2357 = 45951;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static char f2358 = 2043;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static char f2359 = 19458;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private ho f2360 = new ho();

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private a m6868(int i10) {
            int i11 = f2354 + 47;
            f2355 = i11 % 128;
            if (i11 % 2 != 0) {
                this.f2360.f2350 = i10;
                int i12 = 83 / 0;
            } else {
                this.f2360.f2350 = i10;
            }
            f2355 = (f2354 + 99) % 128;
            return this;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private a m6872(boolean z10) {
            f2355 = (f2354 + 41) % 128;
            this.f2360.f2352 = z10;
            int i10 = f2354 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE;
            f2355 = i10 % 128;
            if (i10 % 2 == 0) {
                return this;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        public final a m6873(int i10) {
            ho hoVar;
            int i11;
            int i12 = f2355;
            int i13 = i12 + 71;
            f2354 = i13 % 128;
            if (i13 % 2 == 0) {
                hoVar = this.f2360;
                i11 = i10 ^ hoVar.f2361;
            } else {
                hoVar = this.f2360;
                i11 = i10 | hoVar.f2361;
            }
            hoVar.f2361 = i11;
            f2354 = (i12 + 5) % 128;
            return this;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        public final a m6874(Class cls) {
            int i10 = f2355 + 101;
            f2354 = i10 % 128;
            if (i10 % 2 == 0) {
                this.f2360.f2353 = cls;
                int i11 = 41 / 0;
            } else {
                this.f2360.f2353 = cls;
            }
            return this;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private a m6870(boolean z10, int i10) {
            int i11 = f2354;
            f2355 = (i11 + 25) % 128;
            ho hoVar = this.f2360;
            hoVar.f2364 = z10;
            hoVar.f2363 = i10;
            f2355 = (i11 + 39) % 128;
            return this;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        public final a m6876(int i10) {
            int i11 = (f2355 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
            f2354 = i11;
            ho hoVar = this.f2360;
            hoVar.f2362 = i10 | hoVar.f2362;
            int i12 = i11 + 39;
            f2355 = i12 % 128;
            if (i12 % 2 == 0) {
                return this;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        public final ho m6875() {
            int i10 = f2354 + 59;
            int i11 = i10 % 128;
            f2355 = i11;
            if (i10 % 2 != 0) {
                throw null;
            }
            ho hoVar = this.f2360;
            f2354 = (i11 + 95) % 128;
            return hoVar;
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private a m6867() {
            f2354 = (f2355 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE) % 128;
            this.f2360.mo6866();
            f2355 = (f2354 + 9) % 128;
            return this;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private a m6869(Class cls) {
            f2355 = (f2354 + 49) % 128;
            this.f2360.f2351.add(cls);
            f2354 = (f2355 + 87) % 128;
            return this;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ck
        /* JADX INFO: renamed from: ｋ */
        public final Object mo5407(String str, List<Object> list, ch chVar) {
            f2354 = (f2355 + 61) % 128;
            byte b10 = 8;
            int iIntValue = -1;
            switch (str.hashCode()) {
                case -1347544616:
                    b10 = !str.equals(m6871("圧䁕罔墱눥⛽명饴\ue245\uefbd䢯ᩏፘ틙뛛鳰\ue568毯", 18 - View.resolveSize(0, 0)).intern()) ? (byte) -1 : (byte) 2;
                    break;
                case -923635536:
                    b10 = !str.equals(m6871("圧䁕拐謞\uf8f1裺蓷\uee9a疎\u1adf琜콷ꎂ︤", 13 - (ViewConfiguration.getScrollBarSize() >> 8)).intern()) ? (byte) -1 : (byte) 0;
                    break;
                case -216533736:
                    b10 = str.equals(m6871("\uf757졗鬒\ue922읥羶톏\uefef浖멢", TextUtils.indexOf("", "", 0) + 10).intern()) ? (byte) 1 : (byte) -1;
                    break;
                case 94094958:
                    if (!str.equals(m6871("偊虙䔜硑ꎂ︤", (KeyEvent.getMaxKeyCode() >> 16) + 5).intern())) {
                        b10 = -1;
                    }
                    break;
                case 108404047:
                    b10 = !str.equals(m6871("韂핒圧䁕鴛\ue49f", 5 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)).intern()) ? (byte) -1 : (byte) 7;
                    break;
                case 387034026:
                    if (!str.equals(m6871("圧䁕罔墱눥⛽造ⶕ탊\udb23\ue568毯뷢퀲\u18fd猱峩졖", 17 - MotionEvent.axisFromString("")).intern())) {
                        b10 = -1;
                    } else {
                        f2354 = (f2355 + 89) % 128;
                        b10 = 5;
                    }
                    break;
                case 391966482:
                    b10 = !str.equals(m6871("\uf3d3吣\ue5cb\ua7da瘷Н荜⿴䢊㩂ᪧ꽡鑸\u202d造ⶕ䂉熅㌰\uedb9ᗌﾬ", 21 - ExpandableListView.getPackedPositionGroup(0L)).intern()) ? (byte) -1 : (byte) 3;
                    break;
                case 1067445448:
                    if (!str.equals(m6871("\uf3d3吣煕슄\uf8f1裺蓷\uee9a܋︧솄냾瓆잠ᗌﾬ", 15 - (KeyEvent.getMaxKeyCode() >> 16)).intern())) {
                        b10 = -1;
                    } else {
                        f2355 = (f2354 + 15) % 128;
                        b10 = 6;
                    }
                    break;
                case 1423210564:
                    b10 = !str.equals(m6871("\uf3d3吣\ue5cb\ua7da瘷Н荜⿴䢊㩂ᪧ꽡鑸\u202d嘏烅䂉熅㌰\uedb9ᗌﾬ", 21 - (ViewConfiguration.getTapTimeout() >> 16)).intern()) ? (byte) -1 : (byte) 4;
                    break;
                default:
                    b10 = -1;
                    break;
            }
            switch (b10) {
                case 0:
                    return m6874((Class) cy.m6435(list, 0, Class.class));
                case 1:
                    return m6868(((Integer) cy.m6435(list, 0, Integer.class)).intValue());
                case 2:
                    return m6872(((Boolean) cy.m6435(list, 0, Boolean.class)).booleanValue());
                case 3:
                    return m6873(((Integer) cy.m6435(list, 0, Integer.class)).intValue());
                case 4:
                    return m6876(((Integer) cy.m6435(list, 0, Integer.class)).intValue());
                case 5:
                    boolean zBooleanValue = ((Boolean) cy.m6435(list, 0, Boolean.class)).booleanValue();
                    if (list.size() > 1) {
                        f2355 = (f2354 + 89) % 128;
                        iIntValue = ((Integer) cy.m6435(list, 1, Integer.class)).intValue();
                        f2355 = (f2354 + 9) % 128;
                    }
                    return m6870(zBooleanValue, iIntValue);
                case 6:
                    return m6869((Class) cy.m6435(list, 0, Class.class));
                case 7:
                    return m6867();
                case 8:
                    return m6875();
                default:
                    return null;
            }
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static String m6871(String str, int i10) {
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
                                char c12 = (char) (c10 - (((c11 + i12) ^ ((c11 << 4) + f2359)) ^ ((c11 >>> 5) + f2356)));
                                cArr3[1] = c12;
                                cArr3[0] = (char) (c11 - (((c12 >>> 5) + f2357) ^ ((c12 + i12) ^ ((c12 << 4) + f2358))));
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
    }
}
