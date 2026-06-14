package io.bidmachine.util.cache;

import com.tapjoy.TJAdUnitConstants;
import io.bidmachine.util.SdkDispatchers;
import io.bidmachine.util.file.FileUtilsKt;
import io.bidmachine.util.log.EmptyLoggerInstance;
import io.bidmachine.util.log.LoggerInstance;
import java.io.File;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.f;
import kotlin.g;
import kotlin.io.b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.m;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class MediaFileMetadataManager {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f64885f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SdkDispatchers f64886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LoggerInstance f64887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f64888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f64889d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f f64890e;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.util.cache.MediaFileMetadataManager$deleteMediaFileMetadata$2, reason: invalid class name */
    @c(c = "io.bidmachine.util.cache.MediaFileMetadataManager$deleteMediaFileMetadata$2", f = "MediaFileMetadataManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements p {
        final /* synthetic */ File $mediaFile;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(File file, jc.c cVar) {
            super(2, cVar);
            this.$mediaFile = file;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return new AnonymousClass2(this.$mediaFile, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            FileUtilsKt.deleteFile(this.$mediaFile);
            return m.f77947a;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super m> cVar) {
            return ((AnonymousClass2) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.util.cache.MediaFileMetadataManager$getMediaFileMetadata$2, reason: invalid class name and case insensitive filesystem */
    @c(c = "io.bidmachine.util.cache.MediaFileMetadataManager$getMediaFileMetadata$2", f = "MediaFileMetadataManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C40222 extends SuspendLambda implements p {
        final /* synthetic */ File $mediaFile;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MediaFileMetadataManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C40222(File file, MediaFileMetadataManager mediaFileMetadataManager, jc.c cVar) {
            super(2, cVar);
            this.$mediaFile = file;
            this.this$0 = mediaFileMetadataManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            C40222 c40222 = new C40222(this.$mediaFile, this.this$0, cVar);
            c40222.L$0 = obj;
            return c40222;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object obj2;
            MediaFileMetadata mediaFileMetadata;
            long length;
            DurationUnit durationUnit;
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!this.$mediaFile.exists()) {
                return null;
            }
            Object obj3 = this.this$0.f64888c;
            MediaFileMetadataManager mediaFileMetadataManager = this.this$0;
            File file = this.$mediaFile;
            synchronized (obj3) {
                try {
                    MediaFileMetadata mediaFileMetadata2 = (MediaFileMetadata) mediaFileMetadataManager.f64889d.get(file.getName());
                    if (mediaFileMetadata2 != null) {
                        return mediaFileMetadata2;
                    }
                    MediaFileMetadata mediaFileMetadataB = mediaFileMetadataManager.b(file);
                    if (mediaFileMetadataB != null) {
                        Map map = mediaFileMetadataManager.f64889d;
                        String name = file.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "mediaFile.name");
                        map.put(name, mediaFileMetadataB);
                        return mediaFileMetadataB;
                    }
                    try {
                        length = file.length();
                        Duration.Companion companion = Duration.f78311b;
                        durationUnit = DurationUnit.f78320c;
                        obj2 = obj3;
                    } catch (Throwable unused) {
                        obj2 = obj3;
                    }
                    try {
                        mediaFileMetadata = new MediaFileMetadata(file, "", length, 0L, DurationKt.toDuration(0, durationUnit), DurationKt.toDuration(0, durationUnit), new Date(file.lastModified()), new Date(file.lastModified()), null);
                    } catch (Throwable unused2) {
                        mediaFileMetadata = null;
                    }
                    if (mediaFileMetadata != null) {
                        try {
                            mediaFileMetadataManager.saveMediaFileMetadata(mediaFileMetadata);
                        } catch (Throwable th) {
                            th = th;
                        }
                    } else {
                        mediaFileMetadata = null;
                    }
                    return mediaFileMetadata;
                } catch (Throwable th2) {
                    th = th2;
                    obj2 = obj3;
                }
                throw th;
            }
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super MediaFileMetadata> cVar) {
            return ((C40222) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.util.cache.MediaFileMetadataManager$saveMediaFileMetadata$2, reason: invalid class name and case insensitive filesystem */
    @c(c = "io.bidmachine.util.cache.MediaFileMetadataManager$saveMediaFileMetadata$2", f = "MediaFileMetadataManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C40232 extends SuspendLambda implements p {
        final /* synthetic */ MediaFileMetadata $mediaFileMetadata;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C40232(MediaFileMetadata mediaFileMetadata, jc.c cVar) {
            super(2, cVar);
            this.$mediaFileMetadata = mediaFileMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            C40232 c40232 = MediaFileMetadataManager.this.new C40232(this.$mediaFileMetadata, cVar);
            c40232.L$0 = obj;
            return c40232;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MediaFileMetadataManager mediaFileMetadataManager = MediaFileMetadataManager.this;
            MediaFileMetadata mediaFileMetadata = this.$mediaFileMetadata;
            try {
                File fileMediaMetadataFile = mediaFileMetadataManager.mediaMetadataFile(mediaFileMetadata.getFile());
                String string = mediaFileMetadataManager.c(mediaFileMetadata).toString(2);
                Intrinsics.checkNotNullExpressionValue(string, "mediaFileMetadata.toJSONObject().toString(2)");
                b.writeText$default(fileMediaMetadataFile, string, null, 2, null);
                m mVar = m.f77947a;
            } catch (Throwable unused) {
            }
            return m.f77947a;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super m> cVar) {
            return ((C40232) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.util.cache.MediaFileMetadataManager$trackUsage$2, reason: invalid class name and case insensitive filesystem */
    @c(c = "io.bidmachine.util.cache.MediaFileMetadataManager$trackUsage$2", f = "MediaFileMetadataManager.kt", i = {}, l = {37}, m = "invokeSuspend", n = {}, s = {})
    static final class C40242 extends SuspendLambda implements p {
        final /* synthetic */ File $mediaFile;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C40242(File file, jc.c cVar) {
            super(2, cVar);
            this.$mediaFile = file;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return MediaFileMetadataManager.this.new C40242(this.$mediaFile, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object mediaFileMetadata;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                LoggerInstance loggerInstance = MediaFileMetadataManager.this.f64887b;
                final File file = this.$mediaFile;
                loggerInstance.d("MediaFileMetadataManager", new oc.a() { // from class: io.bidmachine.util.cache.MediaFileMetadataManager.trackUsage.2.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // oc.a
                    @NotNull
                    public final String invoke() {
                        return "Track usage for " + file.getName();
                    }
                });
                MediaFileMetadataManager mediaFileMetadataManager = MediaFileMetadataManager.this;
                File file2 = this.$mediaFile;
                this.label = 1;
                mediaFileMetadata = mediaFileMetadataManager.getMediaFileMetadata(file2, this);
                if (mediaFileMetadata == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                mediaFileMetadata = obj;
            }
            MediaFileMetadata mediaFileMetadata2 = (MediaFileMetadata) mediaFileMetadata;
            if (mediaFileMetadata2 == null) {
                return null;
            }
            MediaFileMetadataManager.this.saveMediaFileMetadata(mediaFileMetadata2.m8028copy77cDFVw((183 & 1) != 0 ? mediaFileMetadata2.f64877a : null, (183 & 2) != 0 ? mediaFileMetadata2.f64878b : null, (183 & 4) != 0 ? mediaFileMetadata2.f64879c : 0L, (183 & 8) != 0 ? mediaFileMetadata2.f64880d : mediaFileMetadata2.getUsageFrequency() + 1, (183 & 16) != 0 ? mediaFileMetadata2.f64881e : 0L, (183 & 32) != 0 ? mediaFileMetadata2.f64882f : 0L, (183 & 64) != 0 ? mediaFileMetadata2.f64883g : new Date(), (183 & 128) != 0 ? mediaFileMetadata2.f64884h : null));
            return m.f77947a;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super m> cVar) {
            return ((C40242) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MediaFileMetadataManager() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    private final s a() {
        return (s) this.f64890e.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MediaFileMetadata b(File file) {
        try {
            File fileMediaMetadataFile = mediaMetadataFile(file);
            if (fileMediaMetadataFile.exists() && fileMediaMetadataFile.length() != 0) {
                return d(new JSONObject(b.readText$default(fileMediaMetadataFile, null, 1, null)));
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JSONObject c(MediaFileMetadata mediaFileMetadata) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("file", mediaFileMetadata.getFile().getPath());
        jSONObject.put("mime", mediaFileMetadata.getMimeType());
        jSONObject.put(TJAdUnitConstants.String.SIZE, mediaFileMetadata.getSizeBytes());
        jSONObject.put("frequency", mediaFileMetadata.getUsageFrequency());
        jSONObject.put("pingTime", Duration.m8709getInWholeMillisecondsimpl(mediaFileMetadata.m8030getPingTimeUwyO8pc()));
        jSONObject.put("downloadTime", Duration.m8709getInWholeMillisecondsimpl(mediaFileMetadata.m8029getDownloadTimeUwyO8pc()));
        jSONObject.put("lastUsed", mediaFileMetadata.getLastUsedTime().getTime());
        jSONObject.put("createdAt", mediaFileMetadata.getCreatedAt().getTime());
        return jSONObject;
    }

    private final MediaFileMetadata d(JSONObject jSONObject) {
        try {
            File file = new File(jSONObject.getString("file"));
            String string = jSONObject.getString("mime");
            Intrinsics.checkNotNullExpressionValue(string, "getString(KEY_MIME_TYPE)");
            long j10 = jSONObject.getLong(TJAdUnitConstants.String.SIZE);
            long j11 = jSONObject.getLong("frequency");
            Duration.Companion companion = Duration.f78311b;
            long j12 = jSONObject.getLong("pingTime");
            DurationUnit durationUnit = DurationUnit.f78320c;
            return new MediaFileMetadata(file, string, j10, j11, DurationKt.toDuration(j12, durationUnit), DurationKt.toDuration(jSONObject.getLong("downloadTime"), durationUnit), new Date(jSONObject.getLong("lastUsed")), new Date(jSONObject.getLong("createdAt")), null);
        } catch (Throwable unused) {
            return null;
        }
    }

    public final void deleteMediaFileMetadata(@NotNull File mediaFile) {
        Intrinsics.checkNotNullParameter(mediaFile, "mediaFile");
        synchronized (this.f64888c) {
        }
        BuildersKt__Builders_commonKt.launch$default(a(), null, null, new AnonymousClass2(mediaFile, null), 3, null);
    }

    @Nullable
    public final Object getMediaFileMetadata(@NotNull File file, @NotNull jc.c<? super MediaFileMetadata> cVar) {
        return BuildersKt.withContext(this.f64886a.getIo(), new C40222(file, this, null), cVar);
    }

    public final boolean isMediaMetadataFile(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        return Intrinsics.areEqual(b.getExtension(file), "meta");
    }

    @NotNull
    public final File mediaMetadataFile(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        if (isMediaMetadataFile(file)) {
            return file;
        }
        return new File(file.getParentFile(), b.getNameWithoutExtension(file) + ".meta");
    }

    public final void resetMemoryCache() {
        synchronized (this.f64888c) {
            this.f64889d.clear();
            m mVar = m.f77947a;
        }
    }

    public final void saveMediaFileMetadata(@NotNull MediaFileMetadata mediaFileMetadata) {
        Intrinsics.checkNotNullParameter(mediaFileMetadata, "mediaFileMetadata");
        synchronized (this.f64888c) {
            Map map = this.f64889d;
            String name = mediaFileMetadata.getFile().getName();
            Intrinsics.checkNotNullExpressionValue(name, "mediaFileMetadata.file.name");
            map.put(name, mediaFileMetadata);
            m mVar = m.f77947a;
        }
        BuildersKt__Builders_commonKt.launch$default(a(), null, null, new C40232(mediaFileMetadata, null), 3, null);
    }

    @Nullable
    public final Object trackUsage(@NotNull File file, @NotNull jc.c<? super m> cVar) {
        return BuildersKt.withContext(this.f64886a.getIo(), new C40242(file, null), cVar);
    }

    public MediaFileMetadataManager(@NotNull SdkDispatchers dispatchers, @NotNull LoggerInstance logger) {
        Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.f64886a = dispatchers;
        this.f64887b = logger;
        this.f64888c = new Object();
        this.f64889d = new LinkedHashMap();
        this.f64890e = g.lazy(new oc.a() { // from class: io.bidmachine.util.cache.MediaFileMetadataManager$scope$2
            {
                super(0);
            }

            @Override // oc.a
            @NotNull
            public final s invoke() {
                return CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(this.this$0.f64886a.getIo()));
            }
        });
    }

    public /* synthetic */ MediaFileMetadataManager(SdkDispatchers sdkDispatchers, LoggerInstance loggerInstance, int i10, l lVar) {
        this((i10 & 1) != 0 ? SdkDispatchers.f64802g.getDefault() : sdkDispatchers, (i10 & 2) != 0 ? EmptyLoggerInstance.f64943a.getINSTANCE() : loggerInstance);
    }
}
