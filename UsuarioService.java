package org;

// Serviço de validação de usuário
public class UsuarioService {
    // Valida se a senha tem pelo menos 8 caracteres
    public boolean validarSenha(String senha) {
        return senha != null && senha.length() >= 8;
    }
}
