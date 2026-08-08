
-- script para criação da tabela de produtos

create table produtos (
    id              uuid                primary key,
    nome            varchar(100)        not null,
    preco           decimal(10, 2)      not null    check (preco        > 0),
    quantidade      int                 not null    check (quantidade   > 0),
    categoria       varchar(50)         not null    check (categoria in (   'INFORMATICA'
                                                                        ,   'ELETRONICOS'
                                                                        ,   'GAMES'
                                                                        ,   'LIVRARIA'
                                                                        ,   'OUTROS')),
    LocalDateTime    timestamp          default current_timestamp
);
