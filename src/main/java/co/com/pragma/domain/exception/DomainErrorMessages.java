package co.com.pragma.domain.exception;

/**
 * Diccionario centralizado de mensajes de error del dominio.
 * Cada error tiene un código único (ej. DE001) y un mensaje.
 */
public enum DomainErrorMessages {

    USER_NOT_OWNER_OF_ORDER_HISTORY("DE001", "No tienes permiso para ver el historial de este pedido.");


    private final String code;
    private final String message;

    DomainErrorMessages(String code, String message) {
        this.code = code;
        this.message = message;
    }

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    /**
     * Devuelve el mensaje formateado, reemplazando los placeholders (%s)
     * con los argumentos proporcionados.
     *
     * @param args Los valores para reemplazar en el mensaje.
     * @return El mensaje de error formateado.
     */
    public String format(Object... args) {
        return String.format(this.message, args);
    }
}