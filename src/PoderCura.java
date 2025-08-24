class PoderCura implements PoderEspecial {
    private int valor;
    public PoderCura(int valor) { this.valor = valor; }

    // Usado somente no próprio lutador
    public void usarPoder(Lutador alvo) {
        // Só cura se alvo for o próprio lutador
        if (alvo != null) {
            alvo.vida += valor;
            if (alvo.vida > 100) alvo.vida = 100; // Limite da vida
            System.out.println(alvo.getNome() + " recuperou " + valor + " de vida com Cura!");
        }
    }
}
