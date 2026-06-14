package io.didomi.sdk;

import android.content.SharedPreferences;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import io.didomi.sdk.models.CurrentUserStatus;
import io.didomi.sdk.models.LoadUserStatusResult;
import io.didomi.sdk.te;
import io.didomi.sdk.user.model.UserAuth;
import io.didomi.sdk.user.model.UserAuthParams;
import io.didomi.sdk.user.sync.model.BatchResponseItem;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class u9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final n0 f67980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final ja f67981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final b1 f67982c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final rk f67983d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final g1 f67984e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final ll f67985f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final wk f67986g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final il f67987h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private final y9 f67988i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private final r1 f67989j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    private final pl f67990k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    private final SharedPreferences f67991l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    private final CoroutineDispatcher f67992m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    private final CoroutineDispatcher f67993n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67994o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67995p;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f67996a = new a("NEW_USER", 0);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f67997b = new a("TOKEN_EXPIRED", 1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f67998c = new a("SUCCESS", 2);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f67999d = new a("ERROR", 3);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ a[] f68000e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ kc.a f68001f;

        /* JADX INFO: renamed from: io.didomi.sdk.u9$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0925a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f68002a;

            static {
                int[] iArr = new int[a.values().length];
                try {
                    iArr[a.f67996a.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[a.f67997b.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[a.f67998c.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[a.f67999d.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f68002a = iArr;
            }
        }

        static {
            a[] aVarArrA = a();
            f68000e = aVarArrA;
            f68001f = EnumEntriesKt.enumEntries(aVarArrA);
        }

        private a(String str, int i10) {
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{f67996a, f67997b, f67998c, f67999d};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f68000e.clone();
        }

        @NotNull
        public final LoadUserStatusResult.Status b(boolean z10) {
            int i10 = C0925a.f68002a[ordinal()];
            if (i10 == 1) {
                return LoadUserStatusResult.Status.NewUser;
            }
            if (i10 == 2) {
                return a(z10);
            }
            if (i10 == 3) {
                return LoadUserStatusResult.Status.Synced;
            }
            if (i10 == 4) {
                return a(z10);
            }
            throw new NoWhenBranchMatchedException();
        }

        private final LoadUserStatusResult.Status a(boolean z10) {
            return z10 ? LoadUserStatusResult.Status.Cached : LoadUserStatusResult.Status.Invalid;
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f68003a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f68004b;

        static {
            int[] iArr = new int[BatchResponseItem.a.values().length];
            try {
                iArr[BatchResponseItem.a.f68128c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BatchResponseItem.a.f68129d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BatchResponseItem.a.f68130e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[BatchResponseItem.a.f68131f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f68003a = iArr;
            int[] iArr2 = new int[te.a.values().length];
            try {
                iArr2[te.a.f67864b.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[te.a.f67865c.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[te.a.f67868f.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            f68004b = iArr2;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.didomi.sdk.user.sync.MultiUserSyncManager", f = "MultiUserSyncManager.kt", i = {0, 0, 0}, l = {284}, m = "completeResults", n = {"this", "callback", "results"}, s = {"L$0", "L$1", "L$2"})
    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f68005a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f68006b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f68007c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f68008d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f68010f;

        c(jc.c<? super c> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f68008d = obj;
            this.f68010f |= Integer.MIN_VALUE;
            return u9.this.a(null, null, null, null, null, false, this);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.didomi.sdk.user.sync.MultiUserSyncManager$completeResults$2", f = "MultiUserSyncManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f68011a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ oc.l f68012b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ LoadUserStatusResult[] f68013c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(oc.l lVar, LoadUserStatusResult[] loadUserStatusResultArr, jc.c<? super d> cVar) {
            super(2, cVar);
            this.f68012b = lVar;
            this.f68013c = loadUserStatusResultArr;
        }

        @Override // oc.p
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((d) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return new d(this.f68012b, this.f68013c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f68011a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.f68012b.invoke(this.f68013c);
            return kotlin.m.f77947a;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.didomi.sdk.user.sync.MultiUserSyncManager", f = "MultiUserSyncManager.kt", i = {0, 0, 0, 0}, l = {203}, m = "handleSyncResponseSuccess", n = {"this", "params", "user", "consentHasChanged"}, s = {"L$0", "L$1", "L$2", "Z$0"})
    static final class e extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f68014a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f68015b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f68016c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f68017d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f68018e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f68020g;

        e(jc.c<? super e> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f68018e = obj;
            this.f68020g |= Integer.MIN_VALUE;
            return u9.this.a((w9) null, (DidomiUserParameters) null, (BatchResponseItem) null, this);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.didomi.sdk.user.sync.MultiUserSyncManager$loadUserStatuses$1", f = "MultiUserSyncManager.kt", i = {}, l = {93}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f68021a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DidomiUserParameters[] f68023c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ oc.l f68024d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(DidomiUserParameters[] didomiUserParametersArr, oc.l lVar, jc.c<? super f> cVar) {
            super(2, cVar);
            this.f68023c = didomiUserParametersArr;
            this.f68024d = lVar;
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
            return u9.this.new f(this.f68023c, this.f68024d, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f68021a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                u9 u9Var = u9.this;
                DidomiUserParameters[] didomiUserParametersArr = this.f68023c;
                oc.l lVar = this.f68024d;
                LoadUserStatusResult.Error error = LoadUserStatusResult.Error.MultiStorageDisabled;
                this.f68021a = 1;
                if (u9.a(u9Var, didomiUserParametersArr, lVar, null, error, null, false, this, 16, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return kotlin.m.f77947a;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.didomi.sdk.user.sync.MultiUserSyncManager$loadUserStatuses$2", f = "MultiUserSyncManager.kt", i = {}, l = {ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE}, m = "invokeSuspend", n = {}, s = {})
    static final class g extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f68025a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DidomiUserParameters[] f68027c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ oc.l f68028d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(DidomiUserParameters[] didomiUserParametersArr, oc.l lVar, jc.c<? super g> cVar) {
            super(2, cVar);
            this.f68027c = didomiUserParametersArr;
            this.f68028d = lVar;
        }

        @Override // oc.p
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((g) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return u9.this.new g(this.f68027c, this.f68028d, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f68025a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                u9 u9Var = u9.this;
                DidomiUserParameters[] didomiUserParametersArr = this.f68027c;
                oc.l lVar = this.f68028d;
                LoadUserStatusResult.Error error = LoadUserStatusResult.Error.SyncDisabled;
                this.f68025a = 1;
                if (u9.a(u9Var, didomiUserParametersArr, lVar, null, error, null, false, this, 16, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return kotlin.m.f77947a;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.didomi.sdk.user.sync.MultiUserSyncManager$loadUserStatuses$3", f = "MultiUserSyncManager.kt", i = {0, 2, 2, 2, 5, 6}, l = {Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, 128, 138, 143, 148, 152, 154, 164}, m = "invokeSuspend", n = {"params", "params", "destination$iv$iv", "item", "resultsMap", "resultsMap"}, s = {"L$0", "L$0", "L$3", "L$5", "L$0", "L$0"})
    static final class h extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f68029a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f68030b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f68031c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f68032d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f68033e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f68034f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f68035g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ DidomiUserParameters[] f68037i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ oc.l f68038j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(DidomiUserParameters[] didomiUserParametersArr, oc.l lVar, jc.c<? super h> cVar) {
            super(2, cVar);
            this.f68037i = didomiUserParametersArr;
            this.f68038j = lVar;
        }

        @Override // oc.p
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((h) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return u9.this.new h(this.f68037i, this.f68038j, cVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x00c5, code lost:
        
            if (io.didomi.sdk.u9.a(r0, r3, r4, null, r5, null, false, r16, 16, null) == r12) goto L85;
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x0187, code lost:
        
            if (io.didomi.sdk.u9.a(r1, r0, r3, r4, null, null, false, r16, 56, null) == r12) goto L85;
         */
        /* JADX WARN: Code restructure failed: missing block: B:71:0x01c9, code lost:
        
            if (r3 == r12) goto L85;
         */
        /* JADX WARN: Code restructure failed: missing block: B:79:0x0210, code lost:
        
            if (io.didomi.sdk.u9.a(r1, r0, r3, r4, null, r6, false, r16, 40, null) != r12) goto L81;
         */
        /* JADX WARN: Code restructure failed: missing block: B:84:0x023f, code lost:
        
            if (io.didomi.sdk.u9.a(r1, r0, r3, null, r5, null, false, r16, 48, null) != r12) goto L86;
         */
        /* JADX WARN: Code restructure failed: missing block: B:90:0x0142, code lost:
        
            r0 = null;
         */
        /* JADX WARN: Removed duplicated region for block: B:23:0x008f  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x00cc  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00f8 A[Catch: f0 -> 0x0057, TryCatch #0 {f0 -> 0x0057, blocks: (B:12:0x0050, B:45:0x0134, B:47:0x0138, B:32:0x00f2, B:34:0x00f8, B:36:0x0102, B:42:0x011d, B:39:0x0117, B:51:0x0148, B:53:0x014c, B:56:0x0154, B:50:0x0144, B:29:0x00d5, B:31:0x00e1), top: B:88:0x000a }] */
        /* JADX WARN: Removed duplicated region for block: B:47:0x0138 A[Catch: f0 -> 0x0057, TryCatch #0 {f0 -> 0x0057, blocks: (B:12:0x0050, B:45:0x0134, B:47:0x0138, B:32:0x00f2, B:34:0x00f8, B:36:0x0102, B:42:0x011d, B:39:0x0117, B:51:0x0148, B:53:0x014c, B:56:0x0154, B:50:0x0144, B:29:0x00d5, B:31:0x00e1), top: B:88:0x000a }] */
        /* JADX WARN: Removed duplicated region for block: B:48:0x0141  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x0144 A[Catch: f0 -> 0x0057, TryCatch #0 {f0 -> 0x0057, blocks: (B:12:0x0050, B:45:0x0134, B:47:0x0138, B:32:0x00f2, B:34:0x00f8, B:36:0x0102, B:42:0x011d, B:39:0x0117, B:51:0x0148, B:53:0x014c, B:56:0x0154, B:50:0x0144, B:29:0x00d5, B:31:0x00e1), top: B:88:0x000a }] */
        /* JADX WARN: Removed duplicated region for block: B:51:0x0148 A[Catch: f0 -> 0x0057, TryCatch #0 {f0 -> 0x0057, blocks: (B:12:0x0050, B:45:0x0134, B:47:0x0138, B:32:0x00f2, B:34:0x00f8, B:36:0x0102, B:42:0x011d, B:39:0x0117, B:51:0x0148, B:53:0x014c, B:56:0x0154, B:50:0x0144, B:29:0x00d5, B:31:0x00e1), top: B:88:0x000a }] */
        /* JADX WARN: Removed duplicated region for block: B:56:0x0154 A[Catch: f0 -> 0x0057, TRY_LEAVE, TryCatch #0 {f0 -> 0x0057, blocks: (B:12:0x0050, B:45:0x0134, B:47:0x0138, B:32:0x00f2, B:34:0x00f8, B:36:0x0102, B:42:0x011d, B:39:0x0117, B:51:0x0148, B:53:0x014c, B:56:0x0154, B:50:0x0144, B:29:0x00d5, B:31:0x00e1), top: B:88:0x000a }] */
        /* JADX WARN: Removed duplicated region for block: B:59:0x0165  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x018e  */
        /* JADX WARN: Removed duplicated region for block: B:70:0x01b8  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x0130 -> B:45:0x0134). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r17) throws io.didomi.sdk.f0 {
            /*
                Method dump skipped, instruction units count: 604
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.u9.h.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static final class i extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f68039a = new i();

        i() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final e9 invoke() {
            return new e9();
        }
    }

    static final class j extends Lambda implements oc.a {
        j() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(u9.this.f67980a.b().h().getUseSyncedTcfCs());
        }
    }

    public u9(@NotNull n0 configurationRepository, @NotNull ja organizationUserRepository, @NotNull b1 consentRepository, @NotNull rk tokenRepository, @NotNull g1 contextHelper, @NotNull ll userStatusRepository, @NotNull wk userAgentRepository, @NotNull il userRepository, @NotNull y9 syncRepository, @NotNull r1 dcsRepository, @NotNull pl userStorageRepository, @NotNull SharedPreferences sharedPreferences, @NotNull CoroutineDispatcher mainDispatcher, @NotNull CoroutineDispatcher ioDispatcher) {
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(organizationUserRepository, "organizationUserRepository");
        Intrinsics.checkNotNullParameter(consentRepository, "consentRepository");
        Intrinsics.checkNotNullParameter(tokenRepository, "tokenRepository");
        Intrinsics.checkNotNullParameter(contextHelper, "contextHelper");
        Intrinsics.checkNotNullParameter(userStatusRepository, "userStatusRepository");
        Intrinsics.checkNotNullParameter(userAgentRepository, "userAgentRepository");
        Intrinsics.checkNotNullParameter(userRepository, "userRepository");
        Intrinsics.checkNotNullParameter(syncRepository, "syncRepository");
        Intrinsics.checkNotNullParameter(dcsRepository, "dcsRepository");
        Intrinsics.checkNotNullParameter(userStorageRepository, "userStorageRepository");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.f67980a = configurationRepository;
        this.f67981b = organizationUserRepository;
        this.f67982c = consentRepository;
        this.f67983d = tokenRepository;
        this.f67984e = contextHelper;
        this.f67985f = userStatusRepository;
        this.f67986g = userAgentRepository;
        this.f67987h = userRepository;
        this.f67988i = syncRepository;
        this.f67989j = dcsRepository;
        this.f67990k = userStorageRepository;
        this.f67991l = sharedPreferences;
        this.f67992m = mainDispatcher;
        this.f67993n = ioDispatcher;
        this.f67994o = kotlin.g.lazy(new j());
        this.f67995p = kotlin.g.lazy(i.f68039a);
    }

    private final boolean c() {
        return ((Boolean) this.f67994o.getValue()).booleanValue();
    }

    private final void d() {
        if (this.f67983d.d()) {
            this.f67982c.h();
        }
    }

    @NotNull
    public final e9 b() {
        return (e9) this.f67995p.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object b(w9 w9Var, DidomiUserParameters didomiUserParameters, BatchResponseItem batchResponseItem, jc.c<? super a> cVar) {
        this.f67981b.a(didomiUserParameters);
        d();
        int i10 = b.f68003a[batchResponseItem.status().ordinal()];
        if (i10 == 1) {
            return a(w9Var, didomiUserParameters, batchResponseItem, cVar);
        }
        if (i10 == 2) {
            Log.d$default("User " + didomiUserParameters.getUserAuth().getId() + " not found", null, 2, null);
            return a.f67996a;
        }
        if (i10 != 3 && i10 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        Log.e$default("Error while loading user " + didomiUserParameters.getUserAuth().getId(), null, 2, null);
        return a.f67999d;
    }

    public final void a(@NotNull DidomiUserParameters[] users, @NotNull oc.l callback) {
        Intrinsics.checkNotNullParameter(users, "users");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!o.b(this.f67980a.b())) {
            Log.e$default("Multi-Storage feature disabled, cannot load user statuses", null, 2, null);
            b().a(BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.f67993n), null, null, new f(users, callback, null), 3, null));
        } else if (!this.f67980a.b().h().getEnabled()) {
            Log.e$default("Sync feature is disabled, cannot load user statuses", null, 2, null);
            b().a(BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.f67993n), null, null, new g(users, callback, null), 3, null));
        } else {
            a();
            b().a(BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.f67993n), null, null, new h(users, callback, null), 3, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(io.didomi.sdk.w9 r9, io.didomi.sdk.DidomiUserParameters r10, io.didomi.sdk.user.sync.model.BatchResponseItem r11, jc.c<? super io.didomi.sdk.u9.a> r12) {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.u9.a(io.didomi.sdk.w9, io.didomi.sdk.DidomiUserParameters, io.didomi.sdk.user.sync.model.BatchResponseItem, jc.c):java.lang.Object");
    }

    public final void a() {
        b().a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final w9 a(DidomiUserParameters[] didomiUserParametersArr) {
        return new w9(this.f67986g.a(), this.f67987h.b(), this.f67984e.f(), this.f67984e.d(), didomiUserParametersArr, this.f67980a.a(), this.f67984e.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(io.didomi.sdk.DidomiUserParameters[] r7, oc.l r8, java.util.Map<java.lang.String, ? extends io.didomi.sdk.u9.a> r9, io.didomi.sdk.models.LoadUserStatusResult.Error r10, java.util.Map<java.lang.String, ? extends io.didomi.sdk.te.a> r11, boolean r12, jc.c<? super kotlin.m> r13) {
        /*
            r6 = this;
            boolean r0 = r13 instanceof io.didomi.sdk.u9.c
            if (r0 == 0) goto L13
            r0 = r13
            io.didomi.sdk.u9$c r0 = (io.didomi.sdk.u9.c) r0
            int r1 = r0.f68010f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f68010f = r1
            goto L18
        L13:
            io.didomi.sdk.u9$c r0 = new io.didomi.sdk.u9$c
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.f68008d
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f68010f
            r3 = 1
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r7 = r0.f68007c
            io.didomi.sdk.models.LoadUserStatusResult[] r7 = (io.didomi.sdk.models.LoadUserStatusResult[]) r7
            java.lang.Object r8 = r0.f68006b
            oc.l r8 = (oc.l) r8
            java.lang.Object r9 = r0.f68005a
            io.didomi.sdk.u9 r9 = (io.didomi.sdk.u9) r9
            kotlin.ResultKt.throwOnFailure(r13)
            goto L80
        L35:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3d:
            kotlin.ResultKt.throwOnFailure(r13)
            if (r12 != 0) goto L47
            io.didomi.sdk.ja r12 = r6.f67981b
            r12.a()
        L47:
            java.util.ArrayList r12 = new java.util.ArrayList
            int r13 = r7.length
            r12.<init>(r13)
            int r13 = r7.length
            r2 = 0
            r4 = r2
        L50:
            if (r4 >= r13) goto L5e
            r5 = r7[r4]
            io.didomi.sdk.models.LoadUserStatusResult r5 = r6.a(r5, r9, r11, r10)
            r12.add(r5)
            int r4 = r4 + 1
            goto L50
        L5e:
            io.didomi.sdk.models.LoadUserStatusResult[] r7 = new io.didomi.sdk.models.LoadUserStatusResult[r2]
            java.lang.Object[] r7 = r12.toArray(r7)
            io.didomi.sdk.models.LoadUserStatusResult[] r7 = (io.didomi.sdk.models.LoadUserStatusResult[]) r7
            io.didomi.sdk.ja r9 = r6.f67981b
            r9.i()
            r6.d()
            io.didomi.sdk.b1 r9 = r6.f67982c
            r0.f68005a = r6
            r0.f68006b = r8
            r0.f68007c = r7
            r0.f68010f = r3
            java.lang.Object r9 = r9.c(r0)
            if (r9 != r1) goto L7f
            return r1
        L7f:
            r9 = r6
        L80:
            io.didomi.sdk.e9 r10 = r9.b()
            r10.b()
            kotlinx.coroutines.CoroutineDispatcher r9 = r9.f67992m
            kotlinx.coroutines.s r0 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r9)
            io.didomi.sdk.u9$d r3 = new io.didomi.sdk.u9$d
            r9 = 0
            r3.<init>(r8, r7, r9)
            r4 = 3
            r5 = 0
            r1 = 0
            r2 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r0, r1, r2, r3, r4, r5)
            kotlin.m r7 = kotlin.m.f77947a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.u9.a(io.didomi.sdk.DidomiUserParameters[], oc.l, java.util.Map, io.didomi.sdk.models.LoadUserStatusResult$Error, java.util.Map, boolean, jc.c):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object a(u9 u9Var, DidomiUserParameters[] didomiUserParametersArr, oc.l lVar, Map map, LoadUserStatusResult.Error error, Map map2, boolean z10, jc.c cVar, int i10, Object obj) {
        return u9Var.a(didomiUserParametersArr, lVar, map, (i10 & 8) != 0 ? null : error, (i10 & 16) != 0 ? null : map2, (i10 & 32) != 0 ? true : z10, cVar);
    }

    private final LoadUserStatusResult a(DidomiUserParameters didomiUserParameters, Map<String, ? extends a> map, Map<String, ? extends te.a> map2, LoadUserStatusResult.Error error) {
        a aVar;
        LoadUserStatusResult.Error error2;
        CurrentUserStatus currentUserStatusA;
        UserAuthParams dcsUserAuth;
        UserAuth userAuth = didomiUserParameters.getUserAuth();
        if (map == null || (aVar = map.get(userAuth.getId())) == null) {
            aVar = a.f67999d;
        }
        te.a aVar2 = map2 != null ? map2.get(userAuth.getId()) : null;
        if (error != null) {
            error2 = error;
        } else {
            if (aVar == a.f67999d) {
                error = LoadUserStatusResult.Error.SyncFailed;
            } else if (aVar2 != null) {
                error = ue.a(aVar2);
            } else {
                error2 = null;
            }
            error2 = error;
        }
        if (this.f67990k.a(this.f67991l, userAuth)) {
            this.f67981b.a(didomiUserParameters);
            d();
            int i10 = aVar2 == null ? -1 : b.f68004b[aVar2.ordinal()];
            if (i10 == 1 || i10 == 2) {
                this.f67989j.h();
            } else if (i10 == 3 && (dcsUserAuth = didomiUserParameters.getDcsUserAuth()) != null) {
                this.f67983d.b(dcsUserAuth);
            }
            currentUserStatusA = ml.a(this.f67985f, this.f67982c);
        } else {
            currentUserStatusA = null;
        }
        String strD = currentUserStatusA != null ? d2.f65521a.d(this.f67983d.a().getLastSyncDate()) : null;
        LoadUserStatusResult.Status statusB = aVar.b(currentUserStatusA != null);
        if (error2 != null) {
            return new LoadUserStatusResult(currentUserStatusA, userAuth, strD, statusB, error2);
        }
        return new LoadUserStatusResult(currentUserStatusA, userAuth, strD, statusB, null);
    }
}
