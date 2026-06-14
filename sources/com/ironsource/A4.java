package com.ironsource;

import android.content.Context;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class A4 implements InterfaceC3788x7 {

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34195a;

        static {
            int[] iArr = new int[EnumC3768w4.values().length];
            try {
                iArr[EnumC3768w4.IADS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC3768w4.UADS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC3768w4.SHARED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC3768w4.NONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f34195a = iArr;
        }
    }

    @Override // com.ironsource.InterfaceC3788x7
    @Nullable
    public C4 a(@NotNull Context context, @NotNull EnumC3768w4 source) {
        C3819z4 c3819z4;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        int i10 = a.f34195a[source.ordinal()];
        if (i10 == 1) {
            c3819z4 = new C3819z4(context, "supersonic_shared_preferen");
        } else if (i10 == 2) {
            c3819z4 = new C3819z4(context, "unityads-installinfo");
        } else {
            if (i10 != 3) {
                if (i10 == 4) {
                    return null;
                }
                throw new NoWhenBranchMatchedException();
            }
            c3819z4 = new C3819z4(context, B4.f34434c);
        }
        return c3819z4;
    }
}
