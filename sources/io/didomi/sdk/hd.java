package io.didomi.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.AssetManager;
import androidx.preference.PreferenceManager;
import com.audiomob.sdk.data.responses.TimeValue;
import io.didomi.sdk.functionalinterfaces.DidomiCallable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class hd implements q0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static final a f65981i = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final p0 f65982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final z7 f65983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final CoroutineDispatcher f65984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65985d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65986e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65987f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65988g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final Object f65989h;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    static final class b extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f65990a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context) {
            super(0);
            this.f65990a = context;
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AssetManager invoke() {
            return this.f65990a.getAssets();
        }
    }

    static final class c extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f65991a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Context context) {
            super(0);
            this.f65991a = context;
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return this.f65991a.getFilesDir().getAbsolutePath();
        }
    }

    static final class d extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f65992a = new d();

        d() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Didomi invoke() {
            return Didomi.Companion.getInstance();
        }
    }

    public static final class e implements c8 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ gd f65993a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f65994b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ hd f65995c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f65996d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f65997e;

        e(gd gdVar, boolean z10, hd hdVar, long j10, long j11) {
            this.f65993a = gdVar;
            this.f65994b = z10;
            this.f65995c = hdVar;
            this.f65996d = j10;
            this.f65997e = j11;
        }

        @Override // io.didomi.sdk.c8
        public void a(@NotNull String response) {
            Intrinsics.checkNotNullParameter(response, "response");
            if (kotlin.text.j.isBlank(response)) {
                return;
            }
            if (this.f65993a.h()) {
                try {
                    new JSONObject(response);
                } catch (JSONException e10) {
                    Log.e("Unable to parse the remote file " + this.f65993a.f() + " as valid JSON", e10);
                    return;
                }
            }
            this.f65993a.a(response);
        }

        @Override // io.didomi.sdk.c8
        public void b(@NotNull String response) {
            Intrinsics.checkNotNullParameter(response, "response");
            Log.e$default("Unable to download the remote file " + this.f65993a.f() + ": " + response, null, 2, null);
            if (this.f65994b) {
                this.f65995c.b(this.f65993a, this.f65996d, this.f65997e);
            }
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.didomi.sdk.remote.RemoteFilesHelper$requestCacheUpdateWhenReady$1$1", f = "RemoteFilesHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f65998a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ gd f65999b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ hd f66000c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f66001d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f66002e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(gd gdVar, hd hdVar, String str, long j10, jc.c<? super f> cVar) {
            super(2, cVar);
            this.f65999b = gdVar;
            this.f66000c = hdVar;
            this.f66001d = str;
            this.f66002e = j10;
        }

        @Override // oc.p
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((f) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return new f(this.f65999b, this.f66000c, this.f66001d, this.f66002e, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f65998a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.f65999b.a(true);
            this.f66000c.a(this.f66001d, this.f65999b, this.f66002e);
            return kotlin.m.f77947a;
        }
    }

    static final class g extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f66003a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Context context) {
            super(0);
            this.f66003a = context;
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SharedPreferences invoke() {
            return PreferenceManager.getDefaultSharedPreferences(this.f66003a);
        }
    }

    public hd(@NotNull Context context, @NotNull p0 connectivityHelper, @NotNull z7 httpRequestHelper, @NotNull CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(connectivityHelper, "connectivityHelper");
        Intrinsics.checkNotNullParameter(httpRequestHelper, "httpRequestHelper");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
        this.f65982a = connectivityHelper;
        this.f65983b = httpRequestHelper;
        this.f65984c = coroutineDispatcher;
        this.f65985d = kotlin.g.lazy(d.f65992a);
        this.f65986e = kotlin.g.lazy(new g(context));
        this.f65987f = kotlin.g.lazy(new b(context));
        this.f65988g = kotlin.g.lazy(new c(context));
        this.f65989h = new Object();
    }

    private String c() {
        return (String) this.f65988g.getValue();
    }

    private SharedPreferences g() {
        return (SharedPreferences) this.f65986e.getValue();
    }

    @NotNull
    public Didomi d() {
        return (Didomi) this.f65985d.getValue();
    }

    public int e() {
        return 5;
    }

    public long f() {
        return 5000L;
    }

    private AssetManager b() {
        return (AssetManager) this.f65987f.getValue();
    }

    public void c(@NotNull String cacheFilePath, @NotNull gd remoteFile) {
        Intrinsics.checkNotNullParameter(cacheFilePath, "cacheFilePath");
        Intrinsics.checkNotNullParameter(remoteFile, "remoteFile");
        if (remoteFile.k() && remoteFile.j()) {
            File fileA = a(cacheFilePath, remoteFile);
            long j10 = 0;
            if (fileA != null && fileA.canRead()) {
                j10 = g().getLong(remoteFile.a(), 0L);
                if ((System.currentTimeMillis() - j10) / ((long) 1000) < remoteFile.b()) {
                    return;
                }
            } else if (fileA != null) {
                Log.e$default("Cache file is not readable (" + cacheFilePath + ")", null, 2, null);
            }
            if (b(remoteFile, cacheFilePath)) {
                a(cacheFilePath, remoteFile, j10);
            } else {
                b(cacheFilePath, remoteFile, j10);
            }
        }
    }

    @Override // io.didomi.sdk.q0
    public void a() {
        synchronized (this.f65989h) {
            this.f65982a.b(this);
            this.f65989h.notify();
            kotlin.m mVar = kotlin.m.f77947a;
        }
    }

    @Nullable
    public String b(@NotNull gd remoteFile) {
        Intrinsics.checkNotNullParameter(remoteFile, "remoteFile");
        String strF = remoteFile.f();
        if (strF != null && !kotlin.text.j.isBlank(strF)) {
            String strA = a(remoteFile);
            if (remoteFile.j()) {
                c(strA, remoteFile);
            } else {
                String strA2 = a(remoteFile, 0L, 0L, false);
                if (strA2 != null) {
                    return strA2;
                }
            }
            String strB = b(strA, remoteFile);
            if (strB != null) {
                return strB;
            }
            AssetManager assetManagerB = b();
            Intrinsics.checkNotNullExpressionValue(assetManagerB, "<get-assetManager>(...)");
            return a(assetManagerB, remoteFile);
        }
        AssetManager assetManagerB2 = b();
        Intrinsics.checkNotNullExpressionValue(assetManagerB2, "<get-assetManager>(...)");
        return a(assetManagerB2, remoteFile);
    }

    @Nullable
    public File a(@NotNull String cacheFilePath, @NotNull gd remoteFile) {
        Intrinsics.checkNotNullParameter(cacheFilePath, "cacheFilePath");
        Intrinsics.checkNotNullParameter(remoteFile, "remoteFile");
        if (remoteFile.j()) {
            File file = new File(cacheFilePath);
            if (file.exists()) {
                return file;
            }
        }
        return null;
    }

    public void a(@NotNull String cacheFilePath, @NotNull gd remoteFile, @NotNull String content) {
        Intrinsics.checkNotNullParameter(cacheFilePath, "cacheFilePath");
        Intrinsics.checkNotNullParameter(remoteFile, "remoteFile");
        Intrinsics.checkNotNullParameter(content, "content");
        if (remoteFile.j()) {
            kotlin.io.b.writeText$default(new File(cacheFilePath), content, null, 2, null);
            SharedPreferences sharedPreferencesG = g();
            Intrinsics.checkNotNullExpressionValue(sharedPreferencesG, "<get-sharedPreferences>(...)");
            SharedPreferences.Editor editorEdit = sharedPreferencesG.edit();
            editorEdit.putLong(remoteFile.a(), System.currentTimeMillis());
            editorEdit.apply();
        }
    }

    @Nullable
    public String b(@NotNull String cacheFilePath, @NotNull gd remoteFile) {
        Intrinsics.checkNotNullParameter(cacheFilePath, "cacheFilePath");
        Intrinsics.checkNotNullParameter(remoteFile, "remoteFile");
        File fileA = a(cacheFilePath, remoteFile);
        if (fileA != null) {
            return kotlin.io.b.readText$default(fileA, null, 1, null);
        }
        return null;
    }

    private long b(gd gdVar, long j10) {
        return gdVar.g() - (System.currentTimeMillis() - j10);
    }

    private void b(final String str, final gd gdVar, final long j10) {
        try {
            d().onReady(new DidomiCallable() { // from class: io.didomi.sdk.no
                @Override // io.didomi.sdk.functionalinterfaces.DidomiCallable
                public final void call() {
                    hd.a(this.f66965a, gdVar, str, j10);
                }
            });
        } catch (Exception e10) {
            Log.e("Error while requesting cache refresh: " + e10.getMessage(), e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(gd gdVar, long j10, long j11) {
        for (int i10 = 0; gdVar.e() == null && i10 < e() && a(gdVar, j11, true); i10++) {
            try {
                Thread.sleep(f());
            } catch (InterruptedException e10) {
                Log.e("Error while waiting to update cache", e10);
            }
            Log.d$default("Retrying to update cache after " + (System.currentTimeMillis() - j11) + TimeValue.UNIT_MILLISECOND, null, 2, null);
            a(gdVar, j10, j11, false);
        }
        String strE = gdVar.e();
        if ((strE == null || kotlin.text.j.isBlank(strE)) && !gdVar.i()) {
            b(a(gdVar), gdVar, j10);
        }
    }

    @Nullable
    public String a(@NotNull AssetManager assetManager, @NotNull gd remoteFile) {
        Intrinsics.checkNotNullParameter(assetManager, "assetManager");
        Intrinsics.checkNotNullParameter(remoteFile, "remoteFile");
        String strD = remoteFile.d();
        if (strD != null && !kotlin.text.j.isBlank(strD)) {
            try {
                InputStream inputStreamOpen = assetManager.open(strD);
                Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
                InputStreamReader inputStreamReader = new InputStreamReader(inputStreamOpen, kotlin.text.c.f78271b);
                try {
                    String text = TextStreamsKt.readText(inputStreamReader);
                    CloseableKt.closeFinally(inputStreamReader, null);
                    return text;
                } finally {
                }
            } catch (IOException e10) {
                Log.e("Unable to read the content of the file assets/" + strD, e10);
                return null;
            }
        } else {
            Log.d$default("No fallback available", null, 2, null);
            return null;
        }
    }

    @Nullable
    public String a(@NotNull gd remoteFile, long j10) {
        Intrinsics.checkNotNullParameter(remoteFile, "remoteFile");
        return a(remoteFile, j10, 0L, remoteFile.m());
    }

    private String a(gd gdVar) {
        return c() + File.separator + gdVar.c();
    }

    private String a(gd gdVar, long j10, long j11, boolean z10) {
        String strF = gdVar.f();
        if (strF != null && !kotlin.text.j.isBlank(strF)) {
            long jCurrentTimeMillis = j11 > 0 ? j11 : System.currentTimeMillis();
            if (!this.f65982a.c()) {
                if (z10) {
                    return a(gdVar, j10, jCurrentTimeMillis);
                }
                return null;
            }
            int iMin = (gdVar.i() || gdVar.g() == 0) ? 30000 : Math.min((int) b(gdVar, jCurrentTimeMillis), 30000);
            if (iMin < 0) {
                return null;
            }
            this.f65983b.a(strF, new e(gdVar, z10, this, j10, jCurrentTimeMillis), iMin, j10);
            String strE = gdVar.e();
            if (strE != null && !kotlin.text.j.isBlank(strE)) {
                return gdVar.e();
            }
        }
        return null;
    }

    private boolean b(gd gdVar, String str) {
        if (gdVar.l()) {
            return true;
        }
        if (gdVar.g() != 0 || gdVar.i()) {
            return a(gdVar, str);
        }
        return false;
    }

    private String a(gd gdVar, long j10, long j11) {
        long jG = gdVar.g();
        long jB = (gdVar.i() || jG <= 0) ? 0L : b(gdVar, j11);
        if (jB >= 0) {
            synchronized (this.f65989h) {
                try {
                    if (!this.f65982a.c()) {
                        try {
                            this.f65982a.a(this);
                            if (jB > 0) {
                                this.f65989h.wait(jB);
                            } else {
                                this.f65989h.wait();
                            }
                        } catch (InterruptedException e10) {
                            e10.printStackTrace();
                            this.f65982a.b(this);
                        }
                    }
                    kotlin.m mVar = kotlin.m.f77947a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        String strA = a(gdVar);
        if (a(gdVar, j11, false)) {
            Log.d$default("Connection retrieved, trying to update cache after " + (System.currentTimeMillis() - j11) + TimeValue.UNIT_MILLISECOND, null, 2, null);
            a(gdVar, j10, j11, jG > System.currentTimeMillis() - j11);
        }
        String strE = gdVar.e();
        if (strE != null && !kotlin.text.j.isBlank(strE)) {
            return gdVar.e();
        }
        if (gdVar.i()) {
            return null;
        }
        b(strA, gdVar, j10);
        return null;
    }

    private boolean a(gd gdVar, String str) {
        return gdVar.j() && a(str, gdVar) == null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, gd gdVar, long j10) {
        String strA = a(gdVar, j10);
        if (strA != null && !kotlin.text.j.isBlank(strA)) {
            try {
                a(str, gdVar, strA);
                return;
            } catch (Exception e10) {
                Log.e("Error while updating cache file " + str, e10);
                return;
            }
        }
        Log.d$default("No remote content to update for " + gdVar.f(), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(hd this$0, gd remoteFile, String cacheFilePath, long j10) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(remoteFile, "$remoteFile");
        Intrinsics.checkNotNullParameter(cacheFilePath, "$cacheFilePath");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this$0.f65984c), null, null, new f(remoteFile, this$0, cacheFilePath, j10, null), 3, null);
    }

    private boolean a(gd gdVar, long j10, boolean z10) {
        return gdVar.i() || b(gdVar, j10) > (z10 ? f() : 0L);
    }
}
