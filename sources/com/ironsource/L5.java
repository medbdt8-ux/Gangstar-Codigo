package com.ironsource;

import android.util.Log;
import android.util.Pair;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes7.dex */
public class L5 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f35249e = "EventsTracker";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InterfaceC3619n7 f35250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private F5 f35251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private G7 f35252c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ExecutorService f35253d;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f35254a;

        a(String str) {
            this.f35254a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C3811yd c3811yd = new C3811yd();
                ArrayList<Pair<String, String>> arrayListD = L5.this.f35251b.d();
                if ("POST".equals(L5.this.f35251b.e())) {
                    c3811yd = C3449d8.b(L5.this.f35251b.b(), this.f35254a, arrayListD);
                } else if ("GET".equals(L5.this.f35251b.e())) {
                    c3811yd = C3449d8.a(L5.this.f35251b.b(), this.f35254a, arrayListD);
                }
                L5.this.a("response status code: " + c3811yd.f39904a);
            } catch (Exception e10) {
                C3633o4.d().a(e10);
            }
        }
    }

    public L5(F5 f52, InterfaceC3619n7 interfaceC3619n7) {
        if (f52 == null) {
            throw new InvalidParameterException("Null configuration not supported ");
        }
        if (f52.c() == null) {
            throw new InvalidParameterException("Null formatter not supported ");
        }
        this.f35251b = f52;
        this.f35250a = interfaceC3619n7;
        this.f35252c = f52.c();
        this.f35253d = Executors.newSingleThreadExecutor();
    }

    private void b(String str) {
        this.f35253d.submit(new a(str));
    }

    public void a(String str, Map<String, Object> map) {
        a(String.format(Locale.ENGLISH, "%s %s", str, map.toString()));
        if (this.f35251b.a() && !str.isEmpty()) {
            HashMap map2 = new HashMap();
            map2.put("eventname", str);
            a(map2, this.f35250a.a());
            a(map2, map);
            b(this.f35252c.a(map2));
        }
    }

    private void a(Map<String, Object> map, Map<String, Object> map2) {
        try {
            map.putAll(map2);
        } catch (Exception e10) {
            C3633o4.d().a(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        if (this.f35251b.f()) {
            Log.d(f35249e, str);
        }
    }
}
