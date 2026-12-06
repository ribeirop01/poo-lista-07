# poo-lista-07

Questão 1 – Hierarquia das Exceções em Java

Em Java, todas as exceções e erros fazem parte da hierarquia da classe "Throwable".

- Throwable: classe principal de todos os erros e exceções.
- Exception: representa situações excepcionais que podem ser tratadas pelo programa.
- RuntimeException: representa exceções que ocorrem durante a execução, geralmente relacionadas a erros de programação, como divisão por zero e acesso a índices inválidos.
- Error: representa problemas graves relacionados à execução da aplicação ou da máquina virtual Java, geralmente não sendo tratados pelo programa.

Questão 2 – Try-with-resources

O try-with-resources é um recurso introduzido no Java 7 que permite gerenciar recursos automaticamente, fechando-os ao final da execução do bloco "try".

Ele deve ser utilizado quando trabalhamos com recursos que precisam ser fechados, como arquivos, conexões e fluxos de dados.

As interfaces compatíveis são "AutoCloseable" e "Closeable", sendo que "Closeable" herda de "AutoCloseable".

Questão 3 – Multi-catch

O multi-catch foi introduzido no Java 7 e permite tratar diferentes tipos de exceções em um único bloco "catch".

Para utilizá-lo, os tipos de exceção devem ser separados pelo operador "|".

O principal cuidado é não utilizar exceções relacionadas por herança no mesmo multi-catch, como uma classe e sua subclasse, pois isso gera erro de compilação.
