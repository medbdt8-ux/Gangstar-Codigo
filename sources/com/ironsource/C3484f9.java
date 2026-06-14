package com.ironsource;

import android.content.Context;
import com.ironsource.Ee;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.f9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3484f9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f37140a = new a(null);

    /* JADX INFO: renamed from: com.ironsource.f9$a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private final JSONObject a(Context context) {
            try {
                return new JSONObject(IronSourceUtils.e(context));
            } catch (JSONException unused) {
                return new JSONObject();
            }
        }

        public final boolean b(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            D3 d3D = d(context);
            return d3D.d().length() > 0 && d3D.e().length() > 0;
        }

        @Nullable
        public final Ee c(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            D3 d3D = d(context);
            if (d3D.d().length() <= 0 || d3D.e().length() <= 0) {
                d3D = null;
            }
            if (d3D == null) {
                return null;
            }
            Ee ee = new Ee(context, d3D.d(), d3D.f(), d3D.e());
            ee.a(Ee.a.CACHE);
            return ee;
        }

        @NotNull
        public final D3 d(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            JSONObject jSONObjectA = a(context);
            String cachedAppKey = jSONObjectA.optString("appKey");
            String cachedUserId = jSONObjectA.optString("userId");
            String cachedSettings = jSONObjectA.optString(Ee.f34789n);
            Intrinsics.checkNotNullExpressionValue(cachedAppKey, "cachedAppKey");
            Intrinsics.checkNotNullExpressionValue(cachedUserId, "cachedUserId");
            Intrinsics.checkNotNullExpressionValue(cachedSettings, "cachedSettings");
            return new D3(cachedAppKey, cachedUserId, cachedSettings);
        }

        private a() {
        }
    }

    public static final boolean a(@NotNull Context context) {
        return f37140a.b(context);
    }

    @Nullable
    public static final Ee b(@NotNull Context context) {
        return f37140a.c(context);
    }

    @NotNull
    public static final D3 c(@NotNull Context context) {
        return f37140a.d(context);
    }
}
