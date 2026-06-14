package j3;

import com.google.common.base.d;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f77304a = new d() { // from class: j3.a
        @Override // com.google.common.base.d
        public final Object apply(Object obj) {
            return this.f77303a.escape((String) obj);
        }
    };

    protected b() {
    }

    public final d asFunction() {
        return this.f77304a;
    }

    public abstract String escape(String str);
}
