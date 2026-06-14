package com.hyprmx.android.sdk.api.data;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final short f31498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f31499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final short[] f31500d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final short[] f31501e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final short[] f31502f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final short[] f31503g;

    public e(String str, short s10, String str2, short[] daysInWeek, short[] daysInMonth, short[] daysInYear, short[] weeksInMonth, short[] monthsInYear) {
        Intrinsics.checkNotNullParameter(daysInWeek, "daysInWeek");
        Intrinsics.checkNotNullParameter(daysInMonth, "daysInMonth");
        Intrinsics.checkNotNullParameter(daysInYear, "daysInYear");
        Intrinsics.checkNotNullParameter(weeksInMonth, "weeksInMonth");
        Intrinsics.checkNotNullParameter(monthsInYear, "monthsInYear");
        this.f31497a = str;
        this.f31498b = s10;
        this.f31499c = str2;
        this.f31500d = daysInWeek;
        this.f31501e = daysInMonth;
        this.f31502f = daysInYear;
        this.f31503g = monthsInYear;
    }
}
