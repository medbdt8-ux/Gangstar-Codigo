package com.iab.omid.library.gameloft.walking.async;

import android.text.TextUtils;
import com.iab.omid.library.gameloft.walking.async.b;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class f extends a {
    public f(b.InterfaceC0397b interfaceC0397b, HashSet<String> hashSet, JSONObject jSONObject, long j10) {
        super(interfaceC0397b, hashSet, jSONObject, j10);
    }

    private void b(String str) {
        com.iab.omid.library.gameloft.internal.c cVarC = com.iab.omid.library.gameloft.internal.c.c();
        if (cVarC != null) {
            for (com.iab.omid.library.gameloft.adsession.a aVar : cVarC.b()) {
                if (this.f33156c.contains(aVar.getAdSessionId())) {
                    aVar.getAdSessionStatePublisher().b(str, this.f33158e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String doInBackground(Object... objArr) {
        if (com.iab.omid.library.gameloft.utils.c.h(this.f33157d, this.f33160b.a())) {
            return null;
        }
        this.f33160b.a(this.f33157d);
        return this.f33157d.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.iab.omid.library.gameloft.walking.async.b, android.os.AsyncTask
    /* JADX INFO: renamed from: a */
    public void onPostExecute(String str) {
        if (!TextUtils.isEmpty(str)) {
            b(str);
        }
        super.onPostExecute(str);
    }
}
