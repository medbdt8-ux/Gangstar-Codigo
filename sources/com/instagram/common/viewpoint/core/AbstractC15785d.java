package com.instagram.common.viewpoint.core;

import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5d, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public abstract class AbstractC15785d {
    public static void A00(InterfaceC3259pF interfaceC3259pF) {
        if (interfaceC3259pF != null) {
            try {
                interfaceC3259pF.close();
            } catch (IOException unused) {
            }
        }
    }
}
