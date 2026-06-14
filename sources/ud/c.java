package ud;

/* JADX INFO: loaded from: classes10.dex */
public class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Throwable f82760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final boolean f82761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f82762c;

    public c(Throwable th) {
        this.f82760a = th;
        this.f82761b = false;
    }

    @Override // ud.b
    public Object getExecutionScope() {
        return this.f82762c;
    }

    public Throwable getThrowable() {
        return this.f82760a;
    }

    public boolean isSuppressErrorUi() {
        return this.f82761b;
    }

    @Override // ud.b
    public void setExecutionScope(Object obj) {
        this.f82762c = obj;
    }

    public c(Throwable th, boolean z10) {
        this.f82760a = th;
        this.f82761b = z10;
    }
}
