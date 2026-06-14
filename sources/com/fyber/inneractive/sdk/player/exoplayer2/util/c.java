package com.fyber.inneractive.sdk.player.exoplayer2.util;

import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f18034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f18035b;

    public c(File file) {
        this.f18034a = file;
        this.f18035b = new File(file.getPath() + ".bak");
    }

    public final FileInputStream a() {
        if (this.f18035b.exists()) {
            this.f18034a.delete();
            this.f18035b.renameTo(this.f18034a);
        }
        return new FileInputStream(this.f18034a);
    }

    public final b b() throws IOException {
        if (this.f18034a.exists()) {
            if (this.f18035b.exists()) {
                this.f18034a.delete();
            } else if (!this.f18034a.renameTo(this.f18035b)) {
                Log.w("AtomicFile", "Couldn't rename file " + this.f18034a + " to backup file " + this.f18035b);
            }
        }
        try {
            return new b(this.f18034a);
        } catch (FileNotFoundException unused) {
            if (!this.f18034a.getParentFile().mkdirs()) {
                throw new IOException("Couldn't create directory " + this.f18034a);
            }
            try {
                return new b(this.f18034a);
            } catch (FileNotFoundException unused2) {
                throw new IOException("Couldn't create " + this.f18034a);
            }
        }
    }
}
