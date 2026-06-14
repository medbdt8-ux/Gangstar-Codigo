package kotlinx.coroutines;

import java.io.Closeable;
import java.util.concurrent.Executor;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.f0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public abstract class f0 extends CoroutineDispatcher implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f78619e = new a(null);

    public static final class a extends kotlin.coroutines.b {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final f0 b(CoroutineContext.Element element) {
            if (element instanceof f0) {
                return (f0) element;
            }
            return null;
        }

        private a() {
            super(CoroutineDispatcher.Key, new oc.l() { // from class: kotlinx.coroutines.e0
                @Override // oc.l
                public final Object invoke(Object obj) {
                    return f0.a.b((CoroutineContext.Element) obj);
                }
            });
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public abstract void close();

    @NotNull
    public abstract Executor getExecutor();
}
