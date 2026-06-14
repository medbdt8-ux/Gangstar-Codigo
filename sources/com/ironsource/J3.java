package com.ironsource;

import android.content.Context;
import com.ironsource.InterfaceC3667q4;
import com.ironsource.InterfaceC3670q7;
import com.ironsource.environment.ContextProvider;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class J3 implements InterfaceC3670q7, InterfaceC3670q7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Uc f35175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final C3490ff f35176b;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f35177a;

        static {
            int[] iArr = new int[N3.values().length];
            try {
                iArr[N3.Pacing.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[N3.ShowCount.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[N3.Delivery.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f35177a = iArr;
        }
    }

    public J3() {
        this(null, null, null, 7, null);
    }

    @Override // com.ironsource.InterfaceC3670q7
    @NotNull
    public synchronized L3 a(@NotNull String identifier) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        L3 l3A = this.f35175a.a(identifier);
        if (l3A.d()) {
            return l3A;
        }
        return this.f35176b.a(identifier);
    }

    @Override // com.ironsource.InterfaceC3670q7.a
    public synchronized void b(@NotNull String identifier) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        this.f35175a.b(identifier);
        this.f35176b.b(identifier);
    }

    public J3(@NotNull InterfaceC3667q4 currentTimeProvider, @NotNull J7 pacingDataRepository, @NotNull Q8 showCountDataRepository) {
        Intrinsics.checkNotNullParameter(currentTimeProvider, "currentTimeProvider");
        Intrinsics.checkNotNullParameter(pacingDataRepository, "pacingDataRepository");
        Intrinsics.checkNotNullParameter(showCountDataRepository, "showCountDataRepository");
        this.f35175a = new Uc(currentTimeProvider, pacingDataRepository);
        this.f35176b = new C3490ff(currentTimeProvider, showCountDataRepository);
    }

    @Override // com.ironsource.InterfaceC3670q7.a
    @NotNull
    public synchronized Object a(@NotNull String identifier, @NotNull N3 cappingType, @NotNull InterfaceC3636o7 cappingConfig) {
        Object objA;
        try {
            Intrinsics.checkNotNullParameter(identifier, "identifier");
            Intrinsics.checkNotNullParameter(cappingType, "cappingType");
            Intrinsics.checkNotNullParameter(cappingConfig, "cappingConfig");
            int i10 = a.f35177a[cappingType.ordinal()];
            if (i10 == 1) {
                objA = this.f35175a.a(identifier, cappingType, cappingConfig);
            } else if (i10 == 2) {
                objA = this.f35176b.a(identifier, cappingType, cappingConfig);
            } else {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                Result.a aVar = Result.f77513a;
                objA = Result.m8231constructorimpl(kotlin.m.f77947a);
            }
        } catch (Throwable th) {
            throw th;
        }
        return objA;
    }

    public /* synthetic */ J3(InterfaceC3667q4 interfaceC3667q4, J7 j72, Q8 q82, int i10, kotlin.jvm.internal.l lVar) {
        interfaceC3667q4 = (i10 & 1) != 0 ? new InterfaceC3667q4.a() : interfaceC3667q4;
        if ((i10 & 2) != 0) {
            Context applicationContext = ContextProvider.getInstance().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getInstance().applicationContext");
            j72 = new Vc(new C3404af(applicationContext, "pacing_service", null, 4, null));
        }
        if ((i10 & 4) != 0) {
            Context applicationContext2 = ContextProvider.getInstance().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "getInstance().applicationContext");
            q82 = new C3456df(new C3404af(applicationContext2, "capping_service", null, 4, null));
        }
        this(interfaceC3667q4, j72, q82);
    }
}
