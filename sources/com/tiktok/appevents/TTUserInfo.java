package com.tiktok.appevents;

import android.content.Context;
import com.tiktok.util.TTUtil;
import java.io.Serializable;
import java.security.MessageDigest;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class TTUserInfo implements Cloneable, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final String f53670b = "com.tiktok.appevents.TTUserInfo";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile TTUserInfo f53671c = new TTUserInfo();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    transient boolean f53672a = false;
    String anonymousId;
    String email;
    String externalId;
    String externalUserName;
    String phoneNumber;

    public static void reset(Context context, boolean z10) {
        f53671c.anonymousId = TTUtil.getOrGenAnoId(context, z10);
        f53671c.externalId = null;
        f53671c.externalUserName = null;
        f53671c.phoneNumber = null;
        f53671c.email = null;
        f53671c.f53672a = false;
    }

    public static String toSha256(String str) {
        if (str == null) {
            return null;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(str.getBytes());
            StringBuilder sb2 = new StringBuilder();
            for (byte b10 : messageDigest.digest()) {
                sb2.append(Integer.toString((b10 & 255) + 256, 16).substring(1));
            }
            return sb2.toString();
        } catch (Exception e10) {
            TTCrashHandler.handleCrash(f53670b, e10, 2);
            return null;
        }
    }

    public boolean isIdentified() {
        return this.f53672a;
    }

    public void setEmail(String str) {
        this.email = toSha256(str);
    }

    public void setExternalId(String str) {
        this.externalId = toSha256(str);
    }

    public void setExternalUserName(String str) {
        this.externalUserName = toSha256(str);
    }

    public void setIdentified() {
        this.f53672a = true;
    }

    public void setPhoneNumber(String str) {
        this.phoneNumber = toSha256(str);
    }

    public JSONObject toJsonObject() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.externalId;
            if (str != null) {
                jSONObject.put("external_id", str);
            }
            String str2 = this.externalUserName;
            if (str2 != null) {
                jSONObject.put("external_username", str2);
            }
            String str3 = this.phoneNumber;
            if (str3 != null) {
                jSONObject.put("phone_number", str3);
            }
            String str4 = this.email;
            if (str4 != null) {
                jSONObject.put("email", str4);
            }
        } catch (Exception e10) {
            TTCrashHandler.handleCrash(f53670b, e10, 2);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public TTUserInfo m7743clone() {
        try {
            return (TTUserInfo) super.clone();
        } catch (Exception unused) {
            return new TTUserInfo();
        }
    }
}
