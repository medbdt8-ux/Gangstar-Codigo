package io.odeeo.internal.c2;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f70785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final c f70786b;

    public b(@NotNull String url, @NotNull c parameters) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        this.f70785a = url;
        this.f70786b = parameters;
    }

    public static /* synthetic */ b copy$default(b bVar, String str, c cVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bVar.f70785a;
        }
        if ((i10 & 2) != 0) {
            cVar = bVar.f70786b;
        }
        return bVar.copy(str, cVar);
    }

    @NotNull
    public final String component1() {
        return this.f70785a;
    }

    @NotNull
    public final c component2() {
        return this.f70786b;
    }

    @NotNull
    public final b copy(@NotNull String url, @NotNull c parameters) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        return new b(url, parameters);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.areEqual(this.f70785a, bVar.f70785a) && Intrinsics.areEqual(this.f70786b, bVar.f70786b);
    }

    @NotNull
    public final c getParameters() {
        return this.f70786b;
    }

    @NotNull
    public final String getUrl() {
        return this.f70785a;
    }

    public int hashCode() {
        return (this.f70785a.hashCode() * 31) + this.f70786b.hashCode();
    }

    @NotNull
    public String toString() {
        return "CustomEventRequest(url=" + this.f70785a + ", parameters=" + this.f70786b + ')';
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ b(java.lang.String r19, io.odeeo.internal.c2.c r20, int r21, kotlin.jvm.internal.l r22) {
        /*
            r18 = this;
            r0 = r21 & 2
            if (r0 == 0) goto L21
            io.odeeo.internal.c2.c r0 = new io.odeeo.internal.c2.c
            r1 = r0
            r16 = 8191(0x1fff, float:1.1478E-41)
            r17 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r13, r14, r15, r16, r17)
            r1 = r18
            r2 = r19
            goto L27
        L21:
            r1 = r18
            r2 = r19
            r0 = r20
        L27:
            r1.<init>(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.c2.b.<init>(java.lang.String, io.odeeo.internal.c2.c, int, kotlin.jvm.internal.l):void");
    }
}
