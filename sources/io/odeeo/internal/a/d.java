package io.odeeo.internal.a;

import android.content.Context;
import android.util.Log;
import io.odeeo.internal.a.c;
import io.odeeo.internal.b.i;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set<String> f70261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.b f70262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c.a f70263c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f70264d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f70265e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c.d f70266f;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f70267a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f70268b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f70269c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ c.InterfaceC0940c f70270e;

        public a(Context context, String str, String str2, c.InterfaceC0940c interfaceC0940c) {
            this.f70267a = context;
            this.f70268b = str;
            this.f70269c = str2;
            this.f70270e = interfaceC0940c;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            try {
                d.this.c(this.f70267a, this.f70268b, this.f70269c);
                this.f70270e.success();
            } catch (io.odeeo.internal.a.b e10) {
                this.f70270e.failure(e10);
            } catch (UnsatisfiedLinkError e11) {
                this.f70270e.failure(e11);
            }
        }
    }

    public class b implements FilenameFilter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f70272a;

        public b(String str) {
            this.f70272a = str;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.startsWith(this.f70272a);
        }
    }

    public d() {
        this(new e(), new io.odeeo.internal.a.a());
    }

    public File b(Context context, String str, String str2) {
        String strMapLibraryName = this.f70262b.mapLibraryName(str);
        if (f.isEmpty(str2)) {
            return new File(a(context), strMapLibraryName);
        }
        return new File(a(context), strMapLibraryName + "." + str2);
    }

    public final void c(Context context, String str, String str2) throws Throwable {
        i iVar;
        if (this.f70261a.contains(str) && !this.f70264d) {
            log("%s already loaded previously!", str);
            return;
        }
        try {
            this.f70262b.loadLibrary(str);
            this.f70261a.add(str);
            log("%s (%s) was loaded normally!", str, str2);
        } catch (UnsatisfiedLinkError e10) {
            log("Loading the library normally failed: %s", Log.getStackTraceString(e10));
            log("%s (%s) was not loaded normally, re-linking...", str, str2);
            File fileB = b(context, str, str2);
            if (!fileB.exists() || this.f70264d) {
                if (this.f70264d) {
                    log("Forcing a re-link of %s (%s)...", str, str2);
                }
                a(context, str, str2);
                this.f70263c.installLibrary(context, this.f70262b.supportedAbis(), this.f70262b.mapLibraryName(str), fileB, this);
            }
            try {
                if (this.f70265e) {
                    try {
                        iVar = new i(fileB);
                        try {
                            List<String> neededDependencies = iVar.parseNeededDependencies();
                            iVar.close();
                            Iterator<String> it = neededDependencies.iterator();
                            while (it.hasNext()) {
                                loadLibrary(context, this.f70262b.unmapLibraryName(it.next()));
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (iVar != null) {
                                iVar.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        iVar = null;
                    }
                }
            } catch (IOException unused) {
            }
            this.f70262b.loadPath(fileB.getAbsolutePath());
            this.f70261a.add(str);
            log("%s (%s) was re-linked!", str, str2);
        }
    }

    public d force() {
        this.f70264d = true;
        return this;
    }

    public void loadLibrary(Context context, String str) {
        loadLibrary(context, str, null, null);
    }

    public d log(c.d dVar) {
        this.f70266f = dVar;
        return this;
    }

    public d recursively() {
        this.f70265e = true;
        return this;
    }

    public d(c.b bVar, c.a aVar) {
        this.f70261a = new HashSet();
        if (bVar == null) {
            throw new IllegalArgumentException("Cannot pass null library loader");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("Cannot pass null library installer");
        }
        this.f70262b = bVar;
        this.f70263c = aVar;
    }

    public File a(Context context) {
        return context.getDir("lib", 0);
    }

    public void loadLibrary(Context context, String str, String str2) {
        loadLibrary(context, str, str2, null);
    }

    public void log(String str, Object... objArr) {
        log(String.format(Locale.US, str, objArr));
    }

    public void a(Context context, String str, String str2) {
        File fileA = a(context);
        File fileB = b(context, str, str2);
        File[] fileArrListFiles = fileA.listFiles(new b(this.f70262b.mapLibraryName(str)));
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (this.f70264d || !file.getAbsolutePath().equals(fileB.getAbsolutePath())) {
                file.delete();
            }
        }
    }

    public void loadLibrary(Context context, String str, c.InterfaceC0940c interfaceC0940c) {
        loadLibrary(context, str, null, interfaceC0940c);
    }

    public void log(String str) {
        c.d dVar = this.f70266f;
        if (dVar != null) {
            dVar.log(str);
        }
    }

    public void loadLibrary(Context context, String str, String str2, c.InterfaceC0940c interfaceC0940c) {
        if (context != null) {
            if (!f.isEmpty(str)) {
                log("Beginning load of %s...", str);
                if (interfaceC0940c == null) {
                    c(context, str, str2);
                    return;
                } else {
                    new Thread(new a(context, str, str2, interfaceC0940c)).start();
                    return;
                }
            }
            throw new IllegalArgumentException("Given library is either null or empty");
        }
        throw new IllegalArgumentException("Given context is null");
    }
}
