package io.didomi.iabtcf.encoder;

import io.didomi.iabtcf.decoder.utils.Objects;
import io.didomi.iabtcf.utils.PrimitiveIterator;
import io.didomi.iabtcf.utils.function.LongConsumer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
class OfLongIterable {
    private long[] array = new long[10];
    private int size = 0;

    OfLongIterable() {
    }

    public void add(long j10) {
        int i10 = this.size;
        long[] jArr = this.array;
        if (i10 == jArr.length) {
            this.array = Arrays.copyOf(jArr, i10 * 2);
        }
        long[] jArr2 = this.array;
        int i11 = this.size;
        this.size = i11 + 1;
        jArr2[i11] = j10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        OfLongIterable ofLongIterable = (OfLongIterable) obj;
        return Arrays.equals(this.array, ofLongIterable.array) && this.size == ofLongIterable.size;
    }

    public int hashCode() {
        return ((Arrays.hashCode(this.array) + 31) * 31) + this.size;
    }

    public PrimitiveIterator.OfLong longIterator() {
        return new PrimitiveIterator.OfLong() { // from class: io.didomi.iabtcf.encoder.OfLongIterable.1

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            int f65116i = 0;

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f65116i < OfLongIterable.this.size;
            }

            @Override // io.didomi.iabtcf.utils.PrimitiveIterator.OfLong
            public long nextLong() {
                long[] jArr = OfLongIterable.this.array;
                int i10 = this.f65116i;
                this.f65116i = i10 + 1;
                return jArr[i10];
            }

            @Override // io.didomi.iabtcf.utils.PrimitiveIterator
            public void forEachRemaining(LongConsumer longConsumer) {
                Objects.requireNonNull(longConsumer);
                while (hasNext()) {
                    longConsumer.accept(nextLong());
                }
            }

            @Override // java.util.Iterator
            public Long next() {
                return Long.valueOf(nextLong());
            }
        };
    }

    public int size() {
        return this.size;
    }
}
