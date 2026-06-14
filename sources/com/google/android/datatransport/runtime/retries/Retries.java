package com.google.android.datatransport.runtime.retries;

import c2.a;
import c2.b;

/* JADX INFO: loaded from: classes5.dex */
public final class Retries {
    public static <TInput, TResult, TException extends Throwable> TResult retry(int i10, TInput tinput, a aVar, b bVar) throws Throwable {
        TResult tresult;
        if (i10 < 1) {
            return (TResult) aVar.apply(tinput);
        }
        do {
            tresult = (TResult) aVar.apply(tinput);
            tinput = (TInput) bVar.shouldRetry(tinput, tresult);
            if (tinput == null) {
                break;
            }
            i10--;
        } while (i10 >= 1);
        return tresult;
    }
}
