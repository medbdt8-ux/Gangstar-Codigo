package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer;

import android.net.Uri;
import androidx.annotation.VisibleForTesting;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.t;
import f3.r;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class b implements com.google.android.exoplayer2.upstream.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f52482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f52483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f52484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public RandomAccessFile f52485d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f52486e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f52487f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f52488g;

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.ProgressiveMediaFileDataSource$open$1", f = "ProgressiveMediaFileDataSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f52489a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ DataSpec f52491c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(DataSpec dataSpec, jc.c<? super a> cVar) {
            super(2, cVar);
            this.f52491c = dataSpec;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super Long> cVar) {
            return ((a) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<m> create(Object obj, jc.c<?> cVar) {
            return b.this.new a(this.f52491c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            File fileC;
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f52489a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                b bVar = b.this;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c cVarA = bVar.a(bVar.f52482a);
                if (cVarA instanceof c.a) {
                    fileC = ((c.a) cVarA).b();
                } else {
                    if (!(cVarA instanceof c.C0644c)) {
                        b.this.f52488g = true;
                        MolocoLogger.error$default(MolocoLogger.INSTANCE, b.this.f52484c, "Failed to download file: " + b.this.f52482a, null, false, 12, null);
                        throw new IOException("Cannot read file: " + b.this.f52482a);
                    }
                    fileC = ((c.C0644c) cVarA).c();
                }
                if (!fileC.exists()) {
                    throw new IOException("Cannot read file, does not exist yet: " + b.this.f52482a);
                }
                b bVar2 = b.this;
                RandomAccessFile randomAccessFile = new RandomAccessFile(fileC, "r");
                randomAccessFile.seek(this.f52491c.f24937g);
                bVar2.a(randomAccessFile);
                b bVar3 = b.this;
                long length = this.f52491c.f24938h;
                if (length == -1) {
                    length = fileC.length() - this.f52491c.f24937g;
                }
                bVar3.f52486e = length;
                if (b.this.f52486e == 0 && b.this.a(cVarA)) {
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, b.this.f52484c, "Streaming error likely detected", null, false, 12, null);
                    b.this.f52488g = true;
                }
                return Boxing.boxLong(b.this.f52486e);
            } catch (IOException e10) {
                MolocoLogger.error$default(MolocoLogger.INSTANCE, b.this.f52484c, "Failed to open file: " + b.this.f52482a, e10, false, 8, null);
                throw e10;
            }
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.b$b, reason: collision with other inner class name */
    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.ProgressiveMediaFileDataSource$streamingStatus$1", f = "ProgressiveMediaFileDataSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0724b extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f52492a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f52494c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0724b(String str, jc.c<? super C0724b> cVar) {
            super(2, cVar);
            this.f52494c = str;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c> cVar) {
            return ((C0724b) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<m> create(Object obj, jc.c<?> cVar) {
            return b.this.new C0724b(this.f52494c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f52492a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return b.this.f52483b.a(this.f52494c);
        }
    }

    public b(@NotNull String url, @NotNull t mediaCacheRepository) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(mediaCacheRepository, "mediaCacheRepository");
        this.f52482a = url;
        this.f52483b = mediaCacheRepository;
        this.f52484c = "ProgressiveMediaFileDataSource";
    }

    @VisibleForTesting
    public static /* synthetic */ void c() {
    }

    @Override // com.google.android.exoplayer2.upstream.c
    public void addTransferListener(@NotNull r transferListener) {
        Intrinsics.checkNotNullParameter(transferListener, "transferListener");
        MolocoLogger.info$default(MolocoLogger.INSTANCE, this.f52484c, "addTransferListener", null, false, 12, null);
    }

    @Override // com.google.android.exoplayer2.upstream.c
    public void close() {
        try {
            RandomAccessFile randomAccessFile = this.f52485d;
            if (randomAccessFile != null) {
                randomAccessFile.close();
            }
        } finally {
            this.f52485d = null;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.c
    public /* bridge */ /* synthetic */ Map getResponseHeaders() {
        return super.getResponseHeaders();
    }

    @Override // com.google.android.exoplayer2.upstream.c
    @Nullable
    public Uri getUri() {
        return Uri.parse(this.f52482a);
    }

    @Override // com.google.android.exoplayer2.upstream.c
    public long open(@NotNull DataSpec dataSpec) {
        Intrinsics.checkNotNullParameter(dataSpec, "dataSpec");
        return ((Number) BuildersKt__BuildersKt.runBlocking$default(null, new a(dataSpec, null), 1, null)).longValue();
    }

    @Override // com.google.android.exoplayer2.upstream.c, f3.d
    public int read(@NotNull byte[] buffer, int i10, int i11) {
        IOException iOException;
        int i12;
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        try {
            if (i11 == 0) {
                MolocoLogger.info$default(MolocoLogger.INSTANCE, this.f52484c, "Read length is 0", null, false, 12, null);
                return 0;
            }
            if (this.f52486e == 0 && (a(this.f52482a) instanceof c.a)) {
                MolocoLogger.info$default(MolocoLogger.INSTANCE, this.f52484c, "Media stream is complete", null, false, 12, null);
                return -1;
            }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c cVarA = a(this.f52482a);
            if (cVarA instanceof c.b) {
                MolocoLogger.error$default(MolocoLogger.INSTANCE, this.f52484c, "Streaming failed: " + this.f52482a, null, false, 12, null);
                this.f52488g = true;
                return 0;
            }
            if (cVarA instanceof c.a) {
                RandomAccessFile randomAccessFile = this.f52485d;
                i = randomAccessFile != null ? randomAccessFile.read(buffer, i10, i11) : 0;
                if (i <= 0) {
                    return i;
                }
                this.f52487f = true;
                this.f52486e -= (long) i;
                return i;
            }
            loop0: while (true) {
                i12 = 0;
                while (i12 <= 0) {
                    try {
                        if (!(a(this.f52482a) instanceof c.C0644c)) {
                            break loop0;
                        }
                        RandomAccessFile randomAccessFile2 = this.f52485d;
                        if (randomAccessFile2 != null) {
                            i12 = randomAccessFile2.read(buffer, i10, i11);
                        }
                    } catch (IOException e10) {
                        iOException = e10;
                        i = i12;
                        MolocoLogger.error$default(MolocoLogger.INSTANCE, this.f52484c, "Waiting for more data", iOException, false, 8, null);
                        return i;
                    }
                }
            }
            if (i12 <= 0) {
                return i12;
            }
            this.f52487f = true;
            this.f52486e -= (long) i12;
            return i12;
        } catch (IOException e11) {
            iOException = e11;
        }
    }

    @Nullable
    public final RandomAccessFile b() {
        return this.f52485d;
    }

    public final void a(@Nullable RandomAccessFile randomAccessFile) {
        this.f52485d = randomAccessFile;
    }

    public final boolean a() {
        return this.f52488g;
    }

    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c a(String str) {
        return (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c) BuildersKt__BuildersKt.runBlocking$default(null, new C0724b(str, null), 1, null);
    }

    public final boolean a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c cVar) {
        return this.f52487f && (cVar instanceof c.C0644c) && Intrinsics.areEqual(((c.C0644c) cVar).d(), com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.d.a());
    }
}
