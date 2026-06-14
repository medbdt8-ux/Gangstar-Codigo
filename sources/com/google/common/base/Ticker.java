package com.google.common.base;

/* JADX INFO: loaded from: classes6.dex */
public abstract class Ticker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Ticker f26134a = new a();

    class a extends Ticker {
        a() {
        }

        @Override // com.google.common.base.Ticker
        public long read() {
            return System.nanoTime();
        }
    }

    protected Ticker() {
    }

    public static Ticker systemTicker() {
        return f26134a;
    }

    public abstract long read();
}
