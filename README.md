## RPG - Strategy (Padrões de Projeto)

Projeto didático em Java demonstrando o padrão Strategy aplicado a um mini sistema de batalha de RPG. Cada arma implementa uma estratégia de ataque diferente e os personagens escolhem a estratégia (arma) dinamicamente durante a batalha.

### Visão geral
- **Padrão**: Strategy (estratégia de ataque via `Arma`)
- **Entrada**: nenhuma (gera uma simulação com logs)
- **Saída**: logs da batalha no console, incluindo golpes, críticos, efeitos e resultado final
- **Classe principal**: `rpg.strategy.Main`

### Estrutura do projeto
```
src/
  rpg/strategy/
    Main.java                // ponto de entrada
    Batalha.java             // orquestra turnos, críticos e logs
    Personagem.java          // classe base dos personagens
    Arma.java                // interface Strategy
    TipoDano.java            // enum de tipos de dano
    personagens/             // classes concretas de personagens
      Arqueiro.java
      Guerreiro.java
      Mago.java
      Paladino.java
    armas/                   // estratégias (armas/ataques)
      EspadaLonga.java
      MachadoGuerra.java
      ArcoElfico.java
      CajadoArcano.java
      FoiceEspectral.java
      AdagaSombria.java
    efeitos/                 // efeitos de status
      AtordoadoEfeito.java
      QueimaduraEfeito.java
      SangramentoEfeito.java
```

### Pré‑requisitos
- Java JDK 8+ instalado
- Terminal (PowerShell no Windows ou bash no Linux/macOS)

### Como compilar e executar

#### Windows (PowerShell)
```powershell
cd "Padroes de Projeto/RPG - Strategy"
if (!(Test-Path out)) { New-Item -ItemType Directory -Path out | Out-Null }
$files = Get-ChildItem -Recurse -Filter *.java -Path src
javac -encoding UTF-8 -d out @($files.FullName)
java -cp out rpg.strategy.Main
```

#### Linux/macOS (bash)
```bash
cd "Padroes de Projeto/RPG - Strategy"
mkdir -p out
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out rpg.strategy.Main
```

### O que o programa faz
O `Main` cria dois grupos de personagens, roda alguns turnos, troca armas no meio da batalha e continua até o término. A saída consiste em mensagens como golpes, críticos, aplicações de efeitos (sangramento, queimadura, atordoamento), regeneração de mana (mago) e o resultado parcial/final.

Exemplo simplificado de saída:
```text
--- Turno 1 ---
Grom golpeou com Espada Longa Merlin causando 12
Lyna usou Chuva de Flechas (area)
 - Merlin sofreu 10
 - Uther sofreu 10
...
Resultado parcial: NAO_CONCLUIDA
...
Resultado final: GRUPO_A_VENCEU
```

### Como ajustar parâmetros
Críticos podem ser configurados em `Main` antes da batalha:
```java
batalha.setCritico(0.15, 2.0); // chance 15%, dano x2
```

### Como estender
- **Nova arma**: crie uma classe em `src/rpg/strategy/armas/` que implemente `Arma` e sua lógica em `atacar(...)`.
- **Novo efeito**: implemente `EfeitoStatus` em `src/rpg/strategy/efeitos/` e aplique‑o em armas/habilidades.
- **Novo personagem**: crie uma classe em `src/rpg/strategy/personagens/` estendendo `Personagem` com atributos adequados.

### Solução de problemas
- "Classe não encontrada ao executar": verifique se executou com `java -cp out rpg.strategy.Main` e se a compilação foi bem‑sucedida.
- "Não reconhece `javac`/`java`": confirme se o JDK está instalado e no PATH (`java -version`).
- Problemas com acentuação no Windows: garanta o parâmetro `-encoding UTF-8` no `javac` e use um terminal com UTF‑8.

### Licença
Uso educacional.


