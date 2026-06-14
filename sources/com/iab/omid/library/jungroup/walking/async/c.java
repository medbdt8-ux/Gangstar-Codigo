package com.iab.omid.library.jungroup.walking.async;

import android.os.AsyncTask;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c extends AsyncTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f33414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.iab.omid.library.jungroup.walking.g f33415b;

    public c(com.iab.omid.library.jungroup.walking.g gVar) {
        this.f33415b = gVar;
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        b bVar = this.f33414a;
        if (bVar != null) {
            d dVar = (d) bVar;
            dVar.f33418c = null;
            dVar.a();
        }
    }

    public final void a(ThreadPoolExecutor threadPoolExecutor) {
        executeOnExecutor(threadPoolExecutor, new Object[0]);
    }
}
