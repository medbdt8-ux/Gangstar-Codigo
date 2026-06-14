package com.ironsource;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface Sd extends Hb<Integer, Integer> {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f35755a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f35756b = 1201;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f35757c = 1202;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f35758d = 1005;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f35759e = 1206;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f35760f = 1006;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final int f35761g = 1203;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final int f35762h = 1507;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final int f35763i = 1010;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final int f35764j = 1210;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final int f35765k = 1211;

        private a() {
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final b f35766a = new b();

        private b() {
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final c f35767a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f35768b = 1001;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f35769c = 1002;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f35770d = 1200;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f35771e = 1301;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f35772f = 1503;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final int f35773g = 1504;

        private c() {
        }
    }

    public static final class d implements Sd {
        @Override // com.ironsource.Hb
        public /* bridge */ /* synthetic */ Integer a(Integer num) {
            return a(num.intValue());
        }

        @NotNull
        public Integer a(int i10) throws IllegalArgumentException {
            int i11;
            if (i10 == 206) {
                i11 = c.f35772f;
            } else if (i10 == 207) {
                i11 = c.f35773g;
            } else if (i10 != 401) {
                switch (i10) {
                    case 101:
                        i11 = e.f35775b;
                        break;
                    case 102:
                        i11 = e.f35776c;
                        break;
                    case 103:
                        i11 = e.f35777d;
                        break;
                    case 104:
                        i11 = e.f35778e;
                        break;
                    case 105:
                        i11 = e.f35779f;
                        break;
                    default:
                        switch (i10) {
                            case 109:
                                i11 = 88002;
                                break;
                            case 110:
                                i11 = e.f35781h;
                                break;
                            case 111:
                                i11 = e.f35782i;
                                break;
                            case 112:
                                i11 = e.f35783j;
                                break;
                            default:
                                switch (i10) {
                                    case 201:
                                        i11 = 1001;
                                        break;
                                    case 202:
                                        i11 = 1002;
                                        break;
                                    case 203:
                                        i11 = c.f35770d;
                                        break;
                                    case 204:
                                        i11 = c.f35771e;
                                        break;
                                    default:
                                        switch (i10) {
                                            case 403:
                                                i11 = a.f35757c;
                                                break;
                                            case 404:
                                                i11 = 1005;
                                                break;
                                            case 405:
                                                i11 = a.f35759e;
                                                break;
                                            case 406:
                                                i11 = 1006;
                                                break;
                                            case 407:
                                                i11 = a.f35761g;
                                                break;
                                            case 408:
                                                i11 = 1507;
                                                break;
                                            case 409:
                                                i11 = 1010;
                                                break;
                                            case 410:
                                                i11 = a.f35764j;
                                                break;
                                            case 411:
                                                i11 = a.f35765k;
                                                break;
                                            default:
                                                throw new IllegalArgumentException("Unknown event code: " + i10);
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
            } else {
                i11 = a.f35756b;
            }
            return Integer.valueOf(i11);
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final e f35774a = new e();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f35775b = 81500;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f35776c = 81510;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f35777d = 81301;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f35778e = 81300;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f35779f = 81002;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final int f35780g = 88002;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final int f35781h = 83003;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final int f35782i = 81302;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final int f35783j = 81077;

        private e() {
        }
    }
}
