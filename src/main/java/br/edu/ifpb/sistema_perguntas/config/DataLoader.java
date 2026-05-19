package br.edu.ifpb.sistema_perguntas.config;

import br.edu.ifpb.sistema_perguntas.entity.UsuarioEntity;
import br.edu.ifpb.sistema_perguntas.model.Corrida;
import br.edu.ifpb.sistema_perguntas.model.Pergunta;
import br.edu.ifpb.sistema_perguntas.repository.CorridaRepository;
import br.edu.ifpb.sistema_perguntas.repository.PerguntaRepository;
import br.edu.ifpb.sistema_perguntas.repository.UsuarioRepository;
import br.edu.ifpb.sistema_perguntas.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {
    
    @Autowired
    private CorridaRepository corridaRepository;
    
    @Autowired
    private PerguntaRepository perguntaRepository;
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @Autowired
    private UserService userService;
    
    @Override
    public void run(String... args) throws Exception {
        // Criar usuários primeiro
        if (usuarioRepository.count() == 0) {
            System.out.println("🔄 Criando usuários de exemplo...");
            criarUsuariosExemplo();
            System.out.println("✅ Usuários criados: " + usuarioRepository.count());
        }
        
        // Criar corridas
        if (corridaRepository.count() == 0) {
            System.out.println("🔄 Criando corridas de exemplo...");
            criarCorridasExemplo();
            System.out.println("✅ Corridas criadas: " + corridaRepository.count());
        }
        
        // Criar perguntas
        if (perguntaRepository.count() == 0) {
            System.out.println("🔄 Criando perguntas de exemplo...");
            criarPerguntasExemplo();
            System.out.println("✅ Perguntas criadas: " + perguntaRepository.count());
        }
        
        System.out.println("\n✅ Database inicializado com sucesso!");
        System.out.println("📝 Usuários disponíveis:");
        System.out.println("   - admin / admin123");
        System.out.println("   - user / user123");
        System.out.println("   - dev / dev123\n");
    }
    
    private void criarUsuariosExemplo() {
        // Admin
        if (!userService.existsByUsername("admin")) {
            userService.saveWithEncryption("admin", "admin123", "Administrador", "admin@sistema.com");
            System.out.println("  ✓ Usuário 'admin' criado");
        }
        
        // User padrão
        if (!userService.existsByUsername("user")) {
            userService.saveWithEncryption("user", "user123", "Usuário Teste", "user@sistema.com");
            System.out.println("  ✓ Usuário 'user' criado");
        }
        
        // Usuário adicional
        if (!userService.existsByUsername("dev")) {
            userService.saveWithEncryption("dev", "dev123", "Desenvolvedor", "dev@sistema.com");
            System.out.println("  ✓ Usuário 'dev' criado");
        }
    }
    
    private void criarCorridasExemplo() {
        Corrida corrida1 = new Corrida();
        corrida1.setTitulo("JavaScript Basics");
        corrida1.setDescricao("Teste seus conhecimentos em JavaScript com 10 perguntas sobre conceitos básicos, variáveis, funções e manipulação de DOM.");
        corrida1.setTotalPerguntas(10);
        corrida1.setTempoLimite(600); // 10 minutos
        corrida1.setAtiva(true);
        corridaRepository.save(corrida1);
        
        Corrida corrida2 = new Corrida();
        corrida2.setTitulo("Spring Framework");
        corrida2.setDescricao("Desafio intermediário com 15 perguntas sobre Spring Boot, injeção de dependência, annotations e padrões REST.");
        corrida2.setTotalPerguntas(15);
        corrida2.setTempoLimite(900); // 15 minutos
        corrida2.setAtiva(true);
        corridaRepository.save(corrida2);
        
        Corrida corrida3 = new Corrida();
        corrida3.setTitulo("SQL Avançado");
        corrida3.setDescricao("Corrida de SQL com 12 perguntas sobre JOINs, aggregação, subqueries e otimização de queries.");
        corrida3.setTotalPerguntas(12);
        corrida3.setTempoLimite(720); // 12 minutos
        corrida3.setAtiva(true);
        corridaRepository.save(corrida3);
        
        Corrida corrida4 = new Corrida();
        corrida4.setTitulo("HTML & CSS");
        corrida4.setDescricao("Corrida rápida com 8 perguntas sobre HTML semântico, CSS Flexbox, Grid e design responsivo.");
        corrida4.setTotalPerguntas(8);
        corrida4.setTempoLimite(480); // 8 minutos
        corrida4.setAtiva(true);
        corridaRepository.save(corrida4);
        
        Corrida corrida5 = new Corrida();
        corrida5.setTitulo("Git & Versionamento");
        corrida5.setDescricao("Perguntas sobre Git, branches, commits, merge, rebase e boas práticas de versionamento de código.");
        corrida5.setTotalPerguntas(10);
        corrida5.setTempoLimite(600); // 10 minutos
        corrida5.setAtiva(true);
        corridaRepository.save(corrida5);
    }
    
    private void criarPerguntasExemplo() {
        // Perguntas para JavaScript
        Corrida js = corridaRepository.findByTitulo("JavaScript Basics").orElse(null);
        if (js != null) {
            criarPergunta(js, 1, "O que é uma variável em JavaScript?", 
                "Um espaço de memória que armazena um valor", 
                "Um tipo de função", 
                "Um loop de repetição", 
                "Um objeto global", 
                "A");
            
            criarPergunta(js, 2, "Qual é a diferença entre 'var', 'let' e 'const'?",
                "'var' é global, 'let' é bloco e 'const' é constante",
                "Não há diferença",
                "São siglas de programadores diferentes",
                "Apenas 'var' funciona",
                "A");
            
            criarPergunta(js, 3, "Qual função converte uma string para número?",
                "parseInt() ou parseFloat()",
                "toNumber()",
                "convertToNum()",
                "stringToInt()",
                "A");
            
            criarPergunta(js, 4, "O que é o 'this' em JavaScript?",
                "Referência ao objeto que chamou a função",
                "Uma palavra-chave reservada inútil",
                "Um tipo de dado",
                "Uma função built-in",
                "A");
            
            criarPergunta(js, 5, "Como adicionar um evento de clique em um elemento?",
                "element.addEventListener('click', function)",
                "element.addClick(function)",
                "element.on('click', function)",
                "element.click = function",
                "A");
            
            criarPergunta(js, 6, "O que faz a função map()?",
                "Transforma cada elemento do array em um novo valor",
                "Cria um mapa de objetos",
                "Localiza um elemento no array",
                "Ordena o array em ordem alfabética",
                "A");
            
            criarPergunta(js, 7, "Qual é a forma correta de criar um objeto literal?",
                "const obj = { chave: 'valor' }",
                "const obj = new Object('chave', 'valor')",
                "const obj = Object('chave: valor')",
                "const obj = { 'chave', 'valor' }",
                "A");
            
            criarPergunta(js, 8, "O que é uma Promise?",
                "Um objeto que representa o resultado futuro de uma operação assíncrona",
                "Uma variável que promete armazenar um valor",
                "Um tipo de função que nunca falha",
                "Um evento que acontece no navegador",
                "A");
            
            criarPergunta(js, 9, "Como acessar uma propriedade de um objeto?",
                "obj.propriedade ou obj['propriedade']",
                "obj->propriedade",
                "obj:propriedade",
                "obj@propriedade",
                "A");
            
            criarPergunta(js, 10, "O que significa 'hoisting' em JavaScript?",
                "Mover declarações para o topo do escopo",
                "Um erro de sintaxe",
                "Uma função que levanta exceções",
                "Um tipo de loop",
                "A");
        }
        
        // Perguntas para Spring
        Corrida spring = corridaRepository.findByTitulo("Spring Framework").orElse(null);
        if (spring != null) {
            criarPergunta(spring, 1, "Qual é a principal finalidade do Spring Framework?",
                "Facilitar o desenvolvimento de aplicações Java com injeção de dependência",
                "Compilar código Java mais rapidamente",
                "Gerenciar o sistema operacional",
                "Criar páginas HTML dinâmicas",
                "A");
            
            criarPergunta(spring, 2, "O que é uma annotation em Spring?",
                "Uma marcação que fornece dados sobre o programa sem fazer parte do código",
                "Um comentário de código",
                "Uma classe abstrata",
                "Uma interface que deve ser implementada",
                "A");
            
            criarPergunta(spring, 3, "O que significa 'Injeção de Dependência'?",
                "Fornecer um objeto com suas dependências ao invés de o objeto criá-las",
                "Injetar código malicioso no programa",
                "Criar todas as dependências no construtor",
                "Usar apenas variáveis globais",
                "A");
            
            criarPergunta(spring, 4, "Qual annotation marca um método como endpoint REST?",
                "@RequestMapping ou @GetMapping, @PostMapping, etc",
                "@Endpoint",
                "@HTTP",
                "@Route",
                "A");
            
            criarPergunta(spring, 5, "O que é um Bean no Spring?",
                "Um objeto gerenciado pelo container Spring",
                "Um tipo de classe que herda de Object",
                "Uma função que retorna dados",
                "Um arquivo de configuração",
                "A");
            
            criarPergunta(spring, 6, "Qual é o escopo padrão de um Bean no Spring?",
                "Singleton - uma única instância para toda a aplicação",
                "Prototype - uma nova instância a cada requisição",
                "Request - uma instância por requisição HTTP",
                "Session - uma instância por sessão de usuário",
                "A");
            
            criarPergunta(spring, 7, "O que é Spring Data JPA?",
                "Um framework que simplifica o acesso a dados relacional com JPA",
                "Um banco de dados Java",
                "Uma linguagem de query",
                "Um tipo de configuração XML",
                "A");
            
            criarPergunta(spring, 8, "Como autorizar um endpoint apenas para usuários autenticados?",
                "Usar Spring Security com @PreAuthorize ou @Secured",
                "Verificar manualmente a session em cada método",
                "Usar um arquivo properties",
                "Não é possível no Spring",
                "A");
            
            criarPergunta(spring, 9, "O que é o @Autowired?",
                "Annotation que injeta automaticamente as dependências",
                "Um método que inicializa a aplicação",
                "Uma configuração de banco de dados",
                "Um tipo de validação",
                "A");
            
            criarPergunta(spring, 10, "Qual é a diferença entre @Component, @Service e @Repository?",
                "São especializações do @Component para diferentes camadas da aplicação",
                "Não há diferença, são sinônimos",
                "Apenas @Component é necessário",
                "São nomes diferentes para a mesma coisa em diferentes versões",
                "A");
            
            criarPergunta(spring, 11, "O que é o RestTemplate?",
                "Uma classe para fazer requisições HTTP em aplicações Spring",
                "Um padrão de design para criar templates HTML",
                "Uma interface para criar endpoints",
                "Um tipo de Bean obrigatório",
                "A");
            
            criarPergunta(spring, 12, "Como configurar uma rota POST que recebe JSON?",
                "Usar @PostMapping com @RequestBody",
                "Usar @GetMapping com @RequestBody",
                "Usar @PostMapping com @RequestParam",
                "Usar @PostMapping sem nenhuma annotation",
                "A");
            
            criarPergunta(spring, 13, "O que é o ApplicationContext?",
                "O container central que gerencia todos os Beans da aplicação",
                "Um arquivo de contexto de aplicação",
                "Uma classe que representa a aplicação",
                "Uma configuração de segurança",
                "A");
            
            criarPergunta(spring, 14, "Como criar um interceptor no Spring?",
                "Implementar HandlerInterceptor e registrar no WebMvcConfigurer",
                "Criar uma classe que herda de Servlet",
                "Usar uma annotation @Interceptor",
                "Não é possível no Spring",
                "A");
            
            criarPergunta(spring, 15, "Qual é o arquivo principal de configuração do Spring Boot?",
                "application.properties ou application.yml",
                "web.xml",
                "spring.xml",
                "config.properties",
                "A");
        }
        
        // Adicime perguntas para outras corridas (simplificadas por espaço)
        Corrida sql = corridaRepository.findByTitulo("SQL Avançado").orElse(null);
        if (sql != null) {
            criarPergunta(sql, 1, "Qual é a função de LEFT JOIN em SQL?",
                "Retorna todas as linhas da tabela esquerda e linhas correspondentes da direita",
                "Remove colunas da esquerda",
                "Ordena os dados em ordem crescente",
                "Agrupa os resultados",
                "A");
            
            criarPergunta(sql, 2, "O que significa 'GROUP BY' em SQL?",
                "Agrupa linhas que possuem valores iguais em uma ou mais colunas",
                "Ordena os grupos alfabeticamente",
                "Remove linhas duplicadas",
                "Combina múltiplas tabelas",
                "A");
            
            criarPergunta(sql, 3, "Qual função conta o número de linhas?",
                "COUNT()",
                "SUM()",
                "AVG()",
                "MAX()",
                "A");
            
            criarPergunta(sql, 4, "O que faz uma subconsulta (subquery)?",
                "Uma consulta dentro de outra consulta",
                "Remove linhas duplicadas",
                "Ordena os resultados",
                "Agrupa as colunas",
                "A");
            
            criarPergunta(sql, 5, "Qual é a diferença entre INNER JOIN e LEFT JOIN?",
                "INNER retorna só correspondências, LEFT retorna tudo da esquerda",
                "LEFT é mais rápido que INNER",
                "Não há diferença prática",
                "INNER é para múltiplas tabelas",
                "A");
            
            criarPergunta(sql, 6, "O que significa DISTINCT em SQL?",
                "Remove linhas duplicadas do resultado",
                "Ordena em ordem distinta",
                "Filtra valores maiores que um limite",
                "Agrupa por uma coluna",
                "A");
            
            criarPergunta(sql, 7, "Como limitar o número de resultados em SQL?",
                "Usar LIMIT ou OFFSET",
                "Usar WHERE com um contador",
                "Usar MAX()",
                "Não é possível",
                "A");
            
            criarPergunta(sql, 8, "O que faz a cláusula HAVING?",
                "Filtra grupos criados por GROUP BY",
                "Filtra linhas individuais como WHERE",
                "Ordena os resultados",
                "Limita o número de colunas",
                "A");
            
            criarPergunta(sql, 9, "Qual é a função de uma FOREIGN KEY?",
                "Garantir integridade referencial entre tabelas",
                "Acelerar consultas",
                "Criptografar dados",
                "Criar índices",
                "A");
            
            criarPergunta(sql, 10, "Como atualizar múltiplas linhas com uma condição?",
                "UPDATE tabela SET coluna = valor WHERE condição",
                "Não é possível",
                "UPDATE tabela SET * = valor",
                "CHANGE tabela coluna = valor WHERE",
                "A");
            
            criarPergunta(sql, 11, "O que significa LIKE em SQL?",
                "Busca por padrões de texto usando wildcards",
                "Ordena alfabeticamente",
                "Conta linhas",
                "Agrupa resultados",
                "A");
            
            criarPergunta(sql, 12, "Como deletar uma linha em SQL?",
                "DELETE FROM tabela WHERE condição",
                "REMOVE FROM tabela",
                "DROP tabela",
                "DELETE tabela",
                "A");
        }
        
        // Perguntas para HTML & CSS (mínimas)
        Corrida html = corridaRepository.findByTitulo("HTML & CSS").orElse(null);
        if (html != null) {
            criarPergunta(html, 1, "O que é HTML?",
                "Linguagem de marcação para criar estrutura de páginas web",
                "Uma linguagem de programação",
                "Um banco de dados",
                "Um framework JavaScript",
                "A");
            
            criarPergunta(html, 2, "Qual tag define o título da página?",
                "<title>",
                "<head-title>",
                "<page-title>",
                "<titl>",
                "A");
            
            criarPergunta(html, 3, "O que é Flexbox em CSS?",
                "Um modelo de layout para arranjar itens em uma linha ou coluna",
                "Uma função JavaScript",
                "Um tipo de elemento HTML",
                "Um framework CSS",
                "A");
            
            criarPergunta(html, 4, "Como criar um formulário em HTML?",
                "Usar a tag <form>",
                "Usar a tag <input>",
                "Usar a tag <div>",
                "Usar a tag <body>",
                "A");
            
            criarPergunta(html, 5, "Qual propriedade CSS controla a cor do texto?",
                "color",
                "text-color",
                "font-color",
                "text",
                "A");
            
            criarPergunta(html, 6, "O que é CSS Grid?",
                "Um sistema de layout baseado em grades bidimensionais",
                "Uma base de dados de estilos",
                "Um tipo de elemento HTML",
                "Uma ferramenta de design",
                "A");
            
            criarPergunta(html, 7, "Como fazer um elemento responsivo em CSS?",
                "Usar media queries e unidades relativas",
                "Usar apenas pixels",
                "Não é possível com CSS puro",
                "Usar tabelas HTML",
                "A");
            
            criarPergunta(html, 8, "Qual tag define uma lista não ordenada?",
                "<ul>",
                "<li>",
                "<list>",
                "<nl>",
                "A");
        }
        
        // Perguntas para Git
        Corrida git = corridaRepository.findByTitulo("Git & Versionamento").orElse(null);
        if (git != null) {
            criarPergunta(git, 1, "O que é Git?",
                "Um sistema de controle de versão distribuído",
                "Um editor de código",
                "Um servidor web",
                "Um framework de banco de dados",
                "A");
            
            criarPergunta(git, 2, "Qual comando cria um novo repositório?",
                "git init",
                "git create",
                "git start",
                "git new",
                "A");
            
            criarPergunta(git, 3, "O que faz git commit?",
                "Salva as mudanças no histórico do repositório",
                "Envia mudanças para o servidor",
                "Cria um backup dos arquivos",
                "Deleta arquivos desnecessários",
                "A");
            
            criarPergunta(git, 4, "Como criar uma branch?",
                "git branch nome-da-branch",
                "git new-branch nome",
                "git create-branch",
                "git branch-new",
                "A");
            
            criarPergunta(git, 5, "O que significa fazer um merge?",
                "Combinar mudanças de uma branch em outra",
                "Remover uma branch",
                "Criar um backup",
                "Sincronizar com o servidor",
                "A");
            
            criarPergunta(git, 6, "Como desfazer o último commit?",
                "git revert ou git reset",
                "git undo",
                "git delete-commit",
                "Não é possível",
                "A");
            
            criarPergunta(git, 7, "O que é um Pull Request (PR)?",
                "Uma solicitação para mesclar mudanças de uma branch em outra",
                "Um pedido de download",
                "Uma cópia do repositório",
                "Um tipo de branch especial",
                "A");
            
            criarPergunta(git, 8, "Como clonar um repositório?",
                "git clone url-do-repositorio",
                "git copy repositorio",
                "git download repositorio",
                "git fetch repositorio",
                "A");
            
            criarPergunta(git, 9, "O que é o arquivo .gitignore?",
                "Lista arquivos/pastas que Git deve ignorar",
                "Um arquivo de configuração de segurança",
                "Um arquivo que contém senhas",
                "Um log de erros do Git",
                "A");
            
            criarPergunta(git, 10, "Como enviar mudanças para o servidor remoto?",
                "git push",
                "git upload",
                "git send",
                "git sync",
                "A");
        }
    }
    
    private void criarPergunta(Corrida corrida, Integer ordem, String enunciado,
                              String opcaoA, String opcaoB, String opcaoC, String opcaoD,
                              String respostaCorreta) {
        Pergunta p = new Pergunta();
        p.setCorrida(corrida);
        p.setOrdem(ordem);
        p.setEnunciado(enunciado);
        p.setOpcaoA(opcaoA);
        p.setOpcaoB(opcaoB);
        p.setOpcaoC(opcaoC);
        p.setOpcaoD(opcaoD);
        p.setRespostaCorreta(respostaCorreta);
        perguntaRepository.save(p);
    }
}
