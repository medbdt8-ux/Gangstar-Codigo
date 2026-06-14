package io.bidmachine.rendering.internal;

/* JADX INFO: loaded from: classes9.dex */
public class u extends f0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v9.w f64384c;

    public u(v9.w wVar, io.bidmachine.rendering.internal.event.b bVar) {
        super(bVar);
        this.f64384c = wVar;
    }

    @Override // io.bidmachine.rendering.internal.f0
    public String q() {
        return this.f64384c.getName();
    }

    public v9.w r() {
        return this.f64384c;
    }
}
