package com.exemplo;

import org.UsuarioService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UsuarioServiceTest {

    // Instância do serviço que será testado
    private final org.UsuarioService service = new UsuarioService();

    @Nested
    @DisplayName("Testes de Validação de Senha")
    class ValidacaoSenhaTest {

        @Test
        @DisplayName("Deve retornar falso quando a senha for null")
        void senhaNula() {
            assertFalse(service.validarSenha(null)); //[cite: 4]
        }

        @Test
        @DisplayName("Deve retornar falso quando a senha tiver 7 caracteres")
        void senhaComSeteCaracteres() {
            assertFalse(service.validarSenha("1234567")); // Menor que 8, deve retornar falso
        }

        @Test
        @DisplayName("Deve retornar verdadeiro quando a senha tiver 8 caracteres")
        void senhaComOitoCaracteres() {
            assertTrue(service.validarSenha("12345678")); // Exatamente 8, deve retornar verdadeiro
        }
    }
}