package br.com.ireceinformatica.buybywire.fornecedor.entity;

import br.com.ireceinformatica.buybywire.infraestructure.PersistenceEntity;
import br.com.ireceinformatica.buybywire.produto.service.ProdutoIService;
import jakarta.persistence.Entity;

@Entity
public class Fornecedor extends PersistenceEntity implements ProdutoIService {

}
