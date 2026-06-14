package com.mbridge.msdk.config.component.time;

import android.os.Handler;
import android.text.TextUtils;
import com.mbridge.msdk.config.component.base.d;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class TimeCpt extends com.mbridge.msdk.config.component.base.a implements d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    Map<String, Object> f41148h = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    Map<String, Object> f41149i = new HashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    String f41150j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    long f41151k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f41152l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    String f41153m;

    private class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f41154a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f41155b;

        public a(boolean z10) {
            this.f41155b = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            HashMap map = new HashMap();
            int i10 = this.f41154a;
            this.f41154a = i10 + 1;
            map.put("triggered_count", Integer.valueOf(i10));
            TimeCpt timeCpt = TimeCpt.this;
            timeCpt.a(timeCpt.a("919003", map));
            if (this.f41155b) {
                TimeCpt timeCpt2 = TimeCpt.this;
                Handler handler = (Handler) timeCpt2.f41148h.get(timeCpt2.f41150j);
                if (handler != null) {
                    handler.postDelayed(this, TimeCpt.this.f41151k);
                }
            }
        }
    }

    @Override // com.mbridge.msdk.config.component.base.d
    public boolean a(Map<?, ?> map) {
        if (map != null && !map.isEmpty()) {
            Object obj = map.get("componentConfig");
            if (obj instanceof Map) {
                Object obj2 = ((Map) obj).get("name");
                if (obj2 instanceof String) {
                    return this.f41150j.equals(String.valueOf(obj2));
                }
            }
        }
        return false;
    }

    @Override // com.mbridge.msdk.config.component.base.a
    protected void b(Map<String, Object> map) {
        this.f40509f = "919001";
        if (map == null || map.isEmpty()) {
            return;
        }
        Object obj = map.get("name");
        if (obj != null) {
            this.f41150j = String.valueOf(obj);
        }
        Object obj2 = map.get("duration");
        if (obj2 != null) {
            String strValueOf = String.valueOf(obj2);
            if (!TextUtils.isEmpty(strValueOf)) {
                this.f41151k = ((long) Integer.parseInt(strValueOf)) * 1000;
            }
        }
        Object obj3 = map.get("repeat");
        if (obj3 != null) {
            String strValueOf2 = String.valueOf(obj3);
            if (!TextUtils.isEmpty(strValueOf2)) {
                this.f41152l = Integer.parseInt(strValueOf2);
            }
        }
        Object obj4 = map.get("action");
        if (obj4 != null) {
            this.f41153m = String.valueOf(obj4);
        }
    }

    @Override // com.mbridge.msdk.config.component.base.a
    protected void c(Map<String, Object> map) {
        super.c(map);
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public void d() {
        Handler handler;
        Runnable aVar;
        super.d();
        if (this.f41148h.containsKey(this.f41150j)) {
            handler = (Handler) this.f41148h.get(this.f41150j);
        } else {
            handler = new Handler();
            this.f41148h.put(this.f41150j, handler);
        }
        if (this.f41149i.containsKey(this.f41150j)) {
            aVar = (Runnable) this.f41149i.get(this.f41150j);
        } else {
            aVar = new a(this.f41152l == 1);
            this.f41149i.put(this.f41150j, aVar);
        }
        if (handler == null || aVar == null) {
            return;
        }
        String str = this.f41153m;
        str.hashCode();
        switch (str) {
            case "resume":
            case "start":
                handler.postDelayed(aVar, this.f41151k);
                break;
            case "stop":
                handler.removeCallbacks(aVar);
                this.f41148h.remove(this.f41150j);
                break;
            case "pause":
                handler.removeCallbacks(aVar);
                break;
        }
    }
}
