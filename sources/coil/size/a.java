package coil.size;

import androidx.annotation.Px;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: coil.size.a$a, reason: collision with other inner class name */
    public static final class C0125a extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f5820a;

        public C0125a(@Px int i10) {
            super(null);
            this.f5820a = i10;
            if (i10 <= 0) {
                throw new IllegalArgumentException("px must be > 0.");
            }
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0125a) && this.f5820a == ((C0125a) obj).f5820a;
        }

        public int hashCode() {
            return this.f5820a;
        }

        @NotNull
        public String toString() {
            return String.valueOf(this.f5820a);
        }
    }

    public static final class b extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f5821a = new b();

        private b() {
            super(null);
        }

        @NotNull
        public String toString() {
            return "Dimension.Undefined";
        }
    }

    public /* synthetic */ a(l lVar) {
        this();
    }

    private a() {
    }
}
