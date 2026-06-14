package com.iab.omid.library.gameloft.walking.async;

import android.os.AsyncTask;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b extends AsyncTask<Object, Void, String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f33159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final InterfaceC0397b f33160b;

    public interface a {
        void a(b bVar);
    }

    /* JADX INFO: renamed from: com.iab.omid.library.gameloft.walking.async.b$b, reason: collision with other inner class name */
    public interface InterfaceC0397b {
        JSONObject a();

        void a(JSONObject jSONObject);
    }

    public b(InterfaceC0397b interfaceC0397b) {
        this.f33160b = interfaceC0397b;
    }

    public void a(a aVar) {
        this.f33159a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        a aVar = this.f33159a;
        if (aVar != null) {
            aVar.a(this);
        }
    }

    public void a(ThreadPoolExecutor threadPoolExecutor) {
        executeOnExecutor(threadPoolExecutor, new Object[0]);
    }
}
