package com.iab.omid.library.audiomob.walking.async;

import android.text.TextUtils;
import com.iab.omid.library.audiomob.walking.async.b;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class f extends a {
    public f(b.InterfaceC0385b interfaceC0385b, HashSet<String> hashSet, JSONObject jSONObject, long j10) {
        super(interfaceC0385b, hashSet, jSONObject, j10);
    }

    private void b(String str) {
        com.iab.omid.library.audiomob.internal.c cVarC = com.iab.omid.library.audiomob.internal.c.c();
        if (cVarC != null) {
            for (com.iab.omid.library.audiomob.adsession.a aVar : cVarC.b()) {
                if (this.f32762c.contains(aVar.c())) {
                    aVar.d().b(str, this.f32764e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String doInBackground(Object... objArr) {
        if (com.iab.omid.library.audiomob.utils.c.h(this.f32763d, this.f32766b.a())) {
            return null;
        }
        this.f32766b.a(this.f32763d);
        return this.f32763d.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.iab.omid.library.audiomob.walking.async.b, android.os.AsyncTask
    /* JADX INFO: renamed from: a */
    public void onPostExecute(String str) {
        if (!TextUtils.isEmpty(str)) {
            b(str);
        }
        super.onPostExecute(str);
    }
}
