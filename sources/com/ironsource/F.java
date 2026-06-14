package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public abstract class F {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f34844c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final AbstractC3747v0 f34845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final pg f34846b;

    public static final class a {

        /* JADX INFO: renamed from: com.ironsource.F$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0423a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f34847a;

            static {
                int[] iArr = new int[tg.values().length];
                try {
                    iArr[tg.BIDDER_SENSITIVE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[tg.DEFAULT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f34847a = iArr;
            }
        }

        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final F a(@NotNull AbstractC3747v0 adUnitData, @NotNull pg waterfallInstances) {
            Intrinsics.checkNotNullParameter(adUnitData, "adUnitData");
            Intrinsics.checkNotNullParameter(waterfallInstances, "waterfallInstances");
            int i10 = C0423a.f34847a[(adUnitData.d() ? tg.BIDDER_SENSITIVE : tg.DEFAULT).ordinal()];
            if (i10 == 1) {
                return new C3733u3(adUnitData, waterfallInstances);
            }
            if (i10 == 2) {
                return adUnitData.q() ? new C3507gf(adUnitData, waterfallInstances) : new H4(adUnitData, waterfallInstances);
            }
            throw new NoWhenBranchMatchedException();
        }

        private a() {
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final List<AbstractC3814z> f34848a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private final List<AbstractC3814z> f34849b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        private final List<AbstractC3814z> f34850c = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f34851d;

        @NotNull
        public final List<AbstractC3814z> a() {
            return this.f34848a;
        }

        @NotNull
        public final List<AbstractC3814z> b() {
            return this.f34849b;
        }

        @NotNull
        public final List<AbstractC3814z> c() {
            return this.f34850c;
        }

        public final boolean d() {
            return this.f34851d;
        }

        public final boolean e() {
            return g() == 0;
        }

        public final boolean f() {
            return this.f34848a.isEmpty() && this.f34850c.isEmpty();
        }

        public final int g() {
            return this.f34848a.size() + this.f34849b.size() + this.f34850c.size();
        }

        public final void a(boolean z10) {
            this.f34851d = z10;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private final AbstractC3814z f34852a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private final List<AbstractC3814z> f34853b;

        /* JADX WARN: Multi-variable type inference failed */
        public c(@Nullable AbstractC3814z abstractC3814z, @NotNull List<? extends AbstractC3814z> orderedInstances) {
            Intrinsics.checkNotNullParameter(orderedInstances, "orderedInstances");
            this.f34852a = abstractC3814z;
            this.f34853b = orderedInstances;
        }

        @Nullable
        public final AbstractC3814z a() {
            return this.f34852a;
        }

        @NotNull
        public final List<AbstractC3814z> b() {
            return this.f34853b;
        }

        @Nullable
        public final AbstractC3814z c() {
            return this.f34852a;
        }

        @NotNull
        public final List<AbstractC3814z> d() {
            return this.f34853b;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.areEqual(this.f34852a, cVar.f34852a) && Intrinsics.areEqual(this.f34853b, cVar.f34853b);
        }

        public int hashCode() {
            AbstractC3814z abstractC3814z = this.f34852a;
            return ((abstractC3814z == null ? 0 : abstractC3814z.hashCode()) * 31) + this.f34853b.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShowSelection(instanceToShow=" + this.f34852a + ", orderedInstances=" + this.f34853b + ")";
        }

        @NotNull
        public final c a(@Nullable AbstractC3814z abstractC3814z, @NotNull List<? extends AbstractC3814z> orderedInstances) {
            Intrinsics.checkNotNullParameter(orderedInstances, "orderedInstances");
            return new c(abstractC3814z, orderedInstances);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ c a(c cVar, AbstractC3814z abstractC3814z, List list, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                abstractC3814z = cVar.f34852a;
            }
            if ((i10 & 2) != 0) {
                list = cVar.f34853b;
            }
            return cVar.a(abstractC3814z, list);
        }
    }

    public static final class d<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return kotlin.comparisons.a.compareValues(Integer.valueOf(((AbstractC3814z) t10).h().l()), Integer.valueOf(((AbstractC3814z) t11).h().l()));
        }
    }

    public F(@NotNull AbstractC3747v0 adUnitData, @NotNull pg waterfallInstances) {
        Intrinsics.checkNotNullParameter(adUnitData, "adUnitData");
        Intrinsics.checkNotNullParameter(waterfallInstances, "waterfallInstances");
        this.f34845a = adUnitData;
        this.f34846b = waterfallInstances;
    }

    private final List<AbstractC3814z> b() {
        return kotlin.collections.b0.sortedWith(this.f34846b.b(), new d());
    }

    public abstract void a(@NotNull AbstractC3814z abstractC3814z, @NotNull b bVar);

    protected boolean a(@NotNull AbstractC3814z instance, @NotNull pg waterfallInstances) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        Intrinsics.checkNotNullParameter(waterfallInstances, "waterfallInstances");
        return false;
    }

    @NotNull
    public final c c() {
        Object next;
        List<AbstractC3814z> listB = b();
        Iterator<T> it = listB.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((AbstractC3814z) next).w()) {
                break;
            }
        }
        return new c((AbstractC3814z) next, listB);
    }

    @NotNull
    public final b d() {
        IronLog.INTERNAL.verbose(this.f34845a.b().a().name() + " waterfall size: " + this.f34846b.b().size());
        b bVar = new b();
        Iterator<AbstractC3814z> it = this.f34846b.b().iterator();
        while (it.hasNext() && !b(it.next(), bVar)) {
        }
        return bVar;
    }

    public final boolean a(@NotNull AbstractC3814z instance) {
        Object next;
        Intrinsics.checkNotNullParameter(instance, "instance");
        Iterator<T> it = b().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!((AbstractC3814z) next).v()) {
                break;
            }
        }
        return Intrinsics.areEqual(next, instance);
    }

    private final boolean b(AbstractC3814z abstractC3814z, b bVar) {
        if (abstractC3814z.v()) {
            IronLog.INTERNAL.verbose(abstractC3814z.d().name() + " - Instance " + abstractC3814z.q() + " is failed to load");
        } else if (abstractC3814z.w()) {
            IronLog.INTERNAL.verbose(abstractC3814z.d().name() + " - Instance " + abstractC3814z.q() + " is already loaded");
            bVar.b().add(abstractC3814z);
        } else if (abstractC3814z.x()) {
            IronLog.INTERNAL.verbose(abstractC3814z.d().name() + " - Instance " + abstractC3814z.q() + " still loading");
            bVar.c().add(abstractC3814z);
        } else if (a(abstractC3814z, this.f34846b)) {
            IronLog.INTERNAL.verbose(abstractC3814z.d().name() + " - Instance " + abstractC3814z.q() + " is not better than already loaded instances");
        } else {
            a(abstractC3814z, bVar);
        }
        return a(bVar);
    }

    public final boolean a() {
        int i10;
        List<AbstractC3814z> listB = this.f34846b.b();
        if ((listB instanceof Collection) && listB.isEmpty()) {
            i10 = 0;
        } else {
            Iterator<T> it = listB.iterator();
            i10 = 0;
            while (it.hasNext()) {
                if (((AbstractC3814z) it.next()).w() && (i10 = i10 + 1) < 0) {
                    kotlin.collections.b0.throwCountOverflow();
                }
            }
        }
        return i10 >= this.f34845a.k();
    }

    public boolean a(@NotNull b loadSelection) {
        Intrinsics.checkNotNullParameter(loadSelection, "loadSelection");
        return loadSelection.g() >= this.f34845a.k();
    }
}
