package io.ktor.http.cio;

import com.google.android.material.internal.ViewUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class HeadersData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f69536a = new ArrayList();

    /* JADX INFO: renamed from: io.ktor.http.cio.HeadersData$headersStarts$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.http.cio.HeadersData$headersStarts$1", f = "HttpHeadersMap.kt", i = {0, 0, 0, 0}, l = {264}, m = "invokeSuspend", n = {"$this$sequence", "arr", "joinedIndex", "localIndex"}, s = {"L$0", "L$2", "I$0", "I$1"})
    static final class AnonymousClass1 extends RestrictedSuspendLambda implements oc.p {
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        AnonymousClass1(jc.c cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            AnonymousClass1 anonymousClass1 = HeadersData.this.new AnonymousClass1(cVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0040  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x004d  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x007c  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x007f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0040 -> B:12:0x004a). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0054 -> B:21:0x0077). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x006d -> B:20:0x0072). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
                int r1 = r10.label
                r2 = 0
                r3 = 1
                if (r1 == 0) goto L28
                if (r1 != r3) goto L20
                int r1 = r10.I$1
                int r4 = r10.I$0
                java.lang.Object r5 = r10.L$2
                int[] r5 = (int[]) r5
                java.lang.Object r6 = r10.L$1
                java.util.Iterator r6 = (java.util.Iterator) r6
                java.lang.Object r7 = r10.L$0
                kotlin.sequences.h r7 = (kotlin.sequences.h) r7
                kotlin.ResultKt.throwOnFailure(r11)
                goto L72
            L20:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L28:
                kotlin.ResultKt.throwOnFailure(r11)
                java.lang.Object r11 = r10.L$0
                kotlin.sequences.h r11 = (kotlin.sequences.h) r11
                io.ktor.http.cio.HeadersData r1 = io.ktor.http.cio.HeadersData.this
                java.util.List r1 = io.ktor.http.cio.HeadersData.access$getArrays$p(r1)
                java.util.Iterator r1 = r1.iterator()
                r4 = r2
            L3a:
                boolean r5 = r1.hasNext()
                if (r5 == 0) goto L7f
                java.lang.Object r5 = r1.next()
                int[] r5 = (int[]) r5
                r6 = r5
                r5 = r4
                r4 = r1
                r1 = r2
            L4a:
                int r7 = r6.length
                if (r1 >= r7) goto L7c
                io.ktor.http.cio.HeadersData r7 = io.ktor.http.cio.HeadersData.this
                int r7 = r7.at(r5)
                r8 = -1
                if (r7 == r8) goto L77
                java.lang.Integer r7 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r5)
                r10.L$0 = r11
                r10.L$1 = r4
                r10.L$2 = r6
                r10.I$0 = r5
                r10.I$1 = r1
                r10.label = r3
                java.lang.Object r7 = r11.yield(r7, r10)
                if (r7 != r0) goto L6d
                return r0
            L6d:
                r7 = r11
                r9 = r6
                r6 = r4
                r4 = r5
                r5 = r9
            L72:
                r11 = r7
                r9 = r5
                r5 = r4
                r4 = r6
                r6 = r9
            L77:
                int r1 = r1 + 6
                int r5 = r5 + 6
                goto L4a
            L7c:
                r1 = r4
                r4 = r5
                goto L3a
            L7f:
                kotlin.m r11 = kotlin.m.f77947a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.HeadersData.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // oc.p
        public final Object invoke(kotlin.sequences.h hVar, jc.c<? super kotlin.m> cVar) {
            return ((AnonymousClass1) create(hVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    public final int arraysCount() {
        return this.f69536a.size();
    }

    public final int at(int i10) {
        return ((int[]) this.f69536a.get(i10 / ViewUtils.EDGE_TO_EDGE_FLAGS))[i10 % ViewUtils.EDGE_TO_EDGE_FLAGS];
    }

    @NotNull
    public final kotlin.sequences.f headersStarts() {
        return kotlin.sequences.i.sequence(new AnonymousClass1(null));
    }

    public final void prepare(int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            this.f69536a.add(HttpHeadersMapKt.f69541a.borrow());
        }
    }

    public final void release() {
        Iterator it = this.f69536a.iterator();
        while (it.hasNext()) {
            HttpHeadersMapKt.f69541a.recycle((int[]) it.next());
        }
        this.f69536a.clear();
    }

    public final void set(int i10, int i11) {
        ((int[]) this.f69536a.get(i10 / ViewUtils.EDGE_TO_EDGE_FLAGS))[i10 % ViewUtils.EDGE_TO_EDGE_FLAGS] = i11;
    }
}
