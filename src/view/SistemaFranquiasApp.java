package view;

import model.*;
import service.DonoService;

/**
 * Aplicação principal do Sistema de Gerenciamento de Franquias
 * Demonstra as funcionalidades básicas do Dono
 */
public class SistemaFranquiasApp {
    
    public static void main(String[] args) {
        System.out.println("=================================================");
        System.out.println("   SISTEMA DE GERENCIAMENTO DE FRANQUIAS");
        System.out.println("=================================================\n");
        
        // Criando o dono do sistema
        Dono dono = new Dono("João Silva", "123.456.789-00", "joao@empresa.com", "senha123");
        DonoService donoService = new DonoService();
        
        // Fazendo login
        System.out.println("🔑 Fazendo login...");
        boolean loginSucesso = donoService.fazerLogin(dono, "joao@empresa.com", "senha123");
        
        if (!loginSucesso) {
            System.out.println("❌ Falha no login!");
            return;
        }
        
        System.out.println("✅ Login realizado com sucesso!");
        System.out.println("Bem-vindo, " + dono.getNome() + "!\n");
        
        // Demonstrando funcionalidades básicas
        demonstrarGestaoGerentes(donoService);
        demonstrarGestaoFranquias(donoService);
        demonstrarNotificacoes(donoService);
        
        System.out.println("=================================================");
        System.out.println("   DEMONSTRAÇÃO CONCLUÍDA");
        System.out.println("=================================================");
    }
    
    /**
     * Demonstra gestão de gerentes
     */
    private static void demonstrarGestaoGerentes(DonoService donoService) {
        System.out.println("👥 === GESTÃO DE GERENTES ===");
        
        // Cadastrando gerentes
        donoService.cadastrarGerente("Maria Santos", "111.222.333-44", 
                                   "maria@empresa.com", "senha456");
        donoService.cadastrarGerente("Carlos Oliveira", "555.666.777-88", 
                                   "carlos@empresa.com", "senha789");
        
        System.out.println();
        donoService.listarGerentes();
        System.out.println();
    }
    
    /**
     * Demonstra gestão de franquias
     */
    private static void demonstrarGestaoFranquias(DonoService donoService) {
        System.out.println("🏢 === GESTÃO DE FRANQUIAS ===");
        
        // Buscando gerentes cadastrados
        Gerente gerente1 = donoService.buscarGerentePorCpf("111.222.333-44");
        Gerente gerente2 = donoService.buscarGerentePorCpf("555.666.777-88");
        
        // Cadastrando franquias
        donoService.cadastrarFranquia("Franquia Centro", 
                                    "Rua das Flores, 123 - Centro", gerente1);
        donoService.cadastrarFranquia("Franquia Norte", 
                                    "Av. Principal, 456 - Zona Norte", gerente2);
        
        // Franquia sem gerente para demonstrar notificação
        donoService.cadastrarFranquia("Franquia Sul", 
                                    "Rua do Comércio, 789 - Zona Sul", null);
        
        System.out.println();
        donoService.listarFranquias();
        System.out.println();
    }
    
    /**
     * Demonstra sistema de notificações
     */
    private static void demonstrarNotificacoes(DonoService donoService) {
        System.out.println("� === SISTEMA DE NOTIFICAÇÕES ===");
        System.out.println("Simulando novo login para verificar notificações...\n");
        
        // Simulando novo login para ativar verificação
        Dono dono = donoService.getDonoLogado();
        donoService.fazerLogin(dono, dono.getEmail(), dono.getSenha());
        
        System.out.println("Sistema funcionando corretamente!");
        System.out.println();
    }
}
