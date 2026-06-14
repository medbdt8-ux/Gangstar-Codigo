package com.instagram.common.viewpoint.core;

import android.view.View;
import java.util.Comparator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Pu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C2091Pu implements Comparator<View> {
    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.util.Comparator
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compare(View view, View view2) {
        C2085Po c2085Po = (C2085Po) view.getLayoutParams();
        C2085Po c2085Po2 = (C2085Po) view2.getLayoutParams();
        if (c2085Po.A05 != c2085Po2.A05) {
            return c2085Po.A05 ? 1 : -1;
        }
        return c2085Po.A02 - c2085Po2.A02;
    }
}
