package br.com.ireceinformatica.buybywire.cotação.entity;

import br.com.ireceinformatica.buybywire.infraestructure.PersistenceEntity;
import br.com.ireceinformatica.buybywire.produto.service.ProdutoIService;
import jakarta.persistence.Entity;

@Entity
public class Cotacao extends PersistenceEntity implements ProdutoIService {
}
