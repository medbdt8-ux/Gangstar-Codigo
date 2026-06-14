package io.didomi.sdk;

import app.cash.zipline.QuickJs;
import app.cash.zipline.Zipline;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import io.didomi.sdk.e0;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinx.coroutines.CoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ad implements c9 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f65205c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final CoroutineDispatcher f65206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final Gson f65207b;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        public final boolean a(@NotNull dd reflectionHelper) {
            Intrinsics.checkNotNullParameter(reflectionHelper, "reflectionHelper");
            return reflectionHelper.a("app.cash.zipline.Zipline");
        }

        private a() {
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName("error")
        @NotNull
        private final String f65208a;

        @NotNull
        public final String a() {
            return this.f65208a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.areEqual(this.f65208a, ((b) obj).f65208a);
        }

        public int hashCode() {
            return this.f65208a.hashCode();
        }

        @NotNull
        public String toString() {
            return "Error(message=" + this.f65208a + ")";
        }
    }

    public interface c {
        @Nullable
        Object a(@NotNull String str);

        void close();
    }

    public static final class d implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final Zipline f65209a;

        public d(@NotNull Zipline zipline) {
            Intrinsics.checkNotNullParameter(zipline, "zipline");
            this.f65209a = zipline;
        }

        @Override // io.didomi.sdk.ad.c
        @Nullable
        public Object a(@NotNull String script) {
            Intrinsics.checkNotNullParameter(script, "script");
            return QuickJs.evaluate$default(this.f65209a.getQuickJs(), script, null, 2, null);
        }

        @Override // io.didomi.sdk.ad.c
        public void close() throws Throwable {
            this.f65209a.close();
        }
    }

    public ad(@NotNull CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
        this.f65206a = coroutineDispatcher;
        this.f65207b = new Gson();
    }

    private final String b(Object obj) {
        return new Regex("^\"(.+)\"$").replace(String.valueOf(obj), "$1");
    }

    @NotNull
    public final c a() {
        return new d(Zipline.Companion.create$default(Zipline.f4657i, this.f65206a, null, null, 6, null));
    }

    @Override // io.didomi.sdk.c9
    public void close() {
    }

    @Override // io.didomi.sdk.c9
    @Nullable
    public Object a(@NotNull String str, @NotNull jc.c<? super e0<String>> cVar) {
        Object objA;
        jc.e eVar = new jc.e(kotlin.coroutines.intrinsics.a.intercepted(cVar));
        if (kotlin.text.j.isBlank(str)) {
            Result.a aVar = Result.f77513a;
            eVar.resumeWith(Result.m8231constructorimpl(e0.f65594c.a("Script is invalid for evaluation")));
        } else {
            synchronized (this) {
                c cVarA = a();
                try {
                    try {
                        objA = cVarA.a(a(str));
                    } catch (Exception e10) {
                        e10.printStackTrace();
                        objA = e10;
                    }
                    cVarA.close();
                    kotlin.m mVar = kotlin.m.f77947a;
                } catch (Throwable th) {
                    cVarA.close();
                    throw th;
                }
            }
            if (objA instanceof Exception) {
                e0.a aVar2 = e0.f65594c;
                String message = ((Exception) objA).getMessage();
                if (message == null) {
                    message = "An error occurred during evaluation";
                }
                eVar.resumeWith(Result.m8231constructorimpl(aVar2.a(message)));
            } else {
                String strA = a(objA);
                if (strA != null) {
                    Result.a aVar3 = Result.f77513a;
                    eVar.resumeWith(Result.m8231constructorimpl(e0.f65594c.a(strA)));
                } else {
                    Result.a aVar4 = Result.f77513a;
                    eVar.resumeWith(Result.m8231constructorimpl(e0.f65594c.a(b(objA))));
                }
            }
        }
        Object orThrow = eVar.getOrThrow();
        if (orThrow == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(cVar);
        }
        return orThrow;
    }

    private final String a(String str) {
        return "var window = {};var error;var console = { log: function(message) {}, error: function(message) { error = message} };" + str;
    }

    private final String a(Object obj) {
        String string = obj != null ? obj.toString() : null;
        if (string != null && !kotlin.text.j.isBlank(string)) {
            if (!kotlin.text.j.contains$default((CharSequence) string, (CharSequence) "\"error\":", false, 2, (Object) null)) {
                return null;
            }
            try {
                return ((b) this.f65207b.fromJson(string, b.class)).a();
            } catch (Exception unused) {
                return null;
            }
        }
        return "Result is `" + obj + "`";
    }
}
