package w;

import androidx.annotation.Nullable;
import com.bumptech.glide.util.Util;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j0.b f83015a;

    class a extends j0.b {
        a(long j10) {
            super(j10);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // j0.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void c(b bVar, Object obj) {
            bVar.release();
        }
    }

    static final class b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Queue f83017d = Util.createQueue(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f83018a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f83019b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f83020c;

        private b() {
        }

        static b a(Object obj, int i10, int i11) {
            b bVar;
            Queue queue = f83017d;
            synchronized (queue) {
                bVar = (b) queue.poll();
            }
            if (bVar == null) {
                bVar = new b();
            }
            bVar.b(obj, i10, i11);
            return bVar;
        }

        private void b(Object obj, int i10, int i11) {
            this.f83020c = obj;
            this.f83019b = i10;
            this.f83018a = i11;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f83019b == bVar.f83019b && this.f83018a == bVar.f83018a && this.f83020c.equals(bVar.f83020c);
        }

        public int hashCode() {
            return (((this.f83018a * 31) + this.f83019b) * 31) + this.f83020c.hashCode();
        }

        public void release() {
            Queue queue = f83017d;
            synchronized (queue) {
                queue.offer(this);
            }
        }
    }

    public f() {
        this(250L);
    }

    public void clear() {
        this.f83015a.clearMemory();
    }

    @Nullable
    public Object get(Object obj, int i10, int i11) {
        b bVarA = b.a(obj, i10, i11);
        Object obj2 = this.f83015a.get(bVarA);
        bVarA.release();
        return obj2;
    }

    public void put(Object obj, int i10, int i11, Object obj2) {
        this.f83015a.put(b.a(obj, i10, i11), obj2);
    }

    public f(long j10) {
        this.f83015a = new a(j10);
    }
}
