package io.didomi.sdk;

import android.content.Context;
import io.didomi.sdk.t1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class t2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final t2 f67784a = new t2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static s2 f67785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private static l0 f67786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private static s0 f67787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private static t7 f67788e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private static id f67789f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static r8 f67790g;

    private t2() {
    }

    @NotNull
    public final s2 a() {
        s2 s2Var = f67785b;
        if (s2Var != null) {
            return s2Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("component");
        return null;
    }

    public final void a(@NotNull Context context, @NotNull d7 eventsRepository, @NotNull wk userAgentRepository, @NotNull ja organizationUserRepository, @NotNull m9 localPropertiesRepository, @NotNull DidomiInitializeParameters parameters) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventsRepository, "eventsRepository");
        Intrinsics.checkNotNullParameter(userAgentRepository, "userAgentRepository");
        Intrinsics.checkNotNullParameter(organizationUserRepository, "organizationUserRepository");
        Intrinsics.checkNotNullParameter(localPropertiesRepository, "localPropertiesRepository");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        t1.a aVarA = t1.a().a(new i1(context)).a(new b7(eventsRepository)).a(new ka(parameters, userAgentRepository, organizationUserRepository, localPropertiesRepository));
        Intrinsics.checkNotNullExpressionValue(aVarA, "parameterModule(...)");
        l0 l0Var = f67786c;
        if (l0Var != null) {
            aVarA.a(l0Var);
        }
        s0 s0Var = f67787d;
        if (s0Var != null) {
            aVarA.a(s0Var);
        }
        t7 t7Var = f67788e;
        if (t7Var != null) {
            aVarA.a(t7Var);
        }
        id idVar = f67789f;
        if (idVar != null) {
            aVarA.a(idVar);
        }
        r8 r8Var = f67790g;
        if (r8Var != null) {
            aVarA.a(r8Var);
        }
        s2 s2VarA = aVarA.a();
        Intrinsics.checkNotNullExpressionValue(s2VarA, "build(...)");
        f67785b = s2VarA;
    }
}
