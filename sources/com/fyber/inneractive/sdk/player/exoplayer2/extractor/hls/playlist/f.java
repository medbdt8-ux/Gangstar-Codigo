package com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.playlist;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: loaded from: classes5.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BufferedReader f16875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Queue f16876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f16877c;

    public f(LinkedList linkedList, BufferedReader bufferedReader) {
        this.f16876b = linkedList;
        this.f16875a = bufferedReader;
    }

    public final boolean a() throws IOException {
        String strTrim;
        if (this.f16877c != null) {
            return true;
        }
        if (!this.f16876b.isEmpty()) {
            this.f16877c = (String) this.f16876b.poll();
            return true;
        }
        do {
            String line = this.f16875a.readLine();
            this.f16877c = line;
            if (line == null) {
                return false;
            }
            strTrim = line.trim();
            this.f16877c = strTrim;
        } while (strTrim.isEmpty());
        return true;
    }
}
