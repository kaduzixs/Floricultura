# Floricultura 4Centão

Site institucional da Floricultura 4Centão, em Tatuí/SP, desenvolvido com Spring Boot e página estática responsiva.

## Página inicial

A página inicial está em `src/main/resources/static/index.html` e apresenta uma identidade visual floral, leve e minimalista, com tons de verde, rosa e amarelo, tipografia editorial e adaptação para celular e desktop.

### Recursos
- Apresentação da floricultura e seções de categorias, catálogo, serviços e contato.
- Busca e filtros para explorar as flores.
- Lista temporária de flores para o cliente consultar a loja.
- Links de contato por telefone, Instagram e Google Maps.
- Imagens ilustrativas de flores carregadas de endereços externos; é necessária conexão com a internet para exibi-las.
- Ícone da página em SVG em `src/main/resources/static/img/logo-4centao.svg`.

## Executar
1. Abra o projeto no IntelliJ IDEA.
2. Configure o JDK 21 (ou versão compatível com o Spring Boot do projeto).
3. Defina `DB_USERNAME` e `DB_PASSWORD` caso vá executar a aplicação com a configuração atual do PostgreSQL/Supabase.
4. Execute `floricultura._centao.Application`.
5. Acesse `http://localhost:8080`.

## Informações comerciais exibidas
- Endereço: Rua Juvenal de Campos, 120, Tatuí, SP.
- Telefone: (15) 3251-6609.
- Instagram: https://www.instagram.com/floricultura4centao/

Os preços, horários de funcionamento e disponibilidade não são informados no site; devem ser confirmados diretamente com a loja.

## Publicar no Render com Docker

O repositório inclui um `Dockerfile` na raiz. No Render:
1. Crie um **Web Service** e conecte este repositório.
2. Selecione **Docker** como ambiente.
3. Deixe o **Dockerfile Path** como `./Dockerfile` e o **Docker Context** como `.`.
4. O serviço usa a porta definida automaticamente pela variável `PORT` do Render.
5. Se a aplicação usar PostgreSQL/Supabase, configure em **Environment** as variáveis `DB_USERNAME` e `DB_PASSWORD` e também a URL JDBC esperada pela configuração de banco do projeto.

O Dockerfile compila o projeto com Maven e executa o JAR usando Java 21. Não é necessário configurar Build Command ou Start Command no Render quando o deploy usa Docker.
