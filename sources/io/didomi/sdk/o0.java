package io.didomi.sdk;

import io.didomi.sdk.n;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class o0 {
    public static final boolean a(@NotNull n0 n0Var) {
        Intrinsics.checkNotNullParameter(n0Var, "<this>");
        n.a.C0905a c0905aD = n0Var.b().a().d();
        return (c0905aD != null ? c0905aD.a() : 0) > 0;
    }

    public static final boolean b(@NotNull n0 n0Var) {
        Intrinsics.checkNotNullParameter(n0Var, "<this>");
        return n0Var.b().c().b().a().c();
    }

    public static final boolean c(@NotNull n0 n0Var) {
        Intrinsics.checkNotNullParameter(n0Var, "<this>");
        return n0Var.b().c().a() != null;
    }

    public static final boolean d(@NotNull n0 n0Var) {
        Intrinsics.checkNotNullParameter(n0Var, "<this>");
        return n0Var.h() != Regulation.NONE;
    }

    public static final boolean e(@NotNull n0 n0Var) {
        Intrinsics.checkNotNullParameter(n0Var, "<this>");
        return !m(n0Var);
    }

    public static final boolean f(@NotNull n0 n0Var) {
        Intrinsics.checkNotNullParameter(n0Var, "<this>");
        return l(n0Var);
    }

    public static final boolean g(@NotNull n0 n0Var) {
        Intrinsics.checkNotNullParameter(n0Var, "<this>");
        return n0Var.b().e().h();
    }

    public static final boolean h(@NotNull n0 n0Var) {
        Intrinsics.checkNotNullParameter(n0Var, "<this>");
        return !m(n0Var);
    }

    public static final boolean i(@NotNull n0 n0Var) {
        Intrinsics.checkNotNullParameter(n0Var, "<this>");
        return m(n0Var);
    }

    public static final boolean j(@NotNull n0 n0Var) {
        Intrinsics.checkNotNullParameter(n0Var, "<this>");
        return n0Var.h() == Regulation.CCPA;
    }

    public static final boolean k(@NotNull n0 n0Var) {
        Intrinsics.checkNotNullParameter(n0Var, "<this>");
        return n0Var.b().j().d() || n0Var.b().j().f().g() || j(n0Var) || o.d(n0Var.b().e()) == n.e.d.f66780c;
    }

    public static final boolean l(@NotNull n0 n0Var) {
        Intrinsics.checkNotNullParameter(n0Var, "<this>");
        return n0Var.h() == Regulation.GDPR;
    }

    public static final boolean m(@NotNull n0 n0Var) {
        Intrinsics.checkNotNullParameter(n0Var, "<this>");
        return n0Var.h().getMixed();
    }

    public static final boolean n(@NotNull n0 n0Var) {
        Intrinsics.checkNotNullParameter(n0Var, "<this>");
        return n0Var.h() == Regulation.NONE;
    }

    public static final boolean o(@NotNull n0 n0Var) {
        Intrinsics.checkNotNullParameter(n0Var, "<this>");
        return m(n0Var);
    }
}
