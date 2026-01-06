package br.leetjourney.productultra.dto.response;

public record StandarError(Long timestamp, Integer status,
                           String error, String message, String path) {
}
