package model;

/**
 * Classe que representa o Dono do sistema
 * Possui privilégios administrativos completos
 */
public class Dono extends Usuario {
    
    public Dono(String nome, String cpf, String email, String senha) {
        super(nome, cpf, email, senha);
    }
    
    @Override
    public String toString() {
        return "DONO - " + super.toString();
    }
}
