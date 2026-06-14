package io.odeeo.internal.q2;

import io.odeeo.internal.q2.l;
import okhttp3.Headers;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes10.dex */
public final class r<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Response f74204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f74205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ResponseBody f74206c;

    public r(Response response, T t10, ResponseBody responseBody) {
        this.f74204a = response;
        this.f74205b = t10;
        this.f74206c = responseBody;
    }

    public static <T> r<T> error(int i10, ResponseBody responseBody) {
        w.a(responseBody, "body == null");
        if (i10 >= 400) {
            return error(responseBody, new Response.a().body(new l.c(responseBody.contentType(), responseBody.contentLength())).code(i10).message("Response.error()").protocol(Protocol.HTTP_1_1).request(new Request.Builder().url("http://localhost/").build()).build());
        }
        throw new IllegalArgumentException("code < 400: " + i10);
    }

    public static <T> r<T> success(T t10) {
        return success(t10, new Response.a().code(200).message("OK").protocol(Protocol.HTTP_1_1).request(new Request.Builder().url("http://localhost/").build()).build());
    }

    public T body() {
        return this.f74205b;
    }

    public int code() {
        return this.f74204a.code();
    }

    public ResponseBody errorBody() {
        return this.f74206c;
    }

    public Headers headers() {
        return this.f74204a.headers();
    }

    public boolean isSuccessful() {
        return this.f74204a.isSuccessful();
    }

    public String message() {
        return this.f74204a.message();
    }

    public Response raw() {
        return this.f74204a;
    }

    public String toString() {
        return this.f74204a.toString();
    }

    public static <T> r<T> success(int i10, T t10) {
        if (i10 >= 200 && i10 < 300) {
            return success(t10, new Response.a().code(i10).message("Response.success()").protocol(Protocol.HTTP_1_1).request(new Request.Builder().url("http://localhost/").build()).build());
        }
        throw new IllegalArgumentException("code < 200 or >= 300: " + i10);
    }

    public static <T> r<T> error(ResponseBody responseBody, Response response) {
        w.a(responseBody, "body == null");
        w.a(response, "rawResponse == null");
        if (!response.isSuccessful()) {
            return new r<>(response, null, responseBody);
        }
        throw new IllegalArgumentException("rawResponse should not be successful response");
    }

    public static <T> r<T> success(T t10, Headers headers) {
        w.a(headers, "headers == null");
        return success(t10, new Response.a().code(200).message("OK").protocol(Protocol.HTTP_1_1).headers(headers).request(new Request.Builder().url("http://localhost/").build()).build());
    }

    public static <T> r<T> success(T t10, Response response) {
        w.a(response, "rawResponse == null");
        if (response.isSuccessful()) {
            return new r<>(response, t10, null);
        }
        throw new IllegalArgumentException("rawResponse must be successful response");
    }
}
