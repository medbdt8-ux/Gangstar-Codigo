package kotlin.contracts;

import ic.a;
import kotlin.d;

/* JADX INFO: loaded from: classes10.dex */
public interface ContractBuilder {

    public static final class DefaultImpls {
        public static /* synthetic */ a callsInPlace$default(ContractBuilder contractBuilder, d dVar, InvocationKind invocationKind, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: callsInPlace");
            }
            if ((i10 & 2) != 0) {
                invocationKind = InvocationKind.f77710e;
            }
            contractBuilder.a(dVar, invocationKind);
            return null;
        }
    }

    a a(d dVar, InvocationKind invocationKind);
}
