package app.cash.zipline.internal.bridge;

import app.cash.zipline.ZiplineApiMismatchException;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
/* synthetic */ class ThrowableSerializer$knownTypeConstructor$1 extends FunctionReferenceImpl implements oc.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ThrowableSerializer$knownTypeConstructor$1 f4781e = new ThrowableSerializer$knownTypeConstructor$1();

    ThrowableSerializer$knownTypeConstructor$1() {
        super(1, ZiplineApiMismatchException.class, "<init>", "<init>(Ljava/lang/String;)V", 0);
    }

    @Override // oc.l
    public final ZiplineApiMismatchException invoke(String p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        return new ZiplineApiMismatchException(p02);
    }
}
