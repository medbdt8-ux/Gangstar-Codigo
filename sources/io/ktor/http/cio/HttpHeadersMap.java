package io.ktor.http.cio;

import com.gameloft.adsmanager.JavaUtils;
import io.ktor.http.cio.internals.CharArrayBuilder;
import io.ktor.http.cio.internals.CharsKt;
import java.io.IOException;
import java.util.Iterator;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpHeadersMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharArrayBuilder f69537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f69538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f69539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HeadersData f69540d;

    /* JADX INFO: renamed from: io.ktor.http.cio.HttpHeadersMap$getAll$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.http.cio.HttpHeadersMap$getAll$1", f = "HttpHeadersMap.kt", i = {0, 0}, l = {JavaUtils.Constants.TABLET_HEIGHT_DP}, m = "invokeSuspend", n = {"$this$sequence", "headerIndex"}, s = {"L$0", "I$0"})
    static final class AnonymousClass1 extends RestrictedSuspendLambda implements oc.p {
        final /* synthetic */ String $name;
        int I$0;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, jc.c cVar) {
            super(2, cVar);
            this.$name = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            AnonymousClass1 anonymousClass1 = HttpHeadersMap.this.new AnonymousClass1(this.$name, cVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x005d, code lost:
        
            r8 = r7.this$0.valueAtOffset(r5);
            r7.L$0 = r4;
            r7.I$0 = r1;
            r7.label = 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x006d, code lost:
        
            if (r4.yield(r8, r7) != r0) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x006f, code lost:
        
            return r0;
         */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0053  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x008b A[EDGE_INSN: B:27:0x008b->B:24:0x008b BREAK  A[LOOP:0: B:13:0x0045->B:23:0x0081], SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x006d -> B:20:0x0070). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = -1
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 != r3) goto L16
                int r1 = r7.I$0
                java.lang.Object r4 = r7.L$0
                kotlin.sequences.h r4 = (kotlin.sequences.h) r4
                kotlin.ResultKt.throwOnFailure(r8)
                goto L70
            L16:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1e:
                kotlin.ResultKt.throwOnFailure(r8)
                java.lang.Object r8 = r7.L$0
                kotlin.sequences.h r8 = (kotlin.sequences.h) r8
                io.ktor.http.cio.HttpHeadersMap r1 = io.ktor.http.cio.HttpHeadersMap.this
                int r1 = r1.getSize()
                if (r1 != 0) goto L30
                kotlin.m r8 = kotlin.m.f77947a
                return r8
            L30:
                java.lang.String r1 = r7.$name
                r4 = 3
                r5 = 0
                r6 = 0
                int r1 = io.ktor.http.cio.internals.CharsKt.hashCodeLowerCase$default(r1, r6, r6, r4, r5)
                int r1 = java.lang.Math.abs(r1)
                io.ktor.http.cio.HttpHeadersMap r4 = io.ktor.http.cio.HttpHeadersMap.this
                int r4 = io.ktor.http.cio.HttpHeadersMap.access$getHeaderCapacity$p(r4)
                int r1 = r1 % r4
                r4 = r8
            L45:
                io.ktor.http.cio.HttpHeadersMap r8 = io.ktor.http.cio.HttpHeadersMap.this
                io.ktor.http.cio.HeadersData r8 = io.ktor.http.cio.HttpHeadersMap.access$getHeadersData$p(r8)
                int r5 = r1 * 6
                int r8 = r8.at(r5)
                if (r8 == r2) goto L8b
                io.ktor.http.cio.HttpHeadersMap r8 = io.ktor.http.cio.HttpHeadersMap.this
                java.lang.String r6 = r7.$name
                boolean r8 = io.ktor.http.cio.HttpHeadersMap.access$headerHasName(r8, r6, r5)
                if (r8 == 0) goto L81
                io.ktor.http.cio.HttpHeadersMap r8 = io.ktor.http.cio.HttpHeadersMap.this
                java.lang.CharSequence r8 = r8.valueAtOffset(r5)
                r7.L$0 = r4
                r7.I$0 = r1
                r7.label = r3
                java.lang.Object r8 = r4.yield(r8, r7)
                if (r8 != r0) goto L70
                return r0
            L70:
                io.ktor.http.cio.HttpHeadersMap r8 = io.ktor.http.cio.HttpHeadersMap.this
                io.ktor.http.cio.HeadersData r8 = io.ktor.http.cio.HttpHeadersMap.access$getHeadersData$p(r8)
                int r1 = r1 * 6
                int r1 = r1 + 5
                int r1 = r8.at(r1)
                if (r1 == r2) goto L8b
                goto L45
            L81:
                int r1 = r1 + 1
                io.ktor.http.cio.HttpHeadersMap r8 = io.ktor.http.cio.HttpHeadersMap.this
                int r8 = io.ktor.http.cio.HttpHeadersMap.access$getHeaderCapacity$p(r8)
                int r1 = r1 % r8
                goto L45
            L8b:
                kotlin.m r8 = kotlin.m.f77947a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.HttpHeadersMap.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // oc.p
        public final Object invoke(kotlin.sequences.h hVar, jc.c<? super kotlin.m> cVar) {
            return ((AnonymousClass1) create(hVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    public HttpHeadersMap(@NotNull CharArrayBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.f69537a = builder;
        this.f69540d = (HeadersData) HttpHeadersMapKt.f69542b.borrow();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a(CharSequence charSequence, int i10) {
        return CharsKt.equalsLowerCase(this.f69537a, this.f69540d.at(i10 + 1), this.f69540d.at(i10 + 2), charSequence);
    }

    private final int b(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (i10 < this.f69538b) {
            return ((Number) kotlin.sequences.i.last(kotlin.sequences.i.take(offsets(), i10 + 1))).intValue();
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    private final void c() {
        int i10 = this.f69538b;
        HeadersData headersData = this.f69540d;
        this.f69538b = 0;
        this.f69539c = (this.f69539c * 2) | 128;
        HeadersData headersData2 = (HeadersData) HttpHeadersMapKt.f69542b.borrow();
        headersData2.prepare((headersData.arraysCount() * 2) | 1);
        this.f69540d = headersData2;
        Iterator<Object> it = headersData.headersStarts().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            put(headersData.at(iIntValue + 1), headersData.at(iIntValue + 2), headersData.at(iIntValue + 3), headersData.at(iIntValue + 4));
        }
        HttpHeadersMapKt.f69542b.recycle(headersData);
        if (i10 != this.f69538b) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    private final boolean d() {
        return ((double) this.f69538b) >= ((double) this.f69539c) * 0.75d;
    }

    public static /* synthetic */ int find$default(HttpHeadersMap httpHeadersMap, String str, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return httpHeadersMap.find(str, i10);
    }

    public final int find(@NotNull String name, int i10) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (this.f69538b == 0) {
            return -1;
        }
        int iB = b(i10);
        while (this.f69540d.at(iB) != -1) {
            if (a(name, iB)) {
                return i10;
            }
            i10++;
            iB = (iB / 6) % this.f69539c;
        }
        return -1;
    }

    @Nullable
    public final CharSequence get(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (this.f69538b == 0) {
            return null;
        }
        int iAbs = Math.abs(CharsKt.hashCodeLowerCase$default(name, 0, 0, 3, null));
        int i10 = this.f69539c;
        while (true) {
            int i11 = iAbs % i10;
            int i12 = i11 * 6;
            if (this.f69540d.at(i12) == -1) {
                return null;
            }
            if (a(name, i12)) {
                return valueAtOffset(i12);
            }
            iAbs = i11 + 1;
            i10 = this.f69539c;
        }
    }

    @NotNull
    public final kotlin.sequences.f getAll(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return kotlin.sequences.i.sequence(new AnonymousClass1(name, null));
    }

    public final int getSize() {
        return this.f69538b;
    }

    @NotNull
    public final CharSequence nameAt(int i10) {
        return nameAtOffset(b(i10));
    }

    @NotNull
    public final CharSequence nameAtOffset(int i10) {
        return this.f69537a.subSequence(this.f69540d.at(i10 + 1), this.f69540d.at(i10 + 2));
    }

    @NotNull
    public final kotlin.sequences.f offsets() {
        return this.f69540d.headersStarts();
    }

    public final void put(int i10, int i11, int i12, int i13, int i14, int i15) {
        put(i12, i13, i14, i15);
    }

    public final void release() {
        this.f69538b = 0;
        this.f69539c = 0;
        HttpHeadersMapKt.f69542b.recycle(this.f69540d);
        this.f69540d = (HeadersData) HttpHeadersMapKt.f69542b.borrow();
    }

    @NotNull
    public String toString() throws IOException {
        StringBuilder sb2 = new StringBuilder();
        HttpHeadersMapKt.dumpTo(this, "", sb2);
        return sb2.toString();
    }

    @NotNull
    public final CharSequence valueAt(int i10) {
        return valueAtOffset(b(i10));
    }

    @NotNull
    public final CharSequence valueAtOffset(int i10) {
        return this.f69537a.subSequence(this.f69540d.at(i10 + 3), this.f69540d.at(i10 + 4));
    }

    public final void put(int i10, int i11, int i12, int i13) {
        int i14;
        if (d()) {
            c();
        }
        int iAbs = Math.abs(CharsKt.hashCodeLowerCase(this.f69537a, i10, i11));
        CharSequence charSequenceSubSequence = this.f69537a.subSequence(i10, i11);
        int i15 = iAbs % this.f69539c;
        int i16 = -1;
        while (true) {
            i14 = i15 * 6;
            if (this.f69540d.at(i14) == -1) {
                break;
            }
            if (a(charSequenceSubSequence, i14)) {
                i16 = i15;
            }
            i15 = (i15 + 1) % this.f69539c;
        }
        this.f69540d.set(i14, iAbs);
        this.f69540d.set(i14 + 1, i10);
        this.f69540d.set(i14 + 2, i11);
        this.f69540d.set(i14 + 3, i12);
        this.f69540d.set(i14 + 4, i13);
        this.f69540d.set(i14 + 5, -1);
        if (i16 != -1) {
            this.f69540d.set((i16 * 6) + 5, i15);
        }
        this.f69538b++;
    }
}
