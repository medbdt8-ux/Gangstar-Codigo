package com.ironsource;

import com.ironsource.F;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class kg implements E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final V0 f37517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final AbstractC3747v0 f37518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final sg f37519c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final ng f37520d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private F f37521e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private ug f37522f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final List<AbstractC3814z> f37523g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private AbstractC3814z f37524h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f37525i;

    public kg(@NotNull V0 adTools, @NotNull AbstractC3747v0 adUnitData, @NotNull sg listener) {
        Intrinsics.checkNotNullParameter(adTools, "adTools");
        Intrinsics.checkNotNullParameter(adUnitData, "adUnitData");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f37517a = adTools;
        this.f37518b = adUnitData;
        this.f37519c = listener;
        this.f37520d = ng.f38513d.a(adTools, adUnitData);
        this.f37523g = new ArrayList();
    }

    private final boolean e() {
        return this.f37524h != null;
    }

    private final void f() {
        F f10 = this.f37521e;
        F.b bVarD = f10 != null ? f10.d() : null;
        if (bVarD == null || bVarD.e()) {
            this.f37519c.a(509, "Mediation No fill");
            return;
        }
        if (!bVarD.f()) {
            Iterator<AbstractC3814z> it = bVarD.a().iterator();
            while (it.hasNext()) {
                it.next().a(this);
            }
        } else {
            ug ugVar = this.f37522f;
            if (ugVar != null) {
                ugVar.a();
            }
        }
    }

    @Nullable
    public final AbstractC3814z c() {
        F.c cVarC;
        F f10 = this.f37521e;
        if (f10 == null || (cVarC = f10.c()) == null) {
            return null;
        }
        return cVarC.c();
    }

    public final boolean d() {
        Iterator<AbstractC3814z> it = this.f37523g.iterator();
        while (it.hasNext()) {
            if (it.next().z()) {
                return true;
            }
        }
        return false;
    }

    public static final class a implements og {
        a() {
        }

        @Override // com.ironsource.og
        public void a(@NotNull pg waterfallInstances) {
            Intrinsics.checkNotNullParameter(waterfallInstances, "waterfallInstances");
            if (kg.this.f37525i) {
                return;
            }
            kg.this.a(waterfallInstances);
        }

        @Override // com.ironsource.og
        public void a(int i10, @NotNull String errorReason) {
            Intrinsics.checkNotNullParameter(errorReason, "errorReason");
            if (kg.this.f37525i) {
                return;
            }
            kg.this.f37519c.a(i10, errorReason);
        }
    }

    private final void c(AbstractC3814z abstractC3814z) {
        d(abstractC3814z);
        b();
    }

    public final void b() {
        IronLog.INTERNAL.verbose(C3612n0.a(this.f37517a, "destroyReadyToShowInstances", (String) null, 2, (Object) null));
        Iterator<T> it = this.f37523g.iterator();
        while (it.hasNext()) {
            ((AbstractC3814z) it.next()).c();
        }
        this.f37523g.clear();
        this.f37517a.e().h().a();
    }

    private final void d(AbstractC3814z abstractC3814z) {
        this.f37524h = abstractC3814z;
        this.f37523g.remove(abstractC3814z);
    }

    public final void a(@NotNull C adInstanceFactory) {
        Intrinsics.checkNotNullParameter(adInstanceFactory, "adInstanceFactory");
        this.f37520d.a(adInstanceFactory, new a());
    }

    public final void a(@NotNull I adInstancePresenter) {
        AbstractC3814z abstractC3814zC;
        Intrinsics.checkNotNullParameter(adInstancePresenter, "adInstancePresenter");
        F f10 = this.f37521e;
        F.c cVarC = f10 != null ? f10.c() : null;
        if (cVarC == null || (abstractC3814zC = cVarC.c()) == null) {
            return;
        }
        c(abstractC3814zC);
        ug ugVar = this.f37522f;
        if (ugVar != null) {
            ugVar.a(cVarC.c(), cVarC.d());
        }
        cVarC.c().a(adInstancePresenter);
    }

    public final void b(@NotNull AbstractC3814z instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        ug ugVar = this.f37522f;
        if (ugVar != null) {
            ugVar.a(instance, this.f37518b.l(), this.f37518b.o());
        }
    }

    public final void a() {
        this.f37525i = true;
        AbstractC3814z abstractC3814z = this.f37524h;
        if (abstractC3814z != null) {
            abstractC3814z.b();
        }
    }

    @Override // com.ironsource.E
    public void a(@NotNull AbstractC3814z instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        if (!this.f37525i && !e()) {
            ug ugVar = this.f37522f;
            if (ugVar != null) {
                ugVar.a(instance);
            }
            this.f37523g.add(instance);
            if (this.f37523g.size() == 1) {
                ug ugVar2 = this.f37522f;
                if (ugVar2 != null) {
                    ugVar2.b(instance);
                }
                this.f37519c.b(instance);
                return;
            }
            F f10 = this.f37521e;
            if (f10 == null || !f10.a(instance)) {
                return;
            }
            this.f37519c.a(instance);
            return;
        }
        instance.c();
    }

    @Override // com.ironsource.E
    public void a(@NotNull IronSourceError error, @NotNull AbstractC3814z instance) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(instance, "instance");
        if (this.f37525i) {
            return;
        }
        f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(pg pgVar) {
        F fA = F.f34844c.a(this.f37518b, pgVar);
        this.f37521e = fA;
        this.f37522f = ug.f39610c.a(this.f37517a, this.f37518b, this.f37520d.a(), pgVar, fA);
        f();
    }
}
