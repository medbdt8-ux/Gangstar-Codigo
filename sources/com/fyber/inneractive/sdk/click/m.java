package com.fyber.inneractive.sdk.click;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.network.f0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public final class m implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f15212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f15213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f15214c;

    public m(r rVar, String str, String str2) {
        this.f15214c = rVar;
        this.f15212a = str;
        this.f15213b = str2;
    }

    @Override // com.fyber.inneractive.sdk.network.f0
    public final void a(Object obj, Exception exc, boolean z10) {
        c cVar = (c) obj;
        if (this.f15214c.f15221e) {
            return;
        }
        if (exc != null) {
            r.a(this.f15214c, null, this.f15212a, this.f15213b, exc);
            return;
        }
        if (cVar != null) {
            String str = this.f15212a;
            if (cVar.f15190a.size() > 1) {
                ArrayList arrayList = cVar.f15190a;
                str = (String) arrayList.get(arrayList.size() - 1);
            }
            b bVarA = this.f15214c.a(str);
            if ((bVarA == null || bVarA.f15184a == q.FAILED) && !TextUtils.isEmpty(cVar.f15191b)) {
                r rVar = this.f15214c;
                rVar.getClass();
                for (String str2 : cVar.f15190a) {
                    if (!TextUtils.equals(str2, str)) {
                        rVar.f15222f.add(new j(str2, true, q.INTERNAL_REDIRECT, null));
                    }
                }
                r.a(this.f15214c, cVar.f15191b, str, this.f15213b, null);
                return;
            }
            r rVar2 = this.f15214c;
            rVar2.getClass();
            for (String str3 : cVar.f15190a) {
                if (!TextUtils.equals(str3, str)) {
                    rVar2.f15222f.add(new j(str3, false, q.INTERNAL_REDIRECT, null));
                }
            }
            if (this.f15214c.f15222f.size() == 0) {
                this.f15214c.f15222f.add(new j(str, false, q.INTERNAL_REDIRECT, null));
            }
            this.f15214c.a(r.a(str, "followRedirects", "Invalid response"));
        }
    }
}
