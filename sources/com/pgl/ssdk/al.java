package com.pgl.ssdk;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.sdk.AppLovinEventTypes;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes8.dex */
public class al {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile al f52829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f52830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<Integer> f52831c = new ArrayList();

    private al(Context context) {
        this.f52830b = null;
        this.f52830b = context;
    }

    public static al a(Context context) {
        if (f52829a == null) {
            synchronized (al.class) {
                try {
                    if (f52829a == null) {
                        f52829a = new al(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f52829a;
    }

    public int b() {
        Intent intentRegisterReceiver = this.f52830b.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver == null) {
            return 0;
        }
        return intentRegisterReceiver.getIntExtra("plugged", 0);
    }

    public int c() {
        if (this.f52830b.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED")) == null) {
            return 0;
        }
        return Math.round(((r0.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, 0) / r0.getIntExtra("scale", 0)) * 100.0f) * 10.0f) / 10;
    }

    public synchronized String d() {
        if (this.f52831c.size() <= 0) {
            return "-1";
        }
        return String.valueOf(this.f52831c.get(r0.size() - 1).intValue() % 10000);
    }

    public synchronized String e() {
        return new JSONArray((Collection) this.f52831c).toString();
    }

    @SuppressLint({"DefaultLocale"})
    public int f() {
        int iC;
        int iB = 0;
        try {
            synchronized (this) {
                iB = b();
                iC = c();
            }
            return (iB * 10000) + iC;
        } catch (Exception unused) {
            return iB * 10000;
        }
    }

    public void a() {
        int iF = f();
        if (iF == -1) {
            return;
        }
        this.f52831c.add(Integer.valueOf(iF));
        try {
            int size = this.f52831c.size();
            if (size > 20) {
                ArrayList arrayList = new ArrayList(this.f52831c.subList(size - 10, size));
                this.f52831c.clear();
                this.f52831c = arrayList;
            }
        } catch (Throwable unused) {
        }
    }
}
