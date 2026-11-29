package controle;

import modelo.Carta;
import modelo.EstadoJogo;
import modelo.Jogador;
import modelo.Jogo;
import modelo.ResultadoComparacao;
import modelo.TipoAtributoCarta;
import modelo.TipoJogador;
import modelo.TipoJogadorString;
import view.IViewJogo;
import view.ViewJogo;

public class ControleJogo 
{
	Jogador humano = new Jogador();
	Jogador maquina = new Jogador();
	
	private Jogo jogo = new Jogo(humano, maquina);
	private TipoJogadorString tjString = new TipoJogadorString();
	
	private IViewJogo viewJogo;
	private ControleCarta controleCarta;
	private ControleBaralho controleBaralho;
	private ControleMao controleMao;
	
	public ControleJogo(ControleBaralho controleBaralho, ControleCarta controleCarta, ControleMao controleMao)
	{
		this.controleBaralho = controleBaralho;
		this.controleCarta = controleCarta;
		this.controleMao = controleMao;
	}
	
	public void setViewJogo(IViewJogo viewJogo)
	{
		this.viewJogo = viewJogo;
	}
	
	public Jogador getJogadorPorTipo(TipoJogador tipoJogador)
	{
		return (tipoJogador == TipoJogador.HUMANO) ? humano : maquina;
	}
	
	public void reset()
	{
		removerCartasGeral();
		jogo.resetRodadaAtual();
		humano.resetPontos();
		maquina.resetPontos();
		viewJogo.resetElementos();
	}
	
	public void iniciarPartida()
	{
		reset();
		controleBaralho.setTotalCartas(getTotalRodadas());
		viewJogo.atualizarTextoTotalRodadas();
		controleBaralho.prepararBaralho();
		distribuirCartasMao();
		viewJogo.abrirMenuSelecaoCarta();
	}
	
	public void removerCartasGeral()
	{
		controleBaralho.removerTodasCartas();
		controleMao.removerTodasCartas();
	}
	
	public void distribuirCartasMao()
	{
		controleMao.distribuirCartasMao(TipoJogador.HUMANO);
		controleMao.distribuirCartasMao(TipoJogador.MAQUINA);
	}
	
	public void jogarRodada()
	{
		escolherCartaMaquina();
		removerCartaJogadaMao();
		compararKartsParaEasterEgg();
		setImagemsComparacaoAtributos();
		finalizarRodada();
	}
	
	public void escolherCartaMaquina()
	{
		controleMao.escolherCartaMaquina();
	}
	
	public void proximaRodada()
	{
		humano.resetPontosRodada();
		maquina.resetPontosRodada();
		jogo.incrementarRodadaAtual();
		viewJogo.limparElementosRodada();
		viewJogo.setTextoBotaoNenhumaCarta();
		viewJogo.setIsBtnTrocarCartaEnabled(false);
		viewJogo.setIsBtnJogarEnabled(false);
		viewJogo.atualizarTextoPontos();
		viewJogo.atualizarTextoRodada();
		viewJogo.abrirMenuSelecaoCarta();
		
		setEstadoJogo(EstadoJogo.CARTA_NAO_ESCOLHIDA);
	}
	
	public void proximaRodadaDesempate()
	{
		viewJogo.mostrarAvisoDesempate();
		setTotalRodadas(getTotalRodadas() + 1);
		viewJogo.setTextoTotalRodadasDesempate();
		controleMao.distribuirCartasDesempate();
		proximaRodada();
	}
	

	public void finalizarRodada()
	{
		viewJogo.atualizarTextoRodada();
		viewJogo.setIsBtnTrocarCartaEnabled(false);
		
		int totalAtribMaiorHumano = controleCarta.getTotalAtributosMaiores(TipoJogador.HUMANO);
		int totalAtribMaiorMaquina = controleCarta.getTotalAtributosMaiores(TipoJogador.MAQUINA);
		
		Carta cartaHumano = controleCarta.getCartaEscolhidaPorTipoJogador(TipoJogador.HUMANO);
		Carta cartaMaquina = controleCarta.getCartaEscolhidaPorTipoJogador(TipoJogador.MAQUINA);
		
		humano.adicionarPontosRodada(totalAtribMaiorHumano);
		maquina.adicionarPontosRodada(totalAtribMaiorMaquina);
		
		if (totalAtribMaiorHumano != totalAtribMaiorMaquina)
		{
			getJogadorPorTipo(controleCarta.getJogadorVencedorAtributos()).adicionarPontoPartida();
		}
		
		EstadoJogo estadoJogo = EstadoJogo.RODADA_FINALIZADA;
		
		if (deveFinalizarPartida())
		{
			viewJogo.setTextoBotaoFinalizarPartida();
			estadoJogo = isPartidaEmpatada() ? EstadoJogo.RODADA_DESEMPATE : EstadoJogo.PARTIDA_FINALIZADA;
		}
		
		setEstadoJogo(estadoJogo);
		
		viewJogo.setIsBtnTrocarCartaEnabled(false);
		viewJogo.setIsBtnJogarEnabled(true);
		
		viewJogo.atualizarElementosRodada();
		mostrarCoroaGanhando();
		mostrarIncrementoPonto();
	}
	
	public void removerCartaJogadaMao()
	{
		controleMao.removerCartaJogadaMao();
	}
	
	public boolean deveFinalizarPartida()
	{
		return jogo.isUltimaRodada();
	}
	
	public int getRodadaAtual()
	{
		return jogo.getRodadaAtual();
	}
	
	public String getStringVencedor()
	{	
		return tjString.getTipoJogadorString(jogo.getVencedorPartida());
	}
	
	public int getTotalRodadas()
	{
		return jogo.getTotalRodadas();
	}
	
	public void setTotalRodadas(int quantidade)
	{
		jogo.setTotalRodadas(quantidade);
	}
	
	public int getPontosRodada(TipoJogador tipoJogador)
	{	
		return getJogadorPorTipo(tipoJogador).getPontosRodada();
	}
	
	public int getPontosPartida(TipoJogador tipoJogador)
	{
		return getJogadorPorTipo(tipoJogador).getPontosPartida();
	}
	
	public boolean isPartidaEmpatada()
	{
		return humano.getPontosPartida() == maquina.getPontosPartida();
	}
	
	public EstadoJogo getEstadoJogo()
	{
		return jogo.getEstadoJogo();
	}
	
	public void setEstadoJogo(EstadoJogo estado)
	{
		if (getEstadoJogo() != estado)
		{
			jogo.setEstadoJogo(estado);
		}
	}
	
	public void finalizarPartida()
	{
		viewJogo.mostrarEsconderElementosFimPartida();
		setEstadoJogo(EstadoJogo.RESULTADO_PARTIDA);
	}
	
	public void selecionarCarta(Carta carta)
	{
		controleMao.getMaoPorTipoJogador(TipoJogador.HUMANO).setCartaEscolhida(carta);
		
		setEstadoJogo(EstadoJogo.CARTA_ESCOLHIDA);
		viewJogo.setTextoBotaoJogar();
		viewJogo.setIsBtnJogarEnabled(true);

		viewJogo.atualizarTextoCartaHumano();
		viewJogo.atualizarTextoAtributosHumano();
		
		viewJogo.atualizarImagemCartaHumano(controleCarta.getImagem(TipoJogador.HUMANO));
		
		viewJogo.setIsBtnTrocarCartaEnabled(true);
	}
	
	public void processarJogo()
	{
		EstadoJogo estadoJogo = getEstadoJogo();
		
		switch (estadoJogo)
		{
			case CARTA_ESCOLHIDA:
				jogarRodada();
				break;
			case RODADA_DESEMPATE:
				proximaRodadaDesempate();
				break;
			case RODADA_FINALIZADA:
				proximaRodada();
				break;	
			case PARTIDA_FINALIZADA:
				finalizarPartida();
				break;
			case RESULTADO_PARTIDA:
				viewJogo.voltarMenuTitulo();
			default:	
		}
	}

	public void compararKartsParaEasterEgg()
	{
		String nomeCartaHumano = controleCarta.getNome(TipoJogador.HUMANO);
		String nomeCartaMaquina = controleCarta.getNome(TipoJogador.MAQUINA);
		
		final String QUACKER = "Quacker";
		final String PIRANHA_PROWLER = "Piranha Prowler";
		final String FLAME_RUNNER = "Flame Runner";
		final String MACH_BIKE = "Mach Bike";
		
		if ((nomeCartaHumano.equals(QUACKER) && nomeCartaMaquina.equals(PIRANHA_PROWLER)) || (nomeCartaHumano.equals(PIRANHA_PROWLER) && nomeCartaMaquina.equals(QUACKER)))
		{
			viewJogo.mostrarTextoEasterEggBumpfest();
		}
		else if ((nomeCartaHumano.equals(MACH_BIKE) && nomeCartaMaquina.equals(FLAME_RUNNER)) || (nomeCartaHumano.equals(FLAME_RUNNER) && nomeCartaMaquina.equals(MACH_BIKE)))
		{
			viewJogo.mostrarTextoEasterEggMeta();
		}
	}
	
	public void setImagemsComparacaoAtributos() 
	{
		viewJogo.setImagemBaseadoComparacaoAtributos(controleCarta.getResultadoComparacaoAtrib(TipoAtributoCarta.SPEED), TipoAtributoCarta.SPEED);
		viewJogo.setImagemBaseadoComparacaoAtributos(controleCarta.getResultadoComparacaoAtrib(TipoAtributoCarta.WEIGHT), TipoAtributoCarta.WEIGHT);
		viewJogo.setImagemBaseadoComparacaoAtributos(controleCarta.getResultadoComparacaoAtrib(TipoAtributoCarta.ACCEL), TipoAtributoCarta.ACCEL);
		viewJogo.setImagemBaseadoComparacaoAtributos(controleCarta.getResultadoComparacaoAtrib(TipoAtributoCarta.HANDLING), TipoAtributoCarta.HANDLING);
		viewJogo.setImagemBaseadoComparacaoAtributos(controleCarta.getResultadoComparacaoAtrib(TipoAtributoCarta.DRIFT), TipoAtributoCarta.DRIFT);
		viewJogo.setImagemBaseadoComparacaoAtributos(controleCarta.getResultadoComparacaoAtrib(TipoAtributoCarta.OFFROAD), TipoAtributoCarta.OFFROAD);
		viewJogo.setImagemBaseadoComparacaoAtributos(controleCarta.getResultadoComparacaoAtrib(TipoAtributoCarta.MINITURBO), TipoAtributoCarta.MINITURBO);
	}
	
	public void mostrarCoroaGanhando()
	{
		int pontosPartidaHumano = humano.getPontosPartida();
		int pontosPartidaMaquina = maquina.getPontosPartida();
		
		if (pontosPartidaHumano > pontosPartidaMaquina)
		{
			viewJogo.setCoroaHumanoIsVisible(true);
			viewJogo.setCoroaMaquinaIsVisible(false);
		}
		else if (pontosPartidaHumano < pontosPartidaMaquina)
		{
			viewJogo.setCoroaHumanoIsVisible(false);
			viewJogo.setCoroaMaquinaIsVisible(true);
		}
		else
		{
			viewJogo.setCoroaHumanoIsVisible(false);
			viewJogo.setCoroaMaquinaIsVisible(false);
		}
	}
	
	public void mostrarIncrementoPonto()
	{
		int pontosRodadaHumano = humano.getPontosRodada();
		int pontosRodadaMaquina = maquina.getPontosRodada();
		
		if (pontosRodadaHumano > pontosRodadaMaquina)
		{
			viewJogo.mostrarIncrementoPontoHumano();
		}
		else if (pontosRodadaHumano < pontosRodadaMaquina)
		{
			viewJogo.mostrarIncrementoPontoMaquina();
		}
	}
}