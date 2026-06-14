package io.ktor.utils.io;

import kotlin.jvm.internal.FunctionReferenceImpl;
import oc.l;

/* JADX INFO: loaded from: classes10.dex */
/* synthetic */ class ByteChannel$readBuffer$1 extends FunctionReferenceImpl implements l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ByteChannel$readBuffer$1 f70012e = new ByteChannel$readBuffer$1();

    ByteChannel$readBuffer$1() {
        super(1, ClosedReadChannelException.class, "<init>", "<init>(Ljava/lang/Throwable;)V", 0);
    }

    @Override // oc.l
    public final ClosedReadChannelException invoke(Throwable th) {
        return new ClosedReadChannelException(th);
    }
}
