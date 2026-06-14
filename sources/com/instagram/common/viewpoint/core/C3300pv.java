package com.instagram.common.viewpoint.core;

import android.os.Bundle;
import com.kpadplayer.general.utils.ConstantDef;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.pv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C3300pv implements AnonymousClass24 {
    public final C15122n A00;
    public static String[] A01 = {"mula3CidaM", "QXZvrsMqvoQg77WBvlve", "clHaL9AVxqL", ConstantDef.SDK_CONTENT_VERSION, "dTVzaj3Js", "vbPIPyw6rptXOUyrUErD6RaDDuBNyqsV", "dqUk2BmO1rRhKnsvPvl2vnYni3", "mE8b9jVFwC8HjBTnnlrMONG37KhdcP6J"};
    public static final C3300pv A03 = new C3P().A04();
    public static final String A04 = C5C.A0h(0);
    public static final AnonymousClass23<C3300pv> A02 = new AnonymousClass23() { // from class: com.facebook.ads.redexgen.X.pw
        @Override // com.instagram.common.viewpoint.core.AnonymousClass23
        public final AnonymousClass24 A6f(Bundle bundle) {
            return C3300pv.A01(bundle);
        }
    };

    public C3300pv(C15122n c15122n) {
        this.A00 = c15122n;
    }

    public static C3300pv A01(Bundle bundle) {
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(A04);
        if (integerArrayList == null) {
            return A03;
        }
        C3P c3p = new C3P();
        int i10 = 0;
        while (true) {
            int size = integerArrayList.size();
            if (A01[7].charAt(28) != 'c') {
                throw new RuntimeException();
            }
            A01[7] = "mp2TMNIiilctnlK0CRpdI2bFoWxScr6M";
            if (i10 < size) {
                c3p.A00(integerArrayList.get(i10).intValue());
                i10++;
            } else {
                return c3p.A04();
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof C3300pv)) {
                return false;
            }
            return this.A00.equals(((C3300pv) obj).A00);
        }
        if (A01[5].charAt(22) == 'S') {
            throw new RuntimeException();
        }
        String[] strArr = A01;
        strArr[2] = "64Urjp6xISM";
        strArr[0] = "9byEEtKTR1";
        return true;
    }

    public final int hashCode() {
        return this.A00.hashCode();
    }
}
