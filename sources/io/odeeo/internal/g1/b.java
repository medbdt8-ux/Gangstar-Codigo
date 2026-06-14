package io.odeeo.internal.g1;

import io.odeeo.internal.t2.a;
import io.odeeo.sdk.OdeeoSDK;
import io.odeeo.sdk.common.LogLevel;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class b extends a.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f72171c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final String f72172d = "OdeeoSDK";

    public static final class a {
        public a() {
        }

        @NotNull
        public final String getTAG() {
            return b.f72172d;
        }

        public /* synthetic */ a(l lVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: io.odeeo.internal.g1.b$b, reason: collision with other inner class name */
    public /* synthetic */ class C0965b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f72173a;

        static {
            int[] iArr = new int[LogLevel.values().length];
            iArr[LogLevel.None.ordinal()] = 1;
            iArr[LogLevel.Info.ordinal()] = 2;
            iArr[LogLevel.Debug.ordinal()] = 3;
            f72173a = iArr;
        }
    }

    @Override // io.odeeo.internal.t2.a.b, io.odeeo.internal.t2.a.c
    public void a(int i10, @Nullable String str, @NotNull String message, @Nullable Throwable th) {
        int i11;
        Intrinsics.checkNotNullParameter(message, "message");
        int i12 = C0965b.f72173a[OdeeoSDK.INSTANCE.getLevel$odeeoSdk_release().ordinal()];
        if (i12 == 1) {
            i11 = 6;
        } else if (i12 != 2) {
            i11 = 3;
            if (i12 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            i11 = 4;
        }
        if (i10 >= i11) {
            printLog$odeeoSdk_release(i10, f72172d, message, th);
        }
    }

    public final void printLog$odeeoSdk_release(int i10, @Nullable String str, @NotNull String message, @Nullable Throwable th) {
        Intrinsics.checkNotNullParameter(message, "message");
        super.a(i10, str, message, th);
    }
}
