package v5;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SharedPreferences f82858a;

    public a(Context context) {
        this.f82858a = null;
        try {
            this.f82858a = context.getApplicationContext().getSharedPreferences("com.tiktok.sdk.keystore", 0);
        } catch (Throwable unused) {
        }
    }

    public String get(String str) {
        SharedPreferences sharedPreferences = this.f82858a;
        return sharedPreferences == null ? "" : sharedPreferences.getString(str, null);
    }

    public int getInt(String str) {
        return this.f82858a.getInt(str, 0);
    }

    public void set(String str, Object obj) {
        SharedPreferences sharedPreferences = this.f82858a;
        if (sharedPreferences == null) {
            return;
        }
        sharedPreferences.edit().putString(str, obj.toString()).apply();
    }

    public void set(HashMap<String, Object> map) {
        SharedPreferences sharedPreferences = this.f82858a;
        if (sharedPreferences == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            editorEdit.putString(entry.getKey(), entry.getValue().toString());
        }
        editorEdit.apply();
    }
}
