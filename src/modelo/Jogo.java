package modelo;

import java.util.List;

public class Jogo 
{
	private Jogador humano;
	private Jogador maquina;

	private int rodadaAtual = 1;
	private int totalRodadas;
	private boolean isRodadaDesempate = false;
	
	private EstadoJogo estadoJogo = EstadoJogo.CARTA_NAO_ESCOLHIDA;
	
	
	public Jogo(Jogador humano, Jogador maquina)
	{
		this.humano = humano;
		this.maquina = maquina;
	}
	
	public int getRodadaAtual()
	{
		return rodadaAtual;
	}
	
	public void resetRodadaAtual()
	{
		rodadaAtual = 1;
	}
	
	public int getTotalRodadas()
	{
		return totalRodadas;
	}
	
	public void setTotalRodadas(int quantidade)
	{
		this.totalRodadas = quantidade;
	}
	
	public void incrementarRodadaAtual()
	{		
		rodadaAtual++;
	}
	
	public TipoJogador getVencedorRodada()
	{
		return (humano.getPontosRodada() > maquina.getPontosRodada()) ? TipoJogador.HUMANO : TipoJogador.MAQUINA;
	}
	
	public TipoJogador getVencedorPartida()
	{
		return (humano.getPontosPartida() > maquina.getPontosPartida()) ? TipoJogador.HUMANO : TipoJogador.MAQUINA;
	}
	
	public boolean isUltimaRodada()
	{
		return rodadaAtual >= totalRodadas;
	}
	
	public EstadoJogo getEstadoJogo()
	{
		return estadoJogo;
	}
	
	public void setEstadoJogo(EstadoJogo estado)
	{
		estadoJogo = estado;
	}
	
	public boolean isRodadaDesempate()
	{
		return isRodadaDesempate;
	}
	
	public void setIsRodadaDesempate(boolean isDesempate)
	{
		isRodadaDesempate = isDesempate;
	}
	
	public void reset()
	{
		resetRodadaAtual();
		estadoJogo = EstadoJogo.CARTA_NAO_ESCOLHIDA;
		humano.resetPontos();
		maquina.resetPontos();
	}
	
	public void resetPontosRodada()
	{
		humano.resetPontosRodada();
		maquina.resetPontosRodada();
	}
	
	public void registrarPontosRodada(int totalAtribMaiorHumano, int totalAtribMaiorMaquina)
	{
		humano.adicionarPontosRodada(totalAtribMaiorHumano);
		maquina.adicionarPontosRodada(totalAtribMaiorMaquina);
		
		if (totalAtribMaiorHumano > totalAtribMaiorMaquina)
		{
			humano.adicionarPontoPartida();
		}
		else if (totalAtribMaiorHumano < totalAtribMaiorMaquina)
		{
			maquina.adicionarPontoPartida();
		}
	}
	
	public boolean isPartidaEmpatada()
	{
		return humano.getPontosPartida() == maquina.getPontosPartida();
	}
}



