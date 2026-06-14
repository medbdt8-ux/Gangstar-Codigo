package io.bidmachine.rendering.internal.meanbackground;

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.s;
import oc.p;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0876a f64051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.bidmachine.rendering.internal.meanbackground.c f64052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m f64053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CoroutineContext f64054d;

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.meanbackground.a$a, reason: collision with other inner class name */
    public static final class C0876a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f64055a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final io.bidmachine.rendering.internal.meanbackground.d f64056b;

        public C0876a(int i10, io.bidmachine.rendering.internal.meanbackground.d samplingStrategy) {
            Intrinsics.checkNotNullParameter(samplingStrategy, "samplingStrategy");
            this.f64055a = i10;
            this.f64056b = samplingStrategy;
        }

        public final int a(Rect rect) {
            Intrinsics.checkNotNullParameter(rect, "rect");
            return this.f64056b.a(rect.width(), rect.height(), this.f64055a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0876a)) {
                return false;
            }
            C0876a c0876a = (C0876a) obj;
            return this.f64055a == c0876a.f64055a && Intrinsics.areEqual(this.f64056b, c0876a.f64056b);
        }

        public int hashCode() {
            return (Integer.hashCode(this.f64055a) * 31) + this.f64056b.hashCode();
        }

        public String toString() {
            return "Config(minContentDimensionPx=" + this.f64055a + ", samplingStrategy=" + this.f64056b + ')';
        }
    }

    public enum b {
        Horizontal,
        Vertical
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'b' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:372)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:337)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:322)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:293)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:266)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f64060b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f64061c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final c f64062e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final c f64063f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final /* synthetic */ c[] f64064g;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f64065a;

        static {
            b bVar = b.Horizontal;
            f64060b = new c("Left", 0, bVar);
            b bVar2 = b.Vertical;
            f64061c = new c("Top", 1, bVar2);
            f64062e = new c("Right", 2, bVar);
            f64063f = new c("Bottom", 3, bVar2);
            f64064g = d();
        }

        private c(String str, int i10, b bVar) {
            this.f64065a = bVar;
        }

        private static final /* synthetic */ c[] d() {
            return new c[]{f64060b, f64061c, f64062e, f64063f};
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) f64064g.clone();
        }

        public final b b() {
            return this.f64065a;
        }
    }

    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f64066a;

        static {
            int[] iArr = new int[c.values().length];
            try {
                iArr[c.f64061c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c.f64063f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c.f64060b.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[c.f64062e.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f64066a = iArr;
        }
    }

    static final class e extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f64067a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f64068b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f64069c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private /* synthetic */ Object f64070d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Bitmap f64072f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Rect f64073g;

        /* JADX INFO: renamed from: io.bidmachine.rendering.internal.meanbackground.a$e$a, reason: collision with other inner class name */
        static final class C0877a extends SuspendLambda implements p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f64074a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a f64075b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ c f64076c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Rect f64077d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ int[] f64078e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ boolean f64079f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ List f64080g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0877a(a aVar, c cVar, Rect rect, int[] iArr, boolean z10, List list, jc.c cVar2) {
                super(2, cVar2);
                this.f64075b = aVar;
                this.f64076c = cVar;
                this.f64077d = rect;
                this.f64078e = iArr;
                this.f64079f = z10;
                this.f64080g = list;
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(s sVar, jc.c cVar) {
                return ((C0877a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c create(Object obj, jc.c cVar) {
                return new C0877a(this.f64075b, this.f64076c, this.f64077d, this.f64078e, this.f64079f, this.f64080g, cVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.f64074a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return this.f64075b.b(this.f64076c, this.f64077d, this.f64078e, this.f64079f, new IntRange(((Number) this.f64080g.get(0)).intValue(), ((Number) this.f64080g.get(1)).intValue()));
            }
        }

        static final class b extends SuspendLambda implements p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f64081a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a f64082b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ c f64083c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Rect f64084d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ int[] f64085e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ boolean f64086f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(a aVar, c cVar, Rect rect, int[] iArr, boolean z10, jc.c cVar2) {
                super(2, cVar2);
                this.f64082b = aVar;
                this.f64083c = cVar;
                this.f64084d = rect;
                this.f64085e = iArr;
                this.f64086f = z10;
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(s sVar, jc.c cVar) {
                return ((b) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c create(Object obj, jc.c cVar) {
                return new b(this.f64082b, this.f64083c, this.f64084d, this.f64085e, this.f64086f, cVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.f64081a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return a.c(this.f64082b, this.f64083c, this.f64084d, this.f64085e, this.f64086f, null, 16, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Bitmap bitmap, Rect rect, jc.c cVar) {
            super(2, cVar);
            this.f64072f = bitmap;
            this.f64073g = rect;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c cVar) {
            return ((e) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            e eVar = a.this.new e(this.f64072f, this.f64073g, cVar);
            eVar.f64070d = obj;
            return eVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x0126 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0127  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r26) {
            /*
                Method dump skipped, instruction units count: 370
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.rendering.internal.meanbackground.a.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public a(CoroutineContext coroutineContext, C0876a config, io.bidmachine.rendering.internal.meanbackground.c detector, m pixelsExtractor) {
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(detector, "detector");
        Intrinsics.checkNotNullParameter(pixelsExtractor, "pixelsExtractor");
        this.f64051a = config;
        this.f64052b = detector;
        this.f64053c = pixelsExtractor;
        this.f64054d = coroutineContext.plus(io.bidmachine.rendering.internal.g.f63965i.a().b());
    }

    private final Pair d(c cVar, Rect rect, kotlin.ranges.g gVar) {
        int i10 = d.f64066a[cVar.ordinal()];
        if (i10 == 1) {
            return new Pair(kotlin.ranges.m.until(rect.top, rect.bottom), kotlin.ranges.m.until(rect.left, rect.right));
        }
        if (i10 == 2) {
            return new Pair(kotlin.ranges.m.downTo(rect.bottom - 1, rect.top), kotlin.ranges.m.until(rect.left, rect.right));
        }
        if (i10 == 3) {
            IntRange intRangeUntil = kotlin.ranges.m.until(rect.left, rect.right);
            if (gVar == null) {
                gVar = kotlin.ranges.m.until(rect.top, rect.bottom);
            }
            return new Pair(intRangeUntil, gVar);
        }
        if (i10 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        kotlin.ranges.g gVarDownTo = kotlin.ranges.m.downTo(rect.right - 1, rect.left);
        if (gVar == null) {
            gVar = kotlin.ranges.m.until(rect.top, rect.bottom);
        }
        return new Pair(gVarDownTo, gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Integer b(c cVar, Rect rect, int[] iArr, boolean z10, kotlin.ranges.g gVar) {
        Integer numValueOf;
        Integer numValueOf2;
        Pair pairD = d(cVar, rect, gVar);
        kotlin.ranges.g gVar2 = (kotlin.ranges.g) pairD.component1();
        kotlin.ranges.g gVar3 = (kotlin.ranges.g) pairD.component2();
        int iWidth = rect.width();
        int first = gVar2.getFirst();
        int last = gVar2.getLast();
        int step = gVar2.getStep();
        if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
            return null;
        }
        while (true) {
            int first2 = gVar3.getFirst();
            int last2 = gVar3.getLast();
            int step2 = gVar3.getStep();
            if ((step2 > 0 && first2 <= last2) || (step2 < 0 && last2 <= first2)) {
                while (true) {
                    if (cVar.b() == b.Horizontal) {
                        numValueOf = Integer.valueOf(first);
                        numValueOf2 = Integer.valueOf(first2);
                    } else {
                        numValueOf = Integer.valueOf(first2);
                        numValueOf2 = Integer.valueOf(first);
                    }
                    Pair pair = TuplesKt.to(numValueOf, numValueOf2);
                    int iIntValue = ((Number) pair.component1()).intValue();
                    if (!this.f64052b.a(iArr[((((Number) pair.component2()).intValue() - rect.top) * iWidth) + (iIntValue - rect.left)], z10)) {
                        if (first2 == last2) {
                            break;
                        }
                        first2 += step2;
                    } else {
                        return Integer.valueOf(first);
                    }
                }
            }
            if (first == last) {
                return null;
            }
            first += step;
        }
    }

    static /* synthetic */ Integer c(a aVar, c cVar, Rect rect, int[] iArr, boolean z10, kotlin.ranges.g gVar, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            gVar = null;
        }
        return aVar.b(cVar, rect, iArr, z10, gVar);
    }

    public static /* synthetic */ Object a(a aVar, Bitmap bitmap, Rect rect, jc.c cVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        }
        return aVar.a(bitmap, rect, cVar);
    }

    public final Object a(Bitmap bitmap, Rect rect, jc.c cVar) {
        return BuildersKt.withContext(this.f64054d, new e(bitmap, rect, null), cVar);
    }
}
