package com.singular.sdk.internal;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public interface Queue {
    void add(String str) throws IOException;

    String peek() throws IOException;

    void remove() throws IOException;
}
