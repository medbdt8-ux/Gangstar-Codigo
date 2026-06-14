package g9;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import f9.c;
import io.bidmachine.rendering.internal.n;
import io.bidmachine.rendering.model.AdElementParams;
import io.bidmachine.rendering.utils.Utils;
import kotlin.jvm.internal.Intrinsics;
import t9.b;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends f9.a {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final b f54858t;

    /* JADX INFO: renamed from: g9.a$a, reason: collision with other inner class name */
    private final class C0776a implements b.d {
        public C0776a() {
        }

        @Override // t9.b.d
        public void a() {
            a.this.p().a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, Object assetsHolder, io.bidmachine.rendering.a repository, AdElementParams adElementParams, c adFormListener, io.bidmachine.rendering.internal.event.b eventCallback, io.bidmachine.rendering.internal.detector.brokencreative.a aVar) {
        super(context, assetsHolder, repository, adElementParams, adFormListener, eventCallback, aVar);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(assetsHolder, "assetsHolder");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(adElementParams, "adElementParams");
        Intrinsics.checkNotNullParameter(adFormListener, "adFormListener");
        Intrinsics.checkNotNullParameter(eventCallback, "eventCallback");
        b bVar = new b(context);
        bVar.setListener(new C0776a());
        this.f54858t = bVar;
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
    public void d() {
        this.f54858t.e();
        super.d();
    }

    @Override // f9.a, io.bidmachine.rendering.internal.f
    public void f() {
        super.f();
        this.f54858t.g();
    }

    @Override // f9.a, io.bidmachine.rendering.internal.f
    public /* bridge */ /* synthetic */ void o() {
        super.o();
    }

    @Override // f9.a
    public View x() {
        return this.f54858t;
    }

    @Override // f9.a
    protected void z() {
        this.f54858t.b();
    }

    @Override // io.bidmachine.rendering.internal.f0, io.bidmachine.rendering.internal.e0
    public void a(String str) {
        if (Utils.toIntOrNull(str) == null) {
            n.a("Can't obtain time to start", new Object[0]);
        } else {
            this.f54858t.setDuration(r4.intValue());
            this.f54858t.f();
        }
    }
}
