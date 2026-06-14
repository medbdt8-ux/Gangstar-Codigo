package org.slf4j.helpers;

/* JADX INFO: loaded from: classes3.dex */
public class f implements wd.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f81494d = "2.0.99";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final vd.a f81495a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final vd.b f81496b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final wd.d f81497c = new e();

    @Override // wd.e
    public vd.a getLoggerFactory() {
        return this.f81495a;
    }

    @Override // wd.e
    public wd.d getMDCAdapter() {
        return this.f81497c;
    }

    @Override // wd.e
    public vd.b getMarkerFactory() {
        return this.f81496b;
    }

    @Override // wd.e
    public String getRequestedApiVersion() {
        return f81494d;
    }

    @Override // wd.e
    public void initialize() {
    }
}
