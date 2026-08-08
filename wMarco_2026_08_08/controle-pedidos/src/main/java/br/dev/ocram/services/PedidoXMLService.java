package br.dev.ocram.services;

import br.dev.ocram.entities.Pedido;
import br.dev.ocram.interfaces.PedidoService;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class PedidoXMLService implements PedidoService {

    @Override
    public void exportar(Pedido pedido) throws Exception {

        // biblioteca que exporta ddos em XML
        XmlMapper xmlMapper = new XmlMapper();

        // configurando a geração do XML

        // Módulo da bibiloteca pra formaos de data e hora
        xmlMapper.registerModule(new JavaTimeModule());                     //Módulo da biblioteca para formatos de data e hora
        xmlMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);  //Configuração para geração de data
        xmlMapper.enable(SerializationFeature.INDENT_OUTPUT);               //Gerar o XML indentado

        // CRIAR A PASTA PARA SALVAR OS ARQUIVOS xml (/pedidos/xml)
        Path path = Paths.get("pedidos", "xml");
        Files.createDirectories(path);

        // definir o none do arquivo
        Path arquivo = path.resolve("pedido_" + pedido.getId() + ".xml");

        // gerar o XML
        //String xml = xmlMapper.writeValueAsString(pedido);
        xmlMapper.writeValue(arquivo.toFile(), pedido);
    }
}