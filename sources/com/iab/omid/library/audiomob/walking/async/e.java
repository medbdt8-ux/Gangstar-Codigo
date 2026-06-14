package com.iab.omid.library.audiomob.walking.async;

import com.iab.omid.library.audiomob.walking.async.b;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class e extends a {
    public e(b.InterfaceC0385b interfaceC0385b, HashSet<String> hashSet, JSONObject jSONObject, long j10) {
        super(interfaceC0385b, hashSet, jSONObject, j10);
    }

    private void b(String str) {
        com.iab.omid.library.audiomob.internal.c cVarC = com.iab.omid.library.audiomob.internal.c.c();
        if (cVarC != null) {
            for (com.iab.omid.library.audiomob.adsession.a aVar : cVarC.b()) {
                if (this.f32762c.contains(aVar.c())) {
                    aVar.d().a(str, this.f32764e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String doInBackground(Object... objArr) {
        return this.f32763d.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.iab.omid.library.audiomob.walking.async.b, android.os.AsyncTask
    /* JADX INFO: renamed from: a */
    public void onPostExecute(String str) {
        b(str);
        super.onPostExecute(str);
    }
}
