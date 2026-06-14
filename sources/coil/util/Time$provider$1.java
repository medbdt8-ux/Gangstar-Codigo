package coil.util;

import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
/* synthetic */ class Time$provider$1 extends FunctionReferenceImpl implements oc.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Time$provider$1 f5849e = new Time$provider$1();

    Time$provider$1() {
        super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
    }

    @Override // oc.a
    @NotNull
    public final Long invoke() {
        return Long.valueOf(System.currentTimeMillis());
    }
}
