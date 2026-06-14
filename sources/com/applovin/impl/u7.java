package com.applovin.impl;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import android.widget.ImageView;
import com.applovin.impl.sdk.utils.ImageViewUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class u7 implements q4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f9611a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f9612b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Uri f9613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Uri f9614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f9615e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f9616f;

    public static u7 a(p8 p8Var, com.applovin.impl.sdk.k kVar) {
        if (p8Var == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (kVar == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        p8 p8VarC = p8Var.c("StaticResource");
        if (p8VarC == null || !URLUtil.isValidUrl(p8VarC.d())) {
            kVar.O();
            if (!com.applovin.impl.sdk.o.a()) {
                return null;
            }
            kVar.O().b("VastIndustryIcon", "Unable to create industry icon.  No valid image URL found.");
            return null;
        }
        u7 u7Var = new u7();
        u7Var.f9613c = Uri.parse(p8VarC.d());
        p8 p8VarB = p8Var.b("IconClickThrough");
        if (p8VarB != null && URLUtil.isValidUrl(p8VarB.d())) {
            u7Var.f9614d = Uri.parse(p8VarB.d());
        }
        String str = (String) p8Var.a().get("width");
        int i10 = 0;
        int i11 = (str == null || Integer.parseInt(str) <= 0) ? 0 : Integer.parseInt(str);
        String str2 = (String) p8Var.a().get("height");
        if (str2 != null && Integer.parseInt(str2) > 0) {
            i10 = Integer.parseInt(str2);
        }
        int iIntValue = ((Integer) kVar.a(x4.W4)).intValue();
        if (i11 <= 0 || i10 <= 0) {
            u7Var.f9616f = iIntValue;
            u7Var.f9615e = iIntValue;
        } else {
            double d10 = i11 / i10;
            int iMin = Math.min(Math.max(i11, i10), iIntValue);
            if (i11 >= i10) {
                u7Var.f9615e = iMin;
                u7Var.f9616f = (int) (((double) iMin) / d10);
            } else {
                u7Var.f9616f = iMin;
                u7Var.f9615e = (int) (((double) iMin) * d10);
            }
        }
        return u7Var;
    }

    public Set b() {
        return this.f9611a;
    }

    public Uri c() {
        return this.f9614d;
    }

    public int d() {
        return this.f9616f;
    }

    public Uri e() {
        return this.f9613c;
    }

    public Set f() {
        return this.f9612b;
    }

    public int g() {
        return this.f9615e;
    }

    public String toString() {
        return "VastIndustryIcon{imageUri='" + e() + "', clickUri='" + c() + "', width=" + g() + ", height=" + d() + "}";
    }

    public static ImageView a(Uri uri, Context context, com.applovin.impl.sdk.k kVar) {
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setClickable(true);
        imageView.setVisibility(8);
        ImageViewUtils.setImageUri(imageView, uri, kVar);
        return imageView;
    }

    public static u7 a(JSONObject jSONObject, com.applovin.impl.sdk.k kVar) {
        y7 y7VarA;
        y7 y7VarA2;
        if (jSONObject == null) {
            return null;
        }
        u7 u7Var = new u7();
        String string = JsonUtils.getString(jSONObject, "image_uri", null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        u7Var.f9613c = Uri.parse(string);
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "click_trackers", new JSONArray());
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONArray, i10, (JSONObject) null);
            if (jSONObject2 != null && (y7VarA2 = y7.a(jSONObject2, kVar)) != null) {
                u7Var.f9611a.add(y7VarA2);
            }
        }
        JSONArray jSONArray2 = JsonUtils.getJSONArray(jSONObject, "view_trackers", new JSONArray());
        for (int i11 = 0; i11 < jSONArray2.length(); i11++) {
            JSONObject jSONObject3 = JsonUtils.getJSONObject(jSONArray2, i11, (JSONObject) null);
            if (jSONObject3 != null && (y7VarA = y7.a(jSONObject3, kVar)) != null) {
                u7Var.f9612b.add(y7VarA);
            }
        }
        String string2 = JsonUtils.getString(jSONObject, "click_uri", null);
        u7Var.f9614d = StringUtils.isValidString(string2) ? Uri.parse(string2) : null;
        u7Var.f9615e = JsonUtils.getInt(jSONObject, "width", 0);
        u7Var.f9616f = JsonUtils.getInt(jSONObject, "height", 0);
        return u7Var;
    }

    @Override // com.applovin.impl.q4
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        Iterator it = this.f9611a.iterator();
        while (it.hasNext()) {
            jSONArray.put(((y7) it.next()).a());
        }
        JsonUtils.putJsonArray(jSONObject, "click_trackers", jSONArray);
        JSONArray jSONArray2 = new JSONArray();
        Iterator it2 = this.f9612b.iterator();
        while (it2.hasNext()) {
            jSONArray.put(((y7) it2.next()).a());
        }
        JsonUtils.putJsonArray(jSONObject, "view_trackers", jSONArray2);
        Uri uri = this.f9613c;
        JsonUtils.putString(jSONObject, "image_uri", uri == null ? null : uri.toString());
        Uri uri2 = this.f9614d;
        JsonUtils.putString(jSONObject, "click_uri", uri2 != null ? uri2.toString() : null);
        JsonUtils.putInt(jSONObject, "width", this.f9615e);
        JsonUtils.putInt(jSONObject, "height", this.f9616f);
        return jSONObject;
    }
}
