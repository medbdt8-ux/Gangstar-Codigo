package com.google.common.cache;

import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.base.Splitter;
import com.google.common.base.Strings;
import com.google.common.cache.LocalCache;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.ironsource.D5;
import com.ironsource.U2;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class CacheBuilderSpec {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Splitter f26176o = Splitter.on(',').trimResults();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Splitter f26177p = Splitter.on(D5.T).trimResults();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final ImmutableMap f26178q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Integer f26179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Long f26180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Long f26181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Integer f26182d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    LocalCache.Strength f26183e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    LocalCache.Strength f26184f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Boolean f26185g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    long f26186h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    TimeUnit f26187i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    long f26188j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    TimeUnit f26189k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    long f26190l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    TimeUnit f26191m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f26192n;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f26193a;

        static {
            int[] iArr = new int[LocalCache.Strength.values().length];
            f26193a = iArr;
            try {
                iArr[LocalCache.Strength.WEAK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26193a[LocalCache.Strength.SOFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    static class b extends d {
        b() {
        }

        @Override // com.google.common.cache.CacheBuilderSpec.d
        protected void a(CacheBuilderSpec cacheBuilderSpec, long j10, TimeUnit timeUnit) {
            Preconditions.checkArgument(cacheBuilderSpec.f26189k == null, "expireAfterAccess already set");
            cacheBuilderSpec.f26188j = j10;
            cacheBuilderSpec.f26189k = timeUnit;
        }
    }

    static class c extends f {
        c() {
        }

        @Override // com.google.common.cache.CacheBuilderSpec.f
        protected void a(CacheBuilderSpec cacheBuilderSpec, int i10) {
            Integer num = cacheBuilderSpec.f26182d;
            Preconditions.checkArgument(num == null, "concurrency level was already set to %s", num);
            cacheBuilderSpec.f26182d = Integer.valueOf(i10);
        }
    }

    static abstract class d implements m {
        d() {
        }

        protected abstract void a(CacheBuilderSpec cacheBuilderSpec, long j10, TimeUnit timeUnit);

        @Override // com.google.common.cache.CacheBuilderSpec.m
        public void parse(CacheBuilderSpec cacheBuilderSpec, String str, String str2) {
            TimeUnit timeUnit;
            if (Strings.isNullOrEmpty(str2)) {
                throw new IllegalArgumentException("value of key " + str + " omitted");
            }
            try {
                char cCharAt = str2.charAt(str2.length() - 1);
                if (cCharAt == 'd') {
                    timeUnit = TimeUnit.DAYS;
                } else if (cCharAt == 'h') {
                    timeUnit = TimeUnit.HOURS;
                } else if (cCharAt == 'm') {
                    timeUnit = TimeUnit.MINUTES;
                } else {
                    if (cCharAt != 's') {
                        throw new IllegalArgumentException(CacheBuilderSpec.c("key %s invalid unit: was %s, must end with one of [dhms]", str, str2));
                    }
                    timeUnit = TimeUnit.SECONDS;
                }
                a(cacheBuilderSpec, Long.parseLong(str2.substring(0, str2.length() - 1)), timeUnit);
            } catch (NumberFormatException unused) {
                throw new IllegalArgumentException(CacheBuilderSpec.c("key %s value set to %s, must be integer", str, str2));
            }
        }
    }

    static class e extends f {
        e() {
        }

        @Override // com.google.common.cache.CacheBuilderSpec.f
        protected void a(CacheBuilderSpec cacheBuilderSpec, int i10) {
            Integer num = cacheBuilderSpec.f26179a;
            Preconditions.checkArgument(num == null, "initial capacity was already set to %s", num);
            cacheBuilderSpec.f26179a = Integer.valueOf(i10);
        }
    }

    static abstract class f implements m {
        f() {
        }

        protected abstract void a(CacheBuilderSpec cacheBuilderSpec, int i10);

        @Override // com.google.common.cache.CacheBuilderSpec.m
        public void parse(CacheBuilderSpec cacheBuilderSpec, String str, String str2) {
            if (!Strings.isNullOrEmpty(str2)) {
                try {
                    a(cacheBuilderSpec, Integer.parseInt(str2));
                } catch (NumberFormatException e10) {
                    throw new IllegalArgumentException(CacheBuilderSpec.c("key %s value set to %s, must be integer", str, str2), e10);
                }
            } else {
                throw new IllegalArgumentException("value of key " + str + " omitted");
            }
        }
    }

    static class g implements m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final LocalCache.Strength f26194a;

        public g(LocalCache.Strength strength) {
            this.f26194a = strength;
        }

        @Override // com.google.common.cache.CacheBuilderSpec.m
        public void parse(CacheBuilderSpec cacheBuilderSpec, String str, String str2) {
            Preconditions.checkArgument(str2 == null, "key %s does not take values", str);
            LocalCache.Strength strength = cacheBuilderSpec.f26183e;
            Preconditions.checkArgument(strength == null, "%s was already set to %s", str, strength);
            cacheBuilderSpec.f26183e = this.f26194a;
        }
    }

    static abstract class h implements m {
        h() {
        }

        protected abstract void a(CacheBuilderSpec cacheBuilderSpec, long j10);

        @Override // com.google.common.cache.CacheBuilderSpec.m
        public void parse(CacheBuilderSpec cacheBuilderSpec, String str, String str2) {
            if (!Strings.isNullOrEmpty(str2)) {
                try {
                    a(cacheBuilderSpec, Long.parseLong(str2));
                } catch (NumberFormatException e10) {
                    throw new IllegalArgumentException(CacheBuilderSpec.c("key %s value set to %s, must be integer", str, str2), e10);
                }
            } else {
                throw new IllegalArgumentException("value of key " + str + " omitted");
            }
        }
    }

    static class i extends h {
        i() {
        }

        @Override // com.google.common.cache.CacheBuilderSpec.h
        protected void a(CacheBuilderSpec cacheBuilderSpec, long j10) {
            Long l10 = cacheBuilderSpec.f26180b;
            Preconditions.checkArgument(l10 == null, "maximum size was already set to %s", l10);
            Long l11 = cacheBuilderSpec.f26181c;
            Preconditions.checkArgument(l11 == null, "maximum weight was already set to %s", l11);
            cacheBuilderSpec.f26180b = Long.valueOf(j10);
        }
    }

    static class j extends h {
        j() {
        }

        @Override // com.google.common.cache.CacheBuilderSpec.h
        protected void a(CacheBuilderSpec cacheBuilderSpec, long j10) {
            Long l10 = cacheBuilderSpec.f26181c;
            Preconditions.checkArgument(l10 == null, "maximum weight was already set to %s", l10);
            Long l11 = cacheBuilderSpec.f26180b;
            Preconditions.checkArgument(l11 == null, "maximum size was already set to %s", l11);
            cacheBuilderSpec.f26181c = Long.valueOf(j10);
        }
    }

    static class k implements m {
        k() {
        }

        @Override // com.google.common.cache.CacheBuilderSpec.m
        public void parse(CacheBuilderSpec cacheBuilderSpec, String str, String str2) {
            Preconditions.checkArgument(str2 == null, "recordStats does not take values");
            Preconditions.checkArgument(cacheBuilderSpec.f26185g == null, "recordStats already set");
            cacheBuilderSpec.f26185g = Boolean.TRUE;
        }
    }

    static class l extends d {
        l() {
        }

        @Override // com.google.common.cache.CacheBuilderSpec.d
        protected void a(CacheBuilderSpec cacheBuilderSpec, long j10, TimeUnit timeUnit) {
            Preconditions.checkArgument(cacheBuilderSpec.f26191m == null, "refreshAfterWrite already set");
            cacheBuilderSpec.f26190l = j10;
            cacheBuilderSpec.f26191m = timeUnit;
        }
    }

    private interface m {
        void parse(CacheBuilderSpec cacheBuilderSpec, String str, String str2);
    }

    static class n implements m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final LocalCache.Strength f26195a;

        public n(LocalCache.Strength strength) {
            this.f26195a = strength;
        }

        @Override // com.google.common.cache.CacheBuilderSpec.m
        public void parse(CacheBuilderSpec cacheBuilderSpec, String str, String str2) {
            Preconditions.checkArgument(str2 == null, "key %s does not take values", str);
            LocalCache.Strength strength = cacheBuilderSpec.f26184f;
            Preconditions.checkArgument(strength == null, "%s was already set to %s", str, strength);
            cacheBuilderSpec.f26184f = this.f26195a;
        }
    }

    static class o extends d {
        o() {
        }

        @Override // com.google.common.cache.CacheBuilderSpec.d
        protected void a(CacheBuilderSpec cacheBuilderSpec, long j10, TimeUnit timeUnit) {
            Preconditions.checkArgument(cacheBuilderSpec.f26187i == null, "expireAfterWrite already set");
            cacheBuilderSpec.f26186h = j10;
            cacheBuilderSpec.f26187i = timeUnit;
        }
    }

    static {
        ImmutableMap.b bVarPut = ImmutableMap.builder().put("initialCapacity", new e()).put("maximumSize", new i()).put("maximumWeight", new j()).put("concurrencyLevel", new c());
        LocalCache.Strength strength = LocalCache.Strength.WEAK;
        f26178q = bVarPut.put("weakKeys", new g(strength)).put("softValues", new n(LocalCache.Strength.SOFT)).put("weakValues", new n(strength)).put("recordStats", new k()).put("expireAfterAccess", new b()).put("expireAfterWrite", new o()).put("refreshAfterWrite", new l()).put(U2.f35844b, new l()).buildOrThrow();
    }

    private CacheBuilderSpec(String str) {
        this.f26192n = str;
    }

    private static Long b(long j10, TimeUnit timeUnit) {
        if (timeUnit == null) {
            return null;
        }
        return Long.valueOf(timeUnit.toNanos(j10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String c(String str, Object... objArr) {
        return String.format(Locale.ROOT, str, objArr);
    }

    public static CacheBuilderSpec disableCaching() {
        return parse("maximumSize=0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static CacheBuilderSpec parse(String str) {
        CacheBuilderSpec cacheBuilderSpec = new CacheBuilderSpec(str);
        if (!str.isEmpty()) {
            for (String str2 : f26176o.split(str)) {
                ImmutableList immutableListCopyOf = ImmutableList.copyOf(f26177p.split(str2));
                Preconditions.checkArgument(!immutableListCopyOf.isEmpty(), "blank key-value pair");
                Preconditions.checkArgument(immutableListCopyOf.size() <= 2, "key-value pair %s with more than one equals sign", str2);
                String str3 = (String) immutableListCopyOf.get(0);
                m mVar = (m) f26178q.get(str3);
                Preconditions.checkArgument(mVar != null, "unknown key %s", str3);
                mVar.parse(cacheBuilderSpec, str3, immutableListCopyOf.size() == 1 ? null : (String) immutableListCopyOf.get(1));
            }
        }
        return cacheBuilderSpec;
    }

    CacheBuilder d() {
        CacheBuilder<Object, Object> cacheBuilderNewBuilder = CacheBuilder.newBuilder();
        Integer num = this.f26179a;
        if (num != null) {
            cacheBuilderNewBuilder.initialCapacity(num.intValue());
        }
        Long l10 = this.f26180b;
        if (l10 != null) {
            cacheBuilderNewBuilder.maximumSize(l10.longValue());
        }
        Long l11 = this.f26181c;
        if (l11 != null) {
            cacheBuilderNewBuilder.maximumWeight(l11.longValue());
        }
        Integer num2 = this.f26182d;
        if (num2 != null) {
            cacheBuilderNewBuilder.concurrencyLevel(num2.intValue());
        }
        LocalCache.Strength strength = this.f26183e;
        if (strength != null) {
            if (a.f26193a[strength.ordinal()] != 1) {
                throw new AssertionError();
            }
            cacheBuilderNewBuilder.weakKeys();
        }
        LocalCache.Strength strength2 = this.f26184f;
        if (strength2 != null) {
            int i10 = a.f26193a[strength2.ordinal()];
            if (i10 == 1) {
                cacheBuilderNewBuilder.weakValues();
            } else {
                if (i10 != 2) {
                    throw new AssertionError();
                }
                cacheBuilderNewBuilder.softValues();
            }
        }
        Boolean bool = this.f26185g;
        if (bool != null && bool.booleanValue()) {
            cacheBuilderNewBuilder.recordStats();
        }
        TimeUnit timeUnit = this.f26187i;
        if (timeUnit != null) {
            cacheBuilderNewBuilder.expireAfterWrite(this.f26186h, timeUnit);
        }
        TimeUnit timeUnit2 = this.f26189k;
        if (timeUnit2 != null) {
            cacheBuilderNewBuilder.expireAfterAccess(this.f26188j, timeUnit2);
        }
        TimeUnit timeUnit3 = this.f26191m;
        if (timeUnit3 != null) {
            cacheBuilderNewBuilder.refreshAfterWrite(this.f26190l, timeUnit3);
        }
        return cacheBuilderNewBuilder;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CacheBuilderSpec)) {
            return false;
        }
        CacheBuilderSpec cacheBuilderSpec = (CacheBuilderSpec) obj;
        return Objects.equal(this.f26179a, cacheBuilderSpec.f26179a) && Objects.equal(this.f26180b, cacheBuilderSpec.f26180b) && Objects.equal(this.f26181c, cacheBuilderSpec.f26181c) && Objects.equal(this.f26182d, cacheBuilderSpec.f26182d) && Objects.equal(this.f26183e, cacheBuilderSpec.f26183e) && Objects.equal(this.f26184f, cacheBuilderSpec.f26184f) && Objects.equal(this.f26185g, cacheBuilderSpec.f26185g) && Objects.equal(b(this.f26186h, this.f26187i), b(cacheBuilderSpec.f26186h, cacheBuilderSpec.f26187i)) && Objects.equal(b(this.f26188j, this.f26189k), b(cacheBuilderSpec.f26188j, cacheBuilderSpec.f26189k)) && Objects.equal(b(this.f26190l, this.f26191m), b(cacheBuilderSpec.f26190l, cacheBuilderSpec.f26191m));
    }

    public int hashCode() {
        return Objects.hashCode(this.f26179a, this.f26180b, this.f26181c, this.f26182d, this.f26183e, this.f26184f, this.f26185g, b(this.f26186h, this.f26187i), b(this.f26188j, this.f26189k), b(this.f26190l, this.f26191m));
    }

    public String toParsableString() {
        return this.f26192n;
    }

    public String toString() {
        return MoreObjects.toStringHelper(this).addValue(toParsableString()).toString();
    }
}
