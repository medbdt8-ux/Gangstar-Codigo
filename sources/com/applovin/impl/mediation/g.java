package com.applovin.impl.mediation;

import android.text.TextUtils;
import com.applovin.impl.k3;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.y2;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapters.MediationAdapterBase;
import com.applovin.sdk.AppLovinSdk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f8219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.applovin.impl.sdk.o f8220c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f8218a = Collections.synchronizedMap(new HashMap(16));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f8221d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f8222e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Set f8223f = new HashSet();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f8224g = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Set f8225h = new HashSet();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f8226a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f8227b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final MaxAdFormat f8228c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final JSONObject f8229d;

        a(String str, String str2, y2 y2Var, com.applovin.impl.sdk.k kVar) {
            this.f8226a = str;
            this.f8227b = str2;
            JSONObject jSONObject = new JSONObject();
            this.f8229d = jSONObject;
            JsonUtils.putString(jSONObject, "class", str);
            JsonUtils.putString(jSONObject, "operation", str2);
            if (y2Var == null) {
                this.f8228c = null;
            } else {
                this.f8228c = y2Var.getFormat();
                JsonUtils.putString(jSONObject, "format", y2Var.getFormat().getLabel());
            }
        }

        JSONObject a() {
            return this.f8229d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (!this.f8226a.equals(aVar.f8226a) || !this.f8227b.equals(aVar.f8227b)) {
                return false;
            }
            MaxAdFormat maxAdFormat = this.f8228c;
            MaxAdFormat maxAdFormat2 = aVar.f8228c;
            return maxAdFormat == null ? maxAdFormat2 == null : maxAdFormat.equals(maxAdFormat2);
        }

        public int hashCode() {
            int iHashCode = ((this.f8226a.hashCode() * 31) + this.f8227b.hashCode()) * 31;
            MaxAdFormat maxAdFormat = this.f8228c;
            return iHashCode + (maxAdFormat != null ? maxAdFormat.hashCode() : 0);
        }

        public String toString() {
            return "DisabledAdapterInfo{className='" + this.f8226a + "', operationTag='" + this.f8227b + "', format=" + this.f8228c + '}';
        }
    }

    public g(com.applovin.impl.sdk.k kVar) {
        if (kVar == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        this.f8219b = kVar;
        this.f8220c = kVar.O();
    }

    public Collection a() {
        ArrayList arrayList;
        synchronized (this.f8224g) {
            try {
                arrayList = new ArrayList(this.f8225h.size());
                Iterator it = this.f8225h.iterator();
                while (it.hasNext()) {
                    arrayList.add(((a) it.next()).a());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public Collection b() {
        Set setUnmodifiableSet;
        synchronized (this.f8221d) {
            setUnmodifiableSet = Collections.unmodifiableSet(this.f8223f);
        }
        return setUnmodifiableSet;
    }

    public Collection c() {
        Set setUnmodifiableSet;
        synchronized (this.f8221d) {
            try {
                HashSet hashSet = new HashSet(this.f8222e.size());
                Iterator it = this.f8222e.values().iterator();
                while (it.hasNext()) {
                    hashSet.add(((Class) it.next()).getName());
                }
                setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
            } catch (Throwable th) {
                throw th;
            }
        }
        return setUnmodifiableSet;
    }

    h a(k3 k3Var) {
        return a(k3Var, false);
    }

    h a(k3 k3Var, boolean z10) {
        Class clsA;
        h hVar;
        if (k3Var != null) {
            String strC = k3Var.c();
            String strB = k3Var.b();
            if (TextUtils.isEmpty(strC)) {
                if (com.applovin.impl.sdk.o.a()) {
                    this.f8220c.b("MediationAdapterManager", "No adapter name provided for " + strB + ", not loading the adapter ");
                }
                return null;
            }
            if (TextUtils.isEmpty(strB)) {
                if (com.applovin.impl.sdk.o.a()) {
                    this.f8220c.b("MediationAdapterManager", "Unable to find default className for '" + strC + "'");
                }
                return null;
            }
            if (z10 && (hVar = (h) this.f8218a.get(strB)) != null) {
                return hVar;
            }
            synchronized (this.f8221d) {
                try {
                    if (!this.f8223f.contains(strB)) {
                        if (this.f8222e.containsKey(strB)) {
                            clsA = (Class) this.f8222e.get(strB);
                        } else {
                            clsA = a(strB);
                            if (clsA == null) {
                                if (com.applovin.impl.sdk.o.a()) {
                                    this.f8220c.k("MediationAdapterManager", "Adapter " + strC + " could not be loaded, class " + strB + " not found");
                                }
                                this.f8223f.add(strB);
                                return null;
                            }
                        }
                        h hVarA = a(k3Var, clsA, z10);
                        if (hVarA != null) {
                            if (com.applovin.impl.sdk.o.a()) {
                                this.f8220c.a("MediationAdapterManager", "Loaded " + strC);
                            }
                            this.f8222e.put(strB, clsA);
                            if (z10) {
                                this.f8218a.put(k3Var.b(), hVarA);
                            }
                            return hVarA;
                        }
                        if (com.applovin.impl.sdk.o.a()) {
                            this.f8220c.b("MediationAdapterManager", "Failed to load " + strC);
                        }
                        this.f8223f.add(strB);
                        return null;
                    }
                    if (com.applovin.impl.sdk.o.a()) {
                        this.f8220c.a("MediationAdapterManager", "Not attempting to load " + strC + " due to prior errors");
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        throw new IllegalArgumentException("No adapter spec specified");
    }

    public void a(String str, String str2, y2 y2Var) {
        synchronized (this.f8224g) {
            try {
                this.f8219b.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.f8219b.O().b("MediationAdapterManager", "Adding " + str + " to list of disabled adapters.");
                }
                this.f8225h.add(new a(str, str2, y2Var, this.f8219b));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private h a(k3 k3Var, Class cls, boolean z10) {
        try {
            return new h(k3Var, (MediationAdapterBase) cls.getConstructor(AppLovinSdk.class).newInstance(this.f8219b.y0()), z10, this.f8219b);
        } catch (Throwable th) {
            com.applovin.impl.sdk.o.c("MediationAdapterManager", "Failed to load adapter: " + k3Var, th);
            return null;
        }
    }

    private Class a(String str) {
        try {
            Class<?> cls = Class.forName(str);
            if (MaxAdapter.class.isAssignableFrom(cls)) {
                return cls.asSubclass(MaxAdapter.class);
            }
            com.applovin.impl.sdk.o.h("MediationAdapterManager", str + " error: not an instance of '" + MaxAdapter.class.getName() + "'.");
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
