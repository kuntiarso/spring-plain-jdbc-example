package com.arabicaman.jdbcpgtutorial.core.helper;

import java.util.Optional;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;

public sealed interface QueryResult<T>
        permits QueryResult.Success, QueryResult.Empty, QueryResult.Error {
    record Success<T>(T data) implements QueryResult<T> {}

    record Empty<T>() implements QueryResult<T> {}

    record Error<T>(String message, Throwable cause) implements QueryResult<T> {}

    default <R> R fold(
            Function<T, R> onSuccess,
            Supplier<R> onEmpty,
            BiFunction<String, Throwable, R> onError) {
        return switch (this) {
            case Success<T>(var data) -> onSuccess.apply(data);
            case Empty<T>() -> onEmpty.get();
            case Error<T>(var message, var cause) -> onError.apply(message, cause);
        };
    }

    default Optional<T> toOptional() {
        return switch (this) {
            case Success<T>(var data) -> Optional.ofNullable(data);
            case Empty<T>() -> Optional.empty();
            case Error<T>(var message, var cause) -> Optional.empty();
        };
    }

    default boolean isSuccess() {
        return this instanceof Success<T>;
    }

    default boolean isEmpty() {
        return this instanceof Empty<T>;
    }

    default boolean isError() {
        return this instanceof Error<T>;
    }

    static <T> QueryResult<T> success(T data) {
        return new Success<>(data);
    }

    static <T> QueryResult<T> empty() {
        return new Empty<>();
    }

    static <T> QueryResult<T> error(String message, Throwable cause) {
        return new Error<>(message, cause);
    }
}
