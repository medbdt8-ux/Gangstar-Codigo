package com.ironsource.adqualitysdk.sdk.i;

import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.i.hp;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class hv extends hp {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private boolean f2380;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private List<Class> f2381;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private int f2382;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private List<Class> f2383 = new ArrayList();

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private Class f2384;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private int f2385;

    public hv() {
        mo6866();
    }

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    public final int m6924() {
        return this.f2382;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public final Class m6925() {
        return this.f2384;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public final boolean m6926() {
        return this.f2380;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public final int m6927() {
        return this.f2385;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final List<Class> m6928() {
        return this.f2381;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final List<Class> m6929() {
        return this.f2383;
    }

    public static class a extends hp.a implements ck {

        /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
        private static int f2386 = 0;

        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
        private static int f2387 = 1;

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        private static char f2388 = 7085;

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static char f2389 = 1869;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static char f2390 = 14272;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static char f2391 = 62563;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static long f2392 = 2789534275484900272L;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private hv f2393 = new hv();

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private a m6931(Class cls) {
            int i10 = f2387 + 73;
            f2386 = i10 % 128;
            if (i10 % 2 != 0) {
                this.f2393.f2384 = cls;
                int i11 = 44 / 0;
            } else {
                this.f2393.f2384 = cls;
            }
            return this;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private a m6934(boolean z10, int i10) {
            int i11 = f2386;
            f2387 = (i11 + 9) % 128;
            hv hvVar = this.f2393;
            hvVar.f2364 = z10;
            hvVar.f2363 = i10;
            f2387 = (i11 + 71) % 128;
            return this;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private a m6936(int i10) {
            f2387 = (f2386 + 75) % 128;
            this.f2393.f2385 = i10;
            f2386 = (f2387 + 17) % 128;
            return this;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private a m6938(int i10) {
            hv hvVar;
            int i11;
            int i12 = f2387 + 73;
            f2386 = i12 % 128;
            if (i12 % 2 != 0) {
                hvVar = this.f2393;
                i11 = i10 & hvVar.f2361;
            } else {
                hvVar = this.f2393;
                i11 = i10 | hvVar.f2361;
            }
            hvVar.f2361 = i11;
            return this;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private a m6941(Class cls) {
            f2386 = (f2387 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
            this.f2393.f2383.add(cls);
            int i10 = f2386 + 25;
            f2387 = i10 % 128;
            if (i10 % 2 == 0) {
                int i11 = 8 / 0;
            }
            return this;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private hv m6939() {
            int i10 = f2386 + 53;
            f2387 = i10 % 128;
            if (i10 % 2 != 0) {
                return this.f2393;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private a m6942(List<Class> list) {
            int i10 = f2387 + 105;
            f2386 = i10 % 128;
            if (i10 % 2 != 0) {
                this.f2393.f2381 = list;
                int i11 = 99 / 0;
            } else {
                this.f2393.f2381 = list;
            }
            return this;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ck
        /* JADX INFO: renamed from: ｋ */
        public final Object mo5407(String str, List<Object> list, ch chVar) {
            while (true) {
                byte b10 = 6;
                switch (str.hashCode()) {
                    case -2020212392:
                        b10 = !str.equals(m6935("紗쉞䫲퓢罵\ud892ϟ綛\ue92fᔺ⣔蟘溚肽赏좈ꨄ\ua7d4輢\uda96틩仭", 20 - ExpandableListView.getPackedPositionChild(0L)).intern()) ? (byte) -1 : (byte) 8;
                        break;
                    case -600792781:
                        if (!str.equals(m6937("\udbc3凮쾳䕟\uf329棜\ue6faᲫ詷\t뷑", (Process.myTid() >> 22) + 35381).intern())) {
                            b10 = -1;
                        } else {
                            f2386 = (f2387 + 69) % 128;
                            b10 = 3;
                        }
                        break;
                    case 94094958:
                        b10 = !str.equals(m6935("潽뿇찎\ud9fc汅뛿", TextUtils.indexOf((CharSequence) "", '0') + 6).intern()) ? (byte) -1 : (byte) 10;
                        break;
                    case 108404047:
                        if (!str.equals(m6937("\udbc2\uf19a轝ꔸ狸", View.MeasureSpec.getSize(0) + 10831).intern())) {
                            b10 = -1;
                        } else {
                            f2386 = (f2387 + 97) % 128;
                            b10 = 9;
                        }
                        break;
                    case 132643084:
                        if (!str.equals(m6935("ϖ唻\uef79餶ꈟ挙㎞됯―쉽ꃜᦙ\ueb8f\ue8b2兇䪰罵\ud892ꑓ厪桫잾", 21 - View.MeasureSpec.makeMeasureSpec(0, 0)).intern())) {
                            b10 = -1;
                        } else {
                            f2386 = (f2387 + 75) % 128;
                            b10 = 2;
                        }
                        break;
                    case 200590504:
                        b10 = !str.equals(m6935("ϖ唻\ueb8f\ue8b2ə얯뢑ъ㽼\ufff4ﴄ⇡䊛䒕삊믉烠⻱뻫摯㹚ᡒ뫿ߟ", (ViewConfiguration.getPressedStateDuration() >> 16) + 24).intern()) ? (byte) -1 : (byte) 4;
                        break;
                    case 387034026:
                        b10 = !str.equals(m6935("ϖ唻\ueb8f\ue8b2ə얯襭\ue3c3爄臌뫿ߟ咽\ue9fa\ue8b3㫛胯등", 18 - (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern()) ? (byte) -1 : (byte) 7;
                        break;
                    case 391966482:
                        if (!str.equals(m6935("紗쉞ƒ鷚舩\ud8cb贗\ue81a㠈ꌮ〼乲ꁚ굎襭\ue3c3䦷僠飮粟틩仭", (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 20).intern())) {
                            b10 = -1;
                        } else {
                            f2387 = (f2386 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE) % 128;
                            b10 = 5;
                        }
                        break;
                    case 393987200:
                        b10 = str.equals(m6937("\udbc3芠椮ힽ븁撍썻꧱ၶﻹꕛχ\ueaa9儕㾹\ue62d䲉⬛釮", 22901 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)).intern()) ? (byte) 0 : (byte) -1;
                        break;
                    case 1423210564:
                        if (!str.equals(m6937("\udbd1㯑ᯞ篲寋믍鯇ﯵ\udbf1㯸ᯰ篴寘뮞鮳ﮃ\udb83㮉ᮟ箋宱", 57349 - (KeyEvent.getMaxKeyCode() >> 16)).intern())) {
                            b10 = -1;
                        }
                        break;
                    case 1773646829:
                        if (!str.equals(m6937("\udbc3ᕚ䛚끍\ue1ed팉ಋ縴꾭飃쩃㯧畷ꚧ逛송㌥沼", 52879 - (ViewConfiguration.getFadingEdgeLength() >> 16)).intern())) {
                            b10 = -1;
                        } else {
                            f2386 = (f2387 + 21) % 128;
                            b10 = 1;
                        }
                        break;
                    default:
                        b10 = -1;
                        break;
                }
                switch (b10) {
                    case 0:
                        return m6931((Class) cy.m6435(list, 0, Class.class));
                    case 1:
                        return m6942((List<Class>) cy.m6435(list, 0, List.class));
                    case 2:
                        return m6940(((Integer) cy.m6435(list, 0, Integer.class)).intValue());
                    case 3:
                        return m6936(((Integer) cy.m6435(list, 0, Integer.class)).intValue());
                    case 4:
                        return m6932(((Boolean) cy.m6435(list, 0, Boolean.class)).booleanValue());
                    case 5:
                        return m6938(((Integer) cy.m6435(list, 0, Integer.class)).intValue());
                    case 6:
                        return m6930(((Integer) cy.m6435(list, 0, Integer.class)).intValue());
                    case 7:
                        return m6934(((Boolean) cy.m6435(list, 0, Boolean.class)).booleanValue(), list.size() > 1 ? ((Integer) cy.m6435(list, 1, Integer.class)).intValue() : -1);
                    case 8:
                        return m6941((Class) cy.m6435(list, 0, Class.class));
                    case 9:
                        a aVarM6933 = m6933();
                        int i10 = f2387 + 65;
                        f2386 = i10 % 128;
                        if (i10 % 2 != 0) {
                            int i11 = 96 / 0;
                        }
                        return aVarM6933;
                    case 10:
                        return m6939();
                }
            }
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private a m6932(boolean z10) {
            f2386 = (f2387 + 37) % 128;
            this.f2393.f2380 = z10;
            f2387 = (f2386 + 21) % 128;
            return this;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private a m6933() {
            f2386 = (f2387 + 11) % 128;
            this.f2393.mo6866();
            int i10 = f2386 + 99;
            f2387 = i10 % 128;
            if (i10 % 2 != 0) {
                return this;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private a m6930(int i10) {
            hv hvVar;
            int i11;
            int i12 = f2387 + 95;
            f2386 = i12 % 128;
            if (i12 % 2 != 0) {
                hvVar = this.f2393;
                i11 = i10 & hvVar.f2362;
            } else {
                hvVar = this.f2393;
                i11 = i10 | hvVar.f2362;
            }
            hvVar.f2362 = i11;
            return this;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static String m6935(String str, int i10) {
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
                                char c12 = (char) (c10 - (((c11 + i12) ^ ((c11 << 4) + f2389)) ^ ((c11 >>> 5) + f2388)));
                                cArr3[1] = c12;
                                cArr3[0] = (char) (c11 - (((c12 >>> 5) + f2390) ^ ((c12 + i12) ^ ((c12 << 4) + f2391))));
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

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private a m6940(int i10) {
            f2386 = (f2387 + 49) % 128;
            this.f2393.f2382 = i10;
            f2387 = (f2386 + 21) % 128;
            return this;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static String m6937(String str, int i10) {
            String str2;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (f.f2026) {
                try {
                    f.f2028 = i10;
                    char[] cArr2 = new char[cArr.length];
                    f.f2027 = 0;
                    while (true) {
                        int i11 = f.f2027;
                        if (i11 < cArr.length) {
                            cArr2[i11] = (char) (((long) (cArr[i11] ^ (f.f2028 * i11))) ^ f2392);
                            f.f2027++;
                        } else {
                            str2 = new String(cArr2);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return str2;
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.hp
    /* JADX INFO: renamed from: ﾇ */
    protected final void mo6866() {
        super.mo6866();
        this.f2384 = null;
        this.f2385 = 0;
        this.f2380 = true;
        this.f2383.clear();
        this.f2381 = null;
        this.f2382 = -1;
    }
}
