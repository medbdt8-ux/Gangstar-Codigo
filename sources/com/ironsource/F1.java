package com.ironsource;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class F1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f34854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f34855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f34856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f34857d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final String f34858e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final String f34859f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f34860g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f34861h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f34862i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private final List<Integer> f34863j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    private final List<Integer> f34864k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    private final List<Integer> f34865l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    private final List<Integer> f34866m;

    public F1(@NotNull JSONObject applicationEvents) {
        Intrinsics.checkNotNullParameter(applicationEvents, "applicationEvents");
        this.f34854a = applicationEvents.optBoolean(H1.f35033a, false);
        this.f34855b = applicationEvents.optBoolean(H1.f35034b, false);
        this.f34856c = applicationEvents.optBoolean(H1.f35035c, false);
        this.f34857d = applicationEvents.optInt(H1.f35036d, -1);
        String strOptString = applicationEvents.optString(H1.f35037e);
        Intrinsics.checkNotNullExpressionValue(strOptString, "applicationEvents.optStr…(SERVER_EVENTS_URL_FIELD)");
        this.f34858e = strOptString;
        String strOptString2 = applicationEvents.optString(H1.f35038f);
        Intrinsics.checkNotNullExpressionValue(strOptString2, "applicationEvents.optString(SERVER_EVENTS_TYPE)");
        this.f34859f = strOptString2;
        this.f34860g = applicationEvents.optInt(H1.f35039g, -1);
        this.f34861h = applicationEvents.optInt(H1.f35040h, -1);
        this.f34862i = applicationEvents.optInt(H1.f35041i, 5000);
        this.f34863j = a(applicationEvents, H1.f35042j);
        this.f34864k = a(applicationEvents, H1.f35043k);
        this.f34865l = a(applicationEvents, H1.f35044l);
        this.f34866m = a(applicationEvents, H1.f35045m);
    }

    public final int a() {
        return this.f34860g;
    }

    public final boolean b() {
        return this.f34856c;
    }

    public final int c() {
        return this.f34857d;
    }

    @NotNull
    public final String d() {
        return this.f34859f;
    }

    public final int e() {
        return this.f34862i;
    }

    public final int f() {
        return this.f34861h;
    }

    @NotNull
    public final List<Integer> g() {
        return this.f34866m;
    }

    @NotNull
    public final List<Integer> h() {
        return this.f34864k;
    }

    @NotNull
    public final List<Integer> i() {
        return this.f34863j;
    }

    public final boolean j() {
        return this.f34855b;
    }

    public final boolean k() {
        return this.f34854a;
    }

    @NotNull
    public final String l() {
        return this.f34858e;
    }

    @NotNull
    public final List<Integer> m() {
        return this.f34865l;
    }

    private final List<Integer> a(JSONObject jSONObject, String str) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            return kotlin.collections.b0.emptyList();
        }
        IntRange intRangeUntil = kotlin.ranges.m.until(0, jSONArrayOptJSONArray.length());
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator it = intRangeUntil.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(jSONArrayOptJSONArray.getInt(((kotlin.collections.k0) it).nextInt())));
        }
        return arrayList;
    }
}
