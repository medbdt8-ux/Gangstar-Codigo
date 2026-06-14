package com.instagram.common.viewpoint.core;

import com.kpadplayer.general.utils.ConstantDef;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.singular.sdk.internal.Constants;
import java.util.Comparator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ki, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C1952Ki {
    public static String[] A02 = {"qTeBguUhuyM1MFes5Wth7HwI8JVW0esL", "wy2OEDVCsbs7Li1HpnMScgVTk8nNd5Di", ConstantDef.SDK_CONTENT_VERSION, "CU9fduzhq9VQNbJmZcJcyCUxTgO6nbWs", CampaignEx.CLICKMODE_ON, "s", "JcGduWYdz", "iAKvMVZDfF33p8y0i7fbnjg8iQoR6jrx"};
    public static final Comparator<C1952Ki> A03 = new Comparator() { // from class: com.facebook.ads.redexgen.X.Kh
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Integer.compare(((C1952Ki) obj).A01.A00, ((C1952Ki) obj2).A01.A00);
        }
    };
    public final int A00;
    public final C1953Kj A01;

    public C1952Ki(C1953Kj c1953Kj, int i10) {
        this.A01 = c1953Kj;
        this.A00 = i10;
    }

    public static /* synthetic */ Comparator A03() {
        Comparator<C1952Ki> comparator = A03;
        if (A02[1].charAt(25) != '8') {
            throw new RuntimeException();
        }
        String[] strArr = A02;
        strArr[4] = "h";
        strArr[5] = Constants.RequestParamsKeys.IDENTIFIER_UNIQUE_ID_KEY;
        return comparator;
    }
}
