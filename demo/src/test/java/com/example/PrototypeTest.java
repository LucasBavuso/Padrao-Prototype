package com.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PrototypeTest {

    @Test
    @DisplayName("Cenário 1: Deve clonar o objeto mantendo as propriedades idênticas em instâncias de memória diferentes")
    public void deveClonarObjetoComSucesso() {
        ItemCardapio pizzaBase = new ItemCardapio("Pizza Margherita", 40.0);
        pizzaBase.adicionarIngrediente("Molho");
        pizzaBase.adicionarIngrediente("Muçarela");

        ItemCardapio pizzaClonada = pizzaBase.clone();

        assertNotSame(pizzaBase, pizzaClonada, "O clone e o original não devem apontar para a mesma instância.");

        assertEquals(pizzaBase.getNome(), pizzaClonada.getNome());
        assertEquals(pizzaBase.getPreco(), pizzaClonada.getPreco());
        assertEquals(pizzaBase.getIngredientes().size(), pizzaClonada.getIngredientes().size());
    }

    @Test
    @DisplayName("Cenário 2: Alterações na lista de ingredientes do clone NÃO devem afetar o objeto original (Deep Copy)")
    public void deveGarantirDeepCopyNosIngredientes() {
        ItemCardapio hamburguerBase = new ItemCardapio("Burger Clássico", 20.0);
        hamburguerBase.adicionarIngrediente("Pão");
        hamburguerBase.adicionarIngrediente("Carne");

        ItemCardapio pedidoCliente = hamburguerBase.clone();
        pedidoCliente.setNome("Burger Clássico com Bacon");
        pedidoCliente.setPreco(25.0);
        pedidoCliente.adicionarIngrediente("Bacon"); 

        assertEquals("Burger Clássico com Bacon", pedidoCliente.getNome());
        assertEquals(25.0, pedidoCliente.getPreco());
        assertTrue(pedidoCliente.getIngredientes().contains("Bacon"));
        assertEquals(3, pedidoCliente.getIngredientes().size());

        assertEquals("Burger Clássico", hamburguerBase.getNome());
        assertEquals(20.0, hamburguerBase.getPreco());
        assertFalse(hamburguerBase.getIngredientes().contains("Bacon"), 
            "ERRO: O objeto original foi modificado! A cópia da lista foi do tipo Shallow Copy.");
        assertEquals(2, hamburguerBase.getIngredientes().size());
    }
}