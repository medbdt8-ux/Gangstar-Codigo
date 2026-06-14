package com.tapjoy.internal;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public final class i0 extends Number {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f53344a;

    public i0(String str) {
        this.f53344a = str;
    }

    @Override // java.lang.Number
    public final double doubleValue() {
        return Double.parseDouble(this.f53344a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return number instanceof Integer ? intValue() == number.intValue() : number instanceof Long ? longValue() == number.longValue() : number instanceof Float ? Float.parseFloat(this.f53344a) == number.floatValue() : number instanceof Double ? Double.parseDouble(this.f53344a) == number.doubleValue() : this.f53344a.equals(number.toString());
    }

    @Override // java.lang.Number
    public final float floatValue() {
        return Float.parseFloat(this.f53344a);
    }

    @Override // java.lang.Number
    public final int intValue() {
        try {
            try {
                return Integer.parseInt(this.f53344a);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(this.f53344a);
            }
        } catch (NumberFormatException unused2) {
            return new BigInteger(this.f53344a).intValue();
        }
    }

    @Override // java.lang.Number
    public final long longValue() {
        try {
            return Long.parseLong(this.f53344a);
        } catch (NumberFormatException unused) {
            return new BigInteger(this.f53344a).longValue();
        }
    }

    public final String toString() {
        return this.f53344a;
    }
}
