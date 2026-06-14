package com.koushikdutta.quack;

/* JADX INFO: loaded from: classes7.dex */
public interface QuackReadonlyObject extends QuackObject {
    default boolean set(int i10, Object obj) {
        return set(Integer.valueOf(i10), obj);
    }

    @Override // com.koushikdutta.quack.QuackObject
    default boolean set(Object obj, Object obj2) {
        throw new UnsupportedOperationException("can not set property on a JavaObject");
    }

    default boolean set(String str, Object obj) {
        return set((Object) str, obj);
    }
}
