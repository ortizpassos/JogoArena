class PoderFuria implements PoderEspecial {
    private int valor;
    public PoderFuria(int valor) { this.valor = valor; }
    public void usarPoder(Lutador alvo) {
        int dano = valor;
        alvo.vida -= dano;
        if (alvo.vida < 0) alvo.vida = 0;
        System.out.println(alvo.getNome() + " sofreu " + dano + " de dano com Fúria!");
    }
}


