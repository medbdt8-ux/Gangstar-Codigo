package io.didomi.sdk;

import android.annotation.SuppressLint;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final n0 f66447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final n f66448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final String f66449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private final d8 f66450d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private final String f66451e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private final qd f66452f;

    public l0() {
        this(null, null, null, null, null, null, 63, null);
    }

    @SuppressLint({"VisibleForTests"})
    @NotNull
    public n0 a(@NotNull Context context, @NotNull g1 contextHelper, @NotNull m9 localPropertiesRepository, @NotNull DidomiInitializeParameters parameters, @NotNull hd remoteFilesHelper) throws w8 {
        n nVar;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contextHelper, "contextHelper");
        Intrinsics.checkNotNullParameter(localPropertiesRepository, "localPropertiesRepository");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(remoteFilesHelper, "remoteFilesHelper");
        n0 n0Var = this.f66447a;
        if (n0Var == null) {
            n0Var = new n0(remoteFilesHelper, contextHelper, localPropertiesRepository, parameters);
        }
        if (v.f68136a.get() && ((nVar = this.f66448b) != null || this.f66452f != null || this.f66450d != null)) {
            n0Var.a(nVar, this.f66452f, a(), this.f66449c, this.f66451e);
        }
        n0Var.a(context);
        return n0Var;
    }

    public l0(@Nullable n0 n0Var, @Nullable n nVar, @Nullable String str, @Nullable d8 d8Var, @Nullable String str2, @Nullable qd qdVar) {
        this.f66447a = n0Var;
        this.f66448b = nVar;
        this.f66449c = str;
        this.f66450d = d8Var;
        this.f66451e = str2;
        this.f66452f = qdVar;
    }

    private f8 a() {
        d8 d8Var = this.f66450d;
        f8 f8Var = d8Var instanceof f8 ? (f8) d8Var : null;
        if (f8Var != null) {
            return f8Var.a((511 & 1) != 0 ? f8Var.f65694a : null, (511 & 2) != 0 ? f8Var.f65695b : null, (511 & 4) != 0 ? f8Var.f65696c : null, (511 & 8) != 0 ? f8Var.f65697d : null, (511 & 16) != 0 ? f8Var.f65698e : null, (511 & 32) != 0 ? f8Var.f65699f : null, (511 & 64) != 0 ? f8Var.f65700g : null, (511 & 128) != 0 ? f8Var.f65701h : null, (511 & 256) != 0 ? f8Var.f65702i : null);
        }
        return null;
    }

    public /* synthetic */ l0(n0 n0Var, n nVar, String str, d8 d8Var, String str2, qd qdVar, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? null : n0Var, (i10 & 2) != 0 ? null : nVar, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : d8Var, (i10 & 16) != 0 ? null : str2, (i10 & 32) != 0 ? null : qdVar);
    }
}
