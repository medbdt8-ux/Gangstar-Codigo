package com.instagram.common.viewpoint.core;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public abstract class AbstractC2548dD {
    public static String[] A00 = {"M7M7680JiQXMJzeuHBUdBK3CqcsunIE3", "7YJQc0MEUr6fNb1HoLhvfznehf2fNPi1", "fqXve0BGHc", "EJDyhBK8ScH8NN0H4G45MCvGKFSIU6i3", "lE5hsHUrpnTpaSUAUiDOdKdDJm2EXpBt", "fXhWa5fzMs", "jGMjXmbPjJmsUXbAj46daPhZmilD9JtA", "gy7nSuWAyo"};
    public static final Map<String, WeakReference<C2547dC>> A01 = new HashMap();

    public static int A00() {
        Map<String, WeakReference<C2547dC>> map = A01;
        if (A00[4].charAt(3) != 'h') {
            throw new RuntimeException();
        }
        String[] strArr = A00;
        strArr[3] = "KcOG1rzwVGm5OqslsWQoAqhkYEC7FRij";
        strArr[1] = "Dhj4Lprngz6YVn4AutwbBiUWJOZdaDii";
        return map.size();
    }

    public static C2547dC A01(C2763gi c2763gi, AbstractC2928jd abstractC2928jd, int i10, InterfaceC2545dA interfaceC2545dA) {
        C2547dC c2547dC = new C2547dC(c2763gi, abstractC2928jd, c2763gi.A02().A0A(), i10);
        c2547dC.A0b(interfaceC2545dA);
        c2547dC.A0X();
        A01.put(abstractC2928jd.A1D(), new WeakReference<>(c2547dC));
        return c2547dC;
    }

    public static C2547dC A02(String str) {
        WeakReference<C2547dC> weakReference = A01.get(str);
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public static void A03(AbstractC2928jd abstractC2928jd, C2547dC c2547dC) {
        A01.put(abstractC2928jd.A1D(), new WeakReference<>(c2547dC));
    }

    public static void A04(String str) {
        A01.remove(str);
    }
}
