package com.google.common.reflect;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public interface f extends Map {
    <T> T getInstance(TypeToken<T> typeToken);

    <T> T getInstance(Class<T> cls);

    <T> T putInstance(TypeToken<T> typeToken, T t10);

    <T> T putInstance(Class<T> cls, T t10);
}
