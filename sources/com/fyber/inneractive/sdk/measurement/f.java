package com.fyber.inneractive.sdk.measurement;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.flow.t0;
import com.fyber.inneractive.sdk.network.z;
import com.iab.omid.library.fyber.adsession.AdEvents;
import com.iab.omid.library.fyber.adsession.AdSession;
import com.iab.omid.library.fyber.adsession.VerificationScriptResource;
import com.iab.omid.library.fyber.adsession.media.MediaEvents;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AdSession f16037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AdEvents f16038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MediaEvents f16039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f16040d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f16041e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public t0 f16042f;

    public final void a(Throwable th) {
        String simpleName = th.getClass().getSimpleName();
        String str = "OpenMeasurementNativeVideoTracker - " + th.getMessage();
        t0 t0Var = this.f16042f;
        z.a(simpleName, str, t0Var != null ? t0Var.f15968a : null, t0Var != null ? t0Var.f15969b : null);
    }

    public final ArrayList a(List list) {
        VerificationScriptResource verificationScriptResourceCreateVerificationScriptResourceWithoutParameters;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            h hVar = (h) it.next();
            VerificationScriptResource verificationScriptResource = null;
            try {
                if (hVar.f16045a != null) {
                    if (!TextUtils.isEmpty(hVar.f16049e) && !TextUtils.isEmpty(hVar.f16048d)) {
                        verificationScriptResourceCreateVerificationScriptResourceWithoutParameters = VerificationScriptResource.createVerificationScriptResourceWithParameters(hVar.f16049e, hVar.f16045a, hVar.f16048d);
                    } else {
                        verificationScriptResourceCreateVerificationScriptResourceWithoutParameters = VerificationScriptResource.createVerificationScriptResourceWithoutParameters(hVar.f16045a);
                    }
                    verificationScriptResource = verificationScriptResourceCreateVerificationScriptResourceWithoutParameters;
                }
            } catch (Throwable th) {
                a(th);
            }
            if (verificationScriptResource != null) {
                arrayList.add(verificationScriptResource);
            }
        }
        return arrayList;
    }
}
