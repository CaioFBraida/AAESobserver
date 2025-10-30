import observer.Cliente;
import observer.Mercado;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ClienteTest {

    @Test
    void deveNotificarUmCliente() {
        Mercado mercado = new Mercado(1, "Mercado Central", "Juiz de Fora", "Centro");
        Cliente cliente = new Cliente("Cliente 1");
        cliente.assinar(mercado);
        mercado.lancarPromocao();
        assertEquals("Cliente 1, promoção lançada no Mercado{id=1, nome='Mercado Central', cidade='Juiz de Fora', bairro='Centro'}", cliente.getUltimaNotificacao());
    }

    @Test
    void deveNotificarClientes() {
        Mercado mercado = new Mercado(1, "Mercado Central", "Juiz de Fora", "Centro");
        Cliente cliente1 = new Cliente("Cliente 1");
        Cliente cliente2 = new Cliente("Cliente 2");
        cliente1.assinar(mercado);
        cliente2.assinar(mercado);
        mercado.lancarPromocao();
        assertEquals("Cliente 1, promoção lançada no Mercado{id=1, nome='Mercado Central', cidade='Juiz de Fora', bairro='Centro'}", cliente1.getUltimaNotificacao());
        assertEquals("Cliente 2, promoção lançada no Mercado{id=1, nome='Mercado Central', cidade='Juiz de Fora', bairro='Centro'}", cliente2.getUltimaNotificacao());
    }

    @Test
    void naoDeveNotificarCliente() {
        Mercado mercado = new Mercado(1, "Mercado Central", "Juiz de Fora", "Centro");
        Cliente cliente = new Cliente("Cliente 1");
        mercado.lancarPromocao();
        assertEquals(null, cliente.getUltimaNotificacao());
    }

    @Test
    void deveNotificarClienteMercadoCentro() {
        Mercado mercadoA = new Mercado(1, "Mercado Central", "Juiz de Fora", "Centro");
        Mercado mercadoB = new Mercado(2, "Mercado Bairro", "Juiz de Fora", "Bairro");
        Cliente cliente1 = new Cliente("Cliente 1");
        Cliente cliente2 = new Cliente("Cliente 2");
        cliente1.assinar(mercadoA);
        cliente2.assinar(mercadoB);
        mercadoA.lancarPromocao();
        assertEquals("Cliente 1, promoção lançada no Mercado{id=1, nome='Mercado Central', cidade='Juiz de Fora', bairro='Centro'}", cliente1.getUltimaNotificacao());
        assertEquals(null, cliente2.getUltimaNotificacao());
    }
}