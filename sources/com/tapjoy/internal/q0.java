package com.tapjoy.internal;

import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnSuccessListener;
import com.tapjoy.TJTaskHandler;
import com.tapjoy.TapjoyLog;
import java.util.Locale;

/* JADX INFO: loaded from: classes8.dex */
public final class q0 implements OnSuccessListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TJTaskHandler f53408a;

    public q0(TJTaskHandler tJTaskHandler) {
        this.f53408a = tJTaskHandler;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        AppSetIdInfo appSetIdInfo = (AppSetIdInfo) obj;
        int scope = appSetIdInfo.getScope();
        String id2 = appSetIdInfo.getId();
        Locale locale = Locale.ENGLISH;
        TapjoyLog.d("Scope: " + scope + ". AppSetId: " + id2);
        this.f53408a.onComplete(id2);
    }
}
