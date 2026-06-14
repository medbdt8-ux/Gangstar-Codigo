package com.fyber.inneractive.sdk.click;

import android.net.Uri;
import android.text.TextUtils;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.network.f0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class e implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f15193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Uri f15194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f15195c;

    public e(g gVar, List list, Uri uri) {
        this.f15195c = gVar;
        this.f15193a = list;
        this.f15194b = uri;
    }

    @Override // com.fyber.inneractive.sdk.network.f0
    public final void a(Object obj, Exception exc, boolean z10) {
        c cVar = (c) obj;
        if (this.f15195c.f15201f) {
            return;
        }
        if (exc != null || cVar == null) {
            String string = this.f15194b.toString();
            IAConfigManager iAConfigManager = IAConfigManager.O;
            com.fyber.inneractive.sdk.util.r.f18828b.post(new com.fyber.inneractive.sdk.config.f0(string, null));
            Uri uri = this.f15194b;
            this.f15195c.getClass();
            b bVarA = r.a(uri.toString(), "IgniteGooglePlay", "failed getting redirects");
            List list = this.f15193a;
            if (list != null) {
                list.add(new j(this.f15194b.toString(), false, q.INTERNAL_REDIRECT, "failed getting redirects. ignite click handler"));
                List list2 = this.f15193a;
                bVarA.f15189f.clear();
                bVarA.f15189f.addAll(list2);
            }
            g gVar = this.f15195c;
            f fVar = gVar.f15198c;
            if (fVar != null) {
                fVar.a(bVarA, gVar.f15199d, gVar.f15200e);
                return;
            }
            return;
        }
        if (cVar.f15190a.size() > 0) {
            ArrayList arrayList = cVar.f15190a;
            String str = (String) arrayList.get(arrayList.size() - 1);
            if (this.f15193a != null) {
                for (String str2 : cVar.f15190a) {
                    if (!TextUtils.equals(str2, str)) {
                        this.f15193a.add(new j(str2, true, q.INTERNAL_REDIRECT, null));
                    }
                }
                List list3 = this.f15193a;
                q qVar = q.OPEN_INTERNAL_STORE;
                list3.add(new j(str, true, qVar, null));
                this.f15195c.getClass();
                b bVar = new b(str, qVar, "IgniteGooglePlay", null);
                List list4 = this.f15193a;
                bVar.f15189f.clear();
                bVar.f15189f.addAll(list4);
                g gVar2 = this.f15195c;
                f fVar2 = gVar2.f15198c;
                if (fVar2 != null) {
                    fVar2.a(bVar, gVar2.f15199d, gVar2.f15200e);
                }
            }
            if (str.startsWith("market")) {
                String strReplace = str.replace("market://details?id=", "https://play.google.com/store/apps/details?id=");
                IAConfigManager iAConfigManager2 = IAConfigManager.O;
                com.fyber.inneractive.sdk.util.r.f18828b.post(new com.fyber.inneractive.sdk.config.f0(strReplace, null));
            } else {
                String str3 = cVar.f15191b;
                IAConfigManager iAConfigManager3 = IAConfigManager.O;
                com.fyber.inneractive.sdk.util.r.f18828b.post(new com.fyber.inneractive.sdk.config.f0(str, str3));
            }
        }
    }
}
