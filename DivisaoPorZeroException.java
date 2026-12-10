
package org;

// A exceção deve estender RuntimeException (ou Exception)
public class DivisaoPorZeroException extends RuntimeException {
    public DivisaoPorZeroException(String mensagem) {
        super(mensagem);
    }
}