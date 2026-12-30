# Floricultura 4Centão

Site institucional da Floricultura 4Centão, em Tatuí/SP, desenvolvido com Spring Boot e página estática responsiva.

## Identidade visual e recursos
- Layout responsivo para desktop e celular, com identidade botânica em verde-floresta, vermelho e preto, com imagem de muro vivo/folhagem como referência visual.
- Seções de apresentação, categorias, catálogo ilustrativo, serviços e contato.
- Busca e filtros no catálogo, além de uma lista temporária de flores para consulta.
- Links para telefone, Instagram e localização no Google Maps.
- Imagens locais em `src/main/resources/static/img`, incluindo `muro-verde.webp` como textura visual de folhagem.

## Executar
1. Abra o projeto no IntelliJ IDEA.
2. Configure o JDK 21 (ou versão compatível com o Spring Boot do projeto).
3. Defina `DB_USERNAME` e `DB_PASSWORD` caso vá executar a aplicação com a configuração atual do PostgreSQL/Supabase.
4. Execute `floricultura._centao.Application`.
5. Acesse `http://localhost:8080`.

A página inicial está em `src/main/resources/static/index.html`.

## Informações comerciais usadas
- Endereço: Rua Juvenal de Campos, 120, Tatuí, SP.
- Telefone: (15) 3251-6609.
- Instagram: https://www.instagram.com/floricultura4centao/

Os preços, horários de funcionamento e disponibilidade não foram publicados porque não constam nos dados fornecidos.
