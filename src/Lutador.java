abstract class Lutador {
    protected String nome;
    protected int vida;
    protected int STR, DEX, CON, AGI, INT, WIL;
    protected Arma arma;
    protected PoderEspecial poder;
    protected boolean defendendo = false;
    protected int poderValor;
    protected int pontosDisponiveis = 100; // pontos para gastar na loja

    public Lutador(String nome, Arma arma, PoderEspecial poder, int poderValor) {
        this.nome = nome;
        this.arma = arma;
        this.poder = poder;
        this.vida = 100;
        this.STR = 10;
        this.DEX = 10;
        this.CON = 10;
        this.AGI = 10;
        this.INT = 10;
        this.WIL = 10;
        this.poderValor = poderValor;
    }

    public String getNome() { return nome; }
    public int getVida() { return vida; }

    public void atacar(Lutador alvo) {
        int danoBase = STR + arma.getBonusAtaque();
        int defesaAlvo = alvo.defendendo ? (alvo.CON + alvo.WIL)/2 : alvo.CON/2;
        int danoFinal = danoBase - defesaAlvo;
        if (danoFinal < 0) danoFinal = 0;
        alvo.vida -= danoFinal;
        if (alvo.vida < 0) alvo.vida = 0;
        System.out.println(nome + " atacou " + alvo.getNome() + " causando " + danoFinal + " de dano!");
    }



    public void usarPoder(Lutador alvo) {
        // Se o poder for de cura, só aplica no próprio lutador
        if (this.poder instanceof PoderCura) {
            ((PoderCura)this.poder).usarPoder(this);
        } else {
            // Caso ofensivo: aplica no alvo
            poder.usarPoder(alvo);
        }
    }


    public void defender() {
        defendendo = true;
        System.out.println(nome + " está defendendo!");
    }

    public boolean estaVivo() { return vida > 0; }

    public void resetDefesa() { defendendo = false; }

    public void mostrarAtributos() {
        System.out.println("\nLutador: " + nome + " | Vida: " + vida + " | Pontos loja: " + pontosDisponiveis);
        System.out.println("Força: " + STR + " | Destreza: " + DEX + " | Constituição: " + CON +
                " | Agilidade: " + AGI + " | Inteligência: " + INT + " | Vontade: " + WIL);
        System.out.println("Arma: " + arma.getNome() + " | Poder Especial Valor: " + poderValor);
    }


    public void aumentarAtributo(int escolha, int valor) {
        switch(escolha) {
            case 1 -> STR += valor;
            case 2 -> DEX += valor;
            case 3 -> CON += valor;
            case 4 -> AGI += valor;
            case 5 -> INT += valor;
            case 6 -> WIL += valor;
        }
    }
}