package io.bidmachine.rendering.internal.meanbackground;

import android.view.View;
import androidx.core.view.ViewCompat;
import io.bidmachine.rendering.internal.meanbackground.a;
import io.bidmachine.rendering.internal.meanbackground.b;
import io.bidmachine.rendering.internal.meanbackground.c;
import io.bidmachine.rendering.internal.meanbackground.d;
import io.bidmachine.rendering.internal.meanbackground.i;
import io.bidmachine.rendering.internal.meanbackground.o;
import io.bidmachine.util.log.LoggerInstance;
import io.bidmachine.util.taskmanager.coroutine.CoroutineTaskManager;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: loaded from: classes9.dex */
public final class g {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final a f64105l = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CoroutineContext f64106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f64107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final kotlin.f f64108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final kotlin.f f64109d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final kotlin.f f64110e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final kotlin.f f64111f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final kotlin.f f64112g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final kotlin.f f64113h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final m f64114i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final io.bidmachine.rendering.internal.meanbackground.b f64115j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final a.C0876a f64116k;

    private static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    static final class c extends Lambda implements oc.a {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final c f64124l = new c();

        c() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final da.a invoke() {
            return new da.a();
        }
    }

    static final class d extends Lambda implements oc.a {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final d f64125l = new d();

        d() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final w9.c invoke() {
            return new w9.c();
        }
    }

    static final class e extends Lambda implements oc.a {
        e() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final l invoke() {
            return new l(g.this.d());
        }
    }

    static final class f extends Lambda implements oc.a {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final f f64127l = new f();

        f() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return new n();
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.meanbackground.g$g, reason: collision with other inner class name */
    static final class C0879g extends Lambda implements oc.a {
        C0879g() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final o invoke() {
            return new o(new o.a(null, g.this.f64107b.d().getFirst(), g.this.f64107b.d().getLast(), o.a.InterfaceC0883a.b.f64230a, 1, null), io.bidmachine.rendering.internal.g.f63965i.a(), g.this.a().getHandler());
        }
    }

    static final class h extends Lambda implements oc.a {
        h() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CoroutineTaskManager invoke() {
            return new CoroutineTaskManager(g.this.f64106a);
        }
    }

    public g(CoroutineContext coroutineContext, b config) {
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(config, "config");
        this.f64106a = coroutineContext;
        this.f64107b = config;
        this.f64108c = kotlin.g.lazy(new h());
        this.f64109d = kotlin.g.lazy(c.f64124l);
        this.f64110e = kotlin.g.lazy(d.f64125l);
        this.f64111f = kotlin.g.lazy(new e());
        this.f64112g = kotlin.g.lazy(f.f64127l);
        this.f64113h = kotlin.g.lazy(new C0879g());
        this.f64114i = new io.bidmachine.rendering.internal.meanbackground.e();
        this.f64115j = new io.bidmachine.rendering.internal.meanbackground.b(new b.a(config.e(), config.f(), new d.a(config.d().getLast())));
        this.f64116k = new a.C0876a(35, new d.a(config.d().getLast()));
    }

    private final l e() {
        return (l) this.f64111f.getValue();
    }

    private final n f() {
        return (n) this.f64112g.getValue();
    }

    private final o g() {
        return (o) this.f64113h.getValue();
    }

    private final ca.d h() {
        return (ca.d) this.f64108c.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final da.b a() {
        return (da.b) this.f64109d.getValue();
    }

    private final i c(Integer num) {
        return new i(new i.a(num != null ? num.intValue() : ViewCompat.MEASURED_STATE_MASK, this.f64107b.d().getLast(), this.f64107b.g().getFirst(), this.f64107b.g().getLast(), i.a.InterfaceC0880a.C0881a.f64158a), this.f64114i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LoggerInstance d() {
        return (LoggerInstance) this.f64110e.getValue();
    }

    public final void b(View view, Integer num, oc.a onFallback, oc.l onFinished) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(onFallback, "onFallback");
        Intrinsics.checkNotNullParameter(onFinished, "onFinished");
        h().executeSafely(new io.bidmachine.rendering.internal.meanbackground.h(view, 1000L, new k(f(), g(), b(num), this.f64115j, c(num), e()), e(), onFallback, onFinished));
    }

    public final void a(View view, Integer num, oc.a onFallback, oc.l onFinished) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(onFallback, "onFallback");
        Intrinsics.checkNotNullParameter(onFinished, "onFinished");
        h().executeSafely(new io.bidmachine.rendering.internal.meanbackground.h(view, 1000L, new j(f(), g(), b(num), c(num), e()), e(), onFallback, onFinished));
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final IntRange f64117a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f64118b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f64119c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final IntRange f64120d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f64121e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final float f64122f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final float f64123g;

        public b(IntRange dimensionsRangePx, int i10, int i11, IntRange sampleStepRangePx, float f10, float f11, float f12) {
            Intrinsics.checkNotNullParameter(dimensionsRangePx, "dimensionsRangePx");
            Intrinsics.checkNotNullParameter(sampleStepRangePx, "sampleStepRangePx");
            this.f64117a = dimensionsRangePx;
            this.f64118b = i10;
            this.f64119c = i11;
            this.f64120d = sampleStepRangePx;
            this.f64121e = f10;
            this.f64122f = f11;
            this.f64123g = f12;
        }

        public final float a() {
            return this.f64121e;
        }

        public final float b() {
            return this.f64123g;
        }

        public final float c() {
            return this.f64122f;
        }

        public final IntRange d() {
            return this.f64117a;
        }

        public final int e() {
            return this.f64118b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.areEqual(this.f64117a, bVar.f64117a) && this.f64118b == bVar.f64118b && this.f64119c == bVar.f64119c && Intrinsics.areEqual(this.f64120d, bVar.f64120d) && Float.compare(this.f64121e, bVar.f64121e) == 0 && Float.compare(this.f64122f, bVar.f64122f) == 0 && Float.compare(this.f64123g, bVar.f64123g) == 0;
        }

        public final int f() {
            return this.f64119c;
        }

        public final IntRange g() {
            return this.f64120d;
        }

        public int hashCode() {
            return (((((((((((this.f64117a.hashCode() * 31) + Integer.hashCode(this.f64118b)) * 31) + Integer.hashCode(this.f64119c)) * 31) + this.f64120d.hashCode()) * 31) + Float.hashCode(this.f64121e)) * 31) + Float.hashCode(this.f64122f)) * 31) + Float.hashCode(this.f64123g);
        }

        public String toString() {
            return "Config(dimensionsRangePx=" + this.f64117a + ", maxOffsetPx=" + this.f64118b + ", maxSampleSizePx=" + this.f64119c + ", sampleStepRangePx=" + this.f64120d + ", detectorAlphaThreshold=" + this.f64121e + ", detectorTolerance=" + this.f64122f + ", detectorBrightnessThreshold=" + this.f64123g + ')';
        }

        public /* synthetic */ b(IntRange intRange, int i10, int i11, IntRange intRange2, float f10, float f11, float f12, int i12, kotlin.jvm.internal.l lVar) {
            this((i12 & 1) != 0 ? new IntRange(200, 512) : intRange, (i12 & 2) != 0 ? 5 : i10, (i12 & 4) != 0 ? 25 : i11, (i12 & 8) != 0 ? new IntRange(1, 8) : intRange2, (i12 & 16) != 0 ? 0.01f : f10, (i12 & 32) != 0 ? 0.02f : f11, (i12 & 64) != 0 ? 0.04f : f12);
        }
    }

    private final io.bidmachine.rendering.internal.meanbackground.a b(Integer num) {
        return new io.bidmachine.rendering.internal.meanbackground.a(this.f64106a, this.f64116k, new io.bidmachine.rendering.internal.meanbackground.c(new c.a(num, this.f64107b.a(), this.f64107b.c(), this.f64107b.b())), this.f64114i);
    }

    public /* synthetic */ g(CoroutineContext coroutineContext, b bVar, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(io.bidmachine.rendering.internal.g.f63965i.a().b()) : coroutineContext, (i10 & 2) != 0 ? new b(null, 0, 0, null, 0.0f, 0.0f, 0.0f, 127, null) : bVar);
    }
}
