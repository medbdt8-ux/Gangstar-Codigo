package com.google.common.collect;

import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface l extends Map {
    <T> T getInstance(Class<T> cls);

    <T> T putInstance(Class<T> cls, T t10);
}
