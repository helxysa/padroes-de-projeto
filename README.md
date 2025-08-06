# Design Patterns Implementation

Este repositório demonstra a implementação de três padrões de design fundamentais: **Strategy**, **Singleton** e **Facade**, com exemplos práticos e diferentes variações de implementação.

## Padrão Strategy

O padrão Strategy define uma família de algoritmos, encapsula cada um deles e os torna intercambiáveis. Este padrão permite que o algoritmo varie independentemente dos clientes que o utilizam.

### Estrutura

```
FormaPagamento (Interface)
├── PagamentoCartao
└── PagamentoPix

Compra (Context)
└── usa FormaPagamento
```

### Implementação

**Interface Strategy:**
```java
public interface FormaPagamento {
    void pagar(double valor);
}
```

**Estratégias Concretas:**
```java
public class PagamentoCartao implements FormaPagamento {
    @Override
    public void pagar(double valor) {
        System.out.println("Pagando R$ " + valor + " com cartão de crédito");
    }
}

public class PagamentoPix implements FormaPagamento {
    @Override
    public void pagar(double valor) {
        System.out.println("Pagando R$ " + valor + " via PIX");
    }
}
```

**Context:**
```java
public class Compra {
    private FormaPagamento formaPagamento;
    
    public void setFormaPagamento(FormaPagamento formaPagamento) {
        this.formaPagamento = formaPagamento;
    }
    
    public void finalizar(double valor) {
        formaPagamento.pagar(valor);
    }
}
```

### Vantagens

- **Eliminação de condicionais complexas**: Substitui múltiplos `if-else` ou `switch-case`
- **Extensibilidade**: Novas estratégias podem ser adicionadas sem modificar código existente
- **Flexibilidade**: Permite mudança de comportamento em tempo de execução
- **Princípio Aberto/Fechado**: Aberto para extensão, fechado para modificação

## Padrão Singleton

O padrão Singleton garante que uma classe tenha apenas uma instância e fornece um ponto global de acesso a ela. Este projeto implementa três variações principais.

### 1. Singleton Eager (Inicialização Antecipada)

```java
public class SingletonEager {
    private static final SingletonEager instance = new SingletonEager();
    
    private SingletonEager() {
        super();
    }
    
    public static SingletonEager getInstance() {
        return instance;
    }
}
```

**Características:**
- Instância criada no momento do carregamento da classe
- Thread-safe por natureza
- Pode desperdiçar recursos se a instância nunca for utilizada
- Melhor para casos onde a utilização é garantida

### 2. Singleton Lazy (Inicialização Preguiçosa)

```java
public class SingletonLazy {
    private static SingletonLazy instance;
    
    private SingletonLazy() {
        super();
    }
    
    public static SingletonLazy getInstance() {
        if (instance == null) {
            instance = new SingletonLazy();
        }
        return instance;
    }
}
```

**Características:**
- Instância criada apenas quando necessária
- Economiza recursos de memória
- **Não é thread-safe** na implementação básica
- Requer sincronização para ambientes multi-thread

### 3. Singleton LazyHolder (Initialization-on-Demand Holder)

```java
public class SingletonLazyHolder {
    private static class Holder {
        private static final SingletonLazyHolder instancia = new SingletonLazyHolder();
    }

    private SingletonLazyHolder() {
        super();
    }

    public static SingletonLazyHolder getInstance() {
        return Holder.instancia;
    }
}
```

**Características:**
- Combina as vantagens do Eager e Lazy
- Thread-safe sem overhead de sincronização
- Inicialização lazy garantida pela JVM
- Considerada a implementação mais eficiente

### Comparação das Implementações

| Aspecto | Eager | Lazy | LazyHolder |
|---------|-------|------|------------|
| Thread Safety | ✅ Sim | ❌ Não* | ✅ Sim |
| Performance | ✅ Alta | ⚠️ Média | ✅ Alta |
| Uso de Memória | ❌ Sempre aloca | ✅ Sob demanda | ✅ Sob demanda |
| Complexidade | ✅ Baixa | ✅ Baixa | ⚠️ Média |
| Recomendação | Uso garantido | Evitar | **Preferida** |

*Requer sincronização adicional

## Estrutura do Projeto

```
src/
├── singleton/
│   ├── SingletonEager.java
│   ├── SingletonLazy.java
│   ├── SingletonLazyHolder.java
│   └── Test.java
├── strategy/
│   ├── FormaPagamento.java
│   ├── PagamentoCartao.java
│   ├── PagamentoPix.java
│   ├── Compra.java
│   └── ExemploUso.java
└── facade/
    ├── Televisao.java
    ├── SistemaAudio.java
    ├── PlayerDVD.java
    ├── HomeTheaterFacade.java
    └── ExemploFacade.java
```

## Como Executar

1. Compile os arquivos Java:
```bash
javac -d bin src/**/*.java
```

2. Execute os exemplos:
```bash
# Strategy Pattern
java -cp bin strategy.ExemploUso

# Singleton Pattern
java -cp bin singleton.Test

# Facade Pattern
java -cp bin facade.ExemploFacade
```

## Considerações de Design

### Quando usar Strategy
- Múltiplas formas de executar uma tarefa
- Necessidade de trocar algoritmos em tempo de execução
- Evitar estruturas condicionais complexas
- Facilitar testes unitários com diferentes comportamentos

### Quando usar Singleton
- Controle de acesso a recursos compartilhados
- Configurações globais da aplicação
- Pools de conexão
- Loggers centralizados
- **Cuidado**: Pode introduzir acoplamento forte e dificultar testes

### Quando usar Facade
- Sistemas com múltiplos subsistemas complexos
- Necessidade de simplificar APIs complexas
- Reduzir dependências entre cliente e subsistemas
- Operações que envolvem múltiplos componentes
- Criar pontos de entrada únicos para funcionalidades relacionadas

## Princípios SOLID Aplicados

- **Single Responsibility**: Cada classe tem uma responsabilidade específica
- **Open/Closed**: Extensível sem modificação (Strategy)
- **Dependency Inversion**: Dependência de abstrações, não implementações

## Padrão Facade

O padrão Facade fornece uma interface simplificada para um subsistema complexo. Ele define uma interface de nível mais alto que torna o subsistema mais fácil de usar, ocultando a complexidade dos componentes internos.

### Estrutura

```
HomeTheaterFacade
├── Televisao
├── SistemaAudio
└── PlayerDVD
```

### Implementação

**Subsistemas:**
```java
public class Televisao {
    public void ligar() { System.out.println("TV ligada"); }
    public void desligar() { System.out.println("TV desligada"); }
    public void mudarCanal(int canal) { System.out.println("Canal: " + canal); }
}

public class SistemaAudio {
    public void ligar() { System.out.println("Áudio ligado"); }
    public void desligar() { System.out.println("Áudio desligado"); }
    public void ajustarVolume(int volume) { System.out.println("Volume: " + volume); }
}

public class PlayerDVD {
    public void ligar() { System.out.println("DVD ligado"); }
    public void desligar() { System.out.println("DVD desligado"); }
    public void reproduzir(String filme) { System.out.println("Reproduzindo: " + filme); }
    public void parar() { System.out.println("Filme pausado"); }
}
```

**Facade:**
```java
public class HomeTheaterFacade {
    private Televisao tv;
    private SistemaAudio audio;
    private PlayerDVD dvd;
    
    public HomeTheaterFacade() {
        this.tv = new Televisao();
        this.audio = new SistemaAudio();
        this.dvd = new PlayerDVD();
    }
    
    public void assistirFilme(String filme) {
        System.out.println("Preparando para assistir filme...");
        tv.ligar();
        audio.ligar();
        dvd.ligar();
        audio.ajustarVolume(50);
        tv.mudarCanal(3);
        dvd.reproduzir(filme);
        System.out.println("Tudo pronto!");
    }
    
    public void desligarTudo() {
        System.out.println("Desligando sistema...");
        dvd.parar();
        dvd.desligar();
        audio.desligar();
        tv.desligar();
        System.out.println("Sistema desligado!");
    }
}
```

### Vantagens

- **Simplificação**: Uma interface simples para operações complexas
- **Desacoplamento**: Reduz dependências entre cliente e subsistemas
- **Facilidade de uso**: Elimina a necessidade de conhecer detalhes internos
- **Manutenibilidade**: Mudanças nos subsistemas não afetam o cliente
- **Organização**: Agrupa operações relacionadas em uma interface coesa

### Comparação: Sem vs Com Facade

**Sem Facade:**
```java
// Cliente precisa conhecer e controlar todos os componentes
Televisao tv = new Televisao();
SistemaAudio audio = new SistemaAudio();
PlayerDVD dvd = new PlayerDVD();

tv.ligar();
audio.ligar();
dvd.ligar();
audio.ajustarVolume(50);
tv.mudarCanal(3);
dvd.reproduzir("Filme");
```

**Com Facade:**
```java
// Cliente usa uma interface simples
HomeTheaterFacade homeTheater = new HomeTheaterFacade();
homeTheater.assistirFilme("Filme");
```
