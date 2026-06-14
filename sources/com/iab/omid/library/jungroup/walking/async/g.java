package com.iab.omid.library.jungroup.walking.async;

import android.text.TextUtils;
import com.iab.omid.library.jungroup.adsession.l;
import com.iab.omid.library.jungroup.internal.i;
import java.util.Collections;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class g extends a {
    public g(com.iab.omid.library.jungroup.walking.g gVar, HashSet hashSet, JSONObject jSONObject, long j10) {
        super(gVar, hashSet, jSONObject, j10);
    }

    @Override // com.iab.omid.library.jungroup.walking.async.c, android.os.AsyncTask
    /* JADX INFO: renamed from: a */
    public final void onPostExecute(String str) {
        com.iab.omid.library.jungroup.internal.c cVar;
        if (!TextUtils.isEmpty(str) && (cVar = com.iab.omid.library.jungroup.internal.c.f33367c) != null) {
            for (l lVar : Collections.unmodifiableCollection(cVar.f33368a)) {
                if (this.f33411c.contains(lVar.f33350h)) {
                    com.iab.omid.library.jungroup.publisher.b bVar = lVar.f33347e;
                    if (this.f33413e >= bVar.f33397e) {
                        bVar.f33396d = 2;
                        i.f33382a.a(bVar.c(), "setNativeViewHierarchy", str, bVar.f33393a);
                    }
                }
            }
        }
        super.onPostExecute(str);
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        if (com.iab.omid.library.jungroup.utils.d.b(this.f33412d, this.f33415b.f33441a)) {
            return null;
        }
        com.iab.omid.library.jungroup.walking.g gVar = this.f33415b;
        JSONObject jSONObject = this.f33412d;
        gVar.f33441a = jSONObject;
        return jSONObject.toString();
    }
}
