package com.gameloft.android.ANMP.GloftGGHM.installer.utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.zip.CRC32;
import java.util.zip.CheckedInputStream;

/* JADX INFO: loaded from: classes5.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CRC32 f20287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CheckedInputStream f20288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f20289c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f20290d = -1;

    public i(String str) {
        this.f20287a = null;
        this.f20288b = null;
        this.f20289c = null;
        try {
            this.f20287a = new CRC32();
            this.f20288b = new CheckedInputStream(new FileInputStream(str), this.f20287a);
            this.f20289c = str;
        } catch (FileNotFoundException unused) {
        }
    }

    private long a() {
        try {
            this.f20287a.reset();
            this.f20288b.skip(2097152L);
            this.f20290d++;
            return this.f20288b.getChecksum().getValue();
        } catch (Exception unused) {
            return -1L;
        }
    }

    public void close() {
        try {
            CheckedInputStream checkedInputStream = this.f20288b;
            if (checkedInputStream != null) {
                checkedInputStream.close();
                this.f20288b = null;
            }
            this.f20287a = null;
        } catch (Exception unused) {
        }
    }

    public String getPath() {
        return this.f20289c;
    }

    public boolean isChecksumOK(long j10) {
        return a() == j10;
    }
}
