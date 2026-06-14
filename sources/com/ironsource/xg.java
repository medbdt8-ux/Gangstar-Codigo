package com.ironsource;

import com.ironsource.AbstractC3649p3;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class xg<Smash extends AbstractC3649p3<?>> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final a f39849g = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f39850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f39851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final List<Smash> f39852c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final List<Smash> f39853d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final List<Smash> f39854e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final List<Smash> f39855f;

    public static final class a {

        /* JADX INFO: renamed from: com.ironsource.xg$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0467a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f39856a;

            static {
                int[] iArr = new int[tg.values().length];
                try {
                    iArr[tg.DEFAULT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[tg.BIDDER_SENSITIVE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f39856a = iArr;
            }
        }

        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final <Smash extends AbstractC3649p3<?>> xg<Smash> a(@NotNull tg loadingStrategy, int i10, boolean z10, @NotNull List<? extends Smash> waterfall) {
            Intrinsics.checkNotNullParameter(loadingStrategy, "loadingStrategy");
            Intrinsics.checkNotNullParameter(waterfall, "waterfall");
            int i11 = C0467a.f39856a[loadingStrategy.ordinal()];
            if (i11 == 1) {
                return new K4(i10, z10, waterfall);
            }
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            return new C3750v3(i10, z10, waterfall, false, 8, null);
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public xg(int i10, boolean z10, @NotNull List<? extends Smash> waterfall) {
        Intrinsics.checkNotNullParameter(waterfall, "waterfall");
        this.f39850a = i10;
        this.f39851b = z10;
        this.f39852c = waterfall;
        this.f39853d = new ArrayList();
        this.f39854e = new ArrayList();
        this.f39855f = new ArrayList();
    }

    private final boolean b(Smash smash) {
        return b() < a(smash);
    }

    @NotNull
    public final List<Smash> a() {
        return this.f39855f;
    }

    @NotNull
    public final List<Smash> c() {
        return this.f39853d;
    }

    public abstract void c(@NotNull Smash smash);

    public final int d() {
        return this.f39853d.size() + this.f39854e.size() + this.f39855f.size();
    }

    public boolean e() {
        return d() >= this.f39850a;
    }

    private final int a(Smash smash) {
        return smash.i().l();
    }

    public final void d(@NotNull Smash smash) {
        Intrinsics.checkNotNullParameter(smash, "smash");
        if (smash.x()) {
            IronLog.INTERNAL.verbose(smash.g().name() + " - smash " + smash.k() + " is failed to load");
            return;
        }
        if (smash.y()) {
            IronLog.INTERNAL.verbose(smash.g().name() + " - Smash " + smash.k() + " is already loaded");
            this.f39854e.add(smash);
            return;
        }
        if (smash.z()) {
            IronLog.INTERNAL.verbose(smash.g().name() + " - Smash " + smash.k() + " still loading");
            this.f39855f.add(smash);
            return;
        }
        if (smash.A().get()) {
            IronLog.INTERNAL.verbose(smash.g().name() + " - Smash " + smash.k() + " marked as loading candidate");
            this.f39855f.add(smash);
            return;
        }
        if (!this.f39851b || !b(smash)) {
            c(smash);
            return;
        }
        IronLog.INTERNAL.verbose(smash.g().name() + " - Smash " + smash.k() + " is not better than already loaded smashes");
    }

    private final int b() {
        Integer num;
        List<Smash> list = this.f39852c;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((AbstractC3649p3) obj).y()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Integer numValueOf = Integer.valueOf(a((AbstractC3649p3) it.next()));
            while (it.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(a((AbstractC3649p3) it.next()));
                if (numValueOf.compareTo(numValueOf2) > 0) {
                    numValueOf = numValueOf2;
                }
            }
            num = numValueOf;
        } else {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        return Integer.MAX_VALUE;
    }
}
