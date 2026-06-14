package io.odeeo.internal.n1;

import io.odeeo.internal.v1.a;
import io.odeeo.sdk.displaybanner.listener.LoadFailReason;
import java.io.IOException;
import java.net.SocketException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface a {
    @NotNull
    LoadFailReason map(@NotNull io.odeeo.internal.v1.a aVar);

    /* JADX INFO: renamed from: io.odeeo.internal.n1.a$a, reason: collision with other inner class name */
    public static final class C0993a implements a {
        public final LoadFailReason a(int i10) {
            return i10 != 204 ? i10 != 404 ? i10 != 500 ? (i10 == 400 || i10 == 401) ? LoadFailReason.AuthenticationError : LoadFailReason.UnknownError : LoadFailReason.InternalError : LoadFailReason.InternalError : LoadFailReason.NoAvailableAd;
        }

        @Override // io.odeeo.internal.n1.a
        @NotNull
        public LoadFailReason map(@NotNull io.odeeo.internal.v1.a error) {
            Intrinsics.checkNotNullParameter(error, "error");
            if (error instanceof a.b) {
                return a(((a.b) error).getCode());
            }
            if (error instanceof a.C1025a) {
                return a(error.getCause());
            }
            if (error instanceof a.c) {
                return LoadFailReason.UnknownError;
            }
            throw new NoWhenBranchMatchedException();
        }

        public final LoadFailReason a(Throwable th) {
            return th instanceof SocketException ? true : th instanceof IOException ? LoadFailReason.InternalError : LoadFailReason.UnknownError;
        }
    }
}
