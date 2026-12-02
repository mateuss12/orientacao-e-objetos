void main() {
    //int[] array = new int[5];
    // IO.println(array.length);

    List<String> listaProdutos = new ArrayList<>();
    listaProdutos.add("Mouse");
    listaProdutos.add("Teclado");
    //IO.println(listaProdutos.size());
    //IO.println(listaProdutos.getFirst());

    try (BufferedReader leitor = new BufferedReader(new FileReader("C:\\Users\\mateus.viana\\IdeaProjects\\app\\produto.txt"))) {
        String linha;
        while ((linha = leitor.readLine()) != null) {
            listaProdutos.add(linha);
        }
    } catch (FileNotFoundException e) {
        throw new RuntimeException(e);
    } catch (IOException e) {
        throw new RuntimeException(e);
    }

    IO.println(listaProdutos.size());

    //try {
        //IO.println(listaProdutos.get(1));
    //} catch (IndexOutOfBoundsException e) {
        //IO.println("Voce tentou acessar um elemento inexistente da lista");
    //} catch (Exception e) {
        //IO.println("erro desconhecido");
    //} finally {
        //IO.println("Passamos por todo o bloco try/catch");
    //}
    //IO.println(listaProdutos.contains("Mouse"));
    //IO.println(listaProdutos.remove(0));
    //IO.println(listaProdutos.contains("Mouse"));


    //Set<String> cupomDesconto = new HashSet<>();
   //cupomDesconto.add("CUPOM10");
    //cupomDesconto.add("CUPOM10");
    //IO.println(cupomDesconto.size());

    //Set<String> listaDeEmails = new HashSet<>();
    //IO.println("Inseriu? " + listaDeEmails.add("luiz@email.com"));
    //IO.println("Inseriu? " + listaDeEmails.add("ana@email.com"));
    //IO.println("Inseriu? " + listaDeEmails.add("luiz@email.com"));
    //IO.println(listaDeEmails.size());
//
    //Map<String, Integer> estoquePorCodigoProduto = new HashMap<>();
    //estoquePorCodigoProduto.put("PROD1", 10);
    //estoquePorCodigoProduto.put("PROD2", 20);
    //estoquePorCodigoProduto.put("PROD3", 15);
    //estoquePorCodigoProduto.put("PROD4", 5);

    //if (estoquePorCodigoProduto.containsKey("PROD3")) {
        //IO.println(estoquePorCodigoProduto.get("PROD3"));
    //}
    //IO.println(estoquePorCodigoProduto.get("PROD1"));
}