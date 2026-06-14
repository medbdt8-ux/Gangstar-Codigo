package com.gameloft.ingamebrowser;

/* JADX INFO: loaded from: classes5.dex */
enum Orientation {
    GAME(0),
    LANDSCAPE(1),
    PORTRAIT(2);

    private final int m_value;

    Orientation(int i10) {
        this.m_value = i10;
    }

    public static Orientation fromInt(int i10) {
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? GAME : PORTRAIT : LANDSCAPE : GAME;
    }

    public int toInt() {
        return this.m_value;
    }
}
