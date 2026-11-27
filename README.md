# O QUE É MOCK?

Mock nada mais é do que uma simulação de uma classe. Isso significa que, mesmo sem possuir dados/recursos para construir um objeto da classe, o mock toma o lugar e consegue simular seus métodos. Muito útil para testes de API e inteligência artificial, os quais usam uma metodologia de token/limite de uso.

## COMO USAR MOCK EM JAVA

Em java, criamos um projeto maven e adicionamos o Mockito(biblioteca de Mock para testes em java) como dependência. Com o mockito em mãos, podemos começar a fazer os mocks. Primeiro, criamos o objeto mock(simulação de um objeto real/concreto):

```Pessoa pessoa = mock(Pessoa.class);```

Dessa forma, temos um mock para pessoa. Porém, esse mock não faz nada, ao chamar métodos o mock não saberá o que fazer, isso porquê precisamos informá-lo como reagir aos métodos chamados para a pessoa

```when(pessoa.tomarBanho()).thenReturn("Tomei meu banho, tô cheirouso")```

Assim, quando o método tomarBanho for chamado dentro de um teste com mock, o retorno do método será "Tomei meu banho, tô cheirouso".

Desse modo, conseguimos simular o comportamento de métodos quando não tivermos acesso total a criação das classes, seja por limitação de token ou por limitação do projeto em si(BackEnd sendo testado sem estar pronto por exemplo).

Agora, para o teste, podemos fazer um assert dentro de um @Test para verificar se a saída é a esperada:

```assertEquals("Tomei meu banho, tô cheirouso", pessoa.tomarBanho())```

O exemplo acima compara strings e verifica se são iguais, esse é apenas um exemplo pequeno para mock. O correto é emular classes que ainda não podem ser criadas para testar classes que USAM as classes não criadas
