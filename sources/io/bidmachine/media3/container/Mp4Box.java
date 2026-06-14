package io.bidmachine.media3.container;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.util.v;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public abstract class Mp4Box {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f58148a;

    public static final class b extends Mp4Box {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f58149b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List f58150c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List f58151d;

        public b(int i10, long j10) {
            super(i10);
            this.f58149b = j10;
            this.f58150c = new ArrayList();
            this.f58151d = new ArrayList();
        }

        public void add(c cVar) {
            this.f58150c.add(cVar);
        }

        @Nullable
        public b getContainerBoxOfType(int i10) {
            int size = this.f58151d.size();
            for (int i11 = 0; i11 < size; i11++) {
                b bVar = (b) this.f58151d.get(i11);
                if (bVar.f58148a == i10) {
                    return bVar;
                }
            }
            return null;
        }

        @Nullable
        public c getLeafBoxOfType(int i10) {
            int size = this.f58150c.size();
            for (int i11 = 0; i11 < size; i11++) {
                c cVar = (c) this.f58150c.get(i11);
                if (cVar.f58148a == i10) {
                    return cVar;
                }
            }
            return null;
        }

        @Override // io.bidmachine.media3.container.Mp4Box
        public String toString() {
            return Mp4Box.getBoxTypeString(this.f58148a) + " leaves: " + Arrays.toString(this.f58150c.toArray()) + " containers: " + Arrays.toString(this.f58151d.toArray());
        }

        public void add(b bVar) {
            this.f58151d.add(bVar);
        }
    }

    public static final class c extends Mp4Box {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final v f58152b;

        public c(int i10, v vVar) {
            super(i10);
            this.f58152b = vVar;
        }
    }

    public static String getBoxTypeString(int i10) {
        return "" + ((char) ((i10 >> 24) & 255)) + ((char) ((i10 >> 16) & 255)) + ((char) ((i10 >> 8) & 255)) + ((char) (i10 & 255));
    }

    public String toString() {
        return getBoxTypeString(this.f58148a);
    }

    private Mp4Box(int i10) {
        this.f58148a = i10;
    }
}
