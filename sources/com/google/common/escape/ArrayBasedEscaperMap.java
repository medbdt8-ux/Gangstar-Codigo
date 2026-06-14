package com.google.common.escape;

import com.google.common.base.Preconditions;
import java.lang.reflect.Array;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class ArrayBasedEscaperMap {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final char[][] f27438b = (char[][]) Array.newInstance((Class<?>) Character.TYPE, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final char[][] f27439a;

    private ArrayBasedEscaperMap(char[][] cArr) {
        this.f27439a = cArr;
    }

    static char[][] a(Map map) {
        Preconditions.checkNotNull(map);
        if (map.isEmpty()) {
            return f27438b;
        }
        char[][] cArr = new char[((Character) Collections.max(map.keySet())).charValue() + 1][];
        for (Character ch : map.keySet()) {
            cArr[ch.charValue()] = ((String) map.get(ch)).toCharArray();
        }
        return cArr;
    }

    public static ArrayBasedEscaperMap create(Map<Character, String> map) {
        return new ArrayBasedEscaperMap(a(map));
    }

    char[][] b() {
        return this.f27439a;
    }
}
