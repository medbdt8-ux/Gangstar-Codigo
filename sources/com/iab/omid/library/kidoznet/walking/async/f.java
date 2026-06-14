package com.iab.omid.library.kidoznet.walking.async;

import android.text.TextUtils;
import com.iab.omid.library.kidoznet.walking.async.b;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class f extends a {
    public f(b.InterfaceC0405b interfaceC0405b, HashSet<String> hashSet, JSONObject jSONObject, long j10) {
        super(interfaceC0405b, hashSet, jSONObject, j10);
    }

    private void b(String str) {
        com.iab.omid.library.kidoznet.internal.c cVarC = com.iab.omid.library.kidoznet.internal.c.c();
        if (cVarC != null) {
            for (com.iab.omid.library.kidoznet.adsession.a aVar : cVarC.b()) {
                if (this.f33557c.contains(aVar.getAdSessionId())) {
                    aVar.getAdSessionStatePublisher().b(str, this.f33559e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String doInBackground(Object... objArr) {
        if (com.iab.omid.library.kidoznet.utils.c.h(this.f33558d, this.f33561b.a())) {
            return null;
        }
        this.f33561b.a(this.f33558d);
        return this.f33558d.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.iab.omid.library.kidoznet.walking.async.b, android.os.AsyncTask
    /* JADX INFO: renamed from: a */
    public void onPostExecute(String str) {
        if (!TextUtils.isEmpty(str)) {
            b(str);
        }
        super.onPostExecute(str);
    }
}
