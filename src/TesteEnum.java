import dominio.*;

void main() {
    Cliente cliente = new Cliente("Luiz", "luiz@gmail.com", "luizreal","Rua 1");
    Produto produto = new Produto("mouse", 35.00, 10, true);
    ItemPedido itemPedido = new ItemPedido(produto, 1);
    List<ItemPedido> itens = new ArrayList<>();
    itens.add(itemPedido);

    Pedido pedido = new Pedido();
    pedido.setCliente(cliente);
    pedido.setItensPedido(itens);
    pedido.setStatus(StatusPedido.ENVIADO);

    IO.println(pedido.getStatus());

    if (StatusPedido.PAGO.equals(pedido.getStatus())) {
        IO.println("O pedido foi pago");
    }

    IO.println(pedido.getMensagemStatus());

    for (StatusPedido statusPedido : StatusPedido.values()) {
        IO.println("nome do status: "+statusPedido.name()+ " | Ordem: "+statusPedido.ordinal());
    }

    ResumoPedido resumoPedido = new ResumoPedido(pedido.getCliente().getNome(), -100, pedido.getStatus());
    resumoPedido = new ResumoPedido(pedido.getCliente().getNome(), -100, StatusPedido.ENTREGUE);
    IO.println(pedido);
    IO.println(resumoPedido);
}

