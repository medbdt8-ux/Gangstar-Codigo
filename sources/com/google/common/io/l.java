package com.google.common.io;

import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.Reader;
import java.nio.CharBuffer;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes6.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Readable f27826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Reader f27827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CharBuffer f27828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final char[] f27829d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Queue f27830e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final j f27831f;

    class a extends j {
        a() {
        }

        @Override // com.google.common.io.j
        protected void d(String str, String str2) {
            l.this.f27830e.add(str);
        }
    }

    public l(Readable readable) {
        CharBuffer charBufferC = CharStreams.c();
        this.f27828c = charBufferC;
        this.f27829d = charBufferC.array();
        this.f27830e = new ArrayDeque();
        this.f27831f = new a();
        this.f27826a = (Readable) Preconditions.checkNotNull(readable);
        this.f27827b = readable instanceof Reader ? (Reader) readable : null;
    }

    public String readLine() throws IOException {
        int i10;
        while (true) {
            if (this.f27830e.peek() != null) {
                break;
            }
            i.a(this.f27828c);
            Reader reader = this.f27827b;
            if (reader != null) {
                char[] cArr = this.f27829d;
                i10 = reader.read(cArr, 0, cArr.length);
            } else {
                i10 = this.f27826a.read(this.f27828c);
            }
            if (i10 == -1) {
                this.f27831f.b();
                break;
            }
            this.f27831f.a(this.f27829d, 0, i10);
        }
        return (String) this.f27830e.poll();
    }
}
