package com.google.android.exoplayer2.extractor.mp4;

import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.google.android.exoplayer2.util.q;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
abstract class Atom {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22251a;

    static final class a extends Atom {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f22252b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List f22253c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List f22254d;

        public a(int i10, long j10) {
            super(i10);
            this.f22252b = j10;
            this.f22253c = new ArrayList();
            this.f22254d = new ArrayList();
        }

        public void add(b bVar) {
            this.f22253c.add(bVar);
        }

        public int getChildAtomOfTypeCount(int i10) {
            int size = this.f22253c.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                if (((b) this.f22253c.get(i12)).f22251a == i10) {
                    i11++;
                }
            }
            int size2 = this.f22254d.size();
            for (int i13 = 0; i13 < size2; i13++) {
                if (((a) this.f22254d.get(i13)).f22251a == i10) {
                    i11++;
                }
            }
            return i11;
        }

        @Nullable
        public a getContainerAtomOfType(int i10) {
            int size = this.f22254d.size();
            for (int i11 = 0; i11 < size; i11++) {
                a aVar = (a) this.f22254d.get(i11);
                if (aVar.f22251a == i10) {
                    return aVar;
                }
            }
            return null;
        }

        @Nullable
        public b getLeafAtomOfType(int i10) {
            int size = this.f22253c.size();
            for (int i11 = 0; i11 < size; i11++) {
                b bVar = (b) this.f22253c.get(i11);
                if (bVar.f22251a == i10) {
                    return bVar;
                }
            }
            return null;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.Atom
        public String toString() {
            return Atom.getAtomTypeString(this.f22251a) + " leaves: " + Arrays.toString(this.f22253c.toArray()) + " containers: " + Arrays.toString(this.f22254d.toArray());
        }

        public void add(a aVar) {
            this.f22254d.add(aVar);
        }
    }

    static final class b extends Atom {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final q f22255b;

        public b(int i10, q qVar) {
            super(i10);
            this.f22255b = qVar;
        }
    }

    public Atom(int i10) {
        this.f22251a = i10;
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
        return getAtomTypeString(this.f22251a);
    }
}
