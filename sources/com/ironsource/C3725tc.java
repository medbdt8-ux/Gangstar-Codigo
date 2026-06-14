package com.ironsource;

import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.tc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3725tc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final C3528i2 f39525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f39526b;

    /* JADX INFO: renamed from: com.ironsource.tc$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f39527a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final String f39528b = "adm";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final String f39529c = "isOneFlow";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public static final String f39530d = "isMultipleAdObjects";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public static final String f39531e = "adsInternalInfo";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @NotNull
        public static final String f39532f = "success";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @NotNull
        public static final String f39533g = "error";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @NotNull
        public static final String f39534h = "data";

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C3725tc() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    @NotNull
    public final HashMap<String, String> a() {
        C3614n2 c3614n2G;
        HashMap<String, String> map = new HashMap<>();
        map.put("isOneFlow", String.valueOf(this.f39526b));
        map.put("isMultipleAdObjects", "true");
        List<N> listA = Ib.f35102s.d().G().a();
        String string = listA != null ? new JSONObject().put("success", true).put("data", listA).toString() : new JSONObject().put("success", false).put("error", "Failed to get ad internal info").toString();
        Intrinsics.checkNotNullExpressionValue(string, "if (jsonAdInternalInfo !…    .toString()\n        }");
        map.put(a.f39531e, string);
        C3528i2 c3528i2 = this.f39525a;
        if (c3528i2 != null && (c3614n2G = c3528i2.g()) != null) {
            map.put("adm", c3614n2G.a());
            map.putAll(c3614n2G.b());
        }
        return map;
    }

    public C3725tc(@Nullable C3528i2 c3528i2, boolean z10) {
        this.f39525a = c3528i2;
        this.f39526b = z10;
    }

    public /* synthetic */ C3725tc(C3528i2 c3528i2, boolean z10, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? null : c3528i2, (i10 & 2) != 0 ? false : z10);
    }
}
