package br.dev.ocram.services;

import br.dev.ocram.entities.Pedido;
import br.dev.ocram.interfaces.PedidoService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class PedidoJsonService implements PedidoService
{
    @Override
    public void exportar(Pedido pedido) throws Exception {

        //JsonMapper jsonMapper = new JsonMapper();
        ObjectMapper objectMapper = new ObjectMapper();

        objectMapper.registerModule(new JavaTimeModule());
        objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
        objectMapper.enable(SerializationFeature.INDENT_OUTPUT);

        // CRIAR A PASTA PARA SALVAR OS ARQUIVOS xml (/pedidos/xml)
        Path path = Paths.get("pedidos", "json");
        Files.createDirectories(path);

        // definir o none do arquivo
        Path arquivo = path.resolve("pedido_" + pedido.getId() + ".json");

        // gerar o JSON
        objectMapper.writeValue(arquivo.toFile(), pedido);
    }
}