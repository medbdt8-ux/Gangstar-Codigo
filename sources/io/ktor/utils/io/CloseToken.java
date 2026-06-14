package io.ktor.utils.io;

import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.coroutines.ExceptionsKt;
import kotlinx.coroutines.n;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class CloseToken {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Throwable f70034a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: io.ktor.utils.io.CloseToken$wrapCause$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements l {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final AnonymousClass1 f70035e = new AnonymousClass1();

        AnonymousClass1() {
            super(1, ClosedByteChannelException.class, "<init>", "<init>(Ljava/lang/Throwable;)V", 0);
        }

        @Override // oc.l
        public final ClosedByteChannelException invoke(Throwable th) {
            return new ClosedByteChannelException(th);
        }
    }

    public CloseToken(@Nullable Throwable th) {
        this.f70034a = th;
    }

    public static /* synthetic */ Throwable wrapCause$default(CloseToken closeToken, l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            lVar = AnonymousClass1.f70035e;
        }
        return closeToken.wrapCause(lVar);
    }

    @Nullable
    public final m throwOrNull(@NotNull l wrap) throws Throwable {
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        Throwable thWrapCause = wrapCause(wrap);
        if (thWrapCause == null) {
            return null;
        }
        throw thWrapCause;
    }

    @Nullable
    public final Throwable wrapCause(@NotNull l wrap) {
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        Object obj = this.f70034a;
        if (obj == null) {
            return null;
        }
        return obj instanceof n ? ((n) obj).createCopy() : obj instanceof CancellationException ? ExceptionsKt.CancellationException(((CancellationException) obj).getMessage(), this.f70034a) : (Throwable) wrap.invoke(obj);
    }
}
