package com.google.android.datatransport.runtime.backends;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Nullable;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
class e implements z1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f20813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f20814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f20815c;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f20816a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map f20817b = null;

        a(Context context) {
            this.f20816a = context;
        }

        private Map a(Context context) {
            Bundle bundleD = d(context);
            if (bundleD == null) {
                Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                return Collections.emptyMap();
            }
            HashMap map = new HashMap();
            for (String str : bundleD.keySet()) {
                Object obj = bundleD.get(str);
                if ((obj instanceof String) && str.startsWith("backend:")) {
                    for (String str2 : ((String) obj).split(",", -1)) {
                        String strTrim = str2.trim();
                        if (!strTrim.isEmpty()) {
                            map.put(strTrim, str.substring(8));
                        }
                    }
                }
            }
            return map;
        }

        private Map c() {
            if (this.f20817b == null) {
                this.f20817b = a(this.f20816a);
            }
            return this.f20817b;
        }

        private static Bundle d(Context context) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    Log.w("BackendRegistry", "Context has no PackageManager.");
                    return null;
                }
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128);
                if (serviceInfo != null) {
                    return serviceInfo.metaData;
                }
                Log.w("BackendRegistry", "TransportBackendDiscovery has no service info.");
                return null;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("BackendRegistry", "Application info not found.");
                return null;
            }
        }

        z1.a b(String str) {
            String str2 = (String) c().get(str);
            if (str2 == null) {
                return null;
            }
            try {
                return (z1.a) Class.forName(str2).asSubclass(z1.a.class).getDeclaredConstructor(null).newInstance(null);
            } catch (ClassNotFoundException e10) {
                Log.w("BackendRegistry", String.format("Class %s is not found.", str2), e10);
                return null;
            } catch (IllegalAccessException e11) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s.", str2), e11);
                return null;
            } catch (InstantiationException e12) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s.", str2), e12);
                return null;
            } catch (NoSuchMethodException e13) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s", str2), e13);
                return null;
            } catch (InvocationTargetException e14) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s", str2), e14);
                return null;
            }
        }
    }

    e(Context context, d dVar) {
        this(new a(context), dVar);
    }

    @Override // z1.b
    @Nullable
    public synchronized z1.c get(String str) {
        if (this.f20815c.containsKey(str)) {
            return (z1.c) this.f20815c.get(str);
        }
        z1.a aVarB = this.f20813a.b(str);
        if (aVarB == null) {
            return null;
        }
        z1.c cVarCreate = aVarB.create(this.f20814b.a(str));
        this.f20815c.put(str, cVarCreate);
        return cVarCreate;
    }

    e(a aVar, d dVar) {
        this.f20815c = new HashMap();
        this.f20813a = aVar;
        this.f20814b = dVar;
    }
}
