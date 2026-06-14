package org.slf4j.helpers;

/* JADX INFO: loaded from: classes3.dex */
public class i implements wd.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f81508a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final vd.b f81509b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final wd.d f81510c = new a();

    @Override // wd.e
    public vd.a getLoggerFactory() {
        return this.f81508a;
    }

    @Override // wd.e
    public wd.d getMDCAdapter() {
        return this.f81510c;
    }

    @Override // wd.e
    public vd.b getMarkerFactory() {
        return this.f81509b;
    }

    @Override // wd.e
    public String getRequestedApiVersion() {
        throw new UnsupportedOperationException();
    }

    public h getSubstituteLoggerFactory() {
        return this.f81508a;
    }

    @Override // wd.e
    public void initialize() {
    }
}
