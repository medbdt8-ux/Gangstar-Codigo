package com.bumptech.glide;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.engine.i;
import com.bumptech.glide.load.resource.bitmap.HardwareConfigState;
import com.bumptech.glide.load.resource.bitmap.p;
import com.bumptech.glide.manager.r;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import v.d;

/* JADX INFO: loaded from: classes.dex */
public class Glide implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static volatile Glide f10374m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static volatile boolean f10375n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f10376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t.d f10377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final u.b f10378c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f10379e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final t.b f10380f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final r f10381g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.bumptech.glide.manager.d f10382h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final a f10384j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private v.b f10386l;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f10383i = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private MemoryCategory f10385k = MemoryCategory.NORMAL;

    public interface a {
        @NonNull
        RequestOptions build();
    }

    Glide(Context context, i iVar, u.b bVar, t.d dVar, t.b bVar2, r rVar, com.bumptech.glide.manager.d dVar2, int i10, a aVar, Map map, List list, List list2, e0.a aVar2, c cVar) {
        this.f10376a = iVar;
        this.f10377b = dVar;
        this.f10380f = bVar2;
        this.f10378c = bVar;
        this.f10381g = rVar;
        this.f10382h = dVar2;
        this.f10384j = aVar;
        this.f10379e = new b(context, bVar2, e.d(this, list2, aVar2), new g0.g(), aVar, map, list, iVar, cVar, i10);
    }

    static void a(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        if (f10375n) {
            throw new IllegalStateException("Glide has been called recursively, this is probably an internal library error!");
        }
        f10375n = true;
        try {
            f(context, generatedAppGlideModule);
        } finally {
            f10375n = false;
        }
    }

    private static GeneratedAppGlideModule b(Context context) {
        try {
            return (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext());
        } catch (ClassNotFoundException unused) {
            if (Log.isLoggable("Glide", 5)) {
                Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
            }
            return null;
        } catch (IllegalAccessException e10) {
            j(e10);
            return null;
        } catch (InstantiationException e11) {
            j(e11);
            return null;
        } catch (NoSuchMethodException e12) {
            j(e12);
            return null;
        } catch (InvocationTargetException e13) {
            j(e13);
            return null;
        }
    }

    private static r e(Context context) {
        Preconditions.checkNotNull(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return get(context).getRequestManagerRetriever();
    }

    @VisibleForTesting
    public static void enableHardwareBitmaps() {
        HardwareConfigState.getInstance().unblockHardwareBitmaps();
    }

    private static void f(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        g(context, new com.bumptech.glide.a(), generatedAppGlideModule);
    }

    private static void g(Context context, com.bumptech.glide.a aVar, GeneratedAppGlideModule generatedAppGlideModule) {
        Context applicationContext = context.getApplicationContext();
        List<e0.c> listEmptyList = Collections.emptyList();
        if (generatedAppGlideModule == null || generatedAppGlideModule.isManifestParsingEnabled()) {
            listEmptyList = new e0.e(applicationContext).parse();
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.a().isEmpty()) {
            generatedAppGlideModule.a();
            Iterator<e0.c> it = listEmptyList.iterator();
            if (it.hasNext()) {
                coil.intercept.a.a(it.next());
                throw null;
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator<e0.c> it2 = listEmptyList.iterator();
            if (it2.hasNext()) {
                coil.intercept.a.a(it2.next());
                new StringBuilder().append("Discovered GlideModule from manifest: ");
                throw null;
            }
        }
        aVar.b(generatedAppGlideModule != null ? generatedAppGlideModule.b() : null);
        Iterator<e0.c> it3 = listEmptyList.iterator();
        if (it3.hasNext()) {
            coil.intercept.a.a(it3.next());
            throw null;
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.applyOptions(applicationContext, aVar);
        }
        Glide glideA = aVar.a(applicationContext, listEmptyList, generatedAppGlideModule);
        applicationContext.registerComponentCallbacks(glideA);
        f10374m = glideA;
    }

    @NonNull
    public static Glide get(@NonNull Context context) {
        if (f10374m == null) {
            GeneratedAppGlideModule generatedAppGlideModuleB = b(context.getApplicationContext());
            synchronized (Glide.class) {
                try {
                    if (f10374m == null) {
                        a(context, generatedAppGlideModuleB);
                    }
                } finally {
                }
            }
        }
        return f10374m;
    }

    @Nullable
    public static File getPhotoCacheDir(@NonNull Context context) {
        return getPhotoCacheDir(context, "image_manager_disk_cache");
    }

    @VisibleForTesting
    @Deprecated
    public static synchronized void init(Glide glide) {
        try {
            if (f10374m != null) {
                tearDown();
            }
            f10374m = glide;
        } catch (Throwable th) {
            throw th;
        }
    }

    private static void j(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    @VisibleForTesting
    public static void tearDown() {
        synchronized (Glide.class) {
            try {
                if (f10374m != null) {
                    f10374m.getContext().getApplicationContext().unregisterComponentCallbacks(f10374m);
                    f10374m.f10376a.shutdown();
                }
                f10374m = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NonNull
    public static g with(@NonNull Context context) {
        return e(context).get(context);
    }

    com.bumptech.glide.manager.d c() {
        return this.f10382h;
    }

    public void clearDiskCache() {
        Util.assertBackgroundThread();
        this.f10376a.clearDiskCache();
    }

    public void clearMemory() {
        Util.assertMainThread();
        this.f10378c.clearMemory();
        this.f10377b.clearMemory();
        this.f10380f.clearMemory();
    }

    b d() {
        return this.f10379e;
    }

    @NonNull
    public t.b getArrayPool() {
        return this.f10380f;
    }

    @NonNull
    public t.d getBitmapPool() {
        return this.f10377b;
    }

    @NonNull
    public Context getContext() {
        return this.f10379e.getBaseContext();
    }

    @NonNull
    public Registry getRegistry() {
        return this.f10379e.getRegistry();
    }

    @NonNull
    public r getRequestManagerRetriever() {
        return this.f10381g;
    }

    void h(g gVar) {
        synchronized (this.f10383i) {
            try {
                if (this.f10383i.contains(gVar)) {
                    throw new IllegalStateException("Cannot register already registered manager");
                }
                this.f10383i.add(gVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean i(g0.i iVar) {
        synchronized (this.f10383i) {
            try {
                Iterator it = this.f10383i.iterator();
                while (it.hasNext()) {
                    if (((g) it.next()).f(iVar)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void k(g gVar) {
        synchronized (this.f10383i) {
            try {
                if (!this.f10383i.contains(gVar)) {
                    throw new IllegalStateException("Cannot unregister not yet registered manager");
                }
                this.f10383i.remove(gVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        clearMemory();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i10) {
        trimMemory(i10);
    }

    public synchronized void preFillBitmapPool(@NonNull d.a... aVarArr) {
        try {
            if (this.f10386l == null) {
                this.f10386l = new v.b(this.f10378c, this.f10377b, (DecodeFormat) this.f10384j.build().getOptions().get(p.f11020f));
            }
            this.f10386l.preFill(aVarArr);
        } catch (Throwable th) {
            throw th;
        }
    }

    @NonNull
    public MemoryCategory setMemoryCategory(@NonNull MemoryCategory memoryCategory) {
        Util.assertMainThread();
        this.f10378c.setSizeMultiplier(memoryCategory.getMultiplier());
        this.f10377b.setSizeMultiplier(memoryCategory.getMultiplier());
        MemoryCategory memoryCategory2 = this.f10385k;
        this.f10385k = memoryCategory;
        return memoryCategory2;
    }

    public void trimMemory(int i10) {
        Util.assertMainThread();
        synchronized (this.f10383i) {
            try {
                Iterator it = this.f10383i.iterator();
                while (it.hasNext()) {
                    ((g) it.next()).onTrimMemory(i10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f10378c.trimMemory(i10);
        this.f10377b.trimMemory(i10);
        this.f10380f.trimMemory(i10);
    }

    @Nullable
    public static File getPhotoCacheDir(@NonNull Context context, @NonNull String str) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            if (Log.isLoggable("Glide", 6)) {
                Log.e("Glide", "default disk cache dir is null");
            }
            return null;
        }
        File file = new File(cacheDir, str);
        if (file.isDirectory() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    @NonNull
    @Deprecated
    public static g with(@NonNull Activity activity) {
        return e(activity).get(activity);
    }

    @NonNull
    public static g with(@NonNull FragmentActivity fragmentActivity) {
        return e(fragmentActivity).get(fragmentActivity);
    }

    @NonNull
    public static g with(@NonNull Fragment fragment) {
        return e(fragment.getContext()).get(fragment);
    }

    @VisibleForTesting
    public static void init(@NonNull Context context, @NonNull com.bumptech.glide.a aVar) {
        GeneratedAppGlideModule generatedAppGlideModuleB = b(context);
        synchronized (Glide.class) {
            try {
                if (f10374m != null) {
                    tearDown();
                }
                g(context, aVar, generatedAppGlideModuleB);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NonNull
    @Deprecated
    public static g with(@NonNull android.app.Fragment fragment) {
        return e(fragment.getActivity()).get(fragment);
    }

    @NonNull
    public static g with(@NonNull View view) {
        return e(view.getContext()).get(view);
    }
}
