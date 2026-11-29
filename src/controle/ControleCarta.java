package controle;

import modelo.Carta;
import modelo.ResultadoComparacao;
import modelo.TipoAtributoCarta;
import modelo.TipoJogador;

public class ControleCarta 
{
	private ControleMao controleMao; 
	
	public ControleCarta(ControleMao controleMao)
	{
		this.controleMao = controleMao;
	}
	
	public Carta getCartaEscolhidaPorTipoJogador(TipoJogador tipoJogador)
	{
		return controleMao.getCartaEscolhida(tipoJogador);
	}

	public float getSpeed(TipoJogador tipoJogador)
	{
		return getCartaEscolhidaPorTipoJogador(tipoJogador).getSpeed();
	}
	
	public float getAcceleration(TipoJogador tipoJogador)
	{
		return getCartaEscolhidaPorTipoJogador(tipoJogador).getAcceleration();
	}
	
	public float getDrift(TipoJogador tipoJogador)
	{
		return getCartaEscolhidaPorTipoJogador(tipoJogador).getDrift();
	}
	
	public float getMiniturbo(TipoJogador tipoJogador)
	{
		return getCartaEscolhidaPorTipoJogador(tipoJogador).getMiniturbo();
	}
	
	public float getWeight(TipoJogador tipoJogador)
	{
		return getCartaEscolhidaPorTipoJogador(tipoJogador).getWeight();
	}
	
	public float getOffroad(TipoJogador tipoJogador)
	{
		return getCartaEscolhidaPorTipoJogador(tipoJogador).getOffroad();
	}
	
	public float getHandling(TipoJogador tipoJogador)
	{
		return getCartaEscolhidaPorTipoJogador(tipoJogador).getHandling();
	}
	
	public String getNome(TipoJogador tipoJogador)
	{
		return getCartaEscolhidaPorTipoJogador(tipoJogador).getNome();
	}
	
	public int getTotalAtributosMaiores(TipoJogador tipoJogador)
	{
		Carta cartaPrincipal = getCartaEscolhidaPorTipoJogador(tipoJogador);
		
		TipoJogador tipoJogadorOponente = (tipoJogador == TipoJogador.HUMANO) ? TipoJogador.MAQUINA : TipoJogador.HUMANO;
		
		Carta cartaOponente = getCartaEscolhidaPorTipoJogador(tipoJogadorOponente);
		
		return cartaPrincipal.getTotalAtributosMaiores(cartaOponente);
	}
	
	public ResultadoComparacao getResultadoComparacaoAtrib(TipoAtributoCarta tipoAtrib)
	{
		Carta cartaHumano = getCartaEscolhidaPorTipoJogador(TipoJogador.HUMANO);
		Carta cartaMaquina = getCartaEscolhidaPorTipoJogador(TipoJogador.MAQUINA);
		
		return cartaHumano.compararAtributo(cartaMaquina, tipoAtrib);
	}
	
	public byte[] getImagem(TipoJogador tipoJogador)
	{
	  return controleMao.getMaoPorTipoJogador(tipoJogador).getCartaEscolhida().getImagem();
	}
}
