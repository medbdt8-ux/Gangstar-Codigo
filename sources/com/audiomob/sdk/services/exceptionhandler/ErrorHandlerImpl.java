package com.audiomob.sdk.services.exceptionhandler;

import com.audiomob.sdk.data.network.Resource;
import com.audiomob.sdk.interfaces.utility.IAMDebug;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.m;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class ErrorHandlerImpl implements ErrorHandler {

    @NotNull
    private final Set<AudiomobError> _uniqueErrors;

    @NotNull
    private final IAMDebug debug;

    @NotNull
    private final ErrorReporter errorReporter;

    @NotNull
    private final CoroutineDispatcher ioDispatcher;

    @NotNull
    private final CoroutineDispatcher mainDispatcher;

    @NotNull
    private final s scope;

    /* JADX INFO: renamed from: com.audiomob.sdk.services.exceptionhandler.ErrorHandlerImpl$recordError$1, reason: invalid class name */
    @c(c = "com.audiomob.sdk.services.exceptionhandler.ErrorHandlerImpl$recordError$1", f = "ErrorHandler.kt", i = {}, l = {148}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements p {
        final /* synthetic */ String $adRequestId;
        final /* synthetic */ Object $audiomobError;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Object obj, String str, jc.c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.$audiomobError = obj;
            this.$adRequestId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return ErrorHandlerImpl.this.new AnonymousClass1(this.$audiomobError, this.$adRequestId, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineDispatcher coroutineDispatcher = ErrorHandlerImpl.this.ioDispatcher;
                    ErrorHandlerImpl$recordError$1$result$1 errorHandlerImpl$recordError$1$result$1 = new ErrorHandlerImpl$recordError$1$result$1(ErrorHandlerImpl.this, this.$audiomobError, this.$adRequestId, null);
                    this.label = 1;
                    obj = BuildersKt.withContext(coroutineDispatcher, errorHandlerImpl$recordError$1$result$1, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Resource resource = (Resource) obj;
                if (resource instanceof Resource.Failed) {
                    ErrorHandlerImpl.this.debug.log("Failed to report Error: " + ((Resource.Failed) resource).getMessage());
                } else if (resource instanceof Resource.Success) {
                    ErrorHandlerImpl.this.debug.log("Error successfully reported: " + ((Resource.Success) resource).getValue());
                } else {
                    ErrorHandlerImpl.this.debug.log("Error reporting failed");
                }
            } catch (Exception e10) {
                ErrorHandlerImpl.this.debug.log("Exception while reporting error: " + e10.getMessage());
            }
            return m.f77947a;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super m> cVar) {
            return ((AnonymousClass1) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }
    }

    public ErrorHandlerImpl(@NotNull IAMDebug debug, @NotNull ErrorReporter errorReporter, @NotNull CoroutineDispatcher ioDispatcher, @NotNull CoroutineDispatcher mainDispatcher, @NotNull s scope) {
        Intrinsics.checkNotNullParameter(debug, "debug");
        Intrinsics.checkNotNullParameter(errorReporter, "errorReporter");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.debug = debug;
        this.errorReporter = errorReporter;
        this.ioDispatcher = ioDispatcher;
        this.mainDispatcher = mainDispatcher;
        this.scope = scope;
        Set<AudiomobError> setSynchronizedSet = Collections.synchronizedSet(new LinkedHashSet());
        Intrinsics.checkNotNullExpressionValue(setSynchronizedSet, "synchronizedSet(...)");
        this._uniqueErrors = setSynchronizedSet;
    }

    @Override // com.audiomob.sdk.services.exceptionhandler.ErrorHandler
    public void close() {
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        this._uniqueErrors.clear();
    }

    @Override // com.audiomob.sdk.services.exceptionhandler.ErrorHandler
    @NotNull
    public Set<AudiomobError> getUniqueErrors() {
        return b0.toSet(this._uniqueErrors);
    }

    @Override // com.audiomob.sdk.services.exceptionhandler.ErrorHandler
    public void recordError(@NotNull Exception error, @Nullable String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (!(error instanceof AudiomobError)) {
            String message = error.getMessage();
            if (message == null) {
                message = "Unknown error occurred";
            }
            error = new UnknownError(0, message, 1, null);
        }
        if (this._uniqueErrors.add(error)) {
            IAMDebug iAMDebug = this.debug;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("New error recorded: ");
            AudiomobError audiomobError = (AudiomobError) error;
            sb2.append(audiomobError.getCode());
            sb2.append(" - ");
            sb2.append(audiomobError.getMessage());
            iAMDebug.log(sb2.toString());
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(error, str2, null), 3, null);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ErrorHandlerImpl(IAMDebug iAMDebug, ErrorReporter errorReporter, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, s sVar, int i10, l lVar) {
        CoroutineDispatcher io2 = (i10 & 4) != 0 ? Dispatchers.getIO() : coroutineDispatcher;
        CoroutineDispatcher main = (i10 & 8) != 0 ? Dispatchers.getMain() : coroutineDispatcher2;
        this(iAMDebug, errorReporter, io2, main, (i10 & 16) != 0 ? CoroutineScopeKt.CoroutineScope(main.plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null))) : sVar);
    }
}
