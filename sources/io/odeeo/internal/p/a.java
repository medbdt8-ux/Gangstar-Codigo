package io.odeeo.internal.p;

import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import io.odeeo.internal.s0.x;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f73629a;

    /* JADX INFO: renamed from: io.odeeo.internal.p.a$a, reason: collision with other inner class name */
    public static final class C0995a extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f73630b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List<b> f73631c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<C0995a> f73632d;

        public C0995a(int i10, long j10) {
            super(i10);
            this.f73630b = j10;
            this.f73631c = new ArrayList();
            this.f73632d = new ArrayList();
        }

        public void add(b bVar) {
            this.f73631c.add(bVar);
        }

        public int getChildAtomOfTypeCount(int i10) {
            int size = this.f73631c.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                if (this.f73631c.get(i12).f73629a == i10) {
                    i11++;
                }
            }
            int size2 = this.f73632d.size();
            for (int i13 = 0; i13 < size2; i13++) {
                if (this.f73632d.get(i13).f73629a == i10) {
                    i11++;
                }
            }
            return i11;
        }

        @Nullable
        public C0995a getContainerAtomOfType(int i10) {
            int size = this.f73632d.size();
            for (int i11 = 0; i11 < size; i11++) {
                C0995a c0995a = this.f73632d.get(i11);
                if (c0995a.f73629a == i10) {
                    return c0995a;
                }
            }
            return null;
        }

        @Nullable
        public b getLeafAtomOfType(int i10) {
            int size = this.f73631c.size();
            for (int i11 = 0; i11 < size; i11++) {
                b bVar = this.f73631c.get(i11);
                if (bVar.f73629a == i10) {
                    return bVar;
                }
            }
            return null;
        }

        @Override // io.odeeo.internal.p.a
        public String toString() {
            return a.getAtomTypeString(this.f73629a) + " leaves: " + Arrays.toString(this.f73631c.toArray()) + " containers: " + Arrays.toString(this.f73632d.toArray());
        }

        public void add(C0995a c0995a) {
            this.f73632d.add(c0995a);
        }
    }

    public static final class b extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final x f73633b;

        public b(int i10, x xVar) {
            super(i10);
            this.f73633b = xVar;
        }
    }

    public a(int i10) {
        this.f73629a = i10;
    }

    public static String getAtomTypeString(int i10) {
        return "" + ((char) ((i10 >> 24) & 255)) + ((char) ((i10 >> 16) & 255)) + ((char) ((i10 >> 8) & 255)) + ((char) (i10 & 255));
    }

    public static int parseFullAtomFlags(int i10) {
        return i10 & ViewCompat.MEASURED_SIZE_MASK;
    }

    public static int parseFullAtomVersion(int i10) {
        return (i10 >> 24) & 255;
    }

    public String toString() {
        return getAtomTypeString(this.f73629a);
    }
}
