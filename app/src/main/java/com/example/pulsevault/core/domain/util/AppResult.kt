package com.example.pulsevault.core.domain.util

sealed interface AppError

sealed interface DataError : AppError {
  enum class Network : DataError {
    REQUEST_TIMEOUT, TOO_MANY_REQUESTS, NO_INTERNET, SERVER_ERROR, SERIALIZATION, UNKNOWN
  }

  enum class Local : DataError {
    DISK_FULL, NOT_FOUND, UNKNOWN,
  }
}

sealed interface AppResult<out D, out E : AppError> {
  data class Success<out D>(val data: D) : AppResult<D, Nothing>
  data class Error<out E : AppError>(val error: E) : AppResult<Nothing, E>
}
