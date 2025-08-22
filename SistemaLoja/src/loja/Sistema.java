package loja;



import java.util.ArrayList;

import java.util.InputMismatchException;

import java.util.Scanner;



public class Sistema {

    

    private ArrayList<Produto> produtos;



    public Sistema() {

        this.produtos = new ArrayList<Produto>();

    }

     

    public void cadastrarProduto(Scanner scanner) throws ValorInvalidoException, MaterialInvalidoException, VoltagemInvalidaException {

        System.out.println("Cadastrando produto!");

        

        System.out.println("Digite o nome do produto:");

        String nome = scanner.nextLine();

        

        System.out.println("Digite o código do produto:");

        int codigo = 0;

        try {

            codigo = scanner.nextInt();

        } catch (InputMismatchException e) {

            scanner.nextLine();

            throw new ValorInvalidoException("O valor é inválido");

        }

        scanner.nextLine();

    

        System.out.println("Digite o preço do produto:");

        double preco = 0.0;

        try {

            preco = scanner.nextDouble();

            if (preco <= 0.0) {

                throw new ValorInvalidoException("O valor é inválido");

            }

        } catch (InputMismatchException e) {

            scanner.nextLine();

            throw new ValorInvalidoException("O valor é inválido");

        }

        scanner.nextLine();

        

        System.out.println("Digite a opção que você quer cadastrar");

        System.out.println("1- Móvel");

        System.out.println("2- Eletrodoméstico");

        int opcao = 0;

        try {

            opcao = scanner.nextInt();

        } catch (InputMismatchException e) {

            scanner.nextLine();

            throw new ValorInvalidoException("O valor é inválido");

        }

        scanner.nextLine();

        

        switch (opcao) {

            case 1:

                cadastrarMovel(scanner, nome, codigo, preco);

                break;

            case 2:

                cadastrarEletro(scanner, nome, codigo, preco);

                break;

            default:

                System.out.println("Opção inválida!");

                break;

        }    

    }

    

    private void cadastrarMovel(Scanner scanner, String nome, int codigo, double preco) throws MaterialInvalidoException {

        System.out.println("Digite o material do móvel:");

        String material = scanner.nextLine();

        

        if (!material.equals("madeira") && !material.equals("metal") && !material.equals("vidro")) {

            throw new MaterialInvalidoException("O material é inválido!");

        }



        Movel movel = new Movel(nome, codigo, preco, material);

        produtos.add(movel);

    }

    

    private void cadastrarEletro(Scanner scanner, String nome, int codigo, double preco) throws VoltagemInvalidaException {

        System.out.println("Digite a voltagem:");

        int voltagem = 0;

        try {

            voltagem = scanner.nextInt();

            if (voltagem != 120 && voltagem != 220) {

                throw new VoltagemInvalidaException("Voltagem inválida!");

            }

        } catch (InputMismatchException e) {

            scanner.nextLine();

            throw new VoltagemInvalidaException("Voltagem inválida!");

        }

        scanner.nextLine();



        Eletro eletro = new Eletro(nome, codigo, preco, voltagem);

        produtos.add(eletro);

    }

    

    public void listar() {

        if(produtos.size() == 0) {

            System.out.println("Nenhum produto cadastrado!");

        } else {

            for (Produto produto : produtos) {

                produto.exibirInfo();

            }

        }    

    }

    

    public Produto buscar(Scanner scanner) {

        System.out.println("Digite um código");

        int codigoProcurado = 0;

        try {

            codigoProcurado = scanner.nextInt();

        } catch (InputMismatchException e) {

            System.out.println("Produto não cadastrado!");

            scanner.nextLine();

            return null;

        }

        scanner.nextLine();



        for (Produto produto : produtos) {

            if(produto.getCod() == codigoProcurado) {

                System.out.println("Produto cadastrado");

                produto.exibirInfo();

                return produto;

            }

        }

        System.out.println("Produto não cadastrado!");

        return null;    

    }

    

    public void remover(Scanner scanner) {

        System.out.println("Digite um código");

        int codigoProcurado = 0;

        try {

            codigoProcurado = scanner.nextInt();

        } catch (InputMismatchException e) {

            System.out.println("Produto nao cadastrado!");

            scanner.nextLine();

            return;

        }

        scanner.nextLine();

        

        for (int i = 0; i < produtos.size(); i++) {

            if (produtos.get(i).getCod() == codigoProcurado) {

                produtos.remove(i);

                System.out.println("Produto removido com sucesso!");

                return;

            }

        }

        System.out.println("Produto nao cadastrado!");    

    }

}