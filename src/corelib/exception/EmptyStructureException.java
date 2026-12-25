package corelib.exception;

/**
 * Dilempar ketika operasi baca atau hapus dilakukan pada struktur data kosong.
 */
public class EmptyStructureException extends RuntimeException {
    public EmptyStructureException(String message) {
        super(message);
    }
}