package kotlin.text;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class e implements Iterator, pc.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final a f78280g = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharSequence f78281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f78282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f78283c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f78284e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f78285f;

    private static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    public e(@NotNull CharSequence string) {
        Intrinsics.checkNotNullParameter(string, "string");
        this.f78281a = string;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i10;
        int i11;
        int i12 = this.f78282b;
        if (i12 != 0) {
            return i12 == 1;
        }
        if (this.f78285f < 0) {
            this.f78282b = 2;
            return false;
        }
        int length = this.f78281a.length();
        int length2 = this.f78281a.length();
        for (int i13 = this.f78283c; i13 < length2; i13++) {
            char cCharAt = this.f78281a.charAt(i13);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i10 = (cCharAt == '\r' && (i11 = i13 + 1) < this.f78281a.length() && this.f78281a.charAt(i11) == '\n') ? 2 : 1;
                length = i13;
                this.f78282b = 1;
                this.f78285f = i10;
                this.f78284e = length;
                return true;
            }
        }
        i10 = -1;
        this.f78282b = 1;
        this.f78285f = i10;
        this.f78284e = length;
        return true;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    @NotNull
    public String next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f78282b = 0;
        int i10 = this.f78284e;
        int i11 = this.f78283c;
        this.f78283c = this.f78285f + i10;
        return this.f78281a.subSequence(i11, i10).toString();
    }
}
