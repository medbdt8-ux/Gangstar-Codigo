package j9;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import io.bidmachine.rendering.internal.event.b;
import io.bidmachine.rendering.internal.view.c;
import io.bidmachine.rendering.model.AdElementParams;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends f9.a {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final c f77334t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, Object assetsHolder, io.bidmachine.rendering.a repository, AdElementParams adElementParams, f9.c adFormListener, b eventCallback, io.bidmachine.rendering.internal.detector.brokencreative.a aVar) {
        super(context, assetsHolder, repository, adElementParams, adFormListener, eventCallback, aVar);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(assetsHolder, "assetsHolder");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(adElementParams, "adElementParams");
        Intrinsics.checkNotNullParameter(adFormListener, "adFormListener");
        Intrinsics.checkNotNullParameter(eventCallback, "eventCallback");
        this.f77334t = new c(context);
    }

    @Override // f9.a, io.bidmachine.rendering.internal.f
    public /* bridge */ /* synthetic */ void a(ViewGroup viewGroup) {
        super.a(viewGroup);
    }

    @Override // f9.a, io.bidmachine.rendering.internal.f
    public void c() {
        s().b(this);
    }

    @Override // f9.a, io.bidmachine.rendering.internal.f
    public /* bridge */ /* synthetic */ void o() {
        super.o();
    }

    @Override // f9.a
    public View x() {
        return this.f77334t;
    }

    @Override // io.bidmachine.rendering.internal.f0, io.bidmachine.rendering.internal.x
    public void a(long j10, long j11, float f10) {
        this.f77334t.a(j10, j11, f10);
    }
}
