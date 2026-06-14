package com.unity3d.ads.core.data.datasource;

import com.mbridge.msdk.foundation.download.Command;
import com.unity3d.ads.core.data.model.CacheError;
import com.unity3d.ads.core.data.model.CacheResult;
import com.unity3d.ads.core.data.model.CacheSource;
import com.unity3d.ads.core.data.model.CachedFile;
import com.unity3d.ads.core.domain.CreateFile;
import com.unity3d.ads.core.domain.GetFileExtensionFromUrl;
import com.unity3d.services.core.network.core.HttpClient;
import com.unity3d.services.core.network.model.HttpRequest;
import com.unity3d.services.core.network.model.HttpResponse;
import com.unity3d.services.core.network.model.HttpResponseKt;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.m;
import kotlin.text.j;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.s;
import oc.p;
import okio.Okio;
import okio.d;
import okio.x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class AndroidRemoteCacheDataSource implements CacheDataSource {

    @NotNull
    private final CreateFile createFile;

    @NotNull
    private final GetFileExtensionFromUrl getFileExtensionFromUrl;

    @NotNull
    private final HttpClient httpClient;

    @NotNull
    private final CoroutineDispatcher ioDispatcher;

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.datasource.AndroidRemoteCacheDataSource$getFile$2, reason: invalid class name */
    @c(c = "com.unity3d.ads.core.data.datasource.AndroidRemoteCacheDataSource$getFile$2", f = "AndroidRemoteCacheDataSource.kt", i = {0, 0, 0, 0}, l = {51}, m = "invokeSuspend", n = {"$this$withContext", "file", "etagFile", "fileSizeBefore"}, s = {"L$0", "L$1", "L$2", "J$0"})
    static final class AnonymousClass2 extends SuspendLambda implements p {
        final /* synthetic */ File $cachePath;
        final /* synthetic */ String $fileName;
        final /* synthetic */ Integer $priority;
        final /* synthetic */ String $url;
        long J$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ AndroidRemoteCacheDataSource this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, AndroidRemoteCacheDataSource androidRemoteCacheDataSource, File file, String str2, Integer num, jc.c<? super AnonymousClass2> cVar) {
            super(2, cVar);
            this.$url = str;
            this.this$0 = androidRemoteCacheDataSource;
            this.$cachePath = file;
            this.$fileName = str2;
            this.$priority = num;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$url, this.this$0, this.$cachePath, this.$fileName, this.$priority, cVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws IOException {
            File fileInvoke;
            long length;
            File fileInvoke2;
            Object objExecute;
            String strTrim;
            Object objM8231constructorimpl;
            Object objM8231constructorimpl2;
            d dVarBuffer;
            String str;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                s sVar = (s) this.L$0;
                String str2 = this.$url;
                if (str2 == null || str2.length() == 0) {
                    return new CacheResult.Failure(CacheError.MALFORMED_URL, CacheSource.REMOTE, null, 4, null);
                }
                fileInvoke = this.this$0.createFile.invoke(this.$cachePath, this.$fileName + ".part");
                if (!fileInvoke.exists()) {
                    fileInvoke.createNewFile();
                }
                length = fileInvoke.length();
                fileInvoke2 = this.this$0.createFile.invoke(this.$cachePath, this.$fileName + ".etag");
                File file = fileInvoke2.exists() ? fileInvoke2 : null;
                String text$default = file != null ? kotlin.io.b.readText$default(file, null, 1, null) : null;
                Map mapCreateMapBuilder = o0.createMapBuilder();
                if (length > 0) {
                    mapCreateMapBuilder.put(Command.HTTP_HEADER_RANGE, b0.listOf("bytes=" + length + '-'));
                }
                if (text$default != null) {
                    mapCreateMapBuilder.put("If-Range", b0.listOf('\"' + text$default + '\"'));
                }
                Map mapBuild = o0.build(mapCreateMapBuilder);
                Integer num = this.$priority;
                HttpRequest httpRequest = new HttpRequest(this.$url, null, null, null, mapBuild, null, null, null, null, 0, 0, 0, 0, false, null, null, num != null ? num.intValue() : Integer.MAX_VALUE, 65518, null);
                HttpClient httpClient = this.this$0.httpClient;
                this.L$0 = sVar;
                this.L$1 = fileInvoke;
                this.L$2 = fileInvoke2;
                this.J$0 = length;
                this.label = 1;
                objExecute = httpClient.execute(httpRequest, true, this);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j10 = this.J$0;
                fileInvoke2 = (File) this.L$2;
                fileInvoke = (File) this.L$1;
                ResultKt.throwOnFailure(obj);
                length = j10;
                objExecute = obj;
            }
            HttpResponse httpResponse = (HttpResponse) objExecute;
            if (!HttpResponseKt.isSuccessful(httpResponse)) {
                return new CacheResult.Failure(CacheError.NETWORK_ERROR, CacheSource.REMOTE, new Exception("Request failed with status code " + httpResponse.getStatusCode()));
            }
            List<String> list = httpResponse.getHeaders().get(Command.HTTP_HEADER_ETAG);
            if (list == null || (str = (String) b0.firstOrNull((List) list)) == null || (strTrim = j.trim(str, '\"')) == null) {
                strTrim = "";
            }
            if (strTrim.length() <= 0) {
                strTrim = null;
            }
            if (strTrim != null) {
                kotlin.io.b.writeText$default(fileInvoke2, strTrim, null, 2, null);
            }
            if (length > 0 && httpResponse.getStatusCode() == 200) {
                fileInvoke.delete();
                fileInvoke.createNewFile();
            }
            Object body = httpResponse.getBody();
            InputStream inputStream = body instanceof InputStream ? (InputStream) body : null;
            if (inputStream == null) {
                return new CacheResult.Failure(CacheError.NETWORK_ERROR, CacheSource.REMOTE, new Exception("Response body is not an InputStream"));
            }
            Ref$IntRef ref$IntRef = new Ref$IntRef();
            try {
                Result.a aVar = Result.f77513a;
                try {
                    byte[] bArr = new byte[8192];
                    x xVarAppendingSink = Okio.appendingSink(fileInvoke);
                    try {
                        dVarBuffer = Okio.buffer(xVarAppendingSink);
                    } finally {
                    }
                    while (true) {
                        try {
                            int i11 = inputStream.read(bArr);
                            if (i11 == -1) {
                                break;
                            }
                            dVarBuffer.write(bArr, 0, i11);
                            dVarBuffer.flush();
                            ref$IntRef.element += i11;
                        } finally {
                        }
                    }
                    m mVar = m.f77947a;
                    CloseableKt.closeFinally(dVarBuffer, null);
                    CloseableKt.closeFinally(xVarAppendingSink, null);
                    CloseableKt.closeFinally(inputStream, null);
                    objM8231constructorimpl = Result.m8231constructorimpl(m.f77947a);
                } finally {
                }
            } catch (Throwable th) {
                Result.a aVar2 = Result.f77513a;
                objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(objM8231constructorimpl);
            if (thM8234exceptionOrNullimpl != null) {
                return new CacheResult.Failure(CacheError.NETWORK_ERROR, CacheSource.REMOTE, thM8234exceptionOrNullimpl);
            }
            if (httpResponse.getStatusCode() != 206 ? httpResponse.getContentSize() == -1 ? fileInvoke.length() <= 0 : fileInvoke.length() != httpResponse.getContentSize() : fileInvoke.length() != httpResponse.getContentSize() + length) {
                return new CacheResult.Failure(CacheError.NETWORK_ERROR, CacheSource.REMOTE, null, 4, null);
            }
            File file2 = new File(this.$cachePath, this.$fileName);
            try {
                if (file2.exists() && !file2.delete()) {
                    throw new IllegalStateException("Final file exists and could not be deleted before overwriting");
                }
            } catch (Throwable th2) {
                Result.a aVar3 = Result.f77513a;
                objM8231constructorimpl2 = Result.m8231constructorimpl(ResultKt.createFailure(th2));
            }
            if (!fileInvoke.renameTo(file2)) {
                throw new IllegalStateException("Could not rename temporary file to final file");
            }
            if (fileInvoke2.exists() && !fileInvoke2.delete()) {
                throw new IllegalStateException("Could not delete Etag file after successful download");
            }
            objM8231constructorimpl2 = Result.m8231constructorimpl(m.f77947a);
            Throwable thM8234exceptionOrNullimpl2 = Result.m8234exceptionOrNullimpl(objM8231constructorimpl2);
            if (thM8234exceptionOrNullimpl2 != null) {
                return new CacheResult.Failure(CacheError.FILE_STATE_WRONG, CacheSource.REMOTE, thM8234exceptionOrNullimpl2);
            }
            String str3 = this.$url;
            String str4 = this.$fileName;
            String strInvoke = this.this$0.getFileExtensionFromUrl.invoke(this.$url);
            String str5 = strInvoke == null ? "" : strInvoke;
            long j11 = ref$IntRef.element;
            String protocol = httpResponse.getProtocol();
            Integer num2 = this.$priority;
            return new CacheResult.Success(new CachedFile(str3, str4, file2, str5, j11, protocol, num2 != null ? num2.intValue() : Integer.MAX_VALUE), CacheSource.REMOTE);
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super CacheResult> cVar) {
            return ((AnonymousClass2) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }
    }

    public AndroidRemoteCacheDataSource(@NotNull CoroutineDispatcher ioDispatcher, @NotNull CreateFile createFile, @NotNull GetFileExtensionFromUrl getFileExtensionFromUrl, @NotNull HttpClient httpClient) {
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(createFile, "createFile");
        Intrinsics.checkNotNullParameter(getFileExtensionFromUrl, "getFileExtensionFromUrl");
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        this.ioDispatcher = ioDispatcher;
        this.createFile = createFile;
        this.getFileExtensionFromUrl = getFileExtensionFromUrl;
        this.httpClient = httpClient;
    }

    @Override // com.unity3d.ads.core.data.datasource.CacheDataSource
    @Nullable
    public Object getFile(@NotNull File file, @NotNull String str, @Nullable String str2, @Nullable Integer num, @NotNull jc.c<? super CacheResult> cVar) {
        return BuildersKt.withContext(this.ioDispatcher, new AnonymousClass2(str2, this, file, str, num, null), cVar);
    }
}
