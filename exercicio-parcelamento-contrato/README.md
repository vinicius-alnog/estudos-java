# Parcelamento de Contrato

Sistema em Java para automatizar o processamento de contratos com geração de parcelas e cálculo de juros via serviço de pagamento online.

---

## Como funciona

O programa lê os dados de um contrato (número, data e valor total) e o número de meses para parcelamento. A partir disso, gera as parcelas a serem pagas, sendo a primeira parcela um mês após a data do contrato, a segunda dois meses após e assim por diante.

O processamento das parcelas é feito através de um serviço de pagamento online. Atualmente o serviço utilizado é o **PayPal**, que aplica:

- **Juros simples de 1%** ao mês sobre cada parcela
- **Taxa de pagamento de 2%** sobre o valor de cada parcela

---

## Exemplo de Uso

```
Entre os dados do contrato:
Número do contrato: 8028
Data (dd/MM/yyyy): 25/06/2018
Valor do contrato: 600.00
Digite o número de parcelas: 3

Parcelas:
25/07/2018 - R$ 206.00
25/08/2018 - R$ 208.00
25/09/2018 - R$ 210.00
```

---

## Estrutura do Projeto

```
src/
├── application/
│   └── App.java                      → classe principal
├── entities/
│   ├── Contrato.java                 → dados do contrato e lista de parcelas
│   └── Parcelas.java                 → data e valor de cada parcela
└── services/
    ├── ServicoPagamentoOnline.java   → interface do serviço de pagamento
    ├── ServicoPaypal.java            → implementação com juros e taxa do PayPal
    └── ServicoContrato.java          → processa o contrato e gera as parcelas
```

---

## Conceitos Aplicados

* **Interface:** `ServicoPagamentoOnline` define o contrato de pagamento, permitindo trocar o serviço facilmente no futuro
* **Injeção de dependência:** `ServicoContrato` recebe qualquer implementação de `ServicoPagamentoOnline`
* **Encapsulamento:** atributos privados com getters e setters
* **LocalDate e DateTimeFormatter:** manipulação e formatação de datas
* **Coleções:** lista de parcelas gerenciada com `ArrayList`
* **Juros simples:** cálculo de juros aplicado individualmente em cada parcela

---

## Autor

Vinicius Nogueira
* GitHub: **@vinicius-alnog**
* LinkedIn: **Vinicius Nogueira**