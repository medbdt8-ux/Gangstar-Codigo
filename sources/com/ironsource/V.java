package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public interface V {

    public static final class a implements V {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final JSONObject f35864a;

        public a(@NotNull JSONObject applicationConfig) {
            Intrinsics.checkNotNullParameter(applicationConfig, "applicationConfig");
            this.f35864a = applicationConfig;
        }

        @Override // com.ironsource.V
        @NotNull
        public JSONObject a() {
            JSONObject jSONObjectOptJSONObject = this.f35864a.optJSONObject("controllerConfig");
            return jSONObjectOptJSONObject == null ? new JSONObject() : jSONObjectOptJSONObject;
        }

        @Override // com.ironsource.V
        public int b() {
            int iOptInt = this.f35864a.optInt("debugMode", 0);
            if (this.f35864a.optBoolean(b.f35869e, false)) {
                return 3;
            }
            return iOptInt;
        }

        @Override // com.ironsource.V
        @NotNull
        public String c() {
            String strOptString = this.f35864a.optString("controllerUrl");
            return strOptString == null ? "" : strOptString;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final b f35865a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final String f35866b = "controllerUrl";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final String f35867c = "controllerConfig";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public static final String f35868d = "debugMode";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public static final String f35869e = "adptDebugMode";

        private b() {
        }
    }

    @NotNull
    JSONObject a();

    int b();

    @NotNull
    String c();
}
