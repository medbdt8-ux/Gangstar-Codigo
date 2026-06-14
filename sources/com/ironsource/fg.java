package com.ironsource;

import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class fg {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f37168b = 4;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f37169c = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashMap<String, Boolean> f37167a = new a();

    class a extends HashMap<String, Boolean> {
        a() {
            put(C3500g8.f37205k, Boolean.valueOf(fg.this.f37168b == 0));
            put(C3500g8.f37206l, Boolean.valueOf(fg.this.f37169c == 0));
            Boolean bool = Boolean.FALSE;
            put(C3500g8.f37207m, bool);
            put(C3500g8.f37208n, bool);
        }
    }

    fg() {
    }

    void a(String str, int i10, boolean z10) {
        boolean z11 = false;
        if (this.f37167a.containsKey(str)) {
            this.f37167a.put(str, Boolean.valueOf(i10 == 0));
        }
        this.f37167a.put(C3500g8.f37207m, Boolean.valueOf(z10));
        if ((this.f37167a.get(C3500g8.f37206l).booleanValue() || this.f37167a.get(C3500g8.f37205k).booleanValue()) && this.f37167a.get(C3500g8.f37207m).booleanValue()) {
            z11 = true;
        }
        this.f37167a.put(C3500g8.f37208n, Boolean.valueOf(z11));
    }

    public JSONObject a() {
        return new JSONObject(this.f37167a);
    }
}
