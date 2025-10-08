# 🧾 Cálculo do Imposto de Renda — Teste Funcional e Estrutural (Grupo 2)

## 📘 Contexto Acadêmico
Este projeto foi desenvolvido como parte do **Trabalho 1** da disciplina **Qualidade de Software** do curso **Análise e Desenvolvimento de Sistemas (ADS)** — *Instituto Federal de São Paulo - Campus Bragança Paulista*, sob orientação do **Prof. Wilson Vendramel**.  

O trabalho corresponde ao **Grupo 2 de Exercícios: Teste Funcional e Teste Estrutural**, que tem por objetivo aplicar critérios de **Partição de Classes de Equivalência**, **Análise de Valor Limite** e **Teste Estrutural (Grafo de Fluxo de Controle - GFC)** no contexto do cálculo do **Imposto de Renda (IR)** conforme a **tabela progressiva da Receita Federal**.

---

## 📊 Especificação — Tabela do IRPF (Base de Cálculo Mensal)

| Faixa Salarial (R$)                     | Alíquota | Parcela a Deduzir (R$) |
|----------------------------------------|-----------|--------------------------|
| Até 2.259,20                           | Isento    | 0,00                     |
| De 2.259,21 até 2.826,65               | 7,5%      | 169,44                  |
| De 2.826,66 até 3.751,05               | 15%       | 381,44                  |
| De 3.751,06 até 4.664,68               | 22,5%     | 682,77                  |
| Acima de 4.664,68                      | 27,5%     | 896,00                  |

---

## 🧩 Objetivos do Exercício

1. **Projetar casos de teste funcionais** aplicando:
   - Partição de Classes de Equivalência (válidas e inválidas);
   - Análise de Valor Limite (limites inferior e superior de cada faixa);
2. **Implementar o algoritmo** de cálculo do IR conforme a tabela;
3. **Enumerar blocos e desvios**, modelando o **Grafo de Fluxo de Controle (GFC)**;
4. **Calcular a complexidade ciclomática (C = A – N + 2)** e identificar os **caminhos independentes**;
5. **Codificar testes de unidade** em **JUnit 5**, garantindo cobertura total de todos os caminhos e partições.

---

## ⚙️ Estrutura do Projeto

```
calcula-imposto/
├── pom.xml
├── README.md
├── src/
│   ├── main/java/br/com/imposto/
│   │   └── CalculaImpostoDeRenda.java
│   └── test/java/br/com/imposto/
│       └── CalculaImpostoDeRendaTest.java
```

---

## 🧮 Implementação — `CalculaImpostoDeRenda.java`

A classe principal implementa a regra de negócio conforme a tabela da Receita Federal.

```java
public static double calcularImposto(double salario) {
    if (salario < 0)
        throw new IllegalArgumentException("Salário inválido.");

    if (salario <= 2259.20)
        return 0.0;
    else if (salario <= 2826.65)
        return salario * 0.075 - 169.44;
    else if (salario <= 3751.05)
        return salario * 0.15 - 381.44;
    else if (salario <= 4664.68)
        return salario * 0.225 - 682.77;
    else
        return salario * 0.275 - 896.00;
}
```

---

## 🧭 Teste Estrutural — GFC e Complexidade

- **Nós (N):** 14  
- **Arcos (A):** 18  
- **Complexidade Ciclomática:**  
  `C = A - N + 2 = 18 - 14 + 2 = 6`
- **Número de Caminhos Independentes:** 6  
- **Conjunto de Caminhos:**  
  ```
  <1,2,3,14>
  <1,2,4,5,14>
  <1,2,4,6,7,14>
  <1,2,4,6,8,9,14>
  <1,2,4,6,8,10,11,14>
  <1,2,4,6,8,10,12,13,14>
  ```

---

## 🧪 Teste Funcional — Classes de Equivalência e Limites

| Classe | Intervalo | Comportamento Esperado | Valor de Teste |
|---------|------------|------------------------|----------------|
| C1 | Salário ≤ 2.259,20 | Isento | 2000 |
| C2 | 2.259,21 ≤ Salário ≤ 2.826,65 | 7,5% - 169,44 | 2500 |
| C3 | 2.826,66 ≤ Salário ≤ 3.751,05 | 15% - 381,44 | 3500 |
| C4 | 3.751,06 ≤ Salário ≤ 4.664,68 | 22,5% - 682,77 | 4500 |
| C5 | Salário > 4.664,68 | 27,5% - 896,00 | 20000 |
| C6 | Salário < 0 | Erro | -1000 |

---

## 🧩 Testes de Unidade — `CalculaImpostoDeRendaTest.java`

Os testes implementam todos os **casos de equivalência** e **limites válidos/inválidos** conforme os caminhos do GFC, utilizando **JUnit 5**.

```bash
mvn test
```

Cada teste aplica:
- **assertEquals(valorEsperado, valorObtido, 0.01)** → tolerância de centavos;
- **assertThrows()** → para valores inválidos (salário negativo).

---

## 📈 Cobertura de Testes

✔️ **Todos os caminhos independentes** do GFC foram percorridos  
✔️ **100% dos nós e arcos** foram executados  
✔️ **Partições de equivalência** e **valores limite** totalmente cobertos  

---

## 🚀 Execução

1. Instale o **Maven**:
   ```bash
   https://maven.apache.org/install.html
   ```

2. Compile o projeto:
   ```bash
   mvn clean compile
   ```

3. Execute os testes:
   ```bash
   mvn test
   ```

---

## 📚 Conclusão

O projeto demonstra a aplicação prática dos **conceitos de Qualidade e Teste de Software**, integrando:
- **Critérios funcionais e estruturais**;
- **Modelagem de GFC e cálculo de complexidade ciclomática**;
- **Validação via testes automatizados (JUnit 5)**;
- **Cobertura total dos cenários de cálculo de IR da Receita Federal**.
