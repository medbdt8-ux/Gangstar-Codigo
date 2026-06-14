package com.tapjoy.internal;

import android.content.Context;
import com.tapjoy.TJPlacement;
import com.tapjoy.TJPlacementListener;
import com.tapjoy.TJPrivacyPolicy;

/* JADX INFO: loaded from: classes8.dex */
@a0
public class TapjoyNative {
    @a0
    public static Object createPlacement(Context context, String str, TJPlacementListener tJPlacementListener) {
        return new TJPlacement(context, str, tJPlacementListener);
    }

    @a0
    public static Object getPrivacyPolicy() {
        return TJPrivacyPolicy.getInstance();
    }
}
