package io.odeeo.internal.q2;

import java.io.IOException;
import okhttp3.Request;

/* JADX INFO: loaded from: classes10.dex */
public interface b<T> extends Cloneable {
    void cancel();

    b<T> clone();

    void enqueue(d<T> dVar);

    r<T> execute() throws IOException;

    boolean isCanceled();

    boolean isExecuted();

    Request request();
}
