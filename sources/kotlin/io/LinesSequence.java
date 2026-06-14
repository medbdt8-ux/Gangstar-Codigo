package kotlin.io;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class LinesSequence implements kotlin.sequences.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BufferedReader f77776a;

    public static final class a implements Iterator, pc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f77777a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f77778b;

        a() {
        }

        @Override // java.util.Iterator
        public boolean hasNext() throws IOException {
            if (this.f77777a == null && !this.f77778b) {
                String line = LinesSequence.this.f77776a.readLine();
                this.f77777a = line;
                if (line == null) {
                    this.f77778b = true;
                }
            }
            return this.f77777a != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Iterator
        public String next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            String str = this.f77777a;
            this.f77777a = null;
            Intrinsics.checkNotNull(str);
            return str;
        }
    }

    public LinesSequence(@NotNull BufferedReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.f77776a = reader;
    }

    @Override // kotlin.sequences.f
    @NotNull
    public Iterator<String> iterator() {
        return new a();
    }
}
