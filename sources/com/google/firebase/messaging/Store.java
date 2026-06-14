package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.content.ContextCompat;
import androidx.webkit.ProxyConfig;
import com.ironsource.C3411b4;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
class Store {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final SharedPreferences f29965a;

    static class Token {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f29966d = TimeUnit.DAYS.toMillis(7);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f29967a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f29968b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final long f29969c;

        private Token(String str, String str2, long j10) {
            this.f29967a = str;
            this.f29968b = str2;
            this.f29969c = j10;
        }

        static String a(String str, String str2, long j10) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("token", str);
                jSONObject.put(C3411b4.j.W, str2);
                jSONObject.put("timestamp", j10);
                return jSONObject.toString();
            } catch (JSONException e10) {
                Log.w("FirebaseMessaging", "Failed to encode token: " + e10);
                return null;
            }
        }

        static Token c(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (!str.startsWith("{")) {
                return new Token(str, null, 0L);
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                return new Token(jSONObject.getString("token"), jSONObject.getString(C3411b4.j.W), jSONObject.getLong("timestamp"));
            } catch (JSONException e10) {
                Log.w("FirebaseMessaging", "Failed to parse token: " + e10);
                return null;
            }
        }

        boolean b(String str) {
            return System.currentTimeMillis() > this.f29969c + f29966d || !str.equals(this.f29968b);
        }
    }

    public Store(Context context) {
        this.f29965a = context.getSharedPreferences("com.google.android.gms.appid", 0);
        a(context, "com.google.android.gms.appid-no-backup");
    }

    private void a(Context context, String str) {
        File file = new File(ContextCompat.getNoBackupFilesDir(context), str);
        if (file.exists()) {
            return;
        }
        try {
            if (!file.createNewFile() || isEmpty()) {
                return;
            }
            Log.i("FirebaseMessaging", "App restored, clearing state");
            deleteAll();
        } catch (IOException e10) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Error creating file in no backup dir: " + e10.getMessage());
            }
        }
    }

    private String b(String str, String str2) {
        return str + "|T|" + str2 + "|" + ProxyConfig.MATCH_ALL_SCHEMES;
    }

    public synchronized void deleteAll() {
        this.f29965a.edit().clear().commit();
    }

    public synchronized void deleteToken(String str, String str2) {
        String strB = b(str, str2);
        SharedPreferences.Editor editorEdit = this.f29965a.edit();
        editorEdit.remove(strB);
        editorEdit.commit();
    }

    public synchronized Token getToken(String str, String str2) {
        return Token.c(this.f29965a.getString(b(str, str2), null));
    }

    public synchronized boolean isEmpty() {
        return this.f29965a.getAll().isEmpty();
    }

    public synchronized void saveToken(String str, String str2, String str3, String str4) {
        String strA = Token.a(str3, str4, System.currentTimeMillis());
        if (strA == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.f29965a.edit();
        editorEdit.putString(b(str, str2), strA);
        editorEdit.commit();
    }
}
