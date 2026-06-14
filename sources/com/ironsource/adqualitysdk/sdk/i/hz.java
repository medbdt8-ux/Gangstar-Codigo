package com.ironsource.adqualitysdk.sdk.i;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class hz {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private hy f2412;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private e f2413;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private hm f2414;

    public static class d {

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private hz f2415 = new hz(0);

        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
        public final d m6996(int i10) {
            this.f2415.f2413.f2418 = i10;
            return this;
        }

        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
        public final d m6997(boolean z10) {
            this.f2415.f2413.f2417 = z10;
            return this;
        }

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        public final d m6998(int i10) {
            this.f2415.f2413.f2424 = i10;
            return this;
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        public final d m6999(int i10) {
            this.f2415.f2413.f2421 = i10;
            return this;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        public final d m7003(int i10) {
            this.f2415.f2413.f2422 = i10;
            return this;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        public final d m7005(int i10) {
            this.f2415.f2413.f2419 = i10;
            return this;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        public final d m7007(int i10) {
            this.f2415.f2413.f2420 = i10;
            return this;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        public final d m7009(int i10) {
            this.f2415.f2413.f2423 = i10;
            return this;
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        public final d m7000(Object obj) {
            this.f2415.f2413.f2416 = obj;
            return this;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        public final d m7004(boolean z10) {
            this.f2415.f2413.f2419 = z10 ? -1 : Integer.MAX_VALUE;
            return this;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        public final d m7006(boolean z10) {
            this.f2415.f2413.f2422 = z10 ? -1 : Integer.MAX_VALUE;
            return this;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        public final d m7008(boolean z10) {
            this.f2415.f2413.f2418 = z10 ? -1 : Integer.MAX_VALUE;
            return this;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        public final hz m7011(hy hyVar, hm hmVar, List<String> list, int i10) {
            this.f2415.f2412 = hyVar;
            this.f2415.f2414 = hmVar;
            this.f2415.f2413.f2428 = list;
            this.f2415.f2413.f2427 = i10;
            this.f2415.f2413.f2425 = hyVar.getClass();
            this.f2415.f2413.f2426 = hmVar != null ? hmVar.getClass() : null;
            return this.f2415;
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        public final hz m7002(hy hyVar, List<String> list, int i10) {
            return m7011(hyVar, null, list, i10);
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        public final d m7001(boolean z10) {
            this.f2415.f2413.f2424 = z10 ? -1 : Integer.MAX_VALUE;
            return this;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        public final d m7010(boolean z10) {
            this.f2415.f2413.f2421 = z10 ? -1 : Integer.MAX_VALUE;
            return this;
        }
    }

    static class e {

        /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
        private Object f2416;

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private Class f2425;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private Class f2426;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private int f2427;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private List<String> f2428;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private Class f2429;

        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
        private int f2420 = -1;

        /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
        private int f2421 = -1;

        /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
        private int f2423 = -1;

        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
        private int f2422 = -1;

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        private int f2424 = Integer.MAX_VALUE;

        /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
        private int f2419 = Integer.MAX_VALUE;

        /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
        private int f2418 = Integer.MAX_VALUE;

        /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
        private boolean f2417 = true;

        e() {
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && e.class == obj.getClass()) {
                e eVar = (e) obj;
                if (this.f2427 != eVar.f2427 || this.f2420 != eVar.f2420 || this.f2421 != eVar.f2421 || this.f2423 != eVar.f2423 || this.f2422 != eVar.f2422 || this.f2424 != eVar.f2424 || this.f2419 != eVar.f2419 || this.f2418 != eVar.f2418 || this.f2417 != eVar.f2417) {
                    return false;
                }
                Class cls = this.f2429;
                if (cls == null ? eVar.f2429 != null : !cls.equals(eVar.f2429)) {
                    return false;
                }
                Class cls2 = this.f2425;
                if (cls2 == null ? eVar.f2425 != null : !cls2.equals(eVar.f2425)) {
                    return false;
                }
                Class cls3 = this.f2426;
                if (cls3 == null ? eVar.f2426 != null : !cls3.equals(eVar.f2426)) {
                    return false;
                }
                List<String> list = this.f2428;
                if (list == null ? eVar.f2428 != null : !list.equals(eVar.f2428)) {
                    return false;
                }
                Object obj2 = this.f2416;
                Object obj3 = eVar.f2416;
                if (obj2 != null) {
                    return obj2.equals(obj3);
                }
                if (obj3 == null) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            Class cls = this.f2429;
            int iHashCode = (cls != null ? cls.hashCode() : 0) * 31;
            Class cls2 = this.f2425;
            int iHashCode2 = (iHashCode + (cls2 != null ? cls2.hashCode() : 0)) * 31;
            Class cls3 = this.f2426;
            int iHashCode3 = (iHashCode2 + (cls3 != null ? cls3.hashCode() : 0)) * 31;
            List<String> list = this.f2428;
            int iHashCode4 = (((((((((((((((((((iHashCode3 + (list != null ? list.hashCode() : 0)) * 31) + this.f2427) * 31) + this.f2420) * 31) + this.f2421) * 31) + this.f2423) * 31) + this.f2422) * 31) + this.f2424) * 31) + this.f2419) * 31) + this.f2418) * 31) + (this.f2417 ? 1 : 0)) * 31;
            Object obj = this.f2416;
            return iHashCode4 + (obj != null ? obj.hashCode() : 0);
        }
    }

    /* synthetic */ hz(byte b10) {
        this();
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static boolean m6982(int i10, int i11) {
        return i10 >= i11;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public final boolean m6984(int i10) {
        return m6982(i10, this.f2413.f2424);
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final int m6989() {
        return this.f2413.f2427;
    }

    private hz() {
        this.f2413 = new e();
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final boolean m6986(int i10) {
        return m6982(i10, this.f2413.f2418);
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final hy m6988() {
        return this.f2412;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final boolean m6990(int i10) {
        return m6982(i10, this.f2413.f2422);
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final hm m6991() {
        return this.f2414;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final List<String> m6994() {
        return this.f2413.f2428;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final boolean m6985() {
        return this.f2413.f2417;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final int m6987(int i10) {
        if (m6982(i10, this.f2413.f2421)) {
            return this.f2413.f2423;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final boolean m6992(int i10) {
        return m6982(i10, this.f2413.f2419);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final boolean m6995(int i10) {
        return m6982(i10, this.f2413.f2420);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final e m6993(Class cls) {
        this.f2413.f2429 = cls;
        return this.f2413;
    }
}
