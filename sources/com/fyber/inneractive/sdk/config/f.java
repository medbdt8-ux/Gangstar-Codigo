package com.fyber.inneractive.sdk.config;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.config.enums.Orientation;
import com.fyber.inneractive.sdk.config.enums.Skip;
import com.fyber.inneractive.sdk.config.enums.TapAction;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.config.enums.Vendor;
import com.fyber.inneractive.sdk.external.InvalidAppIdException;
import com.fyber.inneractive.sdk.util.IAlog;
import com.tapjoy.TJAdUnitConstants;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class f implements com.fyber.inneractive.sdk.cache.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f15284a = false;

    @Override // com.fyber.inneractive.sdk.cache.a
    public final String a() {
        String str = IAConfigManager.O.f15232c;
        StringBuilder sb2 = new StringBuilder("https://");
        int i10 = k.f15345a;
        String property = System.getProperty("ia.testEnvironmentConfiguration.baseConfigUrl");
        if (TextUtils.isEmpty(property)) {
            sb2.append("cdn2.inner-active.mobi/ia-sdk-config/apps/");
        } else {
            sb2.append(property);
        }
        sb2.append(str);
        sb2.append('/');
        sb2.append(str);
        sb2.append(".json");
        return sb2.toString();
    }

    @Override // com.fyber.inneractive.sdk.cache.a
    public final String b() {
        return "IALastModifiedFromHeader";
    }

    @Override // com.fyber.inneractive.sdk.cache.a
    public final String c() {
        return "inneractive.config";
    }

    @Override // com.fyber.inneractive.sdk.cache.a
    public final boolean d() {
        String string = com.fyber.inneractive.sdk.util.o.f18820a.getSharedPreferences("IAConfigurationPreferences", 0).getString("cached.config.appid", null);
        return string != null && string.equalsIgnoreCase(IAConfigManager.O.f15232c);
    }

    @Override // com.fyber.inneractive.sdk.cache.a
    public final void a(Object obj) {
        h0 h0Var = (h0) obj;
        if (h0Var == null || h0Var.f15336a == null) {
            return;
        }
        com.fyber.inneractive.sdk.util.o.f18820a.getSharedPreferences("IAConfigurationPreferences", 0).edit().putString("cached.config.appid", h0Var.f15336a).apply();
    }

    public final void a(String str, Throwable th) {
        String strSubstring;
        String name;
        String localizedMessage;
        if (this.f15284a) {
            return;
        }
        this.f15284a = true;
        if (!TextUtils.isEmpty(str)) {
            strSubstring = str.length() > 501 ? str.substring(0, 500) : str.substring(0, str.length() - 1);
        } else {
            strSubstring = "Empty Json Data";
        }
        String str2 = strSubstring;
        if (th != null) {
            name = th.getClass().getName();
            localizedMessage = th.getLocalizedMessage();
        } else {
            name = "Bad remote configuration";
            localizedMessage = UnityAdsConstants.Messages.MSG_INTERNAL_ERROR;
        }
        String str3 = name;
        String str4 = IAConfigManager.O.f15232c;
        com.fyber.inneractive.sdk.network.w wVar = new com.fyber.inneractive.sdk.network.w(com.fyber.inneractive.sdk.network.t.FATAL_CONFIGURATION_ERROR);
        if (localizedMessage == null) {
            localizedMessage = "No message";
        }
        String str5 = localizedMessage;
        if (TextUtils.isEmpty(str4)) {
            str4 = "EMPTY_APP_ID";
        }
        wVar.a("exception", str3, "message", str5, "data", str2, "appId", str4).a((String) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static h0 a(com.fyber.inneractive.sdk.config.remote.e eVar) {
        boolean z10;
        Iterator it;
        h0 h0Var;
        Iterator it2;
        HashMap map;
        ArrayList arrayList;
        UnitDisplayType unitDisplayType;
        int i10;
        Integer num;
        Boolean bool;
        UnitDisplayType unitDisplayType2;
        String strB;
        com.fyber.inneractive.sdk.config.remote.e eVar2 = eVar;
        int i11 = 2;
        int i12 = 0;
        int i13 = 1;
        h0 h0Var2 = new h0();
        h0Var2.f15338c = eVar2.f15387c;
        com.fyber.inneractive.sdk.config.remote.a aVar = eVar2.f15385a;
        h0Var2.f15337b = aVar.f15375b;
        h0Var2.f15336a = aVar.f15374a;
        Iterator it3 = eVar2.f15386b.iterator();
        while (it3.hasNext()) {
            com.fyber.inneractive.sdk.config.remote.h hVar = (com.fyber.inneractive.sdk.config.remote.h) it3.next();
            HashMap map2 = h0Var2.f15339d;
            String str = hVar.f15389a;
            com.fyber.inneractive.sdk.config.remote.a aVar2 = eVar2.f15385a;
            HashMap map3 = h0Var2.f15340e;
            j0 j0Var = h0Var2.f15341f;
            q0 q0Var = new q0();
            com.fyber.inneractive.sdk.config.remote.c[] cVarArr = new com.fyber.inneractive.sdk.config.remote.c[i11];
            cVarArr[i12] = aVar2;
            cVarArr[i13] = hVar;
            int i14 = i12;
            while (true) {
                if (i14 >= i11) {
                    z10 = i13;
                    break;
                }
                com.fyber.inneractive.sdk.config.remote.c cVar = cVarArr[i14];
                if (cVar != null && (strB = cVar.b()) != null && strB.equals(TJAdUnitConstants.String.FALSE)) {
                    z10 = i12;
                    break;
                }
                i14 += i13;
                i11 = 2;
            }
            q0Var.f15366b = z10;
            Iterator it4 = hVar.f15395g.iterator();
            while (it4.hasNext()) {
                com.fyber.inneractive.sdk.config.remote.i iVar = (com.fyber.inneractive.sdk.config.remote.i) it4.next();
                r0 r0Var = new r0();
                String str2 = iVar.f15396a;
                if (str2 != null) {
                    String str3 = iVar.f15397b;
                    if (str3 != null) {
                        r0Var.f15367a = str2;
                        r0Var.f15368b = str3;
                        com.fyber.inneractive.sdk.config.remote.b bVar = iVar.f15398c;
                        if (bVar != null) {
                            com.fyber.inneractive.sdk.config.remote.b bVar2 = hVar.f15391c;
                            com.fyber.inneractive.sdk.config.remote.b bVar3 = aVar2.f15378e;
                            l0 l0Var = new l0();
                            it = it4;
                            UnitDisplayType unitDisplayType3 = bVar.f15381a;
                            it2 = it3;
                            if (unitDisplayType3 == UnitDisplayType.BANNER || unitDisplayType3 == UnitDisplayType.MRECT || unitDisplayType3.isFullscreenUnit()) {
                                l0Var.f15354b = bVar.f15381a;
                                Integer num2 = bVar.f15383c;
                                Integer num3 = bVar2 != null ? bVar2.f15383c : null;
                                if (bVar3 != null) {
                                    h0Var = h0Var2;
                                    num = bVar3.f15383c;
                                } else {
                                    h0Var = h0Var2;
                                    num = null;
                                }
                                Integer num4 = (Integer) a((Object) null, num2, num3, num);
                                if (num4 != null && num4.intValue() >= 5 && num4.intValue() <= 60) {
                                    l0Var.f15353a = num4;
                                }
                                Boolean bool2 = Boolean.TRUE;
                                Boolean bool3 = bVar.f15382b;
                                Boolean bool4 = bVar2 != null ? bVar2.f15382b : null;
                                if (bVar3 != null) {
                                    map = map2;
                                    bool = bVar3.f15382b;
                                } else {
                                    map = map2;
                                    bool = null;
                                }
                                Boolean bool5 = (Boolean) a(bool2, bool3, bool4, bool);
                                bool5.getClass();
                                l0Var.f15355c = bool5;
                                Integer num5 = (Integer) a((Object) null, bVar.f15384d, bVar2 != null ? bVar2.f15384d : null, bVar3 != null ? bVar3.f15384d : null);
                                if (num5 != null && num5.intValue() >= 5 && num5.intValue() <= 60) {
                                    l0Var.f15356d = num5;
                                }
                                if (l0Var.f15356d == null && !l0Var.f15355c.booleanValue() && ((unitDisplayType2 = bVar.f15381a) == UnitDisplayType.INTERSTITIAL || unitDisplayType2 == UnitDisplayType.REWARDED)) {
                                    l0Var.f15355c = bool2;
                                }
                                r0Var.f15369c = l0Var;
                            } else {
                                it4 = it;
                                it3 = it2;
                                i12 = 0;
                            }
                        } else {
                            it = it4;
                            h0Var = h0Var2;
                            it2 = it3;
                            map = map2;
                        }
                        com.fyber.inneractive.sdk.config.remote.j jVar = iVar.f15401f;
                        if (jVar != null || iVar.f15400e != null) {
                            if (jVar != null) {
                                UnitDisplayType unitDisplayType4 = jVar.f15412j;
                                UnitDisplayType unitDisplayType5 = UnitDisplayType.REWARDED;
                                if (unitDisplayType4 == unitDisplayType5 && iVar.f15398c == null) {
                                    l0 l0Var2 = new l0();
                                    r0Var.f15369c = l0Var2;
                                    l0Var2.f15355c = Boolean.FALSE;
                                    l0Var2.f15356d = -1;
                                    l0 l0Var3 = r0Var.f15369c;
                                    l0Var3.f15354b = unitDisplayType5;
                                    l0Var3.f15353a = -1;
                                }
                            }
                            t0 t0Var = new t0();
                            com.fyber.inneractive.sdk.config.remote.j jVar2 = iVar.f15401f;
                            com.fyber.inneractive.sdk.config.remote.j jVar3 = hVar.f15393e;
                            com.fyber.inneractive.sdk.config.remote.j jVar4 = aVar2.f15377d;
                            if (jVar2 != null && ((unitDisplayType = jVar2.f15412j) == UnitDisplayType.LANDSCAPE || unitDisplayType == UnitDisplayType.SQUARE || unitDisplayType == UnitDisplayType.INTERSTITIAL || unitDisplayType == UnitDisplayType.VERTICAL || unitDisplayType == UnitDisplayType.REWARDED || unitDisplayType == UnitDisplayType.MRECT)) {
                                t0Var.f15432j = unitDisplayType;
                            } else {
                                if (iVar.f15400e != null) {
                                    t0Var.f15432j = UnitDisplayType.NATIVE;
                                    r0Var.f15371e = new p0();
                                }
                                it4 = it;
                                it3 = it2;
                                h0Var2 = h0Var;
                                map2 = map;
                                i12 = 0;
                            }
                            Object objA = a((Object) null, jVar2 != null ? jVar2.f15403a : null, jVar3 != null ? jVar3.f15403a : null, jVar4 != null ? jVar4.f15403a : null);
                            if (objA != null) {
                                t0Var.f15423a = (Boolean) objA;
                                t0Var.f15424b = (Integer) a((Object) 5000, jVar2 != null ? jVar2.f15404b : null, jVar3 != null ? jVar3.f15404b : null, jVar4 != null ? jVar4.f15404b : null);
                                Integer num6 = (Integer) a((Object) 0, jVar2 != null ? jVar2.f15405c : null, jVar3 != null ? jVar3.f15405c : null, jVar4 != null ? jVar4.f15405c : null);
                                t0Var.f15425c = Integer.valueOf(num6.intValue() < 0 ? 0 : num6.intValue());
                                t0Var.f15426d = (Boolean) a(Boolean.TRUE, jVar2 != null ? jVar2.f15407e : null, jVar3 != null ? jVar3.f15407e : null, jVar4 != null ? jVar4.f15407e : null);
                                t0Var.f15427e = (Orientation) a(Orientation.USER, jVar2 != null ? jVar2.f15409g : null, jVar3 != null ? jVar3.f15409g : null, jVar4 != null ? jVar4.f15409g : null);
                                Integer num7 = (Integer) a((Object) 0, jVar2 != null ? jVar2.f15411i : null, jVar3 != null ? jVar3.f15411i : null, jVar4 != null ? jVar4.f15411i : null);
                                t0Var.f15428f = Integer.valueOf(num7.intValue() < 0 ? 0 : num7.intValue());
                                Integer num8 = (Integer) a((Object) 2048, jVar2 != null ? jVar2.f15410h : null, jVar3 != null ? jVar3.f15410h : null, jVar4 != null ? jVar4.f15410h : null);
                                if (num8.intValue() > t0Var.f15424b.intValue()) {
                                    num8 = t0Var.f15424b;
                                }
                                t0Var.f15429g = num8;
                                t0Var.f15430h = (Skip) a(Skip._0, jVar2 != null ? jVar2.f15406d : null, jVar3 != null ? jVar3.f15406d : null, jVar4 != null ? jVar4.f15406d : null);
                                t0Var.f15431i = (TapAction) a(TapAction.DO_NOTHING, jVar2 != null ? jVar2.f15408f : null, jVar3 != null ? jVar3.f15408f : null, jVar4 != null ? jVar4.f15408f : null);
                                ArrayList arrayList2 = new ArrayList();
                                com.fyber.inneractive.sdk.config.remote.j jVarA = new com.fyber.inneractive.sdk.config.remote.d[]{iVar}[0].a();
                                if (jVarA != null && (arrayList = jVarA.f15413k) != null && arrayList.size() > 0) {
                                    arrayList2 = jVarA.f15413k;
                                }
                                t0Var.f15433k = arrayList2;
                                r0Var.f15372f = t0Var;
                            }
                            it4 = it;
                            it3 = it2;
                            h0Var2 = h0Var;
                            map2 = map;
                            i12 = 0;
                        }
                        o0 o0Var = new o0();
                        HashSet hashSet = new HashSet();
                        com.fyber.inneractive.sdk.config.remote.f fVar = iVar.f15399d;
                        Set set = fVar != null ? fVar.f15388a : null;
                        com.fyber.inneractive.sdk.config.remote.f fVar2 = hVar.f15392d;
                        Set set2 = fVar2 != null ? fVar2.f15388a : null;
                        com.fyber.inneractive.sdk.config.remote.f fVar3 = aVar2.f15376c;
                        o0Var.f15362a = (Set) a(hashSet, set, set2, fVar3 != null ? fVar3.f15388a : null);
                        r0Var.f15370d = o0Var;
                        u0 u0Var = new u0();
                        com.fyber.inneractive.sdk.config.remote.k kVar = iVar.f15402g;
                        com.fyber.inneractive.sdk.config.remote.k kVar2 = hVar.f15394f;
                        com.fyber.inneractive.sdk.config.remote.k kVar3 = aVar2.f15379f;
                        Integer num9 = (Integer) a((Object) 1, kVar != null ? kVar.f15414a : null, kVar2 != null ? kVar2.f15414a : null, kVar3 != null ? kVar3.f15414a : null);
                        if (num9.intValue() <= 0 && num9.intValue() > 100) {
                            u0Var.f15435a = 1;
                        } else {
                            u0Var.f15435a = num9;
                        }
                        Integer num10 = (Integer) a((Object) 0, kVar != null ? kVar.f15415b : null, kVar2 != null ? kVar2.f15415b : null, kVar3 != null ? kVar3.f15415b : null);
                        if (num10.intValue() < 0 && num10.intValue() > 100) {
                            i10 = 0;
                            u0Var.f15436b = 0;
                        } else {
                            i10 = 0;
                            u0Var.f15436b = num10;
                        }
                        Set<Vendor> set3 = (Set) a(new HashSet(), kVar != null ? kVar.f15416c : null, kVar2 != null ? kVar2.f15416c : null, kVar3 != null ? kVar3.f15416c : null);
                        u0Var.f15437c = set3;
                        r0Var.f15373g = u0Var;
                        if (j0Var != null && set3 != null) {
                            for (Vendor vendor : set3) {
                                if (vendor != null && !j0Var.f15344a.contains(vendor)) {
                                    j0Var.f15344a.add(vendor);
                                }
                            }
                        }
                        q0Var.f15365a.add(r0Var);
                        map3.put(r0Var.f15367a, r0Var);
                        i12 = i10;
                        it4 = it;
                        it3 = it2;
                        h0Var2 = h0Var;
                        map2 = map;
                    }
                }
            }
            map2.put(str, q0Var);
            eVar2 = eVar;
            it3 = it3;
            i11 = 2;
            i13 = 1;
        }
        return h0Var2;
    }

    public static Object a(Object obj, Object... objArr) {
        for (Object obj2 : objArr) {
            if (obj2 != null) {
                return obj2;
            }
        }
        return obj;
    }

    @Override // com.fyber.inneractive.sdk.cache.a
    public final Object a(String str) {
        try {
            IAConfigManager iAConfigManager = IAConfigManager.O;
            iAConfigManager.D.f();
            com.fyber.inneractive.sdk.config.remote.e eVarA = com.fyber.inneractive.sdk.config.remote.e.a(new JSONObject(str));
            String str2 = iAConfigManager.f15232c;
            if (eVarA != null && str2.equals(eVarA.f15385a.f15374a)) {
                return a(eVarA);
            }
            IAlog.b("internal error while parsing local configuration", new Object[0]);
            if (eVarA != null && !str2.equals(eVarA.f15385a.f15374a)) {
                throw new InvalidAppIdException();
            }
            a(str, (Throwable) null);
            return null;
        } catch (Throwable th) {
            a(str, th);
            IAlog.b("Exception Error while parsing local configuration", new Object[0]);
            throw th;
        }
    }
}
