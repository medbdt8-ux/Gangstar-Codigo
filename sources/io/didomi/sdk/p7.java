package io.didomi.sdk;

import android.content.SharedPreferences;
import com.google.gson.Gson;
import io.didomi.sdk.consent.GppEncoder;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class p7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final n0 f67209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final SharedPreferences f67210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final GppEncoder f67211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final Gson f67213e;

    static final class a extends Lambda implements oc.a {
        a() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return p7.this.f67213e.toJson(p7.this.f67209a.b().c().a());
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.didomi.sdk.consent.GppRepository", f = "GppRepository.kt", i = {0}, l = {39}, m = "save", n = {"this"}, s = {"L$0"})
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f67215a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f67216b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f67218d;

        b(jc.c<? super b> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f67216b = obj;
            this.f67218d |= Integer.MIN_VALUE;
            return p7.this.a(null, this);
        }
    }

    public p7(@NotNull n0 configurationRepository, @NotNull SharedPreferences sharedPreferences, @NotNull GppEncoder gppEncoder) {
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(gppEncoder, "gppEncoder");
        this.f67209a = configurationRepository;
        this.f67210b = sharedPreferences;
        this.f67211c = gppEncoder;
        this.f67212d = kotlin.g.lazy(new a());
        this.f67213e = new Gson();
    }

    private final String a() {
        return (String) this.f67212d.getValue();
    }

    @Nullable
    public final String b() {
        String string = this.f67210b.getString("IABGPP_HDR_GppString", null);
        if (string != null) {
            return kotlin.text.j.trim(string).toString();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(@org.jetbrains.annotations.NotNull io.didomi.sdk.models.a r6, @org.jetbrains.annotations.NotNull jc.c<? super kotlin.m> r7) {
        /*
            Method dump skipped, instruction units count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.p7.a(io.didomi.sdk.models.a, jc.c):java.lang.Object");
    }
}
