package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.PointF;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.i.hz;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes7.dex */
public final class hx {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f2407 = 1;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static long f2408 = 3529192156519089306L;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f2409;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int[] f2410 = {1726309131, 876607839, -803617333, 1371135469, -1965549614, 983913443, -1003013116, -396403680, -71634528, -1167675871, 148699150, -816962072, -1246488238, -1457399476, -973240269, 2026130970, 667222507, 1484166310};

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private Map<hz.e, ht> f2411;

    public hx() {
        m6953("䓕淇ᚎ㽂\ue005諕뎦摊ഌ㟉\ud889腝", 10559 - Color.alpha(0)).intern();
        this.f2411 = new HashMap();
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static List<Object> m6957(Class cls, Object obj, ho hoVar) {
        ArrayList arrayList = new ArrayList();
        try {
            Iterator<Field> it = hs.m6907().m6909().m6889(cls, hoVar).iterator();
            f2407 = (f2409 + 1) % 128;
            while (it.hasNext()) {
                arrayList.add(it.next().get(obj));
            }
            f2409 = (f2407 + 67) % 128;
        } catch (Throwable unused) {
            String strIntern = m6953("䓕淇ᚎ㽂\ue005諕뎦摊ഌ㟉\ud889腝", 10559 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)).intern();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m6953("䓟拗\u0896㙈\udc14ﮁꆇ但甖᳙㪅\ue041踉떉", 9791 - Color.blue(0)).intern());
            sb2.append(hoVar.m6863());
            sb2.append(m6953("䒺ͷ쯑鈡媛ⅇ\ue96a뇇砽삖轀", 18329 - (Process.myTid() >> 22)).intern());
            sb2.append(cls);
            sb2.append(m6953("䒺\ueffeዸ䗮\ue8f5Ꮚ", 43783 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern());
            k.m7411(strIntern, sb2.toString());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static <T> T m6964(Class cls, Object obj, ho hoVar, T t10) {
        int i10 = f2407 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE;
        f2409 = i10 % 128;
        try {
            if (i10 % 2 != 0) {
                hs.m6907().m6909().m6886(cls, hoVar);
                throw null;
            }
            Field fieldM6886 = hs.m6907().m6909().m6886(cls, hoVar);
            if (fieldM6886 == null) {
                return t10;
            }
            T t11 = (T) fieldM6886.get(obj);
            int i11 = f2409 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE;
            f2407 = i11 % 128;
            if (i11 % 2 != 0) {
                return t11;
            }
            throw null;
        } catch (Throwable unused) {
            String strIntern = m6953("䓕淇ᚎ㽂\ue005諕뎦摊ഌ㟉\ud889腝", (ViewConfiguration.getDoubleTapTimeout() >> 16) + 10559).intern();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m6953("䓟拗\u0896㙈\udc14ﮁꆇ但甖᳙㪅\ue041踉떉", (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 9791).intern());
            sb2.append(hoVar.m6863());
            sb2.append(m6953("䒺ͷ쯑鈡媛ⅇ\ue96a뇇砽삖轀", 18329 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)).intern());
            sb2.append(cls);
            sb2.append(m6953("䒺\ueffeዸ䗮\ue8f5Ꮚ", View.combineMeasuredStates(0, 0) + 43783).intern());
            k.m7411(strIntern, sb2.toString());
            return null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private hu m6967(hu huVar, ia iaVar, int i10) {
        Iterator it;
        Object objMo6916 = huVar.mo6916();
        hu huVarM6967 = null;
        if (iaVar.m7044().contains(objMo6916) || iaVar.m7037().contains(objMo6916)) {
            return null;
        }
        if (iaVar.m7038().m6995(i10) && m6971(iaVar.m7038().m6988(), huVar)) {
            if (iaVar.m7043()) {
                f2407 = (f2409 + 67) % 128;
                iaVar.m7042(huVar);
                iaVar.m7039(objMo6916);
            }
            return huVar;
        }
        if (objMo6916 instanceof WeakReference) {
            WeakReference weakReference = (WeakReference) objMo6916;
            if (weakReference.get() != null) {
                int i11 = f2409 + 15;
                f2407 = i11 % 128;
                if (i11 % 2 == 0) {
                    iaVar.m7038().m6990(i10);
                    throw null;
                }
                if (iaVar.m7038().m6990(i10) && m6959(weakReference.get(), iaVar.m7038().m6994())) {
                    return m6961(weakReference.get(), iaVar, i10 + 1, huVar);
                }
            }
        }
        if (m6959(objMo6916, iaVar.m7038().m6994())) {
            int i12 = f2407 + 63;
            f2409 = i12 % 128;
            if (i12 % 2 == 0) {
                i10++;
            }
            return m6961(objMo6916, iaVar, i10, huVar);
        }
        if (iaVar.m7038().m6985() && objMo6916 != null) {
            f2407 = (f2409 + 59) % 128;
            iaVar.m7044().add(objMo6916);
        }
        List listM6965 = m6965(objMo6916, iaVar.m7038(), i10);
        ht htVarM7041 = iaVar.m7041();
        if (listM6965 == null) {
            return null;
        }
        int i13 = f2409 + 95;
        f2407 = i13 % 128;
        if (i13 % 2 == 0) {
            it = listM6965.iterator();
            int i14 = 27 / 0;
        } else {
            it = listM6965.iterator();
        }
        while (it.hasNext()) {
            hu huVarM6956 = m6956(objMo6916, it.next(), huVar);
            htVarM7041.m6913();
            huVarM6967 = m6967(huVarM6956, iaVar, i10);
            if (huVarM6967 != null) {
                int i15 = f2407 + 71;
                f2409 = i15 % 128;
                if (i15 % 2 != 0) {
                    int i16 = 87 / 0;
                    if (!iaVar.m7043()) {
                        return huVarM6967;
                    }
                } else if (!iaVar.m7043()) {
                    return huVarM6967;
                }
            }
            htVarM7041.m6912();
        }
        return huVarM6967;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final List<hu> m6973(Object obj, hz hzVar) {
        ia iaVar = new ia(hzVar);
        iaVar.m7040();
        m6961(obj, iaVar, 0, (hu) null);
        ArrayList arrayList = new ArrayList(iaVar.m7036());
        f2409 = (f2407 + 57) % 128;
        return arrayList;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final <T> hu<T> m6975(Object obj, hy hyVar, hm hmVar, List<String> list, int i10) {
        hu<T> huVarM6976 = m6976(obj, new hz.d().m7006(true).m7011(hyVar, hmVar, list, i10));
        f2409 = (f2407 + 65) % 128;
        return huVarM6976;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final <T> hu<T> m6976(Object obj, hz hzVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        hz.e eVarM6993 = hzVar.m6993(obj.getClass());
        ht htVar = this.f2411.get(eVarM6993);
        if (htVar != null) {
            hu<T> huVarM6955 = m6955(obj, htVar);
            if (huVarM6955 != null) {
                f2409 = (f2407 + 5) % 128;
                if (m6971(hzVar.m6988(), huVarM6955)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(m6969(new int[]{121009801, -2112706510, 1565468108, -1600771723, 1236002395, -393195382, -604072452, -472365634, 1473509774, 1496504291}, TextUtils.lastIndexOf("", '0', 0, 0) + 20).intern());
                    sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    sb2.append(m6953("䓷ᚈ", 21089 - Color.red(0)).intern());
                    m6966(huVarM6955, obj, sb2.toString());
                    return huVarM6955;
                }
            }
            String strIntern = m6953("䓕淇ᚎ㽂\ue005諕뎦摊ഌ㟉\ud889腝", TextUtils.lastIndexOf("", '0') + 10560).intern();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(obj);
            sb3.append(m6969(new int[]{-1725750525, -930017756, -488131625, 456035959, 880642608, -1554773813}, KeyEvent.getDeadChar(0, 0) + 11).intern());
            k.m7411(strIntern, sb3.toString());
            this.f2411.remove(eVarM6993);
        }
        ia<T> iaVar = new ia<>(hzVar);
        hu<T> huVarM6961 = m6961(obj, iaVar, 0, (hu) null);
        if (huVarM6961 != null) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(m6969(new int[]{121009801, -2112706510, -2136773434, -950216961, -2105154379, 1782694402}, 9 - Color.alpha(0)).intern());
            sb4.append(System.currentTimeMillis() - jCurrentTimeMillis);
            sb4.append(m6969(new int[]{706038683, -436528832}, 4 - TextUtils.indexOf("", "", 0, 0)).intern());
            sb4.append(iaVar.m7044().size());
            sb4.append(m6969(new int[]{-1261367997, 1837730659, -1985428442, 462917320, -1452834535, -1049403014, 676058297, -1348132616}, 15 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern());
            m6966(huVarM6961, obj, sb4.toString());
            this.f2411.put(eVarM6993, iaVar.m7041());
            return huVarM6961;
        }
        StringBuilder sb5 = new StringBuilder();
        sb5.append(m6969(new int[]{1348058516, -966405279, 121009801, -2112706510, -2136773434, -950216961, -2105154379, 1782694402}, (Process.myTid() >> 22) + 13).intern());
        sb5.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb5.append(m6969(new int[]{706038683, -436528832}, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 4).intern());
        sb5.append(iaVar.m7044().size());
        sb5.append(m6969(new int[]{-1261367997, 1837730659, -1985428442, 462917320, -1452834535, -1049403014, 676058297, -1348132616}, TextUtils.indexOf("", "", 0, 0) + 15).intern());
        m6966((hu) null, obj, sb5.toString());
        f2409 = (f2407 + 25) % 128;
        return null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static List m6954(Object obj) {
        f2407 = (f2409 + 33) % 128;
        List listM6958 = m6958(obj, true, true, true);
        f2407 = (f2409 + 45) % 128;
        return listM6958;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m6953(String str, int i10) {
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
                        cArr2[i11] = (char) (((long) (cArr[i11] ^ (f.f2028 * i11))) ^ f2408);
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

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private <T> hu<T> m6960(hu huVar, ht htVar, int i10) {
        hu huVarM6962;
        int i11 = f2409 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE;
        f2407 = i11 % 128;
        if (i11 % 2 == 0) {
            htVar.m6911().size();
            throw null;
        }
        if (i10 >= htVar.m6911().size()) {
            return huVar;
        }
        List<Field> list = htVar.m6911().get(i10);
        Object objMo6916 = huVar.mo6916();
        List listM6954 = m6954(objMo6916);
        if (listM6954 == null) {
            String strIntern = m6953("䓕淇ᚎ㽂\ue005諕뎦摊ഌ㟉\ud889腝", (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 10558).intern();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m6969(new int[]{1883402596, -380321941, 531134488, -1648239679, 1018172763, -909308552, -519750835, 1638506655, 1029214032, 1267164913, 2031515886, 61692554, -2112103541, 1480479932, 2133740647, -1863660796, -1797141647, 668687795, -2105154379, 1782694402}, 37 - KeyEvent.normalizeMetaState(0)).intern());
            sb2.append(objMo6916.getClass());
            k.m7411(strIntern, sb2.toString());
            return null;
        }
        for (Object obj : listM6954) {
            try {
                huVarM6962 = m6962(obj, list, m6956(objMo6916, obj, huVar));
            } catch (Exception unused) {
            }
            if (huVarM6962 != null) {
                int i12 = f2407 + 105;
                f2409 = i12 % 128;
                return i12 % 2 != 0 ? m6960(huVarM6962, htVar, i10 >> 1) : m6960(huVarM6962, htVar, i10 + 1);
            }
            f2407 = (f2409 + 53) % 128;
        }
        int i13 = f2409 + 37;
        f2407 = i13 % 128;
        if (i13 % 2 != 0) {
            return null;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private <T> hu<T> m6955(Object obj, ht htVar) {
        f2407 = (f2409 + 93) % 128;
        try {
            hu<T> huVarM6960 = m6960(m6962(obj, htVar.m6911().get(0), (hu) null), htVar, 1);
            f2407 = (f2409 + 25) % 128;
            return huVarM6960;
        } catch (Exception e10) {
            k.m7410(m6953("䓕淇ᚎ㽂\ue005諕뎦摊ഌ㟉\ud889腝", 10559 - (KeyEvent.getMaxKeyCode() >> 16)).intern(), m6953("䓟ಯ푦鰠旴ⷙ\uf557봎ۖ캑阵忹➩\uef21뜷磑삀衈倇ᦫ\ue150ꤠ狥㪗艖䩕Ꮚ\udb95ꌱ瓼㳨葳䰛ᗉ\udd9c", 18503 - View.MeasureSpec.makeMeasureSpec(0, 0)).intern(), e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static boolean m6959(Object obj, List<String> list) {
        int i10 = (f2409 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE) % 128;
        f2407 = i10;
        if (obj != null) {
            return kd.m7469(obj.getClass(), list);
        }
        f2409 = (i10 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE) % 128;
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0019, code lost:
    
        if (r3 != false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001b, code lost:
    
        r3 = new java.util.ArrayList((java.util.Collection) r2);
        com.ironsource.adqualitysdk.sdk.i.hx.f2407 = (com.ironsource.adqualitysdk.sdk.i.hx.f2409 + 9) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0045, code lost:
    
        if (r5 != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
    
        if (r5 != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004a, code lost:
    
        r3 = new java.util.ArrayList(java.util.Arrays.asList(r2));
        com.ironsource.adqualitysdk.sdk.i.hx.f2409 = (com.ironsource.adqualitysdk.sdk.i.hx.f2407 + 47) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
    
        if (r3 != false) goto L11;
     */
    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.util.List m6958(java.lang.Object r2, boolean r3, boolean r4, boolean r5) {
        /*
            if (r2 == 0) goto L79
            boolean r0 = r2 instanceof java.util.Collection
            if (r0 == 0) goto L2b
            int r0 = com.ironsource.adqualitysdk.sdk.i.hx.f2409
            int r0 = r0 + 47
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.hx.f2407 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L19
            r0 = 46
            int r0 = r0 / 0
            if (r3 == 0) goto L2b
            goto L1b
        L19:
            if (r3 == 0) goto L2b
        L1b:
            java.util.ArrayList r3 = new java.util.ArrayList
            java.util.Collection r2 = (java.util.Collection) r2
            r3.<init>(r2)
            int r2 = com.ironsource.adqualitysdk.sdk.i.hx.f2409
            int r2 = r2 + 9
            int r2 = r2 % 128
            com.ironsource.adqualitysdk.sdk.i.hx.f2407 = r2
            goto L7a
        L2b:
            java.lang.Class r3 = r2.getClass()
            boolean r3 = r3.isArray()
            if (r3 == 0) goto L60
            int r3 = com.ironsource.adqualitysdk.sdk.i.hx.f2409
            int r3 = r3 + 99
            int r0 = r3 % 128
            com.ironsource.adqualitysdk.sdk.i.hx.f2407 = r0
            int r3 = r3 % 2
            if (r3 != 0) goto L48
            r3 = 84
            int r3 = r3 / 0
            if (r5 == 0) goto L60
            goto L4a
        L48:
            if (r5 == 0) goto L60
        L4a:
            java.util.ArrayList r3 = new java.util.ArrayList
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.util.List r2 = java.util.Arrays.asList(r2)
            r3.<init>(r2)
            int r2 = com.ironsource.adqualitysdk.sdk.i.hx.f2407
            int r2 = r2 + 47
            int r2 = r2 % 128
            com.ironsource.adqualitysdk.sdk.i.hx.f2409 = r2
            goto L7a
        L60:
            boolean r3 = r2 instanceof java.util.Map
            if (r3 == 0) goto L79
            if (r4 == 0) goto L79
            java.util.ArrayList r3 = new java.util.ArrayList
            java.util.Map r2 = (java.util.Map) r2
            java.util.Collection r4 = r2.values()
            r3.<init>(r4)
            java.util.Set r2 = r2.keySet()
            r3.addAll(r2)
            goto L7a
        L79:
            r3 = 0
        L7a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.hx.m6958(java.lang.Object, boolean, boolean, boolean):java.util.List");
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static boolean m6971(hy hyVar, hu huVar) {
        int i10 = f2407 + 55;
        f2409 = i10 % 128;
        try {
            if (i10 % 2 == 0) {
                boolean zMo6453 = hyVar.mo6453(huVar);
                f2409 = (f2407 + 41) % 128;
                return zMo6453;
            }
            hyVar.mo6453(huVar);
            throw null;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static <T> hu<T> m6962(Object obj, List<Field> list, hu huVar) throws IllegalAccessException {
        Object obj2;
        for (Field field : list) {
            f2407 = (f2409 + 81) % 128;
            if (WeakReference.class.isAssignableFrom(field.getType())) {
                obj2 = ((WeakReference) field.get(obj)).get();
            } else {
                obj2 = field.get(obj);
            }
            huVar = m6963(field, obj, huVar);
            f2407 = (f2409 + 91) % 128;
            obj = obj2;
        }
        return huVar;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m6977(Class cls, String str) {
        f2409 = (f2407 + 27) % 128;
        String strM6968 = m6968((Object) null, cls, str);
        int i10 = f2409 + 95;
        f2407 = i10 % 128;
        if (i10 % 2 != 0) {
            return strM6968;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m6978(Object obj, String str) {
        String strM6968;
        int i10 = f2407 + 45;
        f2409 = i10 % 128;
        if (i10 % 2 != 0) {
            strM6968 = m6968(obj, obj.getClass(), str);
            int i11 = 18 / 0;
        } else {
            strM6968 = m6968(obj, obj.getClass(), str);
        }
        int i12 = f2407 + 83;
        f2409 = i12 % 128;
        if (i12 % 2 != 0) {
            int i13 = 58 / 0;
        }
        return strM6968;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m6979(Object obj, JSONArray jSONArray) {
        if (jSONArray != null) {
            f2407 = (f2409 + 85) % 128;
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                String strM6978 = m6978(obj, jSONArray.optString(i10));
                if (strM6978 != null) {
                    return strM6978;
                }
            }
        }
        int i11 = f2407 + 11;
        f2409 = i11 % 128;
        if (i11 % 2 == 0) {
            return null;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0038, code lost:
    
        if ((r10 instanceof android.app.Activity) != false) goto L32;
     */
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private <T> com.ironsource.adqualitysdk.sdk.i.hu<T> m6961(java.lang.Object r10, com.ironsource.adqualitysdk.sdk.i.ia<T> r11, int r12, com.ironsource.adqualitysdk.sdk.i.hu r13) {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.hx.m6961(java.lang.Object, com.ironsource.adqualitysdk.sdk.i.ia, int, com.ironsource.adqualitysdk.sdk.i.hu):com.ironsource.adqualitysdk.sdk.i.hu");
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static <T> hu<T> m6956(Object obj, Object obj2, hu huVar) {
        int i10 = f2409 + 47;
        f2407 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
        if (obj != null) {
            if (obj instanceof Collection) {
                return new hw((Collection) obj, obj2, huVar);
            }
            if (obj instanceof Map) {
                hw hwVar = new hw((Map) obj, obj2, huVar);
                int i11 = f2409 + 7;
                f2407 = i11 % 128;
                if (i11 % 2 != 0) {
                    return hwVar;
                }
                throw null;
            }
            if (obj.getClass().isArray()) {
                hw hwVar2 = new hw(new ArrayList(Arrays.asList(obj)), obj2, huVar);
                f2409 = (f2407 + 23) % 128;
                return hwVar2;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0038 A[PHI: r4
      0x0038: PHI (r4v4 java.lang.reflect.Field) = (r4v3 java.lang.reflect.Field), (r4v5 java.lang.reflect.Field) binds: [B:10:0x0036, B:7:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.reflect.Field[] m6972(java.lang.Class r7) {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.reflect.Field[] r7 = r7.getDeclaredFields()
            int r1 = r7.length
            r2 = 0
            r3 = r2
        Lc:
            if (r3 >= r1) goto L3e
            int r4 = com.ironsource.adqualitysdk.sdk.i.hx.f2407
            int r4 = r4 + 29
            int r5 = r4 % 128
            com.ironsource.adqualitysdk.sdk.i.hx.f2409 = r5
            int r4 = r4 % 2
            java.lang.Class<java.lang.String> r5 = java.lang.String.class
            if (r4 == 0) goto L2c
            r4 = r7[r3]
            java.lang.Class r6 = r4.getType()
            boolean r5 = r6.equals(r5)
            r6 = 19
            int r6 = r6 / r2
            if (r5 == 0) goto L3b
            goto L38
        L2c:
            r4 = r7[r3]
            java.lang.Class r6 = r4.getType()
            boolean r5 = r6.equals(r5)
            if (r5 == 0) goto L3b
        L38:
            r0.add(r4)
        L3b:
            int r3 = r3 + 1
            goto Lc
        L3e:
            java.lang.reflect.Field[] r7 = new java.lang.reflect.Field[r2]
            java.lang.Object[] r7 = r0.toArray(r7)
            java.lang.reflect.Field[] r7 = (java.lang.reflect.Field[]) r7
            int r0 = com.ironsource.adqualitysdk.sdk.i.hx.f2407
            int r0 = r0 + 33
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.hx.f2409 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L55
            r0 = 91
            int r0 = r0 / r2
        L55:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.hx.m6972(java.lang.Class):java.lang.reflect.Field[]");
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final List<String> m6974(Object obj, List<String> list, int i10) {
        ia iaVar = new ia(new hz.d().m7001(true).m7004(true).m7008(true).m7009(-1).m7002(new hy() { // from class: com.ironsource.adqualitysdk.sdk.i.hx.5
            @Override // com.ironsource.adqualitysdk.sdk.i.hy
            /* JADX INFO: renamed from: ﻐ */
            public final boolean mo6453(hu huVar) {
                return huVar.mo6916() instanceof String;
            }
        }, list, i10));
        iaVar.m7040();
        m6961(obj, iaVar, 0, (hu) null);
        ArrayList arrayList = new ArrayList(iaVar.m7037());
        int i11 = f2407 + 93;
        f2409 = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 50 / 0;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static Field[] m6970(Class cls, int i10) {
        f2409 = (f2407 + 11) % 128;
        Field[] declaredFields = cls.getDeclaredFields();
        int i11 = 0;
        while (cls != null) {
            f2409 = (f2407 + 41) % 128;
            if (i11 == i10) {
                break;
            }
            cls = cls.getSuperclass();
            if (cls != null) {
                f2409 = (f2407 + 57) % 128;
                declaredFields = kd.m7466(declaredFields, cls.getDeclaredFields());
            }
            i11++;
        }
        f2409 = (f2407 + 91) % 128;
        return declaredFields;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static List m6965(Object obj, hz hzVar, int i10) {
        f2407 = (f2409 + 73) % 128;
        List listM6958 = m6958(obj, hzVar.m6984(i10), hzVar.m6992(i10), hzVar.m6986(i10));
        int i11 = f2409 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE;
        f2407 = i11 % 128;
        if (i11 % 2 != 0) {
            return listM6958;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static <T> hu<T> m6963(Field field, Object obj, hu huVar) {
        hw hwVar = new hw(field, obj, huVar);
        int i10 = f2407 + 17;
        f2409 = i10 % 128;
        if (i10 % 2 == 0) {
            return hwVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static void m6966(hu huVar, Object obj, String str) {
        f2409 = (f2407 + 23) % 128;
        if (huVar != null) {
            String strIntern = m6953("䓕淇ᚎ㽂\ue005諕뎦摊ഌ㟉\ud889腝", 10558 - TextUtils.indexOf((CharSequence) "", '0')).intern();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(obj);
            sb2.append(m6953("䒠舿", 50820 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern());
            sb2.append(str);
            sb2.append(m6953("䒶岧瓖ಬ⒂㱾푑\uec71", 6174 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))).intern());
            sb2.append(huVar.mo6916());
            k.m7391(strIntern, sb2.toString());
            return;
        }
        String strIntern2 = m6953("䓕淇ᚎ㽂\ue005諕뎦摊ഌ㟉\ud889腝", 10607 - AndroidCharacter.getMirror('0')).intern();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(obj);
        sb3.append(m6953("䒠舿", 50820 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern());
        sb3.append(str);
        k.m7391(strIntern2, sb3.toString());
        int i10 = f2407 + 51;
        f2409 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private String m6968(Object obj, Class cls, String str) {
        Field[] fieldArrM6972;
        int length;
        int i10;
        while (cls != null) {
            int i11 = f2409 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE;
            f2407 = i11 % 128;
            if (i11 % 2 != 0) {
                if (cls.equals(Object.class)) {
                    break;
                }
                int i12 = f2409 + 77;
                f2407 = i12 % 128;
                if (i12 % 2 == 0) {
                    fieldArrM6972 = m6972(cls);
                    length = fieldArrM6972.length;
                    i10 = 1;
                } else {
                    fieldArrM6972 = m6972(cls);
                    length = fieldArrM6972.length;
                    i10 = 0;
                }
                f2409 = (f2407 + 37) % 128;
                while (i10 < length) {
                    f2409 = (f2407 + 103) % 128;
                    Field field = fieldArrM6972[i10];
                    field.setAccessible(true);
                    try {
                        String str2 = (String) field.get(obj);
                        if (str2 != null) {
                            int i13 = f2409 + 93;
                            f2407 = i13 % 128;
                            if (i13 % 2 != 0) {
                                if (Pattern.compile(str).matcher(str2).matches()) {
                                    return str2;
                                }
                            } else {
                                Pattern.compile(str).matcher(str2).matches();
                                throw null;
                            }
                        } else {
                            continue;
                        }
                    } catch (Exception unused) {
                    }
                    i10++;
                }
                cls = cls.getSuperclass();
            } else {
                cls.equals(Object.class);
                throw null;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m6969(int[] iArr, int i10) {
        String str;
        synchronized (e.f1914) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f2410.clone();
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
