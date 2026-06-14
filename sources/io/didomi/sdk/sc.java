package io.didomi.sdk;

import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class sc {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static final a f67648h = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final hd f67649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final g1 f67650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final h9 f67651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final n0 f67652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f67653e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final Gson f67654f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private rc f67655g;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    public sc(@NotNull hd remoteFilesHelper, @NotNull g1 contextHelper, @NotNull h9 languagesHelper, @NotNull n0 configurationRepository) {
        Intrinsics.checkNotNullParameter(remoteFilesHelper, "remoteFilesHelper");
        Intrinsics.checkNotNullParameter(contextHelper, "contextHelper");
        Intrinsics.checkNotNullParameter(languagesHelper, "languagesHelper");
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        this.f67649a = remoteFilesHelper;
        this.f67650b = contextHelper;
        this.f67651c = languagesHelper;
        this.f67652d = configurationRepository;
        this.f67653e = 3;
        this.f67654f = new Gson();
    }

    private final String a() {
        return this.f67651c.f();
    }

    private final void d() throws w8 {
        d8 d8VarE = this.f67652d.e();
        this.f67655g = new rc(d8VarE.c(), d8VarE.d(), d8VarE.g(), d8VarE.b(), null, 16, null);
    }

    @Nullable
    public final rc b() {
        return this.f67655g;
    }

    public final void c() throws w8 {
        if (Intrinsics.areEqual(n9.f66903a.b(a()), "en")) {
            d();
            return;
        }
        String strA = a();
        try {
            String strB = this.f67649a.b(a(strA));
            if (strB == null) {
                strA = this.f67651c.b(a());
                if (!Intrinsics.areEqual(strA, a())) {
                    Log.e$default("Unable to download the purpose translations for `" + a() + "`, using `" + strA + "` as fallback", null, 2, null);
                    strB = this.f67649a.b(a(strA));
                }
            }
            if (strB != null) {
                this.f67655g = (rc) this.f67654f.fromJson(strB, rc.class);
                return;
            }
            Log.e$default("Unable to download the purpose translations for `" + strA + "`, using `english` as fallback", null, 2, null);
            d();
        } catch (Exception e10) {
            Log.e("Unable to load the purpose translations for `" + strA + "`, using `english` as fallback", e10);
            d();
        }
    }

    private final gd a(String str) {
        return new gd(this.f67650b.a(this.f67653e, str), true, "didomi_iab_purposes_translations_v" + this.f67653e + "_" + str, 604800, "didomi_iab_purposes_v" + this.f67653e + "_" + str + ".json", false, 1000L, false, 160, null);
    }
}
