package io.bidmachine.analytics.internal.u;

import android.content.Context;
import io.bidmachine.analytics.ReaderConfig;
import io.bidmachine.analytics.internal.a.e;
import java.io.File;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends io.bidmachine.analytics.internal.s.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C0817a f56276i = new C0817a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final File f56277g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f56278h = "aints";

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.u.a$a, reason: collision with other inner class name */
    public static final class C0817a {
        public /* synthetic */ C0817a(l lVar) {
            this();
        }

        private C0817a() {
        }
    }

    public a(File file) {
        this.f56277g = file;
    }

    @Override // io.bidmachine.analytics.internal.h.d
    public String a() {
        return this.f56278h;
    }

    @Override // io.bidmachine.analytics.internal.h.d
    public void d(Context context) {
    }

    @Override // io.bidmachine.analytics.internal.s.a
    public File a(ReaderConfig.Rule rule) {
        if (rule instanceof ReaderConfig.Rule.GeneralRule) {
            return new File(this.f56277g, e.b(((ReaderConfig.Rule.GeneralRule) rule).getPath()));
        }
        throw new IllegalStateException("Check failed.");
    }
}
