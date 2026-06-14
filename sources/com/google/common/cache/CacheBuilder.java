package com.google.common.cache;

import com.google.common.base.Ascii;
import com.google.common.base.Equivalence;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.base.Suppliers;
import com.google.common.base.Ticker;
import com.google.common.cache.LocalCache;
import j$.time.Duration;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes6.dex */
public final class CacheBuilder<K, V> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final com.google.common.base.k f26151q = Suppliers.ofInstance(new a());

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final e f26152r = new e(0, 0, 0, 0, 0, 0);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final com.google.common.base.k f26153s = new b();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final Ticker f26154t = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    o f26160f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    LocalCache.Strength f26161g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    LocalCache.Strength f26162h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    Equivalence f26166l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    Equivalence f26167m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    l f26168n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    Ticker f26169o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f26155a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f26156b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f26157c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    long f26158d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    long f26159e = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    long f26163i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    long f26164j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    long f26165k = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    com.google.common.base.k f26170p = f26151q;

    enum NullListener implements l {
        INSTANCE;

        @Override // com.google.common.cache.l
        public void onRemoval(RemovalNotification<Object, Object> removalNotification) {
        }
    }

    enum OneWeigher implements o {
        INSTANCE;

        @Override // com.google.common.cache.o
        public int weigh(Object obj, Object obj2) {
            return 1;
        }
    }

    class a implements com.google.common.cache.b {
        a() {
        }

        @Override // com.google.common.cache.b
        public void recordEviction() {
        }

        @Override // com.google.common.cache.b
        public void recordHits(int i10) {
        }

        @Override // com.google.common.cache.b
        public void recordLoadException(long j10) {
        }

        @Override // com.google.common.cache.b
        public void recordLoadSuccess(long j10) {
        }

        @Override // com.google.common.cache.b
        public void recordMisses(int i10) {
        }

        @Override // com.google.common.cache.b
        public e snapshot() {
            return CacheBuilder.f26152r;
        }
    }

    class b implements com.google.common.base.k {
        b() {
        }

        @Override // com.google.common.base.k
        public com.google.common.cache.b get() {
            return new com.google.common.cache.a();
        }
    }

    class c extends Ticker {
        c() {
        }

        @Override // com.google.common.base.Ticker
        public long read() {
            return 0L;
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Logger f26175a = Logger.getLogger(CacheBuilder.class.getName());
    }

    private CacheBuilder() {
    }

    private void a() {
        Preconditions.checkState(this.f26165k == -1, "refreshAfterWrite requires a LoadingCache");
    }

    private void b() {
        if (this.f26160f == null) {
            Preconditions.checkState(this.f26159e == -1, "maximumWeight requires weigher");
        } else if (this.f26155a) {
            Preconditions.checkState(this.f26159e != -1, "weigher requires maximumWeight");
        } else if (this.f26159e == -1) {
            d.f26175a.log(Level.WARNING, "ignoring weigher specified without maximumWeight");
        }
    }

    public static CacheBuilder<Object, Object> from(CacheBuilderSpec cacheBuilderSpec) {
        return cacheBuilderSpec.d().r();
    }

    public static CacheBuilder<Object, Object> newBuilder() {
        return new CacheBuilder<>();
    }

    private static long u(Duration duration) {
        try {
            return duration.toNanos();
        } catch (ArithmeticException unused) {
            return duration.isNegative() ? Long.MIN_VALUE : Long.MAX_VALUE;
        }
    }

    public <K1 extends K, V1 extends V> g build(CacheLoader<? super K1, V1> cacheLoader) {
        b();
        return new LocalCache.LocalLoadingCache(this, cacheLoader);
    }

    int c() {
        int i10 = this.f26157c;
        if (i10 == -1) {
            return 4;
        }
        return i10;
    }

    public CacheBuilder<K, V> concurrencyLevel(int i10) {
        int i11 = this.f26157c;
        Preconditions.checkState(i11 == -1, "concurrency level was already set to %s", i11);
        Preconditions.checkArgument(i10 > 0);
        this.f26157c = i10;
        return this;
    }

    long d() {
        long j10 = this.f26164j;
        if (j10 == -1) {
            return 0L;
        }
        return j10;
    }

    long e() {
        long j10 = this.f26163i;
        if (j10 == -1) {
            return 0L;
        }
        return j10;
    }

    public CacheBuilder<K, V> expireAfterAccess(Duration duration) {
        return expireAfterAccess(u(duration), TimeUnit.NANOSECONDS);
    }

    public CacheBuilder<K, V> expireAfterWrite(Duration duration) {
        return expireAfterWrite(u(duration), TimeUnit.NANOSECONDS);
    }

    int f() {
        int i10 = this.f26156b;
        if (i10 == -1) {
            return 16;
        }
        return i10;
    }

    Equivalence g() {
        return (Equivalence) MoreObjects.firstNonNull(this.f26166l, h().g());
    }

    LocalCache.Strength h() {
        return (LocalCache.Strength) MoreObjects.firstNonNull(this.f26161g, LocalCache.Strength.STRONG);
    }

    long i() {
        if (this.f26163i == 0 || this.f26164j == 0) {
            return 0L;
        }
        return this.f26160f == null ? this.f26158d : this.f26159e;
    }

    public CacheBuilder<K, V> initialCapacity(int i10) {
        int i11 = this.f26156b;
        Preconditions.checkState(i11 == -1, "initial capacity was already set to %s", i11);
        Preconditions.checkArgument(i10 >= 0);
        this.f26156b = i10;
        return this;
    }

    long j() {
        long j10 = this.f26165k;
        if (j10 == -1) {
            return 0L;
        }
        return j10;
    }

    l k() {
        return (l) MoreObjects.firstNonNull(this.f26168n, NullListener.INSTANCE);
    }

    com.google.common.base.k l() {
        return this.f26170p;
    }

    Ticker m(boolean z10) {
        Ticker ticker = this.f26169o;
        return ticker != null ? ticker : z10 ? Ticker.systemTicker() : f26154t;
    }

    public CacheBuilder<K, V> maximumSize(long j10) {
        long j11 = this.f26158d;
        Preconditions.checkState(j11 == -1, "maximum size was already set to %s", j11);
        long j12 = this.f26159e;
        Preconditions.checkState(j12 == -1, "maximum weight was already set to %s", j12);
        Preconditions.checkState(this.f26160f == null, "maximum size can not be combined with weigher");
        Preconditions.checkArgument(j10 >= 0, "maximum size must not be negative");
        this.f26158d = j10;
        return this;
    }

    public CacheBuilder<K, V> maximumWeight(long j10) {
        long j11 = this.f26159e;
        Preconditions.checkState(j11 == -1, "maximum weight was already set to %s", j11);
        long j12 = this.f26158d;
        Preconditions.checkState(j12 == -1, "maximum size was already set to %s", j12);
        Preconditions.checkArgument(j10 >= 0, "maximum weight must not be negative");
        this.f26159e = j10;
        return this;
    }

    Equivalence n() {
        return (Equivalence) MoreObjects.firstNonNull(this.f26167m, o().g());
    }

    LocalCache.Strength o() {
        return (LocalCache.Strength) MoreObjects.firstNonNull(this.f26162h, LocalCache.Strength.STRONG);
    }

    o p() {
        return (o) MoreObjects.firstNonNull(this.f26160f, OneWeigher.INSTANCE);
    }

    CacheBuilder q(Equivalence equivalence) {
        Equivalence equivalence2 = this.f26166l;
        Preconditions.checkState(equivalence2 == null, "key equivalence was already set to %s", equivalence2);
        this.f26166l = (Equivalence) Preconditions.checkNotNull(equivalence);
        return this;
    }

    CacheBuilder r() {
        this.f26155a = false;
        return this;
    }

    public CacheBuilder<K, V> recordStats() {
        this.f26170p = f26153s;
        return this;
    }

    public CacheBuilder<K, V> refreshAfterWrite(Duration duration) {
        return refreshAfterWrite(u(duration), TimeUnit.NANOSECONDS);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <K1 extends K, V1 extends V> CacheBuilder<K1, V1> removalListener(l lVar) {
        Preconditions.checkState(this.f26168n == null);
        this.f26168n = (l) Preconditions.checkNotNull(lVar);
        return this;
    }

    CacheBuilder s(LocalCache.Strength strength) {
        LocalCache.Strength strength2 = this.f26161g;
        Preconditions.checkState(strength2 == null, "Key strength was already set to %s", strength2);
        this.f26161g = (LocalCache.Strength) Preconditions.checkNotNull(strength);
        return this;
    }

    public CacheBuilder<K, V> softValues() {
        return t(LocalCache.Strength.SOFT);
    }

    CacheBuilder t(LocalCache.Strength strength) {
        LocalCache.Strength strength2 = this.f26162h;
        Preconditions.checkState(strength2 == null, "Value strength was already set to %s", strength2);
        this.f26162h = (LocalCache.Strength) Preconditions.checkNotNull(strength);
        return this;
    }

    public CacheBuilder<K, V> ticker(Ticker ticker) {
        Preconditions.checkState(this.f26169o == null);
        this.f26169o = (Ticker) Preconditions.checkNotNull(ticker);
        return this;
    }

    public String toString() {
        MoreObjects.b stringHelper = MoreObjects.toStringHelper(this);
        int i10 = this.f26156b;
        if (i10 != -1) {
            stringHelper.add("initialCapacity", i10);
        }
        int i11 = this.f26157c;
        if (i11 != -1) {
            stringHelper.add("concurrencyLevel", i11);
        }
        long j10 = this.f26158d;
        if (j10 != -1) {
            stringHelper.add("maximumSize", j10);
        }
        long j11 = this.f26159e;
        if (j11 != -1) {
            stringHelper.add("maximumWeight", j11);
        }
        if (this.f26163i != -1) {
            stringHelper.add("expireAfterWrite", this.f26163i + "ns");
        }
        if (this.f26164j != -1) {
            stringHelper.add("expireAfterAccess", this.f26164j + "ns");
        }
        LocalCache.Strength strength = this.f26161g;
        if (strength != null) {
            stringHelper.add("keyStrength", Ascii.toLowerCase(strength.toString()));
        }
        LocalCache.Strength strength2 = this.f26162h;
        if (strength2 != null) {
            stringHelper.add("valueStrength", Ascii.toLowerCase(strength2.toString()));
        }
        if (this.f26166l != null) {
            stringHelper.addValue("keyEquivalence");
        }
        if (this.f26167m != null) {
            stringHelper.addValue("valueEquivalence");
        }
        if (this.f26168n != null) {
            stringHelper.addValue("removalListener");
        }
        return stringHelper.toString();
    }

    CacheBuilder v(Equivalence equivalence) {
        Equivalence equivalence2 = this.f26167m;
        Preconditions.checkState(equivalence2 == null, "value equivalence was already set to %s", equivalence2);
        this.f26167m = (Equivalence) Preconditions.checkNotNull(equivalence);
        return this;
    }

    public CacheBuilder<K, V> weakKeys() {
        return s(LocalCache.Strength.WEAK);
    }

    public CacheBuilder<K, V> weakValues() {
        return t(LocalCache.Strength.WEAK);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <K1 extends K, V1 extends V> CacheBuilder<K1, V1> weigher(o oVar) {
        Preconditions.checkState(this.f26160f == null);
        if (this.f26155a) {
            long j10 = this.f26158d;
            Preconditions.checkState(j10 == -1, "weigher can not be combined with maximum size (%s provided)", j10);
        }
        this.f26160f = (o) Preconditions.checkNotNull(oVar);
        return this;
    }

    public static CacheBuilder<Object, Object> from(String str) {
        return from(CacheBuilderSpec.parse(str));
    }

    public CacheBuilder<K, V> expireAfterAccess(long j10, TimeUnit timeUnit) {
        long j11 = this.f26164j;
        Preconditions.checkState(j11 == -1, "expireAfterAccess was already set to %s ns", j11);
        Preconditions.checkArgument(j10 >= 0, "duration cannot be negative: %s %s", j10, timeUnit);
        this.f26164j = timeUnit.toNanos(j10);
        return this;
    }

    public CacheBuilder<K, V> expireAfterWrite(long j10, TimeUnit timeUnit) {
        long j11 = this.f26163i;
        Preconditions.checkState(j11 == -1, "expireAfterWrite was already set to %s ns", j11);
        Preconditions.checkArgument(j10 >= 0, "duration cannot be negative: %s %s", j10, timeUnit);
        this.f26163i = timeUnit.toNanos(j10);
        return this;
    }

    public CacheBuilder<K, V> refreshAfterWrite(long j10, TimeUnit timeUnit) {
        Preconditions.checkNotNull(timeUnit);
        long j11 = this.f26165k;
        Preconditions.checkState(j11 == -1, "refresh was already set to %s ns", j11);
        Preconditions.checkArgument(j10 > 0, "duration must be positive: %s %s", j10, timeUnit);
        this.f26165k = timeUnit.toNanos(j10);
        return this;
    }

    public <K1 extends K, V1 extends V> com.google.common.cache.c build() {
        b();
        a();
        return new LocalCache.LocalManualCache(this);
    }
}
