package br.com.ireceinformatica.buybywire.produto.entity;

import br.com.ireceinformatica.buybywire.infraestructure.PersistenceEntity;
import br.com.ireceinformatica.buybywire.produto.service.ProdutoIService;
import jakarta.persistence.Entity;

@Entity
public class Produto extends PersistenceEntity implements ProdutoIService {

}
