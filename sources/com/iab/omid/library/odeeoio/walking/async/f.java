package com.iab.omid.library.odeeoio.walking.async;

import android.text.TextUtils;
import com.iab.omid.library.odeeoio.walking.async.b;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class f extends a {
    public f(b.InterfaceC0413b interfaceC0413b, HashSet<String> hashSet, JSONObject jSONObject, long j10) {
        super(interfaceC0413b, hashSet, jSONObject, j10);
    }

    private void b(String str) {
        com.iab.omid.library.odeeoio.internal.c cVarC = com.iab.omid.library.odeeoio.internal.c.c();
        if (cVarC != null) {
            for (com.iab.omid.library.odeeoio.adsession.a aVar : cVarC.b()) {
                if (this.f33827c.contains(aVar.getAdSessionId())) {
                    aVar.getAdSessionStatePublisher().b(str, this.f33829e);
                }
            }
        }
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String doInBackground(Object... objArr) {
        if (com.iab.omid.library.odeeoio.utils.c.h(this.f33828d, this.f33831b.a())) {
            return null;
        }
        this.f33831b.a(this.f33828d);
        return this.f33828d.toString();
    }

    @Override // com.iab.omid.library.odeeoio.walking.async.b, android.os.AsyncTask
    /* JADX INFO: renamed from: a */
    public void onPostExecute(String str) {
        if (!TextUtils.isEmpty(str)) {
            b(str);
        }
        super.onPostExecute(str);
    }
}
