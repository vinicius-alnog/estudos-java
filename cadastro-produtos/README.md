# Cadastro de Produtos

Aplicação em Java para cadastro de diferentes tipos de produtos com exibição de etiquetas de preço.

## O que o programa faz

O usuário informa quantos produtos deseja cadastrar e, para cada um, escolhe o tipo:

- **Common** — produto comum com nome e preço
- **Used** — produto usado com nome, preço e data de fabricação
- **Imported** — produto importado com nome, preço e taxa alfandegária

Ao final, o programa exibe a etiqueta de preço de todos os produtos cadastrados.

## Conceitos Aplicados

- Herança: **UsedProduct** e **ImportedProduct** herdam de Product
- Polimorfismo: cada tipo de produto tem seu próprio **toString**
- Listas com **ArrayList**
- Leitura de dados com **Scanner**
- Formatação de datas com **SimpleDateFormat**

## Autor

Vinicius Nogueira