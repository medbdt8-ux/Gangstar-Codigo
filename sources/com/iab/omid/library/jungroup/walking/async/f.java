package com.iab.omid.library.jungroup.walking.async;

import com.iab.omid.library.jungroup.adsession.l;
import com.iab.omid.library.jungroup.internal.i;
import java.util.Collections;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class f extends a {
    public f(com.iab.omid.library.jungroup.walking.g gVar, HashSet hashSet, JSONObject jSONObject, long j10) {
        super(gVar, hashSet, jSONObject, j10);
    }

    @Override // com.iab.omid.library.jungroup.walking.async.c, android.os.AsyncTask
    /* JADX INFO: renamed from: a */
    public final void onPostExecute(String str) {
        com.iab.omid.library.jungroup.internal.c cVar = com.iab.omid.library.jungroup.internal.c.f33367c;
        if (cVar != null) {
            for (l lVar : Collections.unmodifiableCollection(cVar.f33368a)) {
                if (this.f33411c.contains(lVar.f33350h)) {
                    com.iab.omid.library.jungroup.publisher.b bVar = lVar.f33347e;
                    if (this.f33413e >= bVar.f33397e && bVar.f33396d != 3) {
                        bVar.f33396d = 3;
                        i.f33382a.a(bVar.c(), "setNativeViewHierarchy", str, bVar.f33393a);
                    }
                }
            }
        }
        super.onPostExecute(str);
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        return this.f33412d.toString();
    }
}
