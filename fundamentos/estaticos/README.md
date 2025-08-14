## Metodos STATIC

### O que são Métodos Estáticos?
Métodos estáticos são métodos que pertencem à classe, e não a uma instância específica da classe. Eles podem ser chamados sem a necessidade de criar um objeto da classe. Isso é útil para operações que não dependem do estado de um objeto específico.

### Diferença entre Métodos Estáticos e Não Estáticos em Java

Método Estático (static) Pertence à classe. Pode ser chamado sem criar objeto.

```bash
Math.sqrt(9); // O método sqrt da classe Math é estático.
```

### Metodo Não Estático (não static) Pertence ao objeto. É chamado em uma instância da classe.


```bash
public class Pessoa {
    public void digaOla() {
        System.out.println("Olá! Eu sou um método de objeto.");
    }
}

```
```bash
public class Teste {
    public static void main(String[] args) {
        Pessoa p = new Pessoa(); // Cria um objeto
        p.digaOla(); // Chama o método no objeto
    }
}
```


### Resumo Visual

Tipo	      Palavra-chave  	  Como acessar	             Exemplo de uso
Estático	      static	   NomeDaClasse.metodo()	     Math.sqrt(9)
Não estático	(sem static)	 objeto.metodo()	        pessoa.digaOla()
