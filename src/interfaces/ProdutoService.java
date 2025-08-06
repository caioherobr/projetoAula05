package interfaces;

import entities.Produto;

public interface ProdutoService {
	//método abstrato
	void exportar(Produto produto) throws Exception;
	
}
