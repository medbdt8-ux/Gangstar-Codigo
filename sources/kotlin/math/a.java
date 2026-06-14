package kotlin.math;

/* JADX INFO: loaded from: classes10.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f77948a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final double f77949b = Math.log(2.0d);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final double f77950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final double f77951d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final double f77952e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final double f77953f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final double f77954g;

    static {
        double dUlp = Math.ulp(1.0d);
        f77950c = dUlp;
        double dSqrt = Math.sqrt(dUlp);
        f77951d = dSqrt;
        double dSqrt2 = Math.sqrt(dSqrt);
        f77952e = dSqrt2;
        double d10 = 1;
        f77953f = d10 / dSqrt;
        f77954g = d10 / dSqrt2;
    }

    private a() {
    }
}
