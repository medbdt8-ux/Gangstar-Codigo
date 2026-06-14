package io.bidmachine.rendering.internal.detector.brokencreative;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.View;
import io.bidmachine.rendering.internal.n;
import io.bidmachine.rendering.model.BrokenCreativeEvent;
import io.bidmachine.rendering.model.StopDetectorAfter;
import io.bidmachine.util.ImageUtilsKt;
import io.bidmachine.util.taskmanager.coroutine.CoroutineTaskManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.b0;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.m;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import oc.l;
import oc.p;
import v9.h;
import v9.i;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f63916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f63917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i f63918c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final io.bidmachine.rendering.internal.detector.brokencreative.b f63919d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f f63920e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f63921f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicBoolean f63922g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AtomicBoolean f63923h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicBoolean f63924i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Object f63925j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile long f63926k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private b f63927l;

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.detector.brokencreative.a$a, reason: collision with other inner class name */
    private static final class C0870a extends ca.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p9.a f63928b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Bitmap f63929c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final p f63930e;

        public C0870a(p9.a algorithm, Bitmap image, p callback) {
            Intrinsics.checkNotNullParameter(algorithm, "algorithm");
            Intrinsics.checkNotNullParameter(image, "image");
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.f63928b = algorithm;
            this.f63929c = image;
            this.f63930e = callback;
        }

        @Override // ca.b
        public void runTask() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Boolean boolB = this.f63928b.b(this.f63929c);
            if (boolB != null) {
                this.f63930e.invoke(this, new h(boolB.booleanValue(), this.f63928b.a(), System.currentTimeMillis() - jCurrentTimeMillis));
            } else {
                this.f63930e.invoke(this, null);
            }
        }
    }

    private static final class b extends ca.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Handler f63931b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final double f63932c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final List f63933e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final l f63934f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final CoroutineTaskManager f63935g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final WeakReference f63936h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final List f63937i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final List f63938j;

        /* JADX INFO: renamed from: io.bidmachine.rendering.internal.detector.brokencreative.a$b$a, reason: collision with other inner class name */
        private final class C0871a implements s9.b {
            public C0871a() {
            }

            @Override // s9.b
            public void a(Bitmap bitmap) {
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                b.this.a(bitmap);
            }

            @Override // s9.b
            public void a() {
                b.this.f();
            }
        }

        /* JADX INFO: renamed from: io.bidmachine.rendering.internal.detector.brokencreative.a$b$b, reason: collision with other inner class name */
        static final class C0872b extends Lambda implements p {
            C0872b() {
                super(2);
            }

            public final void a(C0870a algorithmTask, h hVar) {
                Intrinsics.checkNotNullParameter(algorithmTask, "algorithmTask");
                b.this.c(algorithmTask, hVar);
            }

            @Override // oc.p
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((C0870a) obj, (h) obj2);
                return m.f77947a;
            }
        }

        public b(View view, Handler screenshotCallbackHandler, double d10, List algorithms, l callback) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(screenshotCallbackHandler, "screenshotCallbackHandler");
            Intrinsics.checkNotNullParameter(algorithms, "algorithms");
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.f63931b = screenshotCallbackHandler;
            this.f63932c = d10;
            this.f63933e = algorithms;
            this.f63934f = callback;
            this.f63935g = new CoroutineTaskManager(CoroutineScopeKt.CoroutineScope(new CoroutineName("DetectorTaskManager").plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(Dispatchers.getDefault())));
            this.f63936h = new WeakReference(view);
            this.f63937i = new CopyOnWriteArrayList();
            this.f63938j = new CopyOnWriteArrayList();
        }

        private final void b(C0870a c0870a) {
            this.f63937i.remove(c0870a);
            if (this.f63937i.isEmpty()) {
                e();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void c(C0870a c0870a, h hVar) {
            if (hVar != null) {
                this.f63938j.add(hVar);
            }
            b(c0870a);
        }

        private final boolean d() {
            return !isCanceled();
        }

        private final void e() {
            if (d()) {
                this.f63934f.invoke(this.f63938j);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void f() {
            e();
        }

        @Override // ca.b
        public void runTask() {
            View view = (View) this.f63936h.get();
            if (view == null) {
                return;
            }
            s9.a.f82533a.a(view, this.f63931b, Bitmap.Config.ARGB_8888, new C0871a());
        }

        @Override // ca.b, io.bidmachine.util.b
        public void setCancel(boolean z10) {
            super.setCancel(z10);
            if (z10) {
                Iterator it = this.f63937i.iterator();
                while (it.hasNext()) {
                    this.f63935g.cancel((C0870a) it.next());
                }
                this.f63937i.clear();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(Bitmap bitmap) {
            if (!d()) {
                ImageUtilsKt.recycleSafely(bitmap);
                return;
            }
            Bitmap bitmapCreateDownscaledBitmapSafely = ImageUtilsKt.createDownscaledBitmapSafely(bitmap, this.f63932c);
            if (!Intrinsics.areEqual(bitmapCreateDownscaledBitmapSafely, bitmap)) {
                ImageUtilsKt.recycleSafely(bitmap);
            }
            if (!d()) {
                ImageUtilsKt.recycleSafely(bitmap);
                return;
            }
            List list = this.f63933e;
            ArrayList<C0870a> arrayList = new ArrayList(b0.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new C0870a((p9.a) it.next(), bitmapCreateDownscaledBitmapSafely, new C0872b()));
            }
            this.f63937i.addAll(arrayList);
            for (C0870a c0870a : arrayList) {
                if (!this.f63935g.executeSafely(c0870a)) {
                    b(c0870a);
                }
            }
        }
    }

    static final class c extends Lambda implements oc.a {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final c f63941l = new c();

        c() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final da.b invoke() {
            HandlerThread handlerThread = new HandlerThread("BrokenCreativeDetectorTaskManager");
            handlerThread.start();
            return new da.b(new Handler(handlerThread.getLooper()));
        }
    }

    static final class d extends Lambda implements l {
        d() {
            super(1);
        }

        public final void a(List it) {
            Intrinsics.checkNotNullParameter(it, "it");
            a.this.c(it);
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((List) obj);
            return m.f77947a;
        }
    }

    public a(int i10, String adElementName, i brokenCreativeDetectorParams, io.bidmachine.rendering.internal.detector.brokencreative.b brokenCreativeDetectorListener) {
        Intrinsics.checkNotNullParameter(adElementName, "adElementName");
        Intrinsics.checkNotNullParameter(brokenCreativeDetectorParams, "brokenCreativeDetectorParams");
        Intrinsics.checkNotNullParameter(brokenCreativeDetectorListener, "brokenCreativeDetectorListener");
        this.f63916a = i10;
        this.f63917b = adElementName;
        this.f63918c = brokenCreativeDetectorParams;
        this.f63919d = brokenCreativeDetectorListener;
        this.f63920e = g.lazy(c.f63941l);
        this.f63921f = new CopyOnWriteArrayList();
        this.f63922g = new AtomicBoolean(false);
        this.f63923h = new AtomicBoolean(false);
        this.f63924i = new AtomicBoolean(false);
        this.f63925j = new Object();
    }

    private final void b(BrokenCreativeEvent brokenCreativeEvent) {
        if (d()) {
            n.b("BrokenCreativeDetector", "Notify detector result: %s", brokenCreativeEvent);
            this.f63919d.a(brokenCreativeEvent);
        }
    }

    private final boolean d() {
        return (!h() || j() || g()) ? false : true;
    }

    private final void e() {
        synchronized (this.f63925j) {
            b bVar = this.f63927l;
            if (bVar != null) {
                f().cancel(bVar);
            }
        }
    }

    private final da.b f() {
        return (da.b) this.f63920e.getValue();
    }

    private final boolean g() {
        return this.f63923h.get();
    }

    private final boolean h() {
        return this.f63922g.get();
    }

    private final boolean j() {
        return this.f63924i.get();
    }

    private final void k() {
        synchronized (this.f63925j) {
            e();
            if (d()) {
                b bVar = this.f63927l;
                if (bVar != null) {
                    f().scheduleSafely(bVar, this.f63918c.getTimeout());
                }
            }
        }
    }

    public final void c() {
        this.f63923h.set(true);
        i();
    }

    public final void i() {
        synchronized (this.f63925j) {
            this.f63922g.set(false);
            e();
            this.f63927l = null;
            m mVar = m.f77947a;
        }
    }

    public final void a(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (j() || g()) {
            return;
        }
        synchronized (this.f63925j) {
            try {
                if (this.f63922g.compareAndSet(false, true)) {
                    List<v9.g> algorithms = this.f63918c.getAlgorithms();
                    ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(algorithms, 10));
                    Iterator<T> it = algorithms.iterator();
                    while (it.hasNext()) {
                        arrayList.add(p9.b.f81602a.a((v9.g) it.next()));
                    }
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    this.f63926k = System.currentTimeMillis();
                    this.f63927l = new b(view, f().getHandler(), this.f63918c.getDownscaleFactor(), arrayList, new d());
                    k();
                    m mVar = m.f77947a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(List list) {
        if (d()) {
            Iterator it = list.iterator();
            double d10 = 0.0d;
            double d11 = 0.0d;
            while (it.hasNext()) {
                h hVar = (h) it.next();
                float weight = hVar.getAlgorithmParams().getWeight();
                if (hVar.isBroken()) {
                    d11 += (double) weight;
                }
                d10 += (double) weight;
            }
            boolean z10 = (d10 != 0.0d ? d11 / d10 : 0.0d) >= this.f63918c.getWeightThreshold();
            if (!this.f63918c.isErrorOnly() || z10) {
                BrokenCreativeEvent brokenCreativeEvent = new BrokenCreativeEvent(io.bidmachine.rendering.internal.detector.brokencreative.c.f63943a.a(z10), this.f63916a, this.f63917b, System.currentTimeMillis() - this.f63926k, list);
                if (this.f63918c.isAllowDuplicate() || !this.f63921f.contains(brokenCreativeEvent)) {
                    this.f63921f.add(brokenCreativeEvent);
                    b(brokenCreativeEvent);
                }
            }
            StopDetectorAfter stopAfter = this.f63918c.getStopAfter();
            if ((stopAfter == StopDetectorAfter.ValidCreative && z10) || ((stopAfter == StopDetectorAfter.BrokenCreative && !z10) || stopAfter == StopDetectorAfter.Never)) {
                k();
            } else {
                this.f63924i.set(true);
            }
        }
    }
}
