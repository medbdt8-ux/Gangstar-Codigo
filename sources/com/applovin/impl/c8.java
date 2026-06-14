package com.applovin.impl;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.ironsource.C3695s;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class c8 implements q4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Uri f7042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Uri f7043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f7044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f7045d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f7046e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f7047f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f7048g;

    public enum a {
        Progressive,
        Streaming
    }

    private c8() {
    }

    public static c8 a(p8 p8Var, com.applovin.impl.sdk.k kVar) {
        if (p8Var == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (kVar == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        try {
            String strD = p8Var.d();
            if (!URLUtil.isValidUrl(strD)) {
                kVar.O();
                if (!com.applovin.impl.sdk.o.a()) {
                    return null;
                }
                kVar.O().b("VastVideoFile", "Unable to create video file. Could not find URL.");
                return null;
            }
            Uri uri = Uri.parse(strD);
            c8 c8Var = new c8();
            c8Var.f7042a = uri;
            c8Var.f7043b = uri;
            c8Var.f7048g = a(p8Var);
            c8Var.f7044c = a((String) p8Var.a().get(C3695s.f38888g));
            c8Var.f7047f = StringUtils.parseInt((String) p8Var.a().get("height"));
            c8Var.f7046e = StringUtils.parseInt((String) p8Var.a().get("width"));
            c8Var.f7045d = ((String) p8Var.a().get("type")).toLowerCase(Locale.ENGLISH);
            return c8Var;
        } catch (Throwable th) {
            kVar.O();
            if (com.applovin.impl.sdk.o.a()) {
                kVar.O().a("VastVideoFile", "Error occurred while initializing", th);
            }
            kVar.D().a("VastVideoFile", th);
            return null;
        }
    }

    public long b() {
        return this.f7048g;
    }

    public String c() {
        return this.f7045d;
    }

    public Uri d() {
        return this.f7042a;
    }

    public Uri e() {
        return this.f7043b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c8)) {
            return false;
        }
        c8 c8Var = (c8) obj;
        if (this.f7046e != c8Var.f7046e || this.f7047f != c8Var.f7047f || this.f7048g != c8Var.f7048g) {
            return false;
        }
        Uri uri = this.f7042a;
        if (uri == null ? c8Var.f7042a != null : !uri.equals(c8Var.f7042a)) {
            return false;
        }
        Uri uri2 = this.f7043b;
        if (uri2 == null ? c8Var.f7043b != null : !uri2.equals(c8Var.f7043b)) {
            return false;
        }
        if (this.f7044c != c8Var.f7044c) {
            return false;
        }
        String str = this.f7045d;
        String str2 = c8Var.f7045d;
        return str != null ? str.equals(str2) : str2 == null;
    }

    public int hashCode() {
        Uri uri = this.f7042a;
        int iHashCode = (uri != null ? uri.hashCode() : 0) * 31;
        Uri uri2 = this.f7043b;
        int iHashCode2 = (iHashCode + (uri2 != null ? uri2.hashCode() : 0)) * 31;
        a aVar = this.f7044c;
        int iHashCode3 = (iHashCode2 + (aVar != null ? aVar.hashCode() : 0)) * 31;
        String str = this.f7045d;
        return ((((((iHashCode3 + (str != null ? str.hashCode() : 0)) * 31) + this.f7046e) * 31) + this.f7047f) * 31) + Long.valueOf(this.f7048g).hashCode();
    }

    public String toString() {
        return "VastVideoFile{sourceVideoUri=" + this.f7042a + ", videoUri=" + this.f7043b + ", deliveryType=" + this.f7044c + ", fileType='" + this.f7045d + "', width=" + this.f7046e + ", height=" + this.f7047f + ", bitrate=" + this.f7048g + '}';
    }

    private static a a(String str) {
        if (StringUtils.isValidString(str)) {
            if ("progressive".equalsIgnoreCase(str)) {
                return a.Progressive;
            }
            if ("streaming".equalsIgnoreCase(str)) {
                return a.Streaming;
            }
        }
        return a.Progressive;
    }

    private static long a(p8 p8Var) {
        Map mapA = p8Var.a();
        long j10 = StringUtils.parseLong((String) mapA.get("bitrate"), 0L);
        return j10 != 0 ? j10 : (StringUtils.parseLong((String) mapA.get("minBitrate"), 0L) + StringUtils.parseLong((String) mapA.get("maxBitrate"), 0L)) / 2;
    }

    public void a(Uri uri) {
        this.f7043b = uri;
    }

    public static c8 a(JSONObject jSONObject, com.applovin.impl.sdk.k kVar) {
        if (jSONObject == null) {
            return null;
        }
        String string = JsonUtils.getString(jSONObject, "source_video_uri", null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        Uri uri = Uri.parse(string);
        if (TextUtils.isEmpty(JsonUtils.getString(jSONObject, "video_uri", null))) {
            return null;
        }
        Uri uri2 = Uri.parse(string);
        String string2 = JsonUtils.getString(jSONObject, "file_type", null);
        if (TextUtils.isEmpty(string2)) {
            return null;
        }
        a aVarValueOf = a.valueOf(JsonUtils.getString(jSONObject, "delivery_type", a.Progressive.toString()));
        int i10 = JsonUtils.getInt(jSONObject, "width", 0);
        int i11 = JsonUtils.getInt(jSONObject, "height", 0);
        int i12 = JsonUtils.getInt(jSONObject, "bitrate", 0);
        c8 c8Var = new c8();
        c8Var.f7042a = uri;
        c8Var.f7043b = uri2;
        c8Var.f7044c = aVarValueOf;
        c8Var.f7045d = string2;
        c8Var.f7046e = i10;
        c8Var.f7047f = i11;
        c8Var.f7048g = i12;
        return c8Var;
    }

    @Override // com.applovin.impl.q4
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        Uri uri = this.f7042a;
        if (uri != null) {
            JsonUtils.putString(jSONObject, "source_video_uri", uri.toString());
        }
        Uri uri2 = this.f7043b;
        if (uri2 != null) {
            JsonUtils.putString(jSONObject, "video_uri", uri2.toString());
        }
        a aVar = this.f7044c;
        JsonUtils.putString(jSONObject, "delivery_type", aVar == null ? null : aVar.toString());
        JsonUtils.putString(jSONObject, "file_type", this.f7045d);
        JsonUtils.putInt(jSONObject, "width", this.f7046e);
        JsonUtils.putInt(jSONObject, "height", this.f7047f);
        JsonUtils.putLong(jSONObject, "bitrate", this.f7048g);
        return jSONObject;
    }
}
