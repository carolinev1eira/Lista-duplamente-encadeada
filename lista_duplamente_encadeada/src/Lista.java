public class Lista {

    private Celula primeira;
    private Celula ultima;
    private int totalDeElementos = 0;

    public void adicionarNoInicio(Object elemento) {
        Celula nova = new Celula(null, primeira, elemento);
        if (totalDeElementos == 0) {
            primeira = ultima = nova;
        } else {
            primeira.setAnterior(nova);
            primeira = nova;
        }
        totalDeElementos++;
    }

    public void adicionarNoFinal(Object elemento) {
        if (totalDeElementos == 0) {
            adicionarNoInicio(elemento);
        } else {
            Celula nova = new Celula(ultima, null, elemento);
            ultima.setProxima(nova);
            ultima = nova;
            totalDeElementos++;
        }
    }

    public void adicionarPorPosicao(int posicao, Object elemento) {
        if (posicao == 0) {
            adicionarNoInicio(elemento);
        } else if (posicao == totalDeElementos) {
            adicionarNoFinal(elemento);
        } else {
            Celula anterior = pegaCelula(posicao - 1);
            Celula proxima = anterior.getProxima();
            Celula nova = new Celula(anterior, proxima, elemento);
            anterior.setProxima(nova);
            proxima.setAnterior(nova);
            totalDeElementos++;
        }
    }

    private Celula pegaCelula(int posicao) {
        if (posicao < 0 || posicao >= totalDeElementos) {
            System.out.println("Posição inválida!!");
            return null;
        }

        Celula atual = primeira;
        for (int i = 0; i < posicao; i++) {
            atual = atual.getProxima();
        }
        return atual;
    }

    public void listar() {
        Celula atual = primeira;
        while (atual != null) {
            System.out.print(atual.getElemento());
            if (atual.getProxima() != null) {
                System.out.print(" - ");
            }
            atual = atual.getProxima();
        }
        System.out.println();
    }

    public int tamanho() {
        return totalDeElementos;
    }
}


