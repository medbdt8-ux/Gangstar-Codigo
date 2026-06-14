package com.ironsource;

import android.text.TextUtils;
import com.ironsource.C3671q8;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class W4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, V4> f35954a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, V4> f35955b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, V4> f35956c = new LinkedHashMap();

    private Map<String, V4> b(C3671q8.e eVar) {
        if (eVar.name().equalsIgnoreCase(C3671q8.e.RewardedVideo.name())) {
            return this.f35954a;
        }
        if (eVar.name().equalsIgnoreCase(C3671q8.e.Interstitial.name())) {
            return this.f35955b;
        }
        if (eVar.name().equalsIgnoreCase(C3671q8.e.Banner.name())) {
            return this.f35956c;
        }
        return null;
    }

    public Collection<V4> a(C3671q8.e eVar) {
        Map<String, V4> mapB = b(eVar);
        return mapB != null ? mapB.values() : new ArrayList();
    }

    public V4 a(C3671q8.e eVar, String str) {
        Map<String, V4> mapB;
        if (TextUtils.isEmpty(str) || (mapB = b(eVar)) == null) {
            return null;
        }
        return mapB.get(str);
    }

    private void a(C3671q8.e eVar, String str, V4 v42) {
        Map<String, V4> mapB;
        if (TextUtils.isEmpty(str) || v42 == null || (mapB = b(eVar)) == null) {
            return;
        }
        mapB.put(str, v42);
    }

    public void b(C3671q8.e eVar, String str) {
        Map<String, V4> mapB;
        V4 v4Remove;
        if (TextUtils.isEmpty(str) || (mapB = b(eVar)) == null || (v4Remove = mapB.remove(str)) == null) {
            return;
        }
        v4Remove.a();
    }

    public V4 a(C3671q8.e eVar, L9 l92) {
        V4 v42 = new V4(l92);
        a(eVar, l92.e(), v42);
        return v42;
    }

    public V4 a(C3671q8.e eVar, String str, Map<String, String> map, Ec ec2) {
        V4 v42 = new V4(str, str, map, ec2);
        a(eVar, str, v42);
        return v42;
    }
}
