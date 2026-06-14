package com.iab.omid.library.jungroup.internal;

import android.view.View;
import com.iab.omid.library.jungroup.adsession.l;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f33366d = new b();

    @Override // com.iab.omid.library.jungroup.internal.e
    public final void a(boolean z10) {
        Iterator it = Collections.unmodifiableCollection(c.f33367c.f33368a).iterator();
        while (it.hasNext()) {
            com.iab.omid.library.jungroup.publisher.b bVar = ((l) it.next()).f33347e;
            if (bVar.f33394b.get() != 0) {
                i.f33382a.a(bVar.c(), "setState", z10 ? "foregrounded" : "backgrounded", bVar.f33393a);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.iab.omid.library.jungroup.internal.e
    public final boolean a() {
        Iterator it = Collections.unmodifiableCollection(c.f33367c.f33369b).iterator();
        while (it.hasNext()) {
            View view = (View) ((l) it.next()).f33346d.get();
            if (view != null && view.hasWindowFocus()) {
                return true;
            }
        }
        return false;
    }
}
