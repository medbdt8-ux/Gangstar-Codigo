package com.tapjoy;

import java.util.Iterator;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
public final class TJLogLevel {

    @NotNull
    public static final Companion Companion;
    public static final TJLogLevel DEBUG;
    public static final TJLogLevel ERROR;
    public static final TJLogLevel INFO;
    public static final TJLogLevel WARNING;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ TJLogLevel[] f53039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ kc.a f53040c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f53041a;

    public static final class Companion {
        public Companion(kotlin.jvm.internal.l lVar) {
        }

        @NotNull
        public final TJLogLevel valueOf(int i10) {
            Object next;
            Iterator<E> it = TJLogLevel.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((TJLogLevel) next).getLevel() == i10) {
                    break;
                }
            }
            TJLogLevel tJLogLevel = (TJLogLevel) next;
            return tJLogLevel == null ? TJLogLevel.ERROR : tJLogLevel;
        }
    }

    static {
        TJLogLevel tJLogLevel = new TJLogLevel("ERROR", 0, 0);
        ERROR = tJLogLevel;
        TJLogLevel tJLogLevel2 = new TJLogLevel("WARNING", 1, 1);
        WARNING = tJLogLevel2;
        TJLogLevel tJLogLevel3 = new TJLogLevel("INFO", 2, 2);
        INFO = tJLogLevel3;
        TJLogLevel tJLogLevel4 = new TJLogLevel("DEBUG", 3, 3);
        DEBUG = tJLogLevel4;
        TJLogLevel[] tJLogLevelArr = {tJLogLevel, tJLogLevel2, tJLogLevel3, tJLogLevel4};
        f53039b = tJLogLevelArr;
        f53040c = EnumEntriesKt.enumEntries(tJLogLevelArr);
        Companion = new Companion(null);
    }

    public TJLogLevel(String str, int i10, int i11) {
        this.f53041a = i11;
    }

    @NotNull
    public static kc.a getEntries() {
        return f53040c;
    }

    @NotNull
    public static final TJLogLevel valueOf(int i10) {
        return Companion.valueOf(i10);
    }

    public static TJLogLevel[] values() {
        return (TJLogLevel[]) f53039b.clone();
    }

    public final int getLevel() {
        return this.f53041a;
    }

    public final int getValue() {
        return this.f53041a;
    }

    public static TJLogLevel valueOf(String str) {
        return (TJLogLevel) Enum.valueOf(TJLogLevel.class, str);
    }
}
