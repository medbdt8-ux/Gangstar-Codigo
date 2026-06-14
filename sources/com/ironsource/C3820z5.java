package com.ironsource;

import com.ironsource.InterfaceC3667q4;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.UUID;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.z5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3820z5 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final String f39978e = "euid";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final String f39979f = "esat";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final String f39980g = "esfr";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final int f39981h = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f39982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f39983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f39984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final JSONObject f39985d;

    public C3820z5(A5 a52, JSONObject jSONObject) {
        this(a52.b(), jSONObject);
    }

    public String a() {
        return this.f39985d.toString();
    }

    public JSONObject b() {
        return this.f39985d;
    }

    public int c() {
        return this.f39982a;
    }

    public long d() {
        return this.f39983b;
    }

    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C3820z5 c3820z5 = (C3820z5) obj;
        return this.f39982a == c3820z5.f39982a && this.f39983b == c3820z5.f39983b && this.f39984c == c3820z5.f39984c && C3723ta.a(this.f39985d, c3820z5.f39985d);
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f39982a) * 31) + Long.hashCode(this.f39983b)) * 31) + this.f39985d.toString().hashCode()) * 31) + this.f39984c;
    }

    @NotNull
    public String toString() {
        return ("{\"eventId\":" + c() + ",\"timestamp\":" + d() + "," + a().substring(1) + "}").replace(",", "\n");
    }

    public C3820z5(int i10, JSONObject jSONObject) {
        this(i10, new InterfaceC3667q4.a().a(), jSONObject);
    }

    public void a(int i10) {
        this.f39982a = i10;
    }

    public C3820z5(int i10, long j10, String str) throws JSONException {
        this(i10, j10, new JSONObject(str));
    }

    public void a(String str, Object obj) {
        if (str == null || obj == null) {
            return;
        }
        try {
            this.f39985d.put(str, obj);
        } catch (JSONException e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    public C3820z5(A5 a52, long j10, JSONObject jSONObject) {
        this(a52.b(), j10, jSONObject);
    }

    public C3820z5(int i10, long j10, JSONObject jSONObject) {
        this.f39984c = 1;
        this.f39982a = i10;
        this.f39983b = j10;
        jSONObject = jSONObject == null ? new JSONObject() : jSONObject;
        this.f39985d = jSONObject;
        if (!jSONObject.has(f39978e)) {
            a(f39978e, UUID.randomUUID().toString());
        }
        if (!jSONObject.has(f39979f)) {
            a(f39979f, Integer.valueOf(this.f39984c));
        } else {
            this.f39984c = jSONObject.optInt(f39979f, 1);
        }
    }

    public void a(String str) {
        a(f39980g, str);
        int i10 = this.f39984c + 1;
        this.f39984c = i10;
        a(f39979f, Integer.valueOf(i10));
    }
}
