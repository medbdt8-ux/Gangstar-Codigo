package com.apm.insight;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ironsource.C3740ua;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements ICrashCallback, IOOMCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private IOOMCallback f6149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ICrashCallback f6150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f6151c;

    public b(String str, ICrashCallback iCrashCallback) {
        this.f6151c = str;
        this.f6150b = iCrashCallback;
    }

    public final void a(@NonNull CrashType crashType, @Nullable Throwable th, @Nullable Thread thread, long j10, JSONArray jSONArray) {
        if (this.f6149a == null || jSONArray == null) {
            return;
        }
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            if (TextUtils.equals(a.a(jSONArray.optJSONObject(i10), "header", C3740ua.f39571b), this.f6151c)) {
                this.f6149a.onCrash(crashType, th, thread, j10);
            }
        }
    }

    @Override // com.apm.insight.ICrashCallback
    public final void onCrash(@NonNull CrashType crashType, @Nullable String str, @Nullable Thread thread) {
    }

    @Override // com.apm.insight.IOOMCallback
    public final void onCrash(@NonNull CrashType crashType, @Nullable Throwable th, @Nullable Thread thread, long j10) {
    }

    public b(String str, IOOMCallback iOOMCallback) {
        this.f6151c = str;
        this.f6149a = iOOMCallback;
    }

    public final void a(@NonNull CrashType crashType, @Nullable String str, @Nullable Thread thread, JSONArray jSONArray) {
        if (this.f6150b == null || jSONArray == null) {
            return;
        }
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            if (TextUtils.equals(a.a(jSONArray.optJSONObject(i10), "header", C3740ua.f39571b), this.f6151c)) {
                this.f6150b.onCrash(crashType, str, thread);
            }
        }
    }

    public final void a(@NonNull CrashType crashType, @Nullable String str, @Nullable String str2, String str3) {
        d dVarA;
        if (this.f6150b == null || (dVarA = d.a(this.f6151c)) == null || !dVarA.a(str3, str2)) {
            return;
        }
        this.f6150b.onCrash(crashType, str, null);
    }
}
