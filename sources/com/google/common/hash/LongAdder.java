package com.google.common.hash;

import com.google.common.hash.Striped64;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes6.dex */
final class LongAdder extends Striped64 implements Serializable, o {
    private static final long serialVersionUID = 7249069246863182397L;

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.f27696c = 0;
        this.f27694a = null;
        this.f27695b = objectInputStream.readLong();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeLong(sum());
    }

    @Override // com.google.common.hash.o
    public void add(long j10) {
        int length;
        Striped64.b bVar;
        Striped64.b[] bVarArr = this.f27694a;
        if (bVarArr == null) {
            long j11 = this.f27695b;
            if (e(j11, j11 + j10)) {
                return;
            }
        }
        int[] iArr = (int[]) Striped64.f27688e.get();
        boolean zA = true;
        if (iArr != null && bVarArr != null && (length = bVarArr.length) >= 1 && (bVar = bVarArr[(length - 1) & iArr[0]]) != null) {
            long j12 = bVar.f27699a;
            zA = bVar.a(j12, j12 + j10);
            if (zA) {
                return;
            }
        }
        k(j10, iArr, zA);
    }

    public void decrement() {
        add(-1L);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return sum();
    }

    @Override // java.lang.Number
    public float floatValue() {
        return sum();
    }

    @Override // com.google.common.hash.Striped64
    final long h(long j10, long j11) {
        return j10 + j11;
    }

    @Override // com.google.common.hash.o
    public void increment() {
        add(1L);
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) sum();
    }

    @Override // java.lang.Number
    public long longValue() {
        return sum();
    }

    public void reset() {
        j(0L);
    }

    @Override // com.google.common.hash.o
    public long sum() {
        long j10 = this.f27695b;
        Striped64.b[] bVarArr = this.f27694a;
        if (bVarArr != null) {
            for (Striped64.b bVar : bVarArr) {
                if (bVar != null) {
                    j10 += bVar.f27699a;
                }
            }
        }
        return j10;
    }

    public long sumThenReset() {
        long j10 = this.f27695b;
        Striped64.b[] bVarArr = this.f27694a;
        this.f27695b = 0L;
        if (bVarArr != null) {
            for (Striped64.b bVar : bVarArr) {
                if (bVar != null) {
                    j10 += bVar.f27699a;
                    bVar.f27699a = 0L;
                }
            }
        }
        return j10;
    }

    public String toString() {
        return Long.toString(sum());
    }
}
