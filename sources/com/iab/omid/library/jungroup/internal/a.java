package com.iab.omid.library.jungroup.internal;

import com.iab.omid.library.jungroup.adsession.l;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f33360f = new a(new e());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.iab.omid.library.jungroup.utils.h f33361a = new com.iab.omid.library.jungroup.utils.h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Date f33362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f33363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f33364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f33365e;

    public a(e eVar) {
        this.f33364d = eVar;
    }

    @Override // com.iab.omid.library.jungroup.internal.d
    public final void a(boolean z10) {
        if (!this.f33365e && z10) {
            this.f33361a.getClass();
            Date date = new Date();
            Date date2 = this.f33362b;
            if (date2 == null || date.after(date2)) {
                this.f33362b = date;
                if (this.f33363c) {
                    Iterator it = Collections.unmodifiableCollection(c.f33367c.f33369b).iterator();
                    while (it.hasNext()) {
                        com.iab.omid.library.jungroup.publisher.b bVar = ((l) it.next()).f33347e;
                        Date date3 = this.f33362b;
                        Date date4 = date3 != null ? (Date) date3.clone() : null;
                        bVar.getClass();
                        if (date4 != null) {
                            JSONObject jSONObject = new JSONObject();
                            com.iab.omid.library.jungroup.utils.d.a(jSONObject, "timestamp", Long.valueOf(date4.getTime()));
                            i.f33382a.a(bVar.c(), "setLastActivity", jSONObject);
                        }
                    }
                }
            }
        }
        this.f33365e = z10;
    }
}
