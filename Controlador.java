public class Controlador {

    public static final int novaPartida = 1;
    public static final int carregarPartida = 2;
    public static final int consultarRanking = 3;
    public static final int sair = 4;

    private Partida partidaAtual;
    private String erro;

    public Partida getPartidaAtual() {
        return partidaAtual;
    }

    public String getErro() {
        return erro;
    }

    public boolean menuInicial(int escolha, String nome, int classe) {
        this.erro = null;
        try {
            switch (escolha) {
                case novaPartida:
                    this.partidaAtual = new Partida(nome, classe);
                    return true;
                case carregarPartida:
                    return true;
                case consultarRanking:
                    return true;
                case sair:
                    return true;
                default:
                    throw new JogoException("escolha invalida: " + escolha);
            }
        } catch (JogoException e) {
            this.erro = e.getMessage();
            return false;
        } catch (Exception e) {
            this.erro = "erro em menu: " + e.getMessage();
            return false;
        }
    }

    public String atacar() {
        this.erro = null;
        if (partidaAtual == null) {
            this.erro = "Sem partida rolando";
            return null;
        }
        try {
            return partidaAtual.atacar();
        } catch (JogoException e) {
            this.erro = e.getMessage();
            return null;
        }
    }

    public String defender() {
        this.erro = null;
        if (partidaAtual == null) {
            this.erro = "Sem partida rolando";
            return null;
        }
        try {
            return partidaAtual.defender();
        } catch (JogoException e) {
            this.erro = e.getMessage();
            return null;
        }
    }

    public String usarHabilidade() {
        this.erro = null;
        if (partidaAtual == null) {
            this.erro = "Sem partida rolando";
            return null;
        }
        try {
            return partidaAtual.usarHabilidade();
        } catch (JogoException e) {
            this.erro = e.getMessage();
            return null;
        }
    }

    public String usarPocao() {
        this.erro = null;
        if (partidaAtual == null) {
            this.erro = "Sem partida rolando";
            return null;
        }
        try {
            if (partidaAtual.isAguardandoEncontro()) {
                return partidaAtual.pocaoEntreEncontros();
            } else {
                return partidaAtual.usarPocao();
            }
        } catch (JogoException e) {
            this.erro = e.getMessage();
            return null;
        }
    }

    public String proximoEncontro() {
        this.erro = null;
        if (partidaAtual == null) {
            this.erro = "Sem partida rolando";
            return null;
        }
        try {
            return partidaAtual.proximoEncontro();
        } catch (JogoException e) {
            this.erro = e.getMessage();
            return null;
        }
    }
}