package com.tapjoy;

import android.content.Context;
import com.google.android.gms.appset.AppSet;
import java.util.Locale;

/* JADX INFO: loaded from: classes8.dex */
public class TJAppSetId {
    public void fetch(Context context, TJTaskHandler<String> tJTaskHandler) {
        try {
            AppSet.getClient(context.getApplicationContext()).getAppSetIdInfo().addOnSuccessListener(new com.tapjoy.internal.q0(tJTaskHandler));
        } catch (Exception e10) {
            Locale locale = Locale.ENGLISH;
            TapjoyLog.d("AppSetId class not found: " + e10.getMessage());
            tJTaskHandler.onComplete("");
        }
    }
}
