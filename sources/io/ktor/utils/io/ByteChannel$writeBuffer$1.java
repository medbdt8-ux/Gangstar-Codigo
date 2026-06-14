package io.ktor.utils.io;

import kotlin.jvm.internal.FunctionReferenceImpl;
import oc.l;

/* JADX INFO: loaded from: classes10.dex */
/* synthetic */ class ByteChannel$writeBuffer$1 extends FunctionReferenceImpl implements l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ByteChannel$writeBuffer$1 f70013e = new ByteChannel$writeBuffer$1();

    ByteChannel$writeBuffer$1() {
        super(1, ClosedWriteChannelException.class, "<init>", "<init>(Ljava/lang/Throwable;)V", 0);
    }

    @Override // oc.l
    public final ClosedWriteChannelException invoke(Throwable th) {
        return new ClosedWriteChannelException(th);
    }
}
