package h0;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.request.transition.NoTransition;

/* JADX INFO: loaded from: classes.dex */
public class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f54990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f54991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.bumptech.glide.request.transition.b f54992c;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f54993a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f54994b;

        public a() {
            this(300);
        }

        public b build() {
            return new b(this.f54993a, this.f54994b);
        }

        public a setCrossFadeEnabled(boolean z10) {
            this.f54994b = z10;
            return this;
        }

        public a(int i10) {
            this.f54993a = i10;
        }
    }

    protected b(int i10, boolean z10) {
        this.f54990a = i10;
        this.f54991b = z10;
    }

    private com.bumptech.glide.request.transition.c a() {
        if (this.f54992c == null) {
            this.f54992c = new com.bumptech.glide.request.transition.b(this.f54990a, this.f54991b);
        }
        return this.f54992c;
    }

    @Override // h0.c
    public com.bumptech.glide.request.transition.c build(DataSource dataSource, boolean z10) {
        return dataSource == DataSource.MEMORY_CACHE ? NoTransition.get() : a();
    }
}
