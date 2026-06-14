package com.apm.insight.k;

import androidx.annotation.Nullable;
import com.apm.insight.CrashType;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ConcurrentLinkedQueue<c> f6432a = new ConcurrentLinkedQueue<>();

    /* JADX INFO: renamed from: com.apm.insight.k.c$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f6433a;

        static {
            int[] iArr = new int[CrashType.values().length];
            f6433a = iArr;
            try {
                iArr[CrashType.JAVA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6433a[CrashType.LAUNCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6433a[CrashType.NATIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private JSONObject f6434a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private JSONObject f6435b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CrashType f6436c;

        a(JSONObject jSONObject, CrashType crashType) {
            this.f6436c = crashType;
            if (crashType == CrashType.LAUNCH) {
                this.f6434a = ((JSONArray) jSONObject.opt("data")).optJSONObject(0);
            } else {
                this.f6434a = jSONObject;
            }
            this.f6435b = jSONObject.optJSONObject("header");
        }

        @Nullable
        public final String a() {
            return this.f6434a.optString("crash_thread_name", null);
        }

        public final long b() {
            return this.f6434a.optInt("app_start_time", -1);
        }

        @Nullable
        public final String c() {
            int i10 = AnonymousClass1.f6433a[this.f6436c.ordinal()];
            if (i10 == 1) {
                return this.f6434a.optString("data", null);
            }
            if (i10 == 2) {
                return this.f6434a.optString("stack", null);
            }
            if (i10 != 3) {
                return null;
            }
            return this.f6434a.optString("data", null);
        }
    }

    static void a(CrashType crashType, JSONObject jSONObject) {
        ConcurrentLinkedQueue<c> concurrentLinkedQueue = f6432a;
        if (concurrentLinkedQueue == null || concurrentLinkedQueue.isEmpty()) {
            return;
        }
        new a(jSONObject, crashType);
        while (!f6432a.isEmpty()) {
            f6432a.poll();
        }
        f6432a = null;
    }
}
